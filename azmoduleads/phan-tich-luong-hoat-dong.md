# Phân tích luồng hoạt động dự án `azmoduleads`

## 1. Tổng quan tính năng

Dự án này không phải một app Android đầy đủ. Đây là một Android ads/billing SDK đã được decompile từ AAR, package chính là `com.ads.control`.

Module này không có:

- `MainActivity`
- Launcher Activity
- Service riêng
- JNI/native init
- Dependency Injection như Hilt/Dagger
- ViewModel/Repository theo MVVM truyền thống
- Database Room/SQLite riêng

Module này có các nhóm chức năng chính:

- Khởi tạo quảng cáo AdMob.
- Hiển thị banner, native, interstitial, rewarded, splash ad.
- Hiển thị app-open ad khi app resume.
- Quản lý UMP consent.
- Quản lý Google Play Billing.
- Chặn quảng cáo nếu user đã mua gói remove ads/subscription.
- Tracking ad revenue, click, impression, purchase qua Firebase, Adjust, AppsFlyer, Facebook và Taichi.
- Preload/cache native ad.

Nói ngắn gọn: đây là SDK monetization. App thật bên ngoài sẽ nhúng module này, cấu hình ID quảng cáo, rồi gọi các API trong `AzAds`, `Admob`, `AppPurchase`, `BannerAdHelper`, `NativeAdHelper`.

## 2. Luồng xử lý

### Luồng khởi động[FIREBASE_ADS_CONFIG.md](../first_flow_module/FIREBASE_ADS_CONFIG.md)

```text
App Start
↓
Host Application hoặc AdsMultiDexApplication.onCreate()
↓
Tạo AzAdConfig
↓
Lưu install time nếu là lần chạy đầu tiên
↓
Khởi tạo FirebaseAnalytics
↓
Host app gọi AzAds.getInstance().init(application, azAdConfig)
↓
AzAds setup AppsFlyer / Adjust / Taichi
↓
Host app hoặc UMP consent gọi AzAds.initAdsNetwork()
↓
Admob.init()
↓
MobileAds.initialize()
↓
Nếu bật ad resume: AppOpenManager.init()
↓
Host MainActivity / màn hình chính của app thật
```

### Ý nghĩa luồng khởi động

`AdsMultiDexApplication` chỉ chuẩn bị dữ liệu nền:

- Tạo `AzAdConfig`.
- Lưu thời điểm cài app.
- Init Firebase Analytics.
- Khôi phục tổng revenue tạm trong `SharedPreferences`.

`AzAds.init()` không init AdMob ngay. Nó chỉ setup các SDK tracking:

- AppsFlyer nếu config bật.
- Adjust nếu config bật.
- Taichi nếu có config.

AdMob chỉ được init khi gọi `AzAds.initAdsNetwork()`. Điều này thường xảy ra sau khi app đã xử lý UMP consent.

## 3. Class liên quan

### Application

`sources/com/ads/control/application/AdsMultiDexApplication.java`

Chức năng:

- Là base application cho app host nếu muốn dùng.
- Tạo `AzAdConfig`.
- Init Firebase.
- Lưu install time.

Dữ liệu nhận vào:

- Android `Application` context.

Dữ liệu trả ra:

- `azAdConfig`
- `listTestDevice`
- trạng thái revenue/install time được lưu vào `SharedPreferences`.

Thành phần liên quan:

- `AzAdConfig`
- `FirebaseAnalyticsUtil`
- `SharePreferenceUtils`
- `AppUtil`

### Facade chính

`sources/com/ads/control/ads/AzAds.java`

Chức năng:

- Là điểm gọi chính từ app host.
- Bọc lại các API của `Admob`.
- Chuyển callback Google Ads sang wrapper nội bộ như `ApInterstitialAd`, `ApNativeAd`, `ApRewardAd`, `ApAdError`.
- Setup AppsFlyer, Adjust, Taichi.

Dữ liệu nhận vào:

- `Application`
- `AzAdConfig`
- ad unit id hoặc list ad unit id
- callback từ app host

Dữ liệu trả ra:

- Callback loaded/failed/show/click/impression.
- Wrapper ad object.

Thành phần liên quan:

- `Admob`
- `AppOpenManager`
- `AzLogEventManager`
- `AppPurchase`

### Engine quảng cáo

`sources/com/ads/control/admob/Admob.java`

Chức năng:

- Gọi trực tiếp Google Mobile Ads SDK.
- Load/show banner, native, interstitial, rewarded.
- Quản lý loading dialog khi show full-screen ads.
- Gắn listener tracking paid event/click/impression.

Dữ liệu nhận vào:

- Activity/context.
- Ad unit id.
- `AdCallback`.

Dữ liệu trả ra:

- `AdView`
- `NativeAd`
- `InterstitialAd`
- `RewardedAd`
- `RewardedInterstitialAd`
- lỗi load/show.

Thành phần liên quan:

- Google Mobile Ads SDK.
- `AppPurchase`
- `AppOpenManager`
- `AzLogEventManager`
- `SharePreferenceUtils`

### App Open / Resume Ads

`sources/com/ads/control/admob/AppOpenManager.java`

Chức năng:

- Đăng ký `Application.ActivityLifecycleCallbacks`.
- Theo dõi activity hiện tại.
- Load app-open ad khi activity resume.
- Show app-open ad khi app quay lại foreground.
- Có luồng riêng cho splash app-open ad.

Dữ liệu nhận vào:

- Application.
- App-open ad id hoặc list id.
- Activity lifecycle.

Dữ liệu trả ra:

- Callback show/close/fail.
- Tracking revenue/click/impression.

Thành phần liên quan:

- `ProcessLifecycleOwner`
- `AppOpenAd`
- `AppPurchase`
- `AzLogEventManager`

### Billing

`sources/com/ads/control/billing/AppPurchase.java`

Chức năng:

- Kết nối Google BillingClient.
- Query product details.
- Kiểm tra user đã mua in-app/subscription chưa.
- Launch purchase/subscription flow.
- Consume consumable purchase.
- Acknowledge non-consumable/subscription.
- Set trạng thái `isPurchase` để các luồng quảng cáo tự chặn.

Dữ liệu nhận vào:

- `Application`
- `PurchaseItem`
- product id
- Activity để mở billing flow

Dữ liệu trả ra:

- Trạng thái đã mua.
- Thông tin giá/gói.
- Callback `PurchaseListener`, `BillingListener`, `UpdatePurchaseListener`.

Thành phần liên quan:

- Google Play BillingClient.
- `AzLogEventManager`
- `FirebaseAnalyticsUtil`

### Consent

`sources/com/ads/control/admob/AdsConsentManager.java`

Chức năng:

- Request UMP consent.
- Show consent form nếu cần.
- Đọc `IABTCF_PurposeConsents` trong shared preferences.
- Sau khi consent thành công thì gọi `AzAds.initAdsNetwork()`.

Dữ liệu nhận vào:

- Activity.
- debug flag/test device/reset flag.

Dữ liệu trả ra:

- Boolean consent result.
- Callback `UMPResultListener`.

Thành phần liên quan:

- Google UMP SDK.
- `AzAds`
- `FirebaseAnalyticsUtil`

### Lifecycle-aware Helper

`sources/com/ads/control/helper/AdsHelper.java`

Chức năng:

- Base class cho banner/native helper.
- Theo dõi lifecycle của màn hình.
- Kiểm tra 3 điều kiện trước khi request ad:
  - user chưa purchase
  - config cho phép show ads
  - consent hợp lệ
  - có network

Thành phần con:

- `BannerAdHelper`
- `NativeAdHelper`

### Native preload

`sources/com/ads/control/helper/adnative/preload/NativeAdPreload.java`

Chức năng:

- Cache native ad theo key gồm ad id/list id + layout id.
- Cho phép preload một hoặc nhiều native ad.
- Cho phép lấy ad đã preload bằng `pollAdNative()` hoặc đợi bằng `pollOrAwaitAdNative()`.

Dữ liệu nhận vào:

- Activity.
- ad id hoặc list ad id.
- layout id.
- buffer size.

Dữ liệu trả ra:

- `ApNativeAd`
- state preload.

Thành phần liên quan:

- `NativeAdPreloadExecutor`
- `NativeAdPreloadListExecutor`
- `NativeAdPreloadListTimeOutExecutor`

### Tracking

`sources/com/ads/control/event/AzLogEventManager.java`

Chức năng:

- Nhận paid event từ Google Ads.
- Gửi event sang Firebase/Facebook/Adjust/AppsFlyer/Taichi.
- Lưu tổng ad revenue vào `SharedPreferences`.
- Ghi các mốc revenue sau 3 ngày, 7 ngày.

Dữ liệu nhận vào:

- `AdValue`
- ad unit id
- `ResponseInfo`
- ad type

Dữ liệu trả ra:

- Analytics events.
- Revenue counters trong `SharedPreferences`.

## 4. Method liên quan

### `AdsMultiDexApplication.onCreate()`

Được gọi từ đâu?

- Android framework khi app khởi động, nếu app host extends class này.

Gọi tiếp những gì?

- `new AzAdConfig(this)`
- `SharePreferenceUtils.getInstallTime()`
- `SharePreferenceUtils.setInstallTime()`
- `FirebaseAnalyticsUtil.init()`
- `SharePreferenceUtils.getCurrentTotalRevenue001Ad()`

Dữ liệu đầu vào:

- Application context.

Dữ liệu đầu ra:

- Config ban đầu.
- Firebase đã sẵn sàng.
- Install time/revenue state được chuẩn bị.

Tác động tới hệ thống:

- Chuẩn bị nền cho tracking và ads.

Nếu lỗi:

- Không có xử lý lỗi riêng trong class này.

### `AzAds.init(application, adConfig)`

Được gọi từ đâu?

- App host.

Gọi tiếp những gì?

- `setupAppsflyer()`
- `setupAdjust()`
- `setupTaichi()`

Dữ liệu đầu vào:

- Application.
- `AzAdConfig`.

Dữ liệu đầu ra:

- SDK tracking được cấu hình.

Tác động tới hệ thống:

- Set môi trường dev/production.
- Init AppsFlyer/Adjust/Taichi nếu được bật.

Nếu lỗi:

- Nếu `adConfig == null`, throw runtime exception.

### `AzAds.initAdsNetwork()`

Được gọi từ đâu?

- Thường sau UMP consent.
- Có thể do app host gọi trực tiếp.

Gọi tiếp những gì?

- `Admob.getInstance().init()`
- `AppOpenManager.getInstance().init()` nếu bật resume ad.
- `initCallback.initAdSuccess()`

Dữ liệu đầu vào:

- Config đã lưu trong `AzAds`.

Dữ liệu đầu ra:

- Google Mobile Ads SDK được initialize.

Tác động tới hệ thống:

- Sau method này app có thể load quảng cáo.
- Có guard `AtomicBoolean`, chỉ init một lần.

Nếu lỗi:

- Không thấy retry riêng.

### `Admob.loadSplashInterstitialAds()`

Được gọi từ đâu?

- `AzAds.loadSplashInterstitialAds()`.

Gọi tiếp những gì?

- `AppPurchase.isPurchased()`
- `getInterstitialAds()`
- Handler timeout.
- Handler delay.

Dữ liệu đầu vào:

- Context.
- Interstitial ad id.
- timeout.
- delay.
- callback.

Dữ liệu đầu ra:

- `onAdSplashReady()` nếu ad load xong sau delay.
- `onNextAction()` nếu user đã mua, timeout, hoặc load fail.

Tác động tới hệ thống:

- Lưu interstitial splash vào `mInterstitialSplash`.

Nếu lỗi:

- Callback `onAdFailedToLoad()`.
- Sau đó gọi `onNextAction()` để app tiếp tục vào màn hình chính.

### `Admob.onShowSplash()`

Được gọi từ đâu?

- `AzAds.onShowSplash()`.

Gọi tiếp những gì?

- Show loading dialog.
- `InterstitialAd.show(activity)`.
- `AzLogEventManager` khi click/impression.

Dữ liệu đầu vào:

- Activity.
- callback.

Dữ liệu đầu ra:

- `onAdClosed()`
- `onAdFailedToShow()`
- `onNextAction()`

Tác động tới hệ thống:

- Chặn luồng splash cho tới khi quảng cáo đóng hoặc lỗi.
- Set `AppOpenManager.isInterstitialShowing`.

Nếu lỗi:

- Clear `mInterstitialSplash`.
- Dismiss loading dialog.
- Gọi `onNextAction()`.

### `Admob.getInterstitialAds()`

Được gọi từ đâu?

- `AzAds.getInterstitialAds()`
- `Admob.loadSplashInterstitialAds()`
- các luồng reload interstitial.

Gọi tiếp những gì?

- `InterstitialAd.load()`
- gắn `OnPaidEventListener`.

Dữ liệu đầu vào:

- Context.
- ad id.
- callback.

Dữ liệu đầu ra:

- `InterstitialAd`.
- Load error.

Tác động tới hệ thống:

- Tạo interstitial ready để app host show sau.

Nếu lỗi:

- Callback `onAdFailedToLoad()`.

### `Admob.showInterstitialAdByTimes()`

Được gọi từ đâu?

- `AzAds.forceShowInterstitial()`
- `AzAds.showInterstitialAdByTimes()`.

Gọi tiếp những gì?

- `setFullScreenContentCallback()`
- `showInterstitialAd()`
- `SharePreferenceUtils.setLastImpressionInterstitialTime()`
- `AzLogEventManager`

Dữ liệu đầu vào:

- Activity.
- `InterstitialAd`.
- callback.

Dữ liệu đầu ra:

- `onInterstitialShow()`
- `onAdClosed()`
- `onNextAction()`
- `onAdFailedToShow()`

Tác động tới hệ thống:

- Show full-screen interstitial.
- Cập nhật thời điểm impression để giới hạn tần suất show.

Nếu lỗi:

- Dismiss dialog.
- Callback fail/next action.

### `Admob.requestLoadBanner()`

Được gọi từ đâu?

- `AzAds.requestLoadBanner()`
- `BannerAdHelper.loadBannerAd()`.

Gọi tiếp những gì?

- Tạo `AdView`.
- Set adaptive/collapsible size.
- `adView.loadAd()`.
- gắn `AdListener`.

Dữ liệu đầu vào:

- Activity.
- banner id.
- collapsible gravity.
- inline/max height options.
- callback.

Dữ liệu đầu ra:

- `onBannerLoaded(adView)`.
- `onAdFailedToLoad()`.

Tác động tới hệ thống:

- Tạo banner view để app host gắn vào layout.

Nếu lỗi:

- Callback failed.

### `Admob.loadNativeAd()`

Được gọi từ đâu?

- `AzAds.loadNativeAdResultCallback()`
- `NativeAdHelper.createNativeAds()`
- `NativeAdPreloadExecutor`.

Gọi tiếp những gì?

- `AdLoader.Builder`
- `forNativeAd()`
- `withAdListener()`
- `loadAd()` hoặc `loadAds()`

Dữ liệu đầu vào:

- Context/activity.
- native id.
- callback.
- optional max number of ads.

Dữ liệu đầu ra:

- `NativeAd`.
- Failed/click/impression callback.

Tác động tới hệ thống:

- Tạo native ad object, sau đó `AzAds` wrap thành `ApNativeAd`.

Nếu lỗi:

- Callback `onAdFailedToLoad()`.

### `AppPurchase.initBilling()`

Được gọi từ đâu?

- App host.

Gọi tiếp những gì?

- `syncPurchaseItemsToListProduct()`
- `BillingClient.newBuilder()`
- `billingClient.startConnection()`

Dữ liệu đầu vào:

- Application.
- List `PurchaseItem`.

Dữ liệu đầu ra:

- BillingClient connected.
- Product details được query.

Tác động tới hệ thống:

- Chuẩn bị purchase/subscription.
- Nếu dev variant, thêm `android.test.purchased`.

Nếu lỗi:

- Billing listener nhận response code nếu có timeout hoặc setup fail.

### `AppPurchase.verifyPurchased()`

Được gọi từ đâu?

- Sau billing setup.
- Khi cần cập nhật trạng thái mua.

Gọi tiếp những gì?

- `billingClient.queryPurchasesAsync("inapp")`
- `billingClient.queryPurchasesAsync("subs")`

Dữ liệu đầu vào:

- Flag có callback hay không.

Dữ liệu đầu ra:

- `isPurchase`.
- `ownerIdInApp`.
- `ownerIdSubs`.

Tác động tới hệ thống:

- Nếu user đã mua, các luồng quảng cáo sẽ không load/show nữa.

Nếu lỗi:

- Set cờ verify tương ứng và callback response code.

### `AppPurchase.handlePurchase()`

Được gọi từ đâu?

- `PurchasesUpdatedListener.onPurchasesUpdated()`.

Gọi tiếp những gì?

- `AzLogEventManager.onTrackRevenuePurchase()`
- `purchaseListener.onProductPurchased()`
- `consumeAsync()` nếu consumable.
- `acknowledgePurchase()` nếu non-consumable/subscription.
- `FirebaseAnalyticsUtil.logConfirmPurchaseGoogle()` khi acknowledge thành công.

Dữ liệu đầu vào:

- `Purchase`.

Dữ liệu đầu ra:

- Purchase state.
- Purchase callback.
- Tracking purchase revenue.

Tác động tới hệ thống:

- Set `isPurchase = true` nếu là non-consumable hoặc subscription.

Nếu lỗi:

- Không thấy flow rollback rõ ràng. Billing callback/log xử lý phần lớn lỗi.

## 5. Luồng dữ liệu

### Luồng UMP consent

```text
Host Activity
↓
AdsConsentManager.requestUMP()
↓
Google UMP requestConsentInfoUpdate()
↓
Nếu cần: loadAndShowConsentFormIfRequired()
↓
Đọc IABTCF_PurposeConsents trong SharedPreferences
↓
Callback onCheckUMPSuccess()
↓
AzAds.initAdsNetwork()
↓
AdMob sẵn sàng load ads
```

### Luồng banner ad

```text
Host gọi AzAds.requestLoadBanner() hoặc BannerAdHelper.requestAds()
↓
Kiểm tra user đã purchase chưa
↓
Kiểm tra consent và network nếu đi qua Helper
↓
Tạo AdView
↓
Tính AdSize adaptive/inline/collapsible
↓
AdView.loadAd()
↓
onAdLoaded()
↓
Callback trả AdView về host hoặc helper gắn vào FrameLayout
↓
OnPaidEventListener
↓
AzLogEventManager.logPaidAdImpression()
↓
Firebase / Facebook / Adjust / AppsFlyer / Taichi
```

### Luồng native ad

```text
Host gọi loadNativeAd() hoặc NativeAdHelper.requestAds()
↓
Kiểm tra purchase / consent / network
↓
AdLoader.Builder
↓
loadAd()
↓
forNativeAd callback trả NativeAd
↓
AzAds wrap thành ApNativeAd
↓
Nếu có layout: populateNativeAdView()
↓
Gắn headline/body/icon/media/CTA vào NativeAdView
↓
Hiển thị lên UI
↓
Paid/click/impression tracking
```

### Luồng native preload

```text
Host hoặc NativeAdHelper bật preload
↓
NativeAdPreload.preload(activity, adId/listId, layoutId, buffer)
↓
Kiểm tra purchase / consent / network
↓
Tạo executor theo loại preload
↓
Executor request nhiều native ad theo buffer
↓
Ad loaded
↓
Đưa ApNativeAd vào queue
↓
Host gọi pollAdNative() hoặc pollOrAwaitAdNative()
↓
Lấy ad từ queue
↓
NativeAdHelper cập nhật state Loaded
↓
UI hiển thị native ad
```

### Luồng splash interstitial

```text
Splash Activity của app host
↓
AzAds.loadSplashInterstitialAds()
↓
Admob.loadSplashInterstitialAds()
↓
Nếu user đã mua: onNextAction()
↓
Nếu chưa mua: getInterstitialAds()
↓
Chờ tối thiểu timeDelay
↓
Nếu load xong: onAdSplashReady()
↓
Host gọi AzAds.onShowSplash()
↓
Show loading dialog
↓
InterstitialAd.show()
↓
User đóng hoặc lỗi show
↓
onNextAction()
↓
Vào màn hình chính của app host
```

### Luồng interstitial thường

```text
Host gọi AzAds.getInterstitialAds()
↓
Admob.getInterstitialAds()
↓
InterstitialAd.load()
↓
Trả ApInterstitialAd về host
↓
Host gọi AzAds.forceShowInterstitial()
↓
Kiểm tra interval từ SharePreferenceUtils
↓
Nếu đủ điều kiện: showInterstitialAdByTimes()
↓
Show loading dialog
↓
InterstitialAd.show()
↓
onAdShowedFullScreenContent()
↓
Lưu last impression time
↓
User đóng ad
↓
onNextAction() / onAdClosed()
```

### Luồng rewarded ad

```text
Host gọi AzAds.loadRewardAd()
↓
Admob.initRewardAds()
↓
RewardedAd.load()
↓
Trả ApRewardAd về host
↓
Host gọi AzAds.forceShowRewardAd()
↓
RewardedAd.show()
↓
Nếu user xem đủ: onUserEarnedReward()
↓
Khi đóng: clean ad object
↓
onNextAction()
```

### Luồng purchase

```text
Host gọi AppPurchase.initBilling()
↓
BillingClient.startConnection()
↓
Query ProductDetails cho inapp/subscription
↓
verifyPurchased()
↓
Nếu có purchase hợp lệ: isPurchase = true
↓
Host gọi purchase() hoặc subscribe()
↓
BillingClient.launchBillingFlow()
↓
onPurchasesUpdated()
↓
handlePurchase()
↓
Track purchase revenue
↓
consume hoặc acknowledge
↓
purchaseListener.onProductPurchased()
↓
Các luồng ads sau đó bị chặn
```

### Luồng tracking ad revenue

```text
Google Ads SDK phát OnPaidEvent
↓
Admob/AppOpenManager gọi AzLogEventManager.logPaidAdImpression()
↓
Lấy mediation adapter và ad source từ ResponseInfo
↓
Firebase paid_ad_impression
↓
Facebook paid_ad_impression
↓
Adjust ad revenue
↓
AppsFlyer ad revenue nếu bật
↓
Taichi paid impression/daily revenue nếu bật
↓
SharedPreferences cập nhật tổng revenue
↓
Nếu đạt mốc 0.01 USD hoặc 3/7 ngày: log event tổng revenue
```

## 6. Sơ đồ Mermaid

### Tổng thể module

```mermaid
flowchart TD
    Host["Host App"] --> Application["AdsMultiDexApplication / Host Application"]
    Application --> Config["AzAdConfig"]
    Application --> FirebaseInit["FirebaseAnalytics init"]
    Host --> AzAds["AzAds facade"]
    AzAds --> Admob["Admob engine"]
    AzAds --> AppOpen["AppOpenManager"]
    AzAds --> AppsFlyer["AppsFlyer"]
    AzAds --> Adjust["Adjust"]
    AzAds --> Taichi["Taichi"]
    Admob --> GMA["Google Mobile Ads SDK"]
    Host --> Purchase["AppPurchase"]
    Purchase --> Billing["Google BillingClient"]
    GMA --> Event["AzLogEventManager"]
    Billing --> Event
    Event --> FirebaseEvent["Firebase / Facebook"]
    Event --> AdjustEvent["Adjust"]
    Event --> AppsFlyerEvent["AppsFlyer"]
    Event --> Pref["SharedPreferences"]
```

### Luồng load và show ad

```mermaid
sequenceDiagram
    participant Host as Host Activity
    participant AzAds
    participant Admob
    participant Purchase as AppPurchase
    participant GMA as Google Ads SDK
    participant Event as AzLogEventManager

    Host->>AzAds: request/load ad
    AzAds->>Admob: load ad
    Admob->>Purchase: isPurchased()
    alt User đã mua
        Admob-->>Host: không load/show ads
    else Chưa mua
        Admob->>GMA: loadAd()
        GMA-->>Admob: onLoaded/onFailed
        Admob-->>Host: callback
        GMA-->>Admob: paid/click/impression
        Admob->>Event: track revenue/click/impression
    end
```

### Luồng splash interstitial

```mermaid
sequenceDiagram
    participant Splash as Splash Activity
    participant AzAds
    participant Admob
    participant GMA as Google Ads SDK

    Splash->>AzAds: loadSplashInterstitialAds()
    AzAds->>Admob: loadSplashInterstitialAds()
    Admob->>GMA: InterstitialAd.load()
    alt Load thành công sau delay
        GMA-->>Admob: InterstitialAd
        Admob-->>Splash: onAdSplashReady()
        Splash->>AzAds: onShowSplash()
        AzAds->>Admob: onShowSplash()
        Admob->>GMA: show()
        GMA-->>Admob: dismissed
        Admob-->>Splash: onNextAction()
    else Timeout hoặc load fail
        Admob-->>Splash: onNextAction()
    end
```

### Luồng billing

```mermaid
sequenceDiagram
    participant Host as Host App
    participant Purchase as AppPurchase
    participant Billing as Google BillingClient
    participant Event as AzLogEventManager

    Host->>Purchase: initBilling()
    Purchase->>Billing: startConnection()
    Billing-->>Purchase: onBillingSetupFinished()
    Purchase->>Billing: queryProductDetailsAsync()
    Purchase->>Billing: queryPurchasesAsync()
    Billing-->>Purchase: purchases
    Purchase-->>Host: billing initialized
    Host->>Purchase: purchase()/subscribe()
    Purchase->>Billing: launchBillingFlow()
    Billing-->>Purchase: onPurchasesUpdated()
    Purchase->>Event: track purchase revenue
    Purchase->>Billing: acknowledge/consume
    Purchase-->>Host: onProductPurchased()
```

### Luồng native preload

```mermaid
flowchart TD
    Host["Host / NativeAdHelper"] --> Preload["NativeAdPreload.preload()"]
    Preload --> Check["Check purchase + consent + network"]
    Check --> Executor["NativeAdPreloadExecutor"]
    Executor --> AzAds["AzAds.loadNative..."]
    AzAds --> Admob["Admob.loadNativeAd()"]
    Admob --> GMA["Google AdLoader"]
    GMA --> Loaded["NativeAd loaded"]
    Loaded --> Queue["Queue ApNativeAd"]
    Host --> Poll["pollAdNative() / pollOrAwaitAdNative()"]
    Poll --> Queue
    Queue --> UI["NativeAdHelper state Loaded"]
```

## 7. Kết luận

Đây là module điều phối monetization cho Android app host.

Vai trò từng lớp chính:

- `AzAds`: cửa vào chính cho app host.
- `Admob`: nơi gọi Google Mobile Ads SDK thật.
- `AppPurchase`: quyết định user còn xem ads hay không.
- `AppOpenManager`: tự theo dõi lifecycle để load/show app-open resume ad.
- `BannerAdHelper` và `NativeAdHelper`: state machine nhỏ để quản lý load/show/reload theo lifecycle.
- `NativeAdPreload`: cache native ad để UI lấy nhanh hơn.
- `AzLogEventManager`: gom toàn bộ tracking ad revenue/click/impression/purchase.

Luồng nghiệp vụ quan trọng nhất là:

```text
Host gọi SDK
↓
SDK kiểm tra purchase / consent / network
↓
SDK load hoặc show ad
↓
SDK trả callback về host
↓
SDK tracking revenue/click/impression
↓
SDK lưu state cần thiết vào SharedPreferences
```

Không thể xác định màn hình chính, flow đăng nhập, hoặc nghiệp vụ app thật vì repo này chỉ chứa SDK ads/billing, không chứa app host.

## 8. Firebase Remote Config

### Kết luận sau khi truy vết source

Trong module hiện tại không có Firebase Remote Config.

Không tìm thấy:

- Import `com.google.firebase.remoteconfig.FirebaseRemoteConfig`.
- Method `FirebaseRemoteConfig.getInstance()`.
- Method `fetchAndActivate()`.
- Key remote config.
- File default remote config XML/JSON.
- Logic parse JSON remote config để tự tạo `AzAdConfig`.

Module chỉ dùng Firebase Analytics qua `FirebaseAnalyticsUtil`.

Các file có liên quan Firebase trong module:

- `FirebaseAnalyticsUtil.java`: log event analytics.
- `AdsMultiDexApplication.java`: init Firebase Analytics.
- `AzLogEventManager.java`: đẩy event ad revenue/click/impression vào Firebase Analytics.
- `AdsConsentManager.java` / `AdsConsentManager2.java`: log event trạng thái UMP consent.
- `AzTaichi.java`: log event `azura_paid_ad_impression` và `Daily_Ads_Revenue`.

Vì vậy không thể trích xuất “JSON remote config Firebase thật” từ module này. Nếu app đang dùng Firebase Remote Config, phần đó nằm ở app host, không nằm trong source của AAR này.

### Dữ liệu cấu hình mà module có thể nhận

Tuy module không tự đọc Remote Config, nó có nhiều config class. App host có thể lấy JSON từ Firebase Remote Config rồi map vào các class này:

- `AzAdConfig`
- `AdjustConfig`
- `AppsflyerConfig`
- `AdsConsentConfig`
- `TaichiConfig`
- `PurchaseItem`
- `BannerAdConfig`
- `NativeAdConfig`

### JSON schema có thể suy ra

Đây không phải JSON remote config thật trong source. Đây là schema suy ra từ các field/method mà module hỗ trợ.

```json
{
  "environment": "production",
  "variant_dev": false,
  "ads": {
    "number_of_times_reload_ads": 0,
    "interval_interstitial_ad_seconds": 0,
    "test_device_ids": [],
    "ad_resume": {
      "enabled": false,
      "id": "",
      "ids": []
    },
    "facebook_client_token": "client_token"
  },
  "adjust": {
    "enabled": false,
    "adjust_token": "",
    "fb_app_id": "",
    "event_name_purchase": "purchase_item",
    "event_ad_impression_value": "",
    "event_ad_impression": ""
  },
  "appsflyer": {
    "enabled": false,
    "appsflyer_token": "",
    "event_ad_impression": ""
  },
  "ump": {
    "enabled": false,
    "debug": false,
    "test_device": "",
    "reset_data": false
  },
  "taichi": {
    "enabled": true,
    "day2_impression_threshold": 10,
    "revenue_threshold_usd": 0.01
  },
  "billing": {
    "items": [
      {
        "item_id": "",
        "offer_id": "",
        "type": 1,
        "consumable": false
      }
    ]
  },
  "placements": {
    "banner": {
      "id": "",
      "ids": [],
      "can_show_ads": true,
      "can_reload_ads": true,
      "collapsible_gravity": "",
      "using_inline_banner": false,
      "max_height": 50,
      "using_large_anchored_banner": false
    },
    "native": {
      "id": "",
      "ids": [],
      "timeouts_ms": [],
      "can_show_ads": true,
      "can_reload_ads": true,
      "layout_id": 0,
      "layout_by_mediation": []
    },
    "splash_interstitial": {
      "id": "",
      "ids": [],
      "timeout_ms": 0,
      "delay_ms": 0
    },
    "interstitial": {
      "id": "",
      "ids": []
    },
    "rewarded": {
      "id": "",
      "ids": []
    },
    "rewarded_interstitial": {
      "id": ""
    },
    "app_open_splash": {
      "id": "",
      "ids": [],
      "timeout_ms": 0,
      "delay_ms": 0
    }
  }
}
```

### Ý nghĩa từng nhóm JSON

#### `environment` / `variant_dev`

Map vào:

- `AzAdConfig.setEnvironment()`
- `AzAdConfig.isVariantDev()`

Tác dụng:

- Xác định môi trường develop/production.
- Nếu production mà dùng ad test id, module có thể throw runtime exception.

#### `ads`

Map vào:

- `AzAdConfig.setNumberOfTimesReloadAds()`
- `AzAdConfig.setIntervalInterstitialAd()`
- `AzAdConfig.setListDeviceTest()`
- `AzAdConfig.setIdAdResume()`
- `AzAdConfig.setListIdAdResume()`
- `AzAdConfig.setFacebookClientToken()`

Tác dụng:

- Điều khiển reload ads.
- Giới hạn khoảng cách show interstitial.
- Cấu hình test device.
- Bật app-open resume ad.

#### `adjust`

Map vào:

- `new AdjustConfig(enabled, adjustToken)`
- `AdjustConfig.setFbAppId()`
- `AdjustConfig.setEventNamePurchase()`
- `AdjustConfig.setEventAdImpressionValue()`
- `AdjustConfig.setEventAdImpression()`
- `AzAdConfig.setAdjustConfig()`

Tác dụng:

- Init Adjust SDK.
- Track purchase revenue.
- Track impression event.
- Track paid ad impression value.

#### `appsflyer`

Map vào:

- `new AppsflyerConfig(enabled, token)`
- `AppsflyerConfig.setEventAdImpression()`
- `AzAdConfig.setAppsflyerConfig()`

Tác dụng:

- Init AppsFlyer.
- Track purchase/ad revenue nếu enabled.

#### `ump`

Map vào:

- `new AdsConsentConfig(enabled)`
- `AdsConsentConfig.setEnableDebug()`
- `AdsConsentConfig.setTestDevice()`
- `AdsConsentConfig.setResetData()`
- `AzAdConfig.setAdsConsentConfig()`

Tác dụng:

- Điều khiển Google UMP consent flow.
- Sau consent thành công thì có thể gọi `AzAds.initAdsNetwork()`.

#### `taichi`

Map vào:

- `new TaichiConfig()`
- `TaichiConfig.setEnableTaichi()`
- `TaichiConfig.setDay2ImpressionThreshold()`
- `TaichiConfig.setRevenueThresholdUsd()`
- `AzAdConfig.setTaichiConfig()`

Tác dụng:

- Track paid ad impression và daily ad revenue.
- Mặc định trong code: enabled `true`, day2 threshold `10`, revenue threshold `0.01`.

#### `billing.items`

Map vào:

- `new PurchaseItem(itemId, type)`
- `new PurchaseItem(itemId, offerId, type, ignored)`
- `new PurchaseItem(itemId, type, consumable)`
- `AppPurchase.initBilling(application, purchaseItemList)`

Giá trị `type`:

- `1`: in-app purchase.
- `2`: subscription.

Tác dụng:

- Query product details.
- Verify user đã mua chưa.
- Nếu user đã mua non-consumable/subscription, `AppPurchase.isPurchased()` sẽ true và ads bị chặn.

#### `placements.banner`

Map vào:

- `BannerAdConfig`
- `BannerAdConfig.setListId()`
- `BannerAdConfig.setCollapsibleGravity()`
- `BannerAdConfig.setUsingInlineBanner()`
- `BannerAdConfig.setMaxHeight()`
- `BannerAdConfig.setUsingLargeAnchoredBanner()`

Tác dụng:

- Cấu hình banner thường/list banner.
- Hỗ trợ collapsible banner với gravity `top` hoặc `bottom`.
- Hỗ trợ inline adaptive banner.

#### `placements.native`

Map vào:

- `NativeAdConfig`
- `NativeAdConfig.setListId()`
- `NativeAdConfig.setListTimeout()`
- `NativeAdConfig.setLayoutMediation()`

Tác dụng:

- Cấu hình native ad thường/list native.
- Có thể fallback nhiều ad id.
- Có thể timeout từng id.
- Có thể đổi layout theo mediation network.

#### `placements.splash_interstitial`

Map vào:

- `AzAds.loadSplashInterstitialAds()`
- `AzAds.loadSplashListAds()`
- `AzAds.onShowSplash()`

Tác dụng:

- Load interstitial trong màn splash.
- Có timeout để không kẹt splash.
- Có delay để đảm bảo màn splash giữ đủ lâu.

#### `placements.interstitial`

Map vào:

- `AzAds.getInterstitialAds()`
- `AzAds.getInterstitialAdsList()`
- `AzAds.forceShowInterstitial()`
- `AzAds.showInterstitialAdByTimes()`

Tác dụng:

- Load trước interstitial.
- Show khi app host cần chèn quảng cáo giữa flow.

#### `placements.rewarded`

Map vào:

- `AzAds.loadRewardAd()`
- `AzAds.loadRewardAdList()`
- `AzAds.forceShowRewardAd()`

Tác dụng:

- Load/show rewarded ad.
- Callback reward qua `onUserEarnedReward()`.

#### `placements.app_open_splash`

Map vào:

- `AppOpenManager.setSplashAdId()`
- `AppOpenManager.setSplashAdIdList()`
- `AppOpenManager.loadOpenAppAdSplash()`
- `AppOpenManager.loadOpenAppAdSplashList()`
- `AppOpenManager.showAppOpenSplash()`

Tác dụng:

- Dùng app-open ad cho splash.
- Khác với resume ad vì splash ad phải do app host chủ động load/show.

### Luồng nếu app host dùng Firebase Remote Config

```text
Host App
↓
FirebaseRemoteConfig.fetchAndActivate()
↓
getString("ads_config") hoặc nhiều key nhỏ
↓
Parse JSON
↓
Tạo AzAdConfig / AdjustConfig / AppsflyerConfig / TaichiConfig
↓
AzAds.getInstance().init(application, azAdConfig)
↓
Request UMP nếu bật
↓
AzAds.initAdsNetwork()
↓
Dùng placements để load/show ads
```

```mermaid
flowchart TD
    Host["Host App"] --> FRC["Firebase Remote Config"]
    FRC --> Json["JSON ads config"]
    Json --> Parser["Host parser"]
    Parser --> AzConfig["AzAdConfig"]
    Parser --> BillingItems["PurchaseItem list"]
    Parser --> PlacementConfig["Banner/Native/Interstitial configs"]
    AzConfig --> AzAds["AzAds.init()"]
    AzAds --> UMP["UMP Consent nếu bật"]
    UMP --> InitAds["AzAds.initAdsNetwork()"]
    InitAds --> Admob["Admob / AppOpenManager"]
    BillingItems --> Billing["AppPurchase.initBilling()"]
    PlacementConfig --> LoadAds["Load/show ads"]
```

### Kết luận phần Remote Config

Không có JSON Firebase Remote Config thật trong module `azmoduleads`.

Module này chỉ cung cấp các class cấu hình. Remote Config nếu có sẽ nằm trong app host và được app host map thủ công vào các class của SDK. JSON ở trên là schema suy ra từ API/config class, không phải dữ liệu remote config đã trích xuất được từ source.

## 9. Cơ chế load và show quảng cáo chi tiết

### 9.1. Tổng quan tính năng

Module này không tự quyết định màn hình nào phải show ads. App host bên ngoài quyết định thời điểm, còn module cung cấp các cơ chế sau:

- Load quảng cáo từ Google Mobile Ads SDK.
- Giữ object quảng cáo đã load trong wrapper nội bộ.
- Show quảng cáo khi app host gọi.
- Tự quản lý loading dialog cho full-screen ads.
- Tự block load/show nếu user đã mua remove ads.
- Tracking revenue, click, impression khi Google Ads SDK bắn callback.
- Fallback nhiều ad unit id cho banner, native, interstitial, rewarded và app-open.
- Tự preload native ad vào queue để màn hình lấy nhanh hơn.
- Tự load/show app-open resume ad theo lifecycle foreground/background.

Vai trò tổng quát:

```text
Host App
↓
AzAds facade
↓
Admob / AppOpenManager
↓
Google Mobile Ads SDK
↓
Callback loaded / failed / showed / closed / clicked / impression / paid
↓
AzAds wrapper callback trả lại Host App
```

Điểm cần nhớ:

- `AzAds` là lớp app host gọi nhiều nhất.
- `Admob` là lớp gọi Google SDK thật.
- `AppOpenManager` quản lý riêng app-open ads.
- `BannerAdHelper` và `NativeAdHelper` là state machine cho UI theo lifecycle.
- `NativeAdPreload` là cache native ads.
- Full-screen ads gồm splash interstitial, interstitial, rewarded, rewarded interstitial, app-open.
- Banner/native không có `show()` kiểu full-screen. "Show" của banner/native là gắn view vào layout.

### 9.2. Điều kiện chung trước khi load/show

#### Điều kiện init

Luồng chuẩn:

```text
Host Application
↓
AzAds.init(application, azAdConfig)
↓
Request UMP consent nếu app dùng consent
↓
AzAds.initAdsNetwork()
↓
Admob.init()
↓
MobileAds.initialize()
↓
Bắt đầu load ads
```

`AzAds.initAdsNetwork()` có `AtomicBoolean`, nên chỉ init Mobile Ads một lần. Nếu bật ad resume trong config, method này cũng init `AppOpenManager`.

#### Điều kiện purchase

Gần như mọi luồng load/show đều kiểm tra:

```text
AppPurchase.getInstance().isPurchased()
```

Nếu user đã mua:

- Interstitial/splash thường gọi `onNextAction()`.
- Banner request trả lỗi `PURCHASED`.
- Native direct load có nhánh return im lặng ở một số method.
- Reward show có nhánh trả reward null ở tầng `Admob`, nhưng tầng `AzAds.forceShowRewardAd()` vẫn yêu cầu object reward phải ready trước.
- Helper sẽ hide UI vì `canShowAds()` false.

Ý nghĩa nghiệp vụ: purchase là công tắc tắt ads toàn module.

#### Điều kiện consent/network khi đi qua Helper

Nếu app dùng `BannerAdHelper` hoặc `NativeAdHelper`, điều kiện request chặt hơn:

```text
canRequestAds()
= chưa purchase
+ config.canShowAds == true
+ AdsConsentManager.getConsentResult(context) == true
+ device online
```

Nếu gọi trực tiếp `AzAds`/`Admob`, nhiều method chỉ kiểm tra purchase, không tự kiểm tra network/consent đầy đủ như Helper.

#### Điều kiện test ad id

Trước khi load, `Admob` kiểm tra ad unit id có nằm trong `R.array.list_id_test` không.

Nếu đang production (`AppUtil.VARIANT_DEV == false`) mà dùng test id:

```text
showTestIdAlert()
↓
Throw RuntimeException
```

Ý nghĩa: module cố tình crash để tránh release app với test ad id.

#### Điều kiện chống đè app-open resume

Khi interstitial/splash/reward đang show, code set:

```text
AppOpenManager.setInterstitialShowing(true)
```

Khi full-screen ad đóng hoặc lỗi:

```text
AppOpenManager.setInterstitialShowing(false)
```

`AppOpenManager.onStart()` sẽ không show resume ad nếu `isInterstitialShowing == true`. Đây là cơ chế tránh việc vừa đóng interstitial lại bật app-open resume đè lên.

Nếu bật `Admob.setDisableAdResumeWhenClickAds(true)`, khi user click ad:

```text
Ad click
↓
AppOpenManager.disableAdResumeByClickAction()
↓
Lần foreground kế tiếp bỏ qua resume ad một lần
```

### 9.3. Cơ chế load/show Splash Interstitial

#### Mục đích

Load interstitial trong màn splash. Nếu load kịp thì show trước khi vào màn chính. Nếu timeout hoặc fail thì không chặn app.

#### Class liên quan

- `AzAds`
- `Admob`
- `ApAdError`
- `AppOpenManager`
- `PrepareLoadingAdsDialog`
- `AzLogEventManager`

#### Method liên quan

- `AzAds.loadSplashInterstitialAds()`
- `AzAds.loadSplashListAds()`
- `AzAds.onShowSplash()`
- `AzAds.onCheckShowSplashWhenFail()`
- `Admob.loadSplashInterstitialAds()`
- `Admob.loadSplashListAds()`
- `Admob.onShowSplash()`
- `Admob.onCheckShowSplashWhenFail()`
- `Admob.getInterstitialAds()`

#### Load single id

Luồng:

```text
Splash Activity
↓
AzAds.loadSplashInterstitialAds(context, id, timeOut, timeDelay, callback)
↓
Admob.loadSplashInterstitialAds()
↓
Check purchase
↓
Tạo Handler timeDelay
↓
Tạo Handler timeout nếu timeOut > 0
↓
Admob.getInterstitialAds()
↓
InterstitialAd.load()
```

Biến trạng thái chính:

- `mInterstitialSplash`: giữ interstitial splash đã load.
- `isTimeDelay`: đã qua thời gian delay tối thiểu chưa.
- `isTimeout`: đã timeout chưa.
- `handlerTimeDelay`: đảm bảo splash giữ đủ lâu.
- `handlerTimeout`: đảm bảo app không bị kẹt ở splash.

Cách `timeDelay` hoạt động:

```text
Sau timeDelay
↓
Nếu mInterstitialSplash != null
    callback.onAdSplashReady()
Ngược lại
    isTimeDelay = true
```

Cách `timeOut` hoạt động:

```text
Sau timeOut
↓
isTimeout = true
↓
Nếu mInterstitialSplash != null
    callback.onAdSplashReady()
Ngược lại
    callback.onNextAction()
```

Khi Google load thành công:

```text
InterstitialAd loaded
↓
Nếu chưa timeout
↓
Remove timeout runnable
↓
mInterstitialSplash = interstitialAd
↓
Nếu timeDelay đã qua
    callback.onAdSplashReady()
Ngược lại
    chờ timeDelay runnable gọi onAdSplashReady()
```

Khi load fail:

```text
Load failed
↓
Nếu chưa timeout
↓
Remove timeout + delay runnable
↓
callback.onAdFailedToLoad()
↓
callback.onNextAction()
```

Ý nghĩa: splash chỉ chờ trong một khoảng có kiểm soát. Ads load chậm hơn timeout thì bị bỏ qua.

#### Load list id

`loadSplashListAds()` dùng list fallback tuần tự:

```text
listId[0]
↓ fail
listId[1]
↓ fail
listId[2]
↓ success
mInterstitialSplash = ad
```

Nếu tất cả id fail:

```text
onAdFailedToLoad("All ad IDs failed.")
↓
onNextAction()
```

Nếu timeout xảy ra trong lúc đang thử list:

```text
isTimeout = true
↓
Nếu chưa có ad
    onNextAction()
Callback load fail đến muộn sẽ bị bỏ qua
```

#### Show splash interstitial

Luồng:

```text
Host nhận onAdSplashReady()
↓
Host gọi AzAds.onShowSplash(activity, callback)
↓
Admob.onShowSplash()
↓
Nếu mInterstitialSplash == null
    callback.onNextAction()
↓
Set FullScreenContentCallback
↓
Show PrepareLoadingAdsDialog
↓
Delay 800ms
↓
InterstitialAd.show(activity)
```

Callback khi show:

```text
onAdShowedFullScreenContent
↓
AppOpenManager.setInterstitialShowing(true)
```

Khi user đóng:

```text
onAdDismissedFullScreenContent
↓
AppOpenManager.setInterstitialShowing(false)
↓
dismiss loading dialog
↓
mInterstitialSplash = null
↓
Nếu openActivityAfterShowInterAds == false
    callback.onNextAction()
↓
callback.onAdClosed()
```

Khi show lỗi:

```text
onAdFailedToShowFullScreenContent
↓
AppOpenManager.setInterstitialShowing(false)
↓
dismiss loading dialog
↓
mInterstitialSplash = null
↓
callback.onAdFailedToShow()
↓
Nếu openActivityAfterShowInterAds == false
    callback.onNextAction()
```

Khi click:

```text
onAdClicked
↓
callback.onAdClicked()
↓
Nếu disableAdResumeWhenClickAds == true
    AppOpenManager.disableAdResumeByClickAction()
↓
AzLogEventManager.logClickAdsEvent()
```

Khi impression:

```text
onAdImpression
↓
AzLogEventManager.onTrackImpression()
↓
callback.onAdImpression()
```

#### Cơ chế `openActivityAfterShowInterAds`

Nếu `openActivityAfterShowInterAds == true`, module gọi `onNextAction()` trước khi thực sự show ads:

```text
Delay 800ms
↓
callback.onNextAction()
↓
Delay 1500ms để dismiss dialog sau
↓
ad.show(activity)
```

Ý nghĩa: app host có thể chuyển màn hình trước, còn ads vẫn show sau đó. Nếu flag false, app chỉ đi tiếp sau khi ads đóng/lỗi.

#### Luồng dữ liệu

```text
Input từ host:
context, ad unit id hoặc list id, timeOut, timeDelay
↓
AdRequest rỗng từ Admob.getAdRequest()
↓
Google InterstitialAd.load()
↓
InterstitialAd object
↓
Lưu vào mInterstitialSplash
↓
Host nhận onAdSplashReady()
↓
Host gọi onShowSplash()
↓
Google show full-screen
↓
Callback close/fail/click/impression
↓
Tracking + cleanup + onNextAction()
```

### 9.4. Cơ chế load/show Interstitial thường

#### Mục đích

Load trước interstitial, giữ object trong app host, sau đó show ở điểm ngắt luồng như chuyển màn, hoàn thành level, bấm action quan trọng.

#### Class liên quan

- `AzAds`
- `Admob`
- `ApInterstitialAd`
- `SharePreferenceUtils`
- `AppOpenManager`
- `PrepareLoadingAdsDialog`
- `AzLogEventManager`

#### Method liên quan

- `AzAds.getInterstitialAds()`
- `AzAds.getInterstitialAdsList()`
- `AzAds.forceShowInterstitial()`
- `AzAds.showInterstitialAdByTimes()`
- `Admob.getInterstitialAds()`
- `Admob.loadInterstitialAds()`
- `Admob.showInterstitialAdByTimes()`
- `Admob.forceShowInterstitial()`
- `Admob.showInterstitialAd()`

#### Load single id

Luồng:

```text
Host
↓
AzAds.getInterstitialAds(context, id, callback)
↓
Admob.getInterstitialAds(context, id, AdCallback)
↓
Check test id
↓
Check purchase
↓
InterstitialAd.load(context, id, AdRequest, callback)
```

Khi load thành công:

```text
Google trả InterstitialAd
↓
interstitialAd.setImmersiveMode(true)
↓
Gắn OnPaidEventListener
↓
AzAds wrap thành ApInterstitialAd
↓
callback.onInterstitialLoad(ApInterstitialAd)
```

`ApInterstitialAd` chỉ ready khi bên trong có `InterstitialAd`:

```text
ApInterstitialAd.isReady()
= interstitialAd != null
```

Khi load fail:

```text
LoadAdError
↓
AzAds wrap thành ApAdError
↓
callback.onAdFailedToLoad(ApAdError)
```

#### Load list id

`AzAds.getInterstitialAdsList()` thử từng id theo thứ tự:

```text
listId[0]
↓ fail
listId[1]
↓ fail
listId[2]
↓ success
callback.onInterstitialLoad(ApInterstitialAd)
```

Nếu tất cả fail:

```text
callback.onAdFailedToLoad(lastError)
```

Không thấy timeout riêng ở wrapper list này. Timeout chỉ có ở `Admob.loadInterstitialAds(context, id, timeOut, callback)`.

#### Load có timeout trong `Admob.loadInterstitialAds()`

Method này giữ ad vào field `interstitialAd` của `Admob`.

Luồng:

```text
Admob.loadInterstitialAds(context, id, timeOut, callback)
↓
interstitialAd = null
↓
getInterstitialAds()
↓
Nếu timeOut > 0: đặt timeout runnable
```

Nếu timeout đến trước:

```text
isTimeout = true
↓
Nếu interstitialAd != null
    callback.onInterstitialLoad(interstitialAd)
Ngược lại
    callback.onNextAction()
```

Nếu load thành công trước timeout:

```text
interstitialAd = loadedAd
↓
remove timeout
↓
callback.onInterstitialLoad(interstitialAd)
```

#### Show bằng `forceShowInterstitial()`

Đây là method show an toàn hơn vì có giới hạn interval:

```text
Host
↓
AzAds.forceShowInterstitial(activity, ApInterstitialAd, callback, shouldReloadAds)
↓
Check interval
↓
Check ad ready
↓
Admob.forceShowInterstitial()
↓
Admob.showInterstitialAdByTimes()
```

Điều kiện interval:

```text
now - SharePreferenceUtils.getLastImpressionInterstitialTime(activity)
< adConfig.getIntervalInterstitialAd() * 1000
```

Nếu chưa đủ interval:

```text
callback.onNextAction()
```

Nếu ad không ready:

```text
callback.onNextAction()
```

Nếu đủ điều kiện:

```text
Set FullScreenContentCallback
↓
PrepareLoadingAdsDialog.show()
↓
callback.onInterstitialShow()
↓
Delay 800ms
↓
InterstitialAd.show(activity)
```

Khi ad show thật:

```text
onAdShowedFullScreenContent
↓
SharePreferenceUtils.setLastImpressionInterstitialTime(appCtx)
↓
AppOpenManager.setInterstitialShowing(true)
```

Khi user đóng:

```text
onAdDismissedFullScreenContent
↓
AppOpenManager.setInterstitialShowing(false)
↓
Nếu openActivityAfterShowInterAds == false
    callback.onNextAction()
↓
callback.onAdClosed()
↓
dismiss dialog
↓
Nếu shouldReloadAds == true
    load lại cùng ad unit id
    callback.onInterstitialLoad(updated ApInterstitialAd)
Ngược lại
    mInterstitialAd.setInterstitialAd(null)
```

Khi show fail:

```text
onAdFailedToShowFullScreenContent
↓
callback.onAdFailedToShow()
↓
Nếu openActivityAfterShowInterAds == false
    callback.onNextAction()
↓
dismiss dialog
↓
Nếu shouldReloadAds == true
    load lại cùng ad unit id
Ngược lại
    clear ad object
```

Khi click/impression:

```text
onAdClicked
↓
optional disable app-open resume một lần
↓
callback.onAdClicked()
↓
AzLogEventManager.logClickAdsEvent()

onAdImpression
↓
AzLogEventManager.onTrackImpression()
↓
callback.onAdImpression()
```

#### Show bằng `showInterstitialAdByTimes()`

Method này gần giống `forceShowInterstitial()`, nhưng khác ở điểm:

- Không check interval.
- Nếu ad không ready thì gọi `onAdFailedToShow()`, không phải `onNextAction()`.
- Vẫn có `shouldReloadAds` để reload sau close/fail.

Luồng:

```text
Host gọi showInterstitialAdByTimes()
↓
Nếu ApInterstitialAd not ready
    callback.onAdFailedToShow("ApInterstitialAd is not ready")
Ngược lại
    Admob.showInterstitialAdByTimes()
```

#### Luồng dữ liệu

```text
Ad unit id
↓
AdRequest
↓
Google InterstitialAd.load()
↓
InterstitialAd object
↓
ApInterstitialAd wrapper
↓
Host giữ object
↓
Host gọi forceShow/showByTimes
↓
FullScreenContentCallback
↓
Google show()
↓
last impression time lưu vào SharedPreferences
↓
paid/click/impression tracking
↓
clear hoặc reload ad object
```

### 9.5. Cơ chế load/show Banner

#### Mục đích

Banner là ad dạng view. Load xong sẽ có `AdView`. Show banner nghĩa là gắn `AdView` vào `FrameLayout`.

#### Class liên quan

- `AzAds`
- `Admob`
- `BannerAdHelper`
- `BannerAdConfig`
- `BannerAdParam`
- `AdBannerState`
- `AdView`
- `ShimmerFrameLayout`

#### Method liên quan

- `AzAds.loadBanner()`
- `AzAds.requestLoadBanner()`
- `AzAds.loadBannerList()`
- `AzAds.populateUnifiedBannerAdView()`
- `Admob.loadBanner()`
- `Admob.requestLoadBanner()`
- `Admob.loadCollapsibleBanner()`
- `Admob.populateUnifiedBannerAdView()`
- `BannerAdHelper.requestAds()`
- `BannerAdHelper.loadBannerAd()`
- `BannerAdHelper.showAd()`

#### Kiểu 1: load và tự gắn vào layout

Các method `loadBanner()` cũ tìm sẵn view trong Activity:

- `R.id.banner_container`
- `R.id.shimmer_container_banner`

Luồng:

```text
Host gọi AzAds.loadBanner(activity, id)
↓
Admob.loadBanner()
↓
Find banner_container + shimmer_container_banner
↓
Check test id
↓
Check purchase
↓
Show shimmer
↓
Tạo AdView
↓
adView.setAdUnitId(id)
↓
Tính AdSize
↓
adView.setAdSize(adSize)
↓
adContainer.addView(adView)
↓
adView.loadAd()
```

Khi load thành công:

```text
onAdLoaded
↓
stop/hide shimmer
↓
show adContainer
↓
gắn OnPaidEventListener
↓
callback.onAdLoaded()
```

Khi load fail:

```text
onAdFailedToLoad
↓
stop/hide shimmer
↓
hide adContainer
↓
callback.onAdFailedToLoad()
```

#### Kiểu 2: request load và trả `AdView`

`requestLoadBanner()` không tự gắn vào UI. Nó trả `AdView` qua callback:

```text
Host / BannerAdHelper
↓
AzAds.requestLoadBanner()
↓
Admob.requestLoadBanner()
↓
Tạo AdView
↓
Set ad unit id + size + listener
↓
adView.loadAd()
↓
onAdLoaded()
↓
callback.onBannerLoaded(adView)
```

Sau đó host có thể gọi:

```text
AzAds.populateUnifiedBannerAdView(activity, adView, adContainer)
```

Hoặc để `BannerAdHelper.showAd()` tự gắn vào container.

#### Load banner list fallback

`AzAds.loadBannerList()` thử từng id:

```text
listId[0]
↓ fail
listId[1]
↓ fail
listId[2]
↓ success
callback.onBannerLoaded(adView)
```

Nếu Activity đang finishing/destroyed khi fail:

```text
callback.onAdFailedToLoad()
```

Nếu hết list:

```text
callback.onAdFailedToLoad(lastError)
```

#### Banner size

Module hỗ trợ:

- Inline adaptive banner.
- Current orientation anchored adaptive banner.
- Large anchored adaptive banner.
- Collapsible banner.

Cách chọn size:

```text
Nếu useInlineAdaptive == true
    Inline adaptive size
Ngược lại nếu collapsibleGravity có giá trị
    Current orientation anchored adaptive size
Ngược lại nếu useLargeAnchored == true
    Large anchored adaptive size
Ngược lại
    Current orientation anchored adaptive size
```

Collapsible banner thêm network extras:

```json
{
  "collapsible": "top hoặc bottom"
}
```

Lưu ý kỹ thuật: overload cũ `requestLoadBanner(activity, id, collapsibleGravity, callback, useInlineAdaptive)` có nhánh gọi `loadAd(getAdRequestForCollapsibleBanner())`, sau đó cuối method vẫn gọi tiếp `loadAd(getAdRequest())`. Overload mới có `maxHeight/useLargeAnchored` thì chỉ load collapsible hoặc normal một lần. Nếu app host dùng collapsible, nên ưu tiên overload mới qua `BannerAdHelper`/`AzAds.requestLoadBanner(..., maxHeight, useLargeAnchored, ...)`.

#### Show bằng `BannerAdHelper`

`BannerAdHelper` quản lý state:

- `None`
- `Loading`
- `Loaded`
- `Fail`
- `Cancel`

Luồng request:

```text
Host tạo BannerAdHelper(activity, lifecycleOwner, config)
↓
setBannerContentView()
↓
requestAds(BannerAdParam.Request)
↓
canRequestAds()
↓
state = Loading
↓
loadBannerAd()
↓
AzAds.requestLoadBanner() hoặc AzAds.loadBannerList()
```

Khi banner loaded:

```text
onBannerLoaded(adView)
↓
Nếu helper vẫn active
↓
bannerAdView = adView
↓
state = Loaded(adView)
↓
handleShowAds()
↓
showAd(container, adView)
```

`showAd()` thực tế làm:

```text
Nếu container đã chứa adView
    return
↓
remove collapsible/banner cũ nếu cần
↓
removeAllViews()
↓
nếu adView đang có parent khác thì remove khỏi parent cũ
↓
add placeholder view
↓
add adView
↓
add divider
```

Lifecycle behavior:

```text
ON_CREATE + cannot request
↓
hide banner/shimmer

ON_STOP
↓
remove adView khỏi parent

ON_START
↓
nếu canShowAds và đã có bannerAdView
    showAd() lại

ON_RESUME lần thứ 2 trở đi
↓
nếu có bannerAdView + canRequestAds + canReloadAd + active
    requestAds(Request) để reload
```

Reload khi clickable:

```text
requestAds(BannerAdParam.Clickable(minTime))
↓
nếu active + canRequestAds + canReloadAd + không Loading
↓
nếu impressionTime + minTime < now
    loadBannerAd()
```

#### Luồng dữ liệu

```text
Banner config
↓
id hoặc list id
↓
AdSize tính theo width màn hình
↓
AdView
↓
AdRequest
↓
Google loadAd()
↓
AdView loaded
↓
Helper/Host gắn vào FrameLayout
↓
Paid/click/impression callback
↓
Tracking
```

### 9.6. Cơ chế load/show Native

#### Mục đích

Native ad là dữ liệu quảng cáo được render vào layout native của app. Load xong nhận `NativeAd`, sau đó module inflate layout và bind dữ liệu vào `NativeAdView`.

#### Class liên quan

- `AzAds`
- `Admob`
- `ApNativeAd`
- `NativeAdHelper`
- `NativeAdConfig`
- `NativeAdPreload`
- `NativeAdView`
- `AdLoader`
- `ShimmerFrameLayout`

#### Method liên quan

- `AzAds.loadNativeAd()`
- `AzAds.loadNativeAdResultCallback()`
- `AzAds.loadNativeList()`
- `AzAds.loadNativeListTimeOut()`
- `AzAds.populateNativeAdView()`
- `Admob.loadNativeAd()`
- `Admob.loadNativeFullScreen()`
- `Admob.loadNative()`
- `Admob.populateUnifiedNativeAdView()`
- `NativeAdHelper.requestAds()`
- `NativeAdHelper.createNativeAds()`
- `NativeAdHelper.createOrGetAdPreload()`
- `NativeAdHelper.setAndUpdateNativeLoaded()`

#### Load single native

Luồng:

```text
Host
↓
AzAds.loadNativeAdResultCallback(context/activity, id, layoutId, callback)
↓
Admob.loadNativeAd()
↓
Check test id
↓
Check purchase
↓
VideoOptions(startMuted = true)
↓
NativeAdOptions
↓
AdLoader.Builder(context, id)
↓
forNativeAd()
↓
withAdListener()
↓
loadAd()
```

Khi load thành công:

```text
forNativeAd(nativeAd)
↓
Gắn OnPaidEventListener
↓
AzAds wrap thành ApNativeAd(layoutId, nativeAd)
↓
callback.onNativeAdLoaded(ApNativeAd)
```

Khi load fail:

```text
LoadAdError
↓
callback.onAdFailedToLoad(ApAdError)
```

Khi click/impression:

```text
onAdClicked
↓
optional disable app-open resume một lần
↓
callback.onAdClicked()
↓
AzLogEventManager.logClickAdsEvent()

onAdImpression
↓
AzLogEventManager.onTrackImpression()
↓
callback.onAdImpression()
```

#### Load native list fallback

`AzAds.loadNativeList()` thử từng id theo thứ tự:

```text
listId[0]
↓ fail
listId[1]
↓ fail
listId[2]
↓ success
```

Khi id nào success:

```text
AdUnitTagger.tag(nativeAd, adUnit)
↓
callback.onNativeAdLoaded(nativeAd)
↓
done = true
```

Nếu callback đến muộn sau khi đã done, callback đó bị bỏ qua.

#### Load native list có timeout từng id

`loadNativeListTimeOut()` thêm timeout cho từng attempt.

Luồng:

```text
listId[0] + timeout[0]
↓ timeout/fail
listId[1] + timeout[1]
↓ timeout/fail
listId[2] + timeout[2]
↓ success
```

Nếu `timeOutPerId` null, rỗng, size lệch hoặc value <= 0, timeout mặc định là `5000ms`.

Khi một id timeout:

```text
abandoned = true
↓
nếu còn id tiếp theo
    thử id tiếp theo
ngược lại
    callback.onAdFailedToLoad("timeout on last id")
```

Nếu load success sau khi attempt đã timeout:

```text
done == true hoặc abandoned == true
↓
bỏ qua callback đến muộn
```

Ý nghĩa: list native không bị kẹt lâu ở một ad unit chậm.

#### Render/show native

Native không gọi `show()` của Google. Show native là bind dữ liệu vào view.

Luồng:

```text
ApNativeAd
↓
AzAds.populateNativeAdView(activity, apNativeAd, placeholder, shimmer)
↓
Check có admobNativeAd hoặc nativeView
↓
Inflate layoutCustomNative thành NativeAdView
↓
Stop/hide shimmer
↓
Show placeholder
↓
Admob.populateUnifiedNativeAdView(nativeAd, adView)
↓
placeholder.removeAllViews()
↓
placeholder.addView(adView)
```

`populateUnifiedNativeAdView()` bind các field:

- media
- headline
- body
- call to action
- icon
- price
- star rating
- advertiser

Nếu field nào null:

```text
Ẩn view tương ứng
```

Cuối cùng:

```text
adView.setNativeAd(nativeAd)
```

Lưu ý: `ApNativeAd` có field `nativeView`, nhưng path render chính trong `populateNativeAdView()` vẫn gọi `populateUnifiedNativeAdView(apNativeAd.getAdmobNativeAd(), adView)`. Trong source hiện tại, native view custom không phải đường show chính.

#### Native full-screen

`Admob.loadNativeFullScreen()` khác native thường ở:

- `VideoOptions(startMuted = false)`
- `NativeAdOptions.setMediaAspectRatio(3)`

Nó vẫn trả `NativeAd` qua callback, không tự show full-screen. App host phải render vào layout phù hợp.

#### NativeHelper state machine

`NativeAdHelper` quản lý state:

- `None`
- `Loading`
- `Loaded`
- `Fail`
- `Cancel`

Request types:

- `NativeAdParam.Request.CreateRequest`
- `NativeAdParam.Request.ResumeRequest`
- `NativeAdParam.Ready`

Luồng create request:

```text
Host tạo NativeAdHelper
↓
setNativeContentView()
↓
setShimmerLayoutView()
↓
requestAds(CreateRequest)
↓
canRequestAds()
↓
active = true
↓
createOrGetAdPreload()
```

Nếu preload tắt:

```text
createNativeAds()
↓
state = Loading
↓
Nếu enable list + có listTimeout
    AzAds.loadNativeListTimeOut()
Ngược lại nếu enable list
    AzAds.loadNativeList()
Ngược lại
    AzAds.loadNativeAdResultCallback()
```

Nếu preload bật và có preload available:

```text
pollOrAwaitAdNative()
↓
Nếu lấy được ApNativeAd
    setAndUpdateNativeLoaded()
Ngược lại
    createNativeAds()
```

Khi native loaded:

```text
setAndUpdateNativeLoaded(nativeAd)
↓
layoutId = config.getLayoutIdByMediationNativeAd(nativeAd)
↓
this.nativeAd = nativeAd
↓
state = Loaded(nativeAd)
↓
handleShowAds()
↓
populateNativeAdView() hoặc custom content callback
```

Lifecycle behavior:

```text
ON_START
↓
Đăng ký callback với NativeAdPreload nếu có executor

ON_STOP
↓
Gỡ callback khỏi NativeAdPreload

ON_CREATE + cannot request
↓
hide native container/shimmer

ON_RESUME + cannot show while active
↓
cancel()

ON_RESUME lần thứ 2 trở đi
↓
nếu có nativeAd + canRequestAds + canReloadAd + active
    requestAds(ResumeRequest)
```

Nếu `preloadAfterShow == true`, sau khi show native:

```text
Nếu buffer preload đang rỗng
↓
NativeAdPreload.preload(..., preloadBuffer)
```

### 9.7. Cơ chế Native Preload

#### Mục đích

Load sẵn native ad vào queue để khi màn hình cần show thì lấy ra nhanh, giảm thời gian shimmer/loading.

#### Class liên quan

- `NativeAdPreload`
- `NativeAdPreloadTemplate`
- `NativeAdPreloadExecutor`
- `NativeAdPreloadListExecutor`
- `NativeAdPreloadListTimeOutExecutor`
- `NativePreloadState`
- `NativeAdCallback`
- `AdUnitTagger`
- `ApNativeAd`

#### Key cache

Preload được lưu theo key:

```text
Single:
adId + layoutId

List:
listId + layoutId
```

Vì vậy cùng ad id nhưng khác layout sẽ có queue riêng.

#### Điều kiện preload

```text
NativeAdPreload.canRequestLoad()
= chưa purchase
+ consent OK
+ online
```

Nếu không đủ điều kiện:

```text
Không preload
```

#### Execute preload

Luồng:

```text
NativeAdPreload.preload(activity, id/list, layoutId, buffer)
↓
Tìm executor theo key
↓
Nếu chưa có thì tạo executor
↓
executor.execute(activity, buffer)
↓
executor.requestAd(activity, buffer)
```

Với buffer:

```text
buffer = 3
↓
Launch 3 request jobs
↓
Mỗi job load một native
↓
Native loaded thì add vào queue
```

State preload:

- `None`
- `Start`
- `Consume(nativeAd)`
- `Complete`

Khi preload bắt đầu:

```text
inProgress false -> true
↓
state = Start
```

Khi một native loaded:

```text
queueNativeAd.addLast(nativeAd)
↓
Nếu list mode: resort queue theo priority listId
↓
state = Consume(nativeAd)
↓
counter++
```

Khi số loaded/fail callback đạt `totalBuffer`:

```text
state = Complete
↓
inProgress = false
```

Nếu load fail:

```text
counter++
↓
Nếu counter == totalBuffer
    state = Complete
    inProgress = false
```

#### Lấy native từ preload

`pollAdNative()`:

```text
Lấy item đầu queue
↓
Remove khỏi queue
↓
Trả ApNativeAd
```

`getAdNative()`:

```text
Lấy item đầu queue
↓
Không remove
↓
Trả ApNativeAd
```

`pollOrAwaitAdNative()`:

```text
Nếu queue có ad
    poll và trả ngay
Ngược lại nếu đang preload
    chờ state preload kết thúc/consume
    poll và trả
Ngược lại
    trả null
```

Ý nghĩa: `NativeAdHelper` có thể đợi preload đang chạy thay vì bắn request mới ngay lập tức.

### 9.8. Cơ chế load/show Rewarded và Rewarded Interstitial

#### Mục đích

Reward ads dùng khi app muốn cấp thưởng cho user sau khi user xem quảng cáo đủ điều kiện.

#### Class liên quan

- `AzAds`
- `Admob`
- `ApRewardAd`
- `ApRewardItem`
- `RewardCallback`
- `RewardedAd`
- `RewardedInterstitialAd`
- `AppOpenManager`
- `AzLogEventManager`

#### Method liên quan

- `AzAds.loadRewardAd()`
- `AzAds.loadRewardAdList()`
- `AzAds.loadRewardInterstitialAd()`
- `AzAds.forceShowRewardAd()`
- `Admob.initRewardAds()`
- `Admob.getRewardInterstitial()`
- `Admob.showRewardAds()`
- `Admob.showRewardInterstitial()`

#### Load rewarded

Luồng:

```text
Host
↓
AzAds.loadRewardAd(activity, id, callback)
↓
Admob.initRewardAds()
↓
Check test id
↓
Check purchase
↓
RewardedAd.load()
```

Khi load thành công:

```text
RewardedAd loaded
↓
rewardedAd.setImmersiveMode(true)
↓
Gắn OnPaidEventListener
↓
AzAds wrap thành ApRewardAd
↓
callback.onRewardAdLoaded(ApRewardAd)
```

Khi load fail:

```text
callback.onAdFailedToLoad(ApAdError)
```

#### Load rewarded list

`loadRewardAdList()` thử list tuần tự:

```text
listId[0]
↓ fail
listId[1]
↓ fail
listId[2]
↓ success
callback.onRewardAdLoaded(ApRewardAd)
```

Nếu hết list:

```text
callback.onAdFailedToLoad(lastError)
```

#### Load rewarded interstitial

Luồng:

```text
AzAds.loadRewardInterstitialAd(activity, id, callback)
↓
Admob.getRewardInterstitial()
↓
RewardedInterstitialAd.load()
↓
Wrap thành ApRewardAd(rewardedInterstitialAd)
```

`ApRewardAd.isRewardInterstitial()` trả true nếu bên trong có `RewardedInterstitialAd`.

#### Show reward

Luồng chung:

```text
Host
↓
AzAds.forceShowRewardAd(activity, ApRewardAd, callback)
↓
Nếu !apRewardAd.isReady()
    callback.onNextAction()
Ngược lại nếu isRewardInterstitial()
    Admob.showRewardInterstitial()
Ngược lại
    Admob.showRewardAds()
```

`ApRewardAd.isReady()`:

```text
rewardedAd != null hoặc rewardedInterstitialAd != null
```

Show rewarded thường:

```text
Set FullScreenContentCallback
↓
rewardedAd.show(activity, OnUserEarnedRewardListener)
```

Callback:

```text
onAdShowedFullScreenContent
↓
AppOpenManager.setInterstitialShowing(true)

onUserEarnedReward
↓
callback.onUserEarnedReward(ApRewardItem)

onAdDismissedFullScreenContent
↓
callback.onRewardedAdClosed()
↓
AppOpenManager.setInterstitialShowing(false)
↓
AzAds callback clean ApRewardAd
↓
callback.onNextAction()

onAdFailedToShowFullScreenContent
↓
callback.onRewardedAdFailedToShow(code)
↓
AzAds callback clean ApRewardAd
↓
callback.onAdFailedToShow(ApAdError)
```

Click/impression:

```text
onAdClicked
↓
optional disable app-open resume một lần
↓
callback.onAdClicked()
↓
AzLogEventManager.logClickAdsEvent()

onAdImpression
↓
AzLogEventManager.onTrackImpression()
↓
callback.onAdImpression()
```

Rewarded interstitial show tương tự, nhưng source hiện tại chủ yếu forward click/close/fail/reward; impression callback riêng không được override rõ như rewarded thường.

#### Luồng dữ liệu

```text
Reward ad id
↓
RewardedAd.load() hoặc RewardedInterstitialAd.load()
↓
ApRewardAd
↓
Host giữ object
↓
forceShowRewardAd()
↓
Google show()
↓
User xem đủ điều kiện
↓
RewardItem
↓
ApRewardItem
↓
callback.onUserEarnedReward()
↓
Đóng/lỗi
↓
ApRewardAd.clean()
```

### 9.9. Cơ chế App-Open Resume Ads

#### Mục đích

Tự show app-open ad khi app quay lại foreground. Đây là flow tự động theo lifecycle, app host không cần gọi show mỗi lần.

#### Class liên quan

- `AzAds`
- `AppOpenManager`
- `AppOpenAd`
- `ProcessLifecycleOwner`
- `Application.ActivityLifecycleCallbacks`
- `ResumeLoadingDialog`
- `AzLogEventManager`

#### Method liên quan

- `AzAds.initAdsNetwork()`
- `AppOpenManager.init(application, id)`
- `AppOpenManager.init(application, listId)`
- `AppOpenManager.loadAppOpenResume()`
- `AppOpenManager.loadAppOpenResumeList()`
- `AppOpenManager.showAdIfAvailable()`
- `AppOpenManager.showResumeAds()`
- `AppOpenManager.onStart()`
- `AppOpenManager.onActivityResumed()`

#### Init

Khi `AzAdConfig.isEnableAdResume() == true`:

```text
AzAds.initAdsNetwork()
↓
Nếu listIdAdResume không rỗng
    AppOpenManager.init(application, listId)
Ngược lại nếu idAdResume không rỗng
    AppOpenManager.init(application, id)
```

`AppOpenManager.init()` làm:

```text
isInitialized = true
↓
registerActivityLifecycleCallbacks()
↓
ProcessLifecycleOwner.get().getLifecycle().addObserver(this)
↓
lưu ad id/list id
```

#### Load resume ad

Khi activity resume:

```text
Application.onActivityResumed(activity)
↓
currentActivityRef = activity
↓
Nếu activity không phải Google AdActivity
    loadAppOpenResume()
```

Single id:

```text
Nếu đã có ad fresh < 4 giờ
    return
Nếu đang show ad
    return
Nếu đang loading
    return
↓
isLoadingAppResume = true
↓
AppOpenAd.load(application, appResumeAdId, request, callback)
```

List id:

```text
listId[0]
↓ fail
listId[1]
↓ fail
listId[2]
↓ success
appResumeAd = loadedAd
appResumeLoadTime = now
```

Ad được coi là available khi:

```text
appResumeAd != null
+ loadTime < 4 giờ
```

#### Show resume ad

Khi app foreground:

```text
ProcessLifecycleOwner.onStart()
↓
Check initialized
↓
Check currentActivity != null
↓
Check app resume enabled
↓
Check không có interstitial đang show
↓
Check không bị disable do click ads
↓
Check current activity không nằm trong disabledAppOpenList
↓
Nếu có adResumePreShowListener
    listener.onPreShowAd()
Ngược lại
    showAdIfAvailable()
```

`showAdIfAvailable()`:

```text
Nếu currentActivity null hoặc user purchased
    return
Nếu lifecycle chưa STARTED
    return
Nếu !isShowingAd và ad available
    showResumeAds()
```

`showResumeAds()`:

```text
Show ResumeLoadingDialog
↓
Set FullScreenContentCallback
↓
appResumeAd.show(currentActivity)
```

Callbacks:

```text
onAdShowedFullScreenContent
↓
isShowingAd = true
↓
appResumeAd = null

onAdDismissedFullScreenContent
↓
appResumeAd = null
↓
isShowingAd = false
↓
hide dialog

onAdFailedToShowFullScreenContent
↓
appResumeAd = null
↓
isShowingAd = false
↓
hide dialog
↓
loadAppOpenResume()

onAdClicked
↓
AzLogEventManager.logClickAdsEvent()

onAdImpression
↓
AzLogEventManager.onTrackImpression()
```

#### Disable resume theo Activity

Module cho phép:

```text
disableAppResumeWithActivity(ActivityClass)
enableAppResumeWithActivity(ActivityClass)
disableAppResume()
enableAppResume()
```

Nếu activity hiện tại nằm trong disabled list, `onStart()` sẽ không show resume ad.

### 9.10. Cơ chế App-Open Splash Ads

#### Mục đích

Dùng app-open ad cho màn splash. Khác resume ad: splash app-open phải do app host chủ động load/show.

#### Class liên quan

- `AppOpenManager`
- `AppOpenAd`
- `PrepareLoadingAdsDialog`
- `AzLogEventManager`

#### Method liên quan

- `AppOpenManager.setSplashAdId()`
- `AppOpenManager.setSplashAdIdList()`
- `AppOpenManager.loadOpenAppAdSplash()`
- `AppOpenManager.loadOpenAppAdSplashList()`
- `AppOpenManager.showAppOpenSplash()`
- `AppOpenManager.onCheckShowAppOpenSplashWhenFail()`

#### Load single id

Luồng:

```text
Host setSplashAdId(id)
↓
loadOpenAppAdSplash(activity, timeDelay, timeOut, callback)
↓
Check purchase
↓
Start timeout runnable
↓
AppOpenAd.load(activity, splashAdId, request, callback)
```

Nếu timeout:

```text
isTimeout = true
↓
callback.onNextAction()
↓
isShowingAd = false
```

Nếu load fail trước timeout:

```text
callback.onNextAction()
↓
callback.onAdFailedToLoad()
↓
remove timeout
```

Nếu load success trước timeout:

```text
remove timeout
↓
splashAd = appOpenAd
↓
gắn OnPaidEventListener
↓
tính thời gian load đã mất
↓
chờ phần timeDelay còn lại nếu cần
↓
callback.onAdSplashReady()
```

#### Load list id

`loadOpenAppAdSplashList()` thử list:

```text
listId[0]
↓ fail
listId[1]
↓ fail
listId[2]
↓ success
splashAd = appOpenAd
```

Nó cũng có:

- `isTimeDelay`
- `isTimeout`
- `handlerTimeout`

Nếu timeout trước khi có ad:

```text
callback.onNextAction()
```

Nếu load success sau khi `timeDelay` đã qua:

```text
callback.onAdSplashReady()
```

#### Show app-open splash

Luồng:

```text
Host nhận onAdSplashReady()
↓
showAppOpenSplash(activity, callback)
↓
Nếu splashAd == null
    callback.onNextAction()
Ngược lại
    show PrepareLoadingAdsDialog
    delay 800ms
    set FullScreenContentCallback
    splashAd.show(activity)
```

Callbacks:

```text
onAdShowedFullScreenContent
↓
isShowingAd = true

onAdDismissedFullScreenContent
↓
callback.onAdClosed()
↓
splashAd = null
↓
isShowingAd = false
↓
callback.onNextAction()
↓
hide dialog

onAdFailedToShowFullScreenContent
↓
callback.onAdFailedToShow()
↓
isShowingAd = false
↓
callback.onNextAction()
↓
hide dialog

onAdClicked
↓
AzLogEventManager.logClickAdsEvent()
↓
callback.onAdClicked()

onAdImpression
↓
AzLogEventManager.onTrackImpression()
↓
callback.onAdImpression()
```

### 9.11. Tracking trong load/show

#### Paid event

Mỗi loại ad khi load thành công thường được gắn:

```text
setOnPaidEventListener(adValue -> ...)
```

Khi Google báo paid event:

```text
AdValue
↓
ad unit id
↓
ResponseInfo
↓
AdType
↓
AzLogEventManager.logPaidAdImpression()
```

AdType được dùng:

- `BANNER`
- `INTERSTITIAL`
- `NATIVE`
- `REWARDED`
- `APP_OPEN`

#### Click event

Khi click:

```text
Google callback onAdClicked
↓
callback.onAdClicked()
↓
AzLogEventManager.logClickAdsEvent(context, adUnitId)
↓
Nếu disableAdResumeWhenClickAds
    AppOpenManager.disableAdResumeByClickAction()
```

#### Impression event

Khi impression:

```text
Google callback onAdImpression
↓
AzLogEventManager.onTrackImpression()
↓
callback.onAdImpression()
```

Riêng interstitial còn lưu:

```text
SharePreferenceUtils.setLastImpressionInterstitialTime()
```

để giới hạn tần suất show bằng `forceShowInterstitial()`.

### 9.12. Method quan trọng

#### `AzAds.initAdsNetwork()`

Được gọi từ đâu?

- App host gọi trực tiếp.
- Thường sau UMP consent.

Gọi tiếp những gì?

- `Admob.init()`
- `AppOpenManager.init()` nếu bật ad resume.
- `initCallback.initAdSuccess()`

Dữ liệu đầu vào:

- `AzAdConfig`
- application
- list test device
- id/list id ad resume

Dữ liệu đầu ra:

- Mobile Ads SDK initialized.
- AppOpenManager bắt đầu theo dõi lifecycle nếu enabled.

Tác động tới hệ thống:

- Cho phép module bắt đầu load ads.
- Chỉ chạy một lần nhờ `AtomicBoolean`.

Nếu lỗi:

- Không có retry rõ trong source.

#### `Admob.getInterstitialAds()`

Được gọi từ đâu?

- `AzAds.getInterstitialAds()`
- `AzAds.getInterstitialAdsList()`
- splash interstitial.
- reload interstitial sau show nếu `shouldReloadAds`.

Gọi tiếp những gì?

- `showTestIdAlert()`
- `AppPurchase.isPurchased()`
- `InterstitialAd.load()`
- `setOnPaidEventListener()`

Dữ liệu đầu vào:

- context
- ad unit id
- callback

Dữ liệu đầu ra:

- `InterstitialAd`
- hoặc `LoadAdError`

Tác động tới hệ thống:

- Tạo object full-screen ad để show sau.

Nếu lỗi:

- Callback `onAdFailedToLoad()`.

#### `AzAds.forceShowInterstitial()`

Được gọi từ đâu?

- App host.

Gọi tiếp những gì?

- `SharePreferenceUtils.getLastImpressionInterstitialTime()`
- `Admob.forceShowInterstitial()`
- reload cùng ad unit id nếu `shouldReloadAds == true`

Dữ liệu đầu vào:

- Activity
- `ApInterstitialAd`
- callback
- flag reload

Dữ liệu đầu ra:

- show/close/fail/click/impression callbacks
- optional `onInterstitialLoad()` nếu reload thành công

Tác động tới hệ thống:

- Show interstitial.
- Giới hạn tần suất bằng interval config.
- Clear hoặc reload ad object sau khi show.

Nếu lỗi:

- Nếu không ready hoặc chưa đủ interval: `onNextAction()`.
- Nếu show fail: `onAdFailedToShow()` và có thể `onNextAction()`.

#### `Admob.showInterstitialAdByTimes()`

Được gọi từ đâu?

- `AzAds.forceShowInterstitial()`
- `AzAds.showInterstitialAdByTimes()`

Gọi tiếp những gì?

- `setFullScreenContentCallback()`
- `showInterstitialAd()`
- `SharePreferenceUtils.setLastImpressionInterstitialTime()`
- `AzLogEventManager`

Dữ liệu đầu vào:

- Activity
- `InterstitialAd`
- callback

Dữ liệu đầu ra:

- `onInterstitialShow()`
- `onAdClosed()`
- `onNextAction()`
- `onAdFailedToShow()`

Tác động tới hệ thống:

- Thực sự show full-screen interstitial.
- Khóa app-open resume trong lúc interstitial đang show.

Nếu lỗi:

- Dismiss dialog.
- Callback fail/next action.

#### `Admob.requestLoadBanner()`

Được gọi từ đâu?

- `AzAds.requestLoadBanner()`
- `BannerAdHelper.loadBannerAd()`

Gọi tiếp những gì?

- Tạo `AdView`
- Tính `AdSize`
- `AdView.loadAd()`
- `setOnPaidEventListener()`

Dữ liệu đầu vào:

- Activity
- banner id
- collapsible gravity
- adaptive flags
- callback

Dữ liệu đầu ra:

- `AdView` loaded qua `onBannerLoaded()`
- hoặc `LoadAdError`

Tác động tới hệ thống:

- Tạo banner view nhưng chưa chắc đã gắn vào UI nếu dùng request mode.

Nếu lỗi:

- Callback `onAdFailedToLoad()`.

#### `NativeAdHelper.requestAds()`

Được gọi từ đâu?

- App host.
- Lifecycle resume reload.

Gọi tiếp những gì?

- `createOrGetAdPreload()`
- `createNativeAds()`
- `AzAds.loadNativeListTimeOut()`
- `AzAds.loadNativeList()`
- `AzAds.loadNativeAdResultCallback()`

Dữ liệu đầu vào:

- `NativeAdParam`
- `NativeAdConfig`
- Activity/lifecycle

Dữ liệu đầu ra:

- state `Loading`
- state `Loaded(ApNativeAd)`
- state `Fail`
- state `Cancel`

Tác động tới hệ thống:

- Load hoặc lấy native từ preload.
- Render native vào UI khi loaded.
- Tự reload theo lifecycle nếu allowed.

Nếu lỗi:

- Nếu chưa có native cũ thì state `Fail`.
- Nếu offline và chưa có native thì `cancel()`.

#### `NativeAdPreload.preload()`

Được gọi từ đâu?

- App host.
- `NativeAdHelper` sau khi show nếu `preloadAfterShow`.

Gọi tiếp những gì?

- `canRequestLoad()`
- `NativeAdPreloadExecutor`
- `NativeAdPreloadListExecutor`
- `NativeAdPreloadListTimeOutExecutor`

Dữ liệu đầu vào:

- Activity
- ad id hoặc list id
- layout id
- buffer size

Dữ liệu đầu ra:

- queue `ApNativeAd`
- state preload

Tác động tới hệ thống:

- Cache native ad để lần show sau nhanh hơn.

Nếu lỗi:

- Fail từng request vẫn tăng counter.
- Khi đủ số request kết thúc thì state `Complete`.

#### `AzAds.forceShowRewardAd()`

Được gọi từ đâu?

- App host khi user yêu cầu nhận thưởng.

Gọi tiếp những gì?

- `Admob.showRewardAds()`
- hoặc `Admob.showRewardInterstitial()`

Dữ liệu đầu vào:

- Activity
- `ApRewardAd`
- callback

Dữ liệu đầu ra:

- `onUserEarnedReward()`
- `onNextAction()`
- `onAdFailedToShow()`
- click/impression callbacks

Tác động tới hệ thống:

- Show reward ad.
- Clear reward object sau close/fail.

Nếu lỗi:

- Nếu object không ready: `onNextAction()`.
- Nếu Google show fail: clean object và `onAdFailedToShow()`.

#### `AppOpenManager.onStart()`

Được gọi từ đâu?

- `ProcessLifecycleOwner` khi app foreground.

Gọi tiếp những gì?

- `showAdIfAvailable()`
- hoặc `adResumePreShowListener.onPreShowAd()`

Dữ liệu đầu vào:

- current Activity
- internal app-open ad state

Dữ liệu đầu ra:

- app-open ad được show nếu đủ điều kiện.

Tác động tới hệ thống:

- Tự động monetization lúc app resume.

Nếu lỗi:

- Nếu không đủ điều kiện thì return im lặng.
- Nếu show fail thì clear ad và load lại.

### 9.13. Sơ đồ Mermaid

#### Tổng quan load/show

```mermaid
flowchart TD
    Host["Host App"] --> AzAds["AzAds facade"]
    AzAds --> Check["Check purchase / config / consent tùy luồng"]
    Check --> Admob["Admob engine"]
    Check --> AppOpen["AppOpenManager"]
    Admob --> GMA["Google Mobile Ads SDK"]
    AppOpen --> GMA
    GMA --> Loaded["Loaded Ad Object"]
    Loaded --> Wrapper["ApInterstitialAd / ApNativeAd / ApRewardAd / AdView"]
    Wrapper --> Host
    Host --> Show["Show hoặc gắn view"]
    Show --> Callback["Closed / Failed / Click / Impression / Paid"]
    Callback --> Tracking["AzLogEventManager"]
```

#### Interstitial load/show

```mermaid
sequenceDiagram
    participant Host as Host Activity
    participant AzAds
    participant Admob
    participant GMA as Google Ads SDK
    participant Pref as SharedPreferences
    participant Event as AzLogEventManager

    Host->>AzAds: getInterstitialAds(id)
    AzAds->>Admob: getInterstitialAds(id)
    Admob->>GMA: InterstitialAd.load()
    GMA-->>Admob: InterstitialAd
    Admob-->>AzAds: onInterstitialLoad()
    AzAds-->>Host: ApInterstitialAd
    Host->>AzAds: forceShowInterstitial(ad)
    AzAds->>Pref: getLastImpressionInterstitialTime()
    alt Đủ interval và ad ready
        AzAds->>Admob: forceShowInterstitial()
        Admob->>GMA: show()
        GMA-->>Admob: onAdShowedFullScreenContent()
        Admob->>Pref: setLastImpressionInterstitialTime()
        GMA-->>Admob: onAdImpression/onAdClicked
        Admob->>Event: track
        GMA-->>Admob: onAdDismissedFullScreenContent()
        Admob-->>Host: onNextAction/onAdClosed
    else Không đủ điều kiện
        AzAds-->>Host: onNextAction()
    end
```

#### Splash interstitial

```mermaid
flowchart TD
    Splash["Splash Activity"] --> Load["loadSplashInterstitialAds(id, timeout, delay)"]
    Load --> Purchase{"User purchased?"}
    Purchase -- "Yes" --> Next["onNextAction"]
    Purchase -- "No" --> Timers["Start delay timer + timeout timer"]
    Timers --> GMA["InterstitialAd.load"]
    GMA --> Success{"Load success before timeout?"}
    Success -- "No, fail" --> Fail["onAdFailedToLoad + onNextAction"]
    Success -- "No, timeout" --> Next
    Success -- "Yes" --> Store["mInterstitialSplash = ad"]
    Store --> Delay{"timeDelay reached?"}
    Delay -- "No" --> Wait["Wait until delay"]
    Delay -- "Yes" --> Ready["onAdSplashReady"]
    Wait --> Ready
    Ready --> Show["onShowSplash"]
    Show --> Dialog["Show loading dialog 800ms"]
    Dialog --> GoogleShow["ad.show(activity)"]
    GoogleShow --> Close["Close/fail"]
    Close --> Cleanup["Clear ad + dismiss dialog"]
    Cleanup --> Next
```

#### Banner helper

```mermaid
flowchart TD
    Host["Host"] --> Helper["BannerAdHelper"]
    Helper --> Request["requestAds(Request)"]
    Request --> Can{"canRequestAds?"}
    Can -- "No" --> Cancel["Cancel/Hide UI"]
    Can -- "Yes" --> Loading["State Loading"]
    Loading --> Load{"List banner enabled?"}
    Load -- "Yes" --> List["AzAds.loadBannerList"]
    Load -- "No" --> Single["AzAds.requestLoadBanner"]
    List --> Admob["Admob.requestLoadBanner"]
    Single --> Admob
    Admob --> GMA["AdView.loadAd"]
    GMA --> Loaded["onBannerLoaded(AdView)"]
    Loaded --> State["State Loaded"]
    State --> Show["showAd(FrameLayout, AdView)"]
    Show --> UI["Banner visible"]
    GMA --> Fail["onAdFailedToLoad"]
    Fail --> FailState["State Fail"]
```

#### Native helper và preload

```mermaid
flowchart TD
    Host["Host"] --> Helper["NativeAdHelper.requestAds"]
    Helper --> Can{"canRequestAds?"}
    Can -- "No" --> Cancel["Cancel/Hide"]
    Can -- "Yes" --> Preload{"Preload enabled + available?"}
    Preload -- "Yes" --> Poll["pollOrAwaitAdNative"]
    Poll --> Got{"Got ad?"}
    Got -- "Yes" --> Loaded["setAndUpdateNativeLoaded"]
    Got -- "No" --> Load["createNativeAds"]
    Preload -- "No" --> Load
    Load --> Mode{"List native?"}
    Mode -- "List + timeout" --> ListTimeout["loadNativeListTimeOut"]
    Mode -- "List" --> List["loadNativeList"]
    Mode -- "Single" --> Single["loadNativeAdResultCallback"]
    ListTimeout --> AdLoader["Google AdLoader"]
    List --> AdLoader
    Single --> AdLoader
    AdLoader --> Loaded
    Loaded --> Render["populateNativeAdView"]
    Render --> UI["Native UI visible"]
    UI --> After{"preloadAfterShow?"}
    After -- "Yes" --> StartPreload["NativeAdPreload.preload"]
    After -- "No" --> End["Done"]
```

#### Reward show

```mermaid
sequenceDiagram
    participant Host
    participant AzAds
    participant Admob
    participant GMA as Google Ads SDK

    Host->>AzAds: loadRewardAd(id)
    AzAds->>Admob: initRewardAds(id)
    Admob->>GMA: RewardedAd.load()
    GMA-->>Admob: RewardedAd
    Admob-->>AzAds: onRewardAdLoaded()
    AzAds-->>Host: ApRewardAd
    Host->>AzAds: forceShowRewardAd()
    alt Reward ready
        AzAds->>Admob: showRewardAds/showRewardInterstitial
        Admob->>GMA: show()
        GMA-->>Admob: onUserEarnedReward()
        Admob-->>AzAds: RewardItem
        AzAds-->>Host: ApRewardItem
        GMA-->>Admob: dismissed/failed
        AzAds-->>Host: clean + next/fail
    else Not ready
        AzAds-->>Host: onNextAction()
    end
```

#### App-open resume

```mermaid
sequenceDiagram
    participant Android as Android Lifecycle
    participant AppOpen as AppOpenManager
    participant GMA as Google AppOpenAd
    participant Event as AzLogEventManager

    Android->>AppOpen: onActivityResumed()
    AppOpen->>AppOpen: currentActivityRef = activity
    AppOpen->>GMA: AppOpenAd.load()
    GMA-->>AppOpen: appResumeAd loaded
    Android->>AppOpen: ProcessLifecycleOwner.onStart()
    AppOpen->>AppOpen: check enabled/current activity/not interstitial/not disabled
    alt Ad available and fresh
        AppOpen->>GMA: appResumeAd.show()
        GMA-->>AppOpen: showed/impression/click
        AppOpen->>Event: track
        GMA-->>AppOpen: dismissed
        AppOpen->>AppOpen: clear ad + hide dialog
    else Not available
        AppOpen-->>Android: no show
    end
```

### 9.14. Kết luận

Cơ chế load/show của module có thể tóm tắt như sau:

```text
Load:
Host đưa ad id/config
↓
SDK check purchase/test id/consent/network tùy đường gọi
↓
SDK gọi Google Mobile Ads SDK
↓
Google trả ad object hoặc lỗi
↓
SDK wrap object hoặc gắn vào helper state
↓
Host/helper giữ object để show

Show:
Host gọi show hoặc helper render view
↓
SDK check object ready và điều kiện interval nếu là force interstitial
↓
Full-screen ads: set callback + loading dialog + show()
↓
Banner/native: gắn view vào FrameLayout
↓
Google bắn close/fail/click/impression/paid
↓
SDK tracking + cleanup + callback về host
```

Luồng quan trọng nhất:

- Interstitial không tự show sau load; host phải giữ `ApInterstitialAd` và gọi show.
- Reward cũng không tự show sau load; host phải giữ `ApRewardAd`.
- Banner request mode trả `AdView`; show là add `AdView` vào layout.
- Native trả `ApNativeAd`; show là inflate layout và bind `NativeAd`.
- Splash có timeout/delay để không làm kẹt màn splash.
- App-open resume là luồng tự động, chạy theo lifecycle sau khi `AppOpenManager` init.
- Purchase là công tắc tắt ads toàn cục.
- Helper thêm điều kiện consent/network/lifecycle/reload, nên an toàn hơn gọi trực tiếp `AzAds`.
- Sau khi full-screen ad show xong, object thường bị clear hoặc reload lại tùy flag.
