package com.ads.control.billing;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.annotation.NonNull;
import com.ads.control.admob.Admob;
import com.ads.control.event.AzLogEventManager;
import com.ads.control.event.FirebaseAnalyticsUtil;
import com.ads.control.funtion.BillingListener;
import com.ads.control.funtion.PurchaseListener;
import com.ads.control.funtion.UpdatePurchaseListener;
import com.ads.control.util.AppLogger;
import com.ads.control.util.AppUtil;
import com.android.billingclient.api.AcknowledgePurchaseParams;
import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingClientStateListener;
import com.android.billingclient.api.BillingFlowParams;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.ConsumeParams;
import com.android.billingclient.api.ConsumeResponseListener;
import com.android.billingclient.api.PendingPurchasesParams;
import com.android.billingclient.api.ProductDetails;
import com.android.billingclient.api.Purchase;
import com.android.billingclient.api.PurchasesUpdatedListener;
import com.android.billingclient.api.QueryProductDetailsParams;
import com.android.billingclient.api.QueryProductDetailsResult;
import com.android.billingclient.api.QueryPurchasesParams;
import com.android.billingclient.api.UnfetchedProduct;
import com.google.common.collect.ImmutableList;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Currency;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/billing/AppPurchase.class */
public class AppPurchase {
    private static final String TAG = "PurchaseEG";
    public static final String PRODUCT_ID_TEST = "android.test.purchased";

    @SuppressLint({"StaticFieldLeak"})
    private static volatile AppPurchase instance;
    private ArrayList<QueryProductDetailsParams.Product> listSubscriptionId;
    private ArrayList<QueryProductDetailsParams.Product> listINAPId;
    private List<PurchaseItem> purchaseItems;
    private PurchaseListener purchaseListener;
    private UpdatePurchaseListener updatePurchaseListener;
    private BillingListener billingListener;
    private BillingClient billingClient;
    private List<ProductDetails> skuListINAPFromStore;
    private List<ProductDetails> skuListSubsFromStore;
    private boolean isAvailable;
    private int typeIap;
    private Handler handlerTimeout;
    private Runnable rdTimeout;
    private Boolean isInitBillingFinish = false;
    private final Map<String, ProductDetails> skuDetailsINAPMap = new HashMap();
    private final Map<String, ProductDetails> skuDetailsSubsMap = new HashMap();
    private int retryConsumeTimes = 0;
    private final int MAX_RETRY_CONSUME_TIMES = 1;
    private String idPurchaseCurrent = "";
    private boolean isVerifyINAP = false;
    private boolean isVerifySUBS = false;
    private boolean isUpdateInapps = false;
    private boolean isUpdateSubs = false;
    private boolean isPurchase = false;
    private final List<PurchaseResult> ownerIdSubs = new ArrayList();
    private final List<PurchaseResult> ownerIdInApp = new ArrayList();
    private boolean enableTrackingRevenue = false;
    PurchasesUpdatedListener purchasesUpdatedListener = new PurchasesUpdatedListener() { // from class: com.ads.control.billing.AppPurchase.1
        public void onPurchasesUpdated(@NonNull BillingResult billingResult, List<Purchase> list) {
            AppLogger.INSTANCE.e(AppPurchase.TAG, "onPurchasesUpdated code: " + billingResult.getResponseCode());
            if (billingResult.getResponseCode() == 0 && list != null) {
                for (Purchase purchase : list) {
                    AppPurchase.this.handlePurchase(purchase);
                }
                return;
            }
            if (billingResult.getResponseCode() == 1) {
                if (AppPurchase.this.purchaseListener != null) {
                    AppPurchase.this.purchaseListener.onUserCancelBilling();
                }
                AppLogger.INSTANCE.d(AppPurchase.TAG, "onPurchasesUpdated:USER_CANCELED ");
                return;
            }
            AppLogger.INSTANCE.d(AppPurchase.TAG, "onPurchasesUpdated:... ");
        }
    };
    BillingClientStateListener purchaseClientStateListener = new BillingClientStateListener() { // from class: com.ads.control.billing.AppPurchase.2
        public void onBillingServiceDisconnected() {
            AppPurchase.this.isAvailable = false;
        }

        public void onBillingSetupFinished(@NonNull BillingResult billingResult) {
            AppLogger.INSTANCE.d(AppPurchase.TAG, "onBillingSetupFinished:  " + billingResult.getResponseCode());
            if (AppPurchase.this.handlerTimeout != null && AppPurchase.this.rdTimeout != null) {
                AppPurchase.this.handlerTimeout.removeCallbacks(AppPurchase.this.rdTimeout);
            }
            if (!AppPurchase.this.isInitBillingFinish.booleanValue()) {
                AppPurchase.this.verifyPurchased(true);
            }
            AppPurchase.this.isInitBillingFinish = true;
            if (billingResult.getResponseCode() == 0) {
                AppPurchase.this.isAvailable = true;
                if (!AppPurchase.this.listINAPId.isEmpty()) {
                    QueryProductDetailsParams paramsINAP = QueryProductDetailsParams.newBuilder().setProductList(AppPurchase.this.listINAPId).build();
                    AppPurchase.this.billingClient.queryProductDetailsAsync(paramsINAP, (billingResult1, queryProductDetailsResult) -> {
                        List<ProductDetails> productDetailsList = queryProductDetailsResult.getProductDetailsList();
                        AppPurchase.this.skuListINAPFromStore = productDetailsList;
                        AppPurchase.this.addSkuINAPToMap(productDetailsList);
                        AppPurchase.this.logSQueryProductDetailsResult(queryProductDetailsResult);
                    });
                }
                if (!AppPurchase.this.listSubscriptionId.isEmpty()) {
                    QueryProductDetailsParams paramsSUBS = QueryProductDetailsParams.newBuilder().setProductList(AppPurchase.this.listSubscriptionId).build();
                    Iterator<QueryProductDetailsParams.Product> it = AppPurchase.this.listSubscriptionId.iterator();
                    while (it.hasNext()) {
                        QueryProductDetailsParams.Product item = it.next();
                        AppLogger.INSTANCE.d(AppPurchase.TAG, "onBillingSetupFinished: " + item.zza());
                    }
                    AppPurchase.this.billingClient.queryProductDetailsAsync(paramsSUBS, (billingResult2, queryProductDetailsResult2) -> {
                        List<ProductDetails> productDetailsList = queryProductDetailsResult2.getProductDetailsList();
                        AppPurchase.this.skuListSubsFromStore = productDetailsList;
                        AppPurchase.this.addSkuSubsToMap(productDetailsList);
                        AppPurchase.this.logSQueryProductDetailsResult(queryProductDetailsResult2);
                    });
                    return;
                }
                AppLogger.INSTANCE.d(AppPurchase.TAG, "onBillingSetupFinished: listSubscriptionId empty");
                return;
            }
            if (billingResult.getResponseCode() == 2 || billingResult.getResponseCode() == 6) {
                AppLogger.INSTANCE.e(AppPurchase.TAG, "onBillingSetupFinished:ERROR ");
            }
        }
    };

    /* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/billing/AppPurchase$TYPE_IAP.class */
    public @interface TYPE_IAP {
        public static final int PURCHASE = 1;
        public static final int SUBSCRIPTION = 2;
    }

    public void setPurchaseListener(PurchaseListener purchaseListener) {
        this.purchaseListener = purchaseListener;
    }

    public void setEnableTrackingRevenue(boolean enableTrackingRevenue) {
        this.enableTrackingRevenue = enableTrackingRevenue;
    }

    public boolean getEnableTrackingRevenue() {
        return this.enableTrackingRevenue;
    }

    public void setUpdatePurchaseListener(UpdatePurchaseListener listener) {
        this.updatePurchaseListener = listener;
    }

    public void setBillingListener(BillingListener billingListener) {
        this.billingListener = billingListener;
        if (this.isAvailable) {
            billingListener.onInitBillingFinished(0);
            this.isInitBillingFinish = true;
        }
    }

    public boolean isAvailable() {
        return this.isAvailable;
    }

    public Boolean getInitBillingFinish() {
        return this.isInitBillingFinish;
    }

    public void setEventConsumePurchaseTest(View view) {
        view.setOnClickListener(view1 -> {
            if (AppUtil.VARIANT_DEV.booleanValue()) {
                AppLogger.INSTANCE.d(TAG, "setEventConsumePurchaseTest: success");
                getInstance().consumePurchase(PRODUCT_ID_TEST);
            }
        });
    }

    public void setBillingListener(BillingListener billingListener, int timeout) {
        AppLogger.INSTANCE.d(TAG, "setBillingListener: timeout " + timeout);
        this.billingListener = billingListener;
        if (this.isInitBillingFinish.booleanValue() || this.isAvailable) {
            AppLogger.INSTANCE.d(TAG, "setBillingListener: finish");
            billingListener.onInitBillingFinished(0);
            return;
        }
        if (this.handlerTimeout != null && this.rdTimeout != null) {
            this.handlerTimeout.removeCallbacks(this.rdTimeout);
        }
        this.handlerTimeout = new Handler(Looper.getMainLooper());
        this.rdTimeout = () -> {
            AppLogger.INSTANCE.d(TAG, "setBillingListener: timeout run ");
            this.isInitBillingFinish = true;
            billingListener.onInitBillingFinished(6);
        };
        this.handlerTimeout.postDelayed(this.rdTimeout, timeout);
    }

    private void logSQueryProductDetailsResult(QueryProductDetailsResult QueryProductDetailsResult) {
        if (AppLogger.INSTANCE.isEnabled()) {
            List<ProductDetails> productDetails = QueryProductDetailsResult.getProductDetailsList();
            for (ProductDetails productDetail : productDetails) {
                AppLogger.INSTANCE.d(TAG, "logSubscriptionOffer : productDetail: " + productDetail.toString());
            }
            List<UnfetchedProduct> unfetchedProducts = QueryProductDetailsResult.getUnfetchedProductList();
            for (UnfetchedProduct unfetchedProduct : unfetchedProducts) {
                AppLogger.INSTANCE.d(TAG, "logSubscriptionOffer : unfetchedProduct: " + unfetchedProduct.toString());
            }
        }
    }

    public static AppPurchase getInstance() {
        if (instance == null) {
            synchronized (AppPurchase.class) {
                if (instance == null) {
                    instance = new AppPurchase();
                }
            }
        }
        return instance;
    }

    public List<PurchaseResult> getOwnerIdSubs() {
        return this.ownerIdSubs;
    }

    public List<PurchaseResult> getOwnerIdInApp() {
        return this.ownerIdInApp;
    }

    private AppPurchase() {
    }

    @Deprecated
    public void initBilling(Application application, List<String> listINAPId, List<String> listSubsId) {
        if (AppUtil.VARIANT_DEV.booleanValue()) {
            listINAPId.add(PRODUCT_ID_TEST);
        }
        this.listSubscriptionId = listIdToListProduct(listSubsId, "subs");
        this.listINAPId = listIdToListProduct(listINAPId, "inapp");
        this.billingClient = BillingClient.newBuilder(application).setListener(this.purchasesUpdatedListener).enablePendingPurchases(PendingPurchasesParams.newBuilder().enableOneTimeProducts().build()).enableAutoServiceReconnection().build();
        this.billingClient.startConnection(this.purchaseClientStateListener);
    }

    public void initBilling(Application application, List<PurchaseItem> purchaseItemList) {
        if (AppUtil.VARIANT_DEV.booleanValue()) {
            purchaseItemList.add(new PurchaseItem(PRODUCT_ID_TEST, "", 1));
        }
        this.purchaseItems = purchaseItemList;
        syncPurchaseItemsToListProduct(this.purchaseItems);
        this.billingClient = BillingClient.newBuilder(application).setListener(this.purchasesUpdatedListener).enablePendingPurchases(PendingPurchasesParams.newBuilder().enableOneTimeProducts().build()).enableAutoServiceReconnection().build();
        this.billingClient.startConnection(this.purchaseClientStateListener);
    }

    private void addSkuSubsToMap(List<ProductDetails> skuList) {
        for (ProductDetails skuDetails : skuList) {
            this.skuDetailsSubsMap.put(skuDetails.getProductId(), skuDetails);
        }
    }

    private void addSkuINAPToMap(List<ProductDetails> skuList) {
        for (ProductDetails skuDetails : skuList) {
            this.skuDetailsINAPMap.put(skuDetails.getProductId(), skuDetails);
        }
    }

    public void setPurchase(boolean purchase) {
        this.isPurchase = purchase;
    }

    public boolean isPurchased() {
        return this.isPurchase;
    }

    public boolean isPurchased(Context context) {
        return this.isPurchase;
    }

    private void addOrUpdateOwnerIdInApp(PurchaseResult purchaseResult, String id) {
        boolean isExistId = false;
        Iterator<PurchaseResult> it = this.ownerIdInApp.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            PurchaseResult p = it.next();
            if (p.getProductId().contains(id)) {
                isExistId = true;
                this.ownerIdInApp.remove(p);
                this.ownerIdInApp.add(purchaseResult);
                break;
            }
        }
        if (!isExistId) {
            this.ownerIdInApp.add(purchaseResult);
        }
    }

    private void addOrUpdateOwnerIdSub(PurchaseResult purchaseResult, String id) {
        boolean isExistId = false;
        Iterator<PurchaseResult> it = this.ownerIdSubs.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            PurchaseResult p = it.next();
            if (p.getProductId().contains(id)) {
                isExistId = true;
                this.ownerIdSubs.remove(p);
                this.ownerIdSubs.add(purchaseResult);
                break;
            }
        }
        if (!isExistId) {
            this.ownerIdSubs.add(purchaseResult);
        }
    }

    public void verifyPurchased(boolean isCallback) {
        this.isVerifyINAP = false;
        this.isVerifySUBS = false;
        if (this.listINAPId != null) {
            this.billingClient.queryPurchasesAsync(QueryPurchasesParams.newBuilder().setProductType("inapp").build(), (billingResult, list) -> {
                AppLogger.INSTANCE.d(TAG, "verifyPurchased INAPP  code:" + billingResult.getResponseCode() + " ===   size:" + list.size());
                if (billingResult.getResponseCode() == 0) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        Purchase purchase = (Purchase) it.next();
                        Iterator<QueryProductDetailsParams.Product> it2 = this.listINAPId.iterator();
                        while (it2.hasNext()) {
                            QueryProductDetailsParams.Product id = it2.next();
                            if (purchase.getProducts().contains(id.zza())) {
                                AppLogger.INSTANCE.i(TAG, "verifyPurchased INAPP: Order Id: " + purchase.getOrderId());
                                addOrUpdateOwnerIdInApp(PurchaseResult.fromPurchase(purchase), id.zza());
                                PurchaseItem item = findPurchaseItem(id.zza());
                                if (item == null || !item.isConsumable()) {
                                    this.isPurchase = true;
                                }
                            }
                        }
                    }
                    this.isVerifyINAP = true;
                    if (this.isVerifySUBS && this.billingListener != null && isCallback) {
                        this.billingListener.onInitBillingFinished(billingResult.getResponseCode());
                        if (this.handlerTimeout != null && this.rdTimeout != null) {
                            this.handlerTimeout.removeCallbacks(this.rdTimeout);
                            return;
                        }
                        return;
                    }
                    return;
                }
                this.isVerifyINAP = true;
                if (this.isVerifySUBS && this.billingListener != null && isCallback) {
                    this.billingListener.onInitBillingFinished(billingResult.getResponseCode());
                    if (this.handlerTimeout != null && this.rdTimeout != null) {
                        this.handlerTimeout.removeCallbacks(this.rdTimeout);
                    }
                }
            });
        }
        if (this.listSubscriptionId != null) {
            this.billingClient.queryPurchasesAsync(QueryPurchasesParams.newBuilder().setProductType("subs").build(), (billingResult2, list2) -> {
                AppLogger.INSTANCE.d(TAG, "verifyPurchased SUBS  code:" + billingResult2.getResponseCode() + " ===   size:" + list2.size());
                if (billingResult2.getResponseCode() == 0) {
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        Purchase purchase = (Purchase) it.next();
                        Iterator<QueryProductDetailsParams.Product> it2 = this.listSubscriptionId.iterator();
                        while (it2.hasNext()) {
                            QueryProductDetailsParams.Product id = it2.next();
                            if (purchase.getProducts().contains(id.zza())) {
                                addOrUpdateOwnerIdSub(PurchaseResult.fromPurchase(purchase), id.zza());
                                AppLogger.INSTANCE.d(TAG, "verifyPurchased SUBS: true");
                                this.isPurchase = true;
                            }
                        }
                    }
                    this.isVerifySUBS = true;
                    if (this.isVerifyINAP && this.billingListener != null && isCallback) {
                        this.billingListener.onInitBillingFinished(billingResult2.getResponseCode());
                        if (this.handlerTimeout != null && this.rdTimeout != null) {
                            this.handlerTimeout.removeCallbacks(this.rdTimeout);
                            return;
                        }
                        return;
                    }
                    return;
                }
                this.isVerifySUBS = true;
                if (this.isVerifyINAP && this.billingListener != null && isCallback) {
                    this.billingListener.onInitBillingFinished(billingResult2.getResponseCode());
                    if (this.handlerTimeout != null && this.rdTimeout != null) {
                        this.handlerTimeout.removeCallbacks(this.rdTimeout);
                    }
                }
            });
        }
    }

    public void updatePurchaseStatus() {
        this.isUpdateInapps = false;
        this.isUpdateSubs = false;
        if (this.listINAPId != null) {
            this.billingClient.queryPurchasesAsync(QueryPurchasesParams.newBuilder().setProductType("inapp").build(), (billingResult, list) -> {
                if (billingResult.getResponseCode() == 0) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        Purchase purchase = (Purchase) it.next();
                        Iterator<QueryProductDetailsParams.Product> it2 = this.listINAPId.iterator();
                        while (it2.hasNext()) {
                            QueryProductDetailsParams.Product id = it2.next();
                            if (purchase.getProducts().contains(id.zza())) {
                                addOrUpdateOwnerIdInApp(PurchaseResult.fromPurchase(purchase), id.zza());
                            }
                        }
                    }
                }
                this.isUpdateInapps = true;
                this.isPurchase = (this.ownerIdSubs.isEmpty() && this.ownerIdInApp.isEmpty()) ? false : true;
                if (this.isUpdateSubs && this.updatePurchaseListener != null) {
                    this.updatePurchaseListener.onUpdateFinished();
                }
            });
        }
        if (this.listSubscriptionId != null) {
            this.billingClient.queryPurchasesAsync(QueryPurchasesParams.newBuilder().setProductType("subs").build(), (billingResult2, list2) -> {
                if (billingResult2.getResponseCode() == 0) {
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        Purchase purchase = (Purchase) it.next();
                        Iterator<QueryProductDetailsParams.Product> it2 = this.listSubscriptionId.iterator();
                        while (it2.hasNext()) {
                            QueryProductDetailsParams.Product id = it2.next();
                            if (purchase.getProducts().contains(id.zza())) {
                                addOrUpdateOwnerIdSub(PurchaseResult.fromPurchase(purchase), id.zza());
                            }
                        }
                    }
                }
                this.isUpdateSubs = true;
                this.isPurchase = (this.ownerIdSubs.isEmpty() && this.ownerIdInApp.isEmpty()) ? false : true;
                if (this.isUpdateInapps && this.updatePurchaseListener != null) {
                    this.updatePurchaseListener.onUpdateFinished();
                }
            });
        }
    }

    private int getPurchaseStatus(Purchase purchase) throws JSONException {
        int purchaseState;
        AppLogger.INSTANCE.i(TAG, "verifyPurchased: Original json: " + purchase.getOriginalJson());
        try {
            JSONObject jsonObject = new JSONObject(purchase.getOriginalJson());
            purchaseState = jsonObject.getInt("purchaseState");
        } catch (JSONException e) {
            AppLogger.INSTANCE.e(TAG, "verifyPurchased: Convert original json object failed, exception's  message: " + e.getMessage());
            purchaseState = purchase.getPurchaseState();
        }
        AppLogger.INSTANCE.i(TAG, "verifyPurchased: Purchase state after verify: " + purchaseState);
        return purchaseState;
    }

    public String purchase(Activity activity, String productId) {
        if (this.skuListINAPFromStore == null) {
            if (this.purchaseListener != null) {
                this.purchaseListener.displayErrorMessage("Billing error init");
                return "";
            }
            return "";
        }
        ProductDetails productDetails = this.skuDetailsINAPMap.get(productId);
        if (AppUtil.VARIANT_DEV.booleanValue()) {
            PurchaseDevBottomSheet purchaseDevBottomSheet = new PurchaseDevBottomSheet(1, productDetails, activity, this.purchaseListener);
            purchaseDevBottomSheet.show();
            return "";
        }
        if (productDetails == null) {
            return "Not found item with id: " + productId;
        }
        AppLogger.INSTANCE.d(TAG, "purchase: " + productDetails);
        this.idPurchaseCurrent = productId;
        this.typeIap = 1;
        ImmutableList<BillingFlowParams.ProductDetailsParams> productDetailsParamsList = ImmutableList.of(BillingFlowParams.ProductDetailsParams.newBuilder().setProductDetails(productDetails).build());
        BillingFlowParams billingFlowParams = BillingFlowParams.newBuilder().setProductDetailsParamsList(productDetailsParamsList).build();
        BillingResult billingResult = this.billingClient.launchBillingFlow(activity, billingFlowParams);
        switch (billingResult.getResponseCode()) {
            case 1:
                if (this.purchaseListener != null) {
                    this.purchaseListener.displayErrorMessage("Request Canceled");
                    break;
                }
                break;
            case TYPE_IAP.SUBSCRIPTION /* 2 */:
                if (this.purchaseListener != null) {
                    this.purchaseListener.displayErrorMessage("Network error.");
                    break;
                }
                break;
            case 3:
                if (this.purchaseListener != null) {
                    this.purchaseListener.displayErrorMessage("Billing not supported for type of request");
                    break;
                }
                break;
            case 6:
                if (this.purchaseListener != null) {
                    this.purchaseListener.displayErrorMessage("Error completing request");
                    break;
                }
                break;
        }
        return "";
    }

    public String subscribe(Activity activity, String SubsId) {
        if (this.skuListSubsFromStore == null) {
            if (this.purchaseListener != null) {
                this.purchaseListener.displayErrorMessage("Billing error init");
                return "";
            }
            return "";
        }
        if (AppUtil.VARIANT_DEV.booleanValue()) {
            purchase(activity, PRODUCT_ID_TEST);
            return "Billing test";
        }
        ProductDetails skuDetails = this.skuDetailsSubsMap.get(SubsId);
        if (skuDetails == null) {
            return "Product ID invalid";
        }
        List<ProductDetails.SubscriptionOfferDetails> subsDetail = skuDetails.getSubscriptionOfferDetails();
        if (subsDetail == null || subsDetail.isEmpty()) {
            return "Can't found offer for this subscription!";
        }
        String configuredOfferId = null;
        if (this.purchaseItems != null) {
            Iterator<PurchaseItem> it = this.purchaseItems.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                PurchaseItem item = it.next();
                if (item.getItemId().equals(SubsId)) {
                    configuredOfferId = item.getOfferId();
                    break;
                }
            }
        }
        String offerToken = "";
        Iterator<ProductDetails.SubscriptionOfferDetails> it2 = subsDetail.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            ProductDetails.SubscriptionOfferDetails item2 = it2.next();
            String offerId = item2.getOfferId();
            if (offerId != null && offerId.equals(configuredOfferId)) {
                offerToken = item2.getOfferToken();
                break;
            }
        }
        if (offerToken.isEmpty()) {
            offerToken = subsDetail.get(subsDetail.size() - 1).getOfferToken();
        }
        AppLogger.INSTANCE.d(TAG, "subscribe: offerToken: " + offerToken);
        this.idPurchaseCurrent = SubsId;
        this.typeIap = 2;
        ImmutableList<BillingFlowParams.ProductDetailsParams> productDetailsParamsList = ImmutableList.of(BillingFlowParams.ProductDetailsParams.newBuilder().setProductDetails(skuDetails).setOfferToken(offerToken).build());
        BillingFlowParams billingFlowParams = BillingFlowParams.newBuilder().setProductDetailsParamsList(productDetailsParamsList).build();
        BillingResult billingResult = this.billingClient.launchBillingFlow(activity, billingFlowParams);
        switch (billingResult.getResponseCode()) {
            case -3:
                return "Timeout";
            case -2:
                return "Error processing request.";
            case -1:
                return "Play Store service is not connected now";
            case Admob.SPLASH_ADS /* 0 */:
                return "Subscribed Successfully";
            case 1:
                if (this.purchaseListener != null) {
                    this.purchaseListener.displayErrorMessage("Request Canceled");
                    return "Request Canceled";
                }
                return "Request Canceled";
            case TYPE_IAP.SUBSCRIPTION /* 2 */:
                if (this.purchaseListener != null) {
                    this.purchaseListener.displayErrorMessage("Network error.");
                    return "Network Connection down";
                }
                return "Network Connection down";
            case 3:
                if (this.purchaseListener != null) {
                    this.purchaseListener.displayErrorMessage("Billing not supported for type of request");
                    return "Billing not supported for type of request";
                }
                return "Billing not supported for type of request";
            case 4:
                return "Item not available";
            case 5:
            case 8:
                return "";
            case 6:
                if (this.purchaseListener != null) {
                    this.purchaseListener.displayErrorMessage("Error completing request");
                    return "Error completing request";
                }
                return "Error completing request";
            case 7:
                return "Selected item is already owned";
            default:
                return "";
        }
    }

    public void consumePurchase(String productId) {
        AppLogger.INSTANCE.d(TAG, "consumePurchase: " + productId);
        this.retryConsumeTimes = 0;
        QueryPurchasesParams queryPurchasesParams = QueryPurchasesParams.newBuilder().setProductType("inapp").build();
        this.billingClient.queryPurchasesAsync(queryPurchasesParams, (billingResult, list) -> {
            Purchase pc = null;
            if (billingResult.getResponseCode() == 0) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    Purchase purchase = (Purchase) it.next();
                    if (purchase.getProducts().contains(productId)) {
                        pc = purchase;
                    }
                }
            }
            if (pc == null) {
                return;
            }
            try {
                ConsumeParams consumeParams = ConsumeParams.newBuilder().setPurchaseToken(pc.getPurchaseToken()).build();
                ConsumeResponseListener listener = (billingResult1, purchaseToken) -> {
                    if (billingResult1.getResponseCode() == 0) {
                        AppLogger.INSTANCE.e(TAG, "onConsumeResponse: OK");
                        this.retryConsumeTimes = 0;
                        updatePurchaseStatus();
                    } else {
                        AppLogger.INSTANCE.e(TAG, "consumePurchase: error " + billingResult1);
                        if (this.retryConsumeTimes >= 1) {
                            this.retryConsumeTimes = 0;
                        } else {
                            this.retryConsumeTimes++;
                            consumePurchase(productId);
                        }
                    }
                };
                this.billingClient.consumeAsync(consumeParams, listener);
            } catch (Exception e) {
                AppLogger.INSTANCE.e(TAG, "consumePurchase: error " + e.getMessage());
            }
        });
    }

    private List<String> getListInAppId() {
        List<String> list = new ArrayList<>();
        Iterator<QueryProductDetailsParams.Product> it = this.listINAPId.iterator();
        while (it.hasNext()) {
            QueryProductDetailsParams.Product product = it.next();
            list.add(product.zza());
        }
        return list;
    }

    private List<String> getListSubId() {
        List<String> list = new ArrayList<>();
        Iterator<QueryProductDetailsParams.Product> it = this.listSubscriptionId.iterator();
        while (it.hasNext()) {
            QueryProductDetailsParams.Product product = it.next();
            list.add(product.zza());
        }
        return list;
    }

    private void handlePurchase(Purchase purchase) {
        long priceMicros = (long) getPriceWithoutCurrency(this.idPurchaseCurrent, this.typeIap);
        double price = priceMicros / 1000000.0d;
        String currency = getCurrency(this.idPurchaseCurrent, this.typeIap);
        if (this.typeIap == 2) {
            AzLogEventManager.onTrackRevenuePurchase((float) price, currency, this.idPurchaseCurrent, this.typeIap, purchase.getPurchaseToken(), purchase.getOrderId(), purchase.getSignature(), priceMicros);
        } else {
            AzLogEventManager.onTrackRevenuePurchase((float) price, currency, this.idPurchaseCurrent, this.typeIap, purchase.getPurchaseToken());
        }
        PurchaseItem currentItem = findPurchaseItem(this.idPurchaseCurrent);
        boolean isConsumable = currentItem != null && currentItem.isConsumable();
        if (!isConsumable) {
            this.isPurchase = true;
        }
        if (this.purchaseListener != null) {
            this.purchaseListener.onProductPurchased(purchase.getOrderId(), purchase.getOriginalJson());
        }
        if (isConsumable) {
            ConsumeParams consumeParams = ConsumeParams.newBuilder().setPurchaseToken(purchase.getPurchaseToken()).build();
            this.billingClient.consumeAsync(consumeParams, (billingResult, purchaseToken) -> {
                AppLogger.INSTANCE.d(TAG, "onConsumeResponse: " + billingResult.getDebugMessage());
            });
        } else if (purchase.getPurchaseState() == 1) {
            AcknowledgePurchaseParams acknowledgePurchaseParams = AcknowledgePurchaseParams.newBuilder().setPurchaseToken(purchase.getPurchaseToken()).build();
            if (!purchase.isAcknowledged()) {
                this.billingClient.acknowledgePurchase(acknowledgePurchaseParams, billingResult2 -> {
                    AppLogger.INSTANCE.d(TAG, "onAcknowledgePurchaseResponse: " + billingResult2.getDebugMessage());
                    if (billingResult2.getResponseCode() == 0) {
                        FirebaseAnalyticsUtil.logConfirmPurchaseGoogle(purchase.getOrderId(), this.idPurchaseCurrent, purchase.getPurchaseToken());
                    }
                });
            }
        }
    }

    private PurchaseItem findPurchaseItem(String productId) {
        if (this.purchaseItems == null) {
            return null;
        }
        for (PurchaseItem item : this.purchaseItems) {
            if (item.getItemId().equals(productId)) {
                return item;
            }
        }
        return null;
    }

    public String getPrice(String productId) {
        ProductDetails skuDetails = this.skuDetailsINAPMap.get(productId);
        if (skuDetails == null) {
            return "";
        }
        AppLogger.INSTANCE.e(TAG, "getPrice: " + skuDetails.getOneTimePurchaseOfferDetails().getFormattedPrice());
        return skuDetails.getOneTimePurchaseOfferDetails().getFormattedPrice();
    }

    public String getName(String productId, int typeIap) {
        ProductDetails productDetails;
        if (typeIap == 2) {
            productDetails = this.skuDetailsSubsMap.get(productId);
        } else {
            productDetails = this.skuDetailsINAPMap.get(productId);
        }
        if (productDetails == null) {
            return "";
        }
        return productDetails.getName();
    }

    public String getPeriod(String productId) {
        List<ProductDetails.SubscriptionOfferDetails> offerDetails;
        try {
            ProductDetails productDetails = this.skuDetailsSubsMap.get(productId);
            if (productDetails != null && (offerDetails = productDetails.getSubscriptionOfferDetails()) != null) {
                ProductDetails.PricingPhase pricingPhase = (ProductDetails.PricingPhase) offerDetails.get(offerDetails.size() - 1).getPricingPhases().getPricingPhaseList().get(0);
                return pricingPhase.getBillingPeriod();
            }
            return "";
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    public String getTrialPeriod(String productId) {
        try {
            ProductDetails productDetails = this.skuDetailsSubsMap.get(productId);
            if (productDetails == null) {
                return "";
            }
            List<ProductDetails.SubscriptionOfferDetails> offerDetails = productDetails.getSubscriptionOfferDetails();
            if (offerDetails != null) {
                for (ProductDetails.SubscriptionOfferDetails offerDetail : offerDetails) {
                    for (ProductDetails.PricingPhase pricingPhase : offerDetail.getPricingPhases().getPricingPhaseList()) {
                        if (pricingPhase.getPriceAmountMicros() == 0 && pricingPhase.getBillingCycleCount() == 1) {
                            return pricingPhase.getBillingPeriod();
                        }
                    }
                }
            }
            return "";
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    private ProductDetails.PricingPhase findIntroPricingPhase(String productId) {
        List<ProductDetails.SubscriptionOfferDetails> offerDetails;
        ProductDetails productDetails = this.skuDetailsSubsMap.get(productId);
        if (productDetails == null || (offerDetails = productDetails.getSubscriptionOfferDetails()) == null || offerDetails.isEmpty()) {
            return null;
        }
        ProductDetails.SubscriptionOfferDetails selectedOffer = getSubscriptionOfferDetails(productId, offerDetails);
        for (ProductDetails.PricingPhase phase : selectedOffer.getPricingPhases().getPricingPhaseList()) {
            int mode = phase.getRecurrenceMode();
            if (phase.getPriceAmountMicros() > 0 && (mode == 2 || mode == 3)) {
                return phase;
            }
        }
        return null;
    }

    public boolean hasIntroductoryPrice(String productId) {
        return findIntroPricingPhase(productId) != null;
    }

    public double getIntroPriceWithoutCurrency(String productId) {
        ProductDetails.PricingPhase phase = findIntroPricingPhase(productId);
        if (phase != null) {
            return phase.getPriceAmountMicros() / 1000000.0d;
        }
        return 0.0d;
    }

    public String getIntroCurrency(String productId) {
        ProductDetails.PricingPhase phase = findIntroPricingPhase(productId);
        return phase != null ? phase.getPriceCurrencyCode() : "";
    }

    public String getIntroPeriod(String productId) {
        ProductDetails.PricingPhase phase = findIntroPricingPhase(productId);
        return phase != null ? phase.getBillingPeriod() : "";
    }

    public int getIntroCycleCount(String productId) {
        ProductDetails.PricingPhase phase = findIntroPricingPhase(productId);
        if (phase != null) {
            return phase.getBillingCycleCount();
        }
        return 0;
    }

    public PaywallInfo getPaywallInfo(String productId, @TYPE_IAP int type) {
        if (type == 2) {
            ProductDetails productDetails = this.skuDetailsSubsMap.get(productId);
            if (productDetails == null) {
                AppLogger.INSTANCE.e(TAG, "getPaywallInfo: subscription not loaded yet: " + productId);
                return PaywallInfo.Companion.getDefault();
            }
            List<ProductDetails.SubscriptionOfferDetails> allOffers = productDetails.getSubscriptionOfferDetails();
            if (allOffers == null || allOffers.isEmpty()) {
                AppLogger.INSTANCE.e(TAG, "getPaywallInfo: no offers for subscription: " + productId);
                return PaywallInfo.Companion.getDefault();
            }
            ProductDetails.SubscriptionOfferDetails selectedOffer = getSubscriptionOfferDetails(productId, allOffers);
            ProductDetails.PricingPhase trialPhase = null;
            ProductDetails.PricingPhase introPhase = null;
            ProductDetails.PricingPhase basePhase = null;
            for (ProductDetails.PricingPhase phase : selectedOffer.getPricingPhases().getPricingPhaseList()) {
                int mode = phase.getRecurrenceMode();
                if (mode == 1) {
                    basePhase = phase;
                } else if (phase.getPriceAmountMicros() == 0) {
                    trialPhase = phase;
                } else {
                    introPhase = phase;
                }
            }
            if (basePhase == null) {
                AppLogger.INSTANCE.e(TAG, "getPaywallInfo: no INFINITE_RECURRING base phase found for " + productId);
                return PaywallInfo.Companion.getDefault();
            }
            String currency = basePhase.getPriceCurrencyCode();
            Double discountPrice = introPhase != null ? Double.valueOf(introPhase.getPriceAmountMicros() / 1000000.0d) : null;
            String discountPriceWithFormatedCurrency = discountPrice != null ? formatCurrency(discountPrice.doubleValue(), introPhase.getPriceCurrencyCode()) : null;
            double originalPrice = basePhase.getPriceAmountMicros() / 1000000.0d;
            String originalPriceWithFormatedCurrency = formatCurrency(originalPrice, currency);
            return new PaywallInfo((trialPhase == null && introPhase == null) ? false : true, productDetails.getTitle(), productDetails.getDescription(), trialPhase != null ? trialPhase.getBillingPeriod() : null, introPhase != null ? introPhase.getBillingPeriod() : null, discountPrice, discountPriceWithFormatedCurrency, originalPrice, originalPriceWithFormatedCurrency, basePhase.getPriceCurrencyCode(), productDetails.getName());
        }
        ProductDetails productDetails2 = this.skuDetailsINAPMap.get(productId);
        if (productDetails2 == null) {
            AppLogger.INSTANCE.e(TAG, "getPaywallInfo: IAP product not loaded yet: " + productId);
            return PaywallInfo.Companion.getDefault();
        }
        ProductDetails.OneTimePurchaseOfferDetails offer = productDetails2.getOneTimePurchaseOfferDetails();
        if (offer == null) {
            AppLogger.INSTANCE.e(TAG, "getPaywallInfo: no one-time purchase offer for: " + productId);
            return PaywallInfo.Companion.getDefault();
        }
        double originalPrice2 = offer.getPriceAmountMicros() / 1000000.0d;
        return new PaywallInfo(false, productDetails2.getTitle(), productDetails2.getDescription(), null, null, null, null, originalPrice2, formatCurrency(originalPrice2, offer.getPriceCurrencyCode()), offer.getPriceCurrencyCode(), productDetails2.getName());
    }

    private ProductDetails.SubscriptionOfferDetails getSubscriptionOfferDetails(String productId, List<ProductDetails.SubscriptionOfferDetails> allOffers) {
        String targetOfferId = null;
        if (this.purchaseItems != null) {
            Iterator<PurchaseItem> it = this.purchaseItems.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                PurchaseItem item = it.next();
                if (item.getItemId().equals(productId)) {
                    targetOfferId = item.getOfferId();
                    break;
                }
            }
        }
        ProductDetails.SubscriptionOfferDetails selectedOffer = null;
        if (targetOfferId != null && !targetOfferId.isEmpty()) {
            Iterator<ProductDetails.SubscriptionOfferDetails> it2 = allOffers.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                ProductDetails.SubscriptionOfferDetails offer = it2.next();
                if (targetOfferId.equals(offer.getOfferId())) {
                    selectedOffer = offer;
                    break;
                }
            }
        }
        if (selectedOffer == null) {
            selectedOffer = allOffers.get(allOffers.size() - 1);
        }
        return selectedOffer;
    }

    public String getPriceSub(String productId) {
        ProductDetails skuDetails = this.skuDetailsSubsMap.get(productId);
        if (skuDetails == null) {
            return "";
        }
        List<ProductDetails.SubscriptionOfferDetails> subsDetail = skuDetails.getSubscriptionOfferDetails();
        List<ProductDetails.PricingPhase> pricingPhaseList = subsDetail.get(subsDetail.size() - 1).getPricingPhases().getPricingPhaseList();
        AppLogger.INSTANCE.e(TAG, "getPriceSub: " + pricingPhaseList.get(pricingPhaseList.size() - 1).getFormattedPrice());
        return pricingPhaseList.get(pricingPhaseList.size() - 1).getFormattedPrice();
    }

    public List<ProductDetails.PricingPhase> getPricePricingPhaseList(String productId) {
        ProductDetails skuDetails = this.skuDetailsSubsMap.get(productId);
        if (skuDetails == null) {
            return null;
        }
        List<ProductDetails.SubscriptionOfferDetails> subsDetail = skuDetails.getSubscriptionOfferDetails();
        List<ProductDetails.PricingPhase> pricingPhaseList = subsDetail.get(subsDetail.size() - 1).getPricingPhases().getPricingPhaseList();
        return pricingPhaseList;
    }

    public String getIntroductorySubPrice(String productId) {
        ProductDetails skuDetails = this.skuDetailsSubsMap.get(productId);
        if (skuDetails == null) {
            return "";
        }
        if (skuDetails.getOneTimePurchaseOfferDetails() != null) {
            return skuDetails.getOneTimePurchaseOfferDetails().getFormattedPrice();
        }
        if (skuDetails.getSubscriptionOfferDetails() != null) {
            List<ProductDetails.SubscriptionOfferDetails> subsDetail = skuDetails.getSubscriptionOfferDetails();
            List<ProductDetails.PricingPhase> pricingPhaseList = subsDetail.get(subsDetail.size() - 1).getPricingPhases().getPricingPhaseList();
            return pricingPhaseList.get(pricingPhaseList.size() - 1).getFormattedPrice();
        }
        return "";
    }

    public String getCurrency(String productId, int typeIAP) {
        ProductDetails skuDetails = typeIAP == 1 ? this.skuDetailsINAPMap.get(productId) : this.skuDetailsSubsMap.get(productId);
        if (skuDetails == null) {
            return "";
        }
        if (typeIAP == 1) {
            return skuDetails.getOneTimePurchaseOfferDetails().getPriceCurrencyCode();
        }
        List<ProductDetails.SubscriptionOfferDetails> subsDetail = skuDetails.getSubscriptionOfferDetails();
        List<ProductDetails.PricingPhase> pricingPhaseList = subsDetail.get(subsDetail.size() - 1).getPricingPhases().getPricingPhaseList();
        return pricingPhaseList.get(pricingPhaseList.size() - 1).getPriceCurrencyCode();
    }

    public double getPriceWithoutCurrency(String productId, int typeIAP) {
        ProductDetails skuDetails = typeIAP == 1 ? this.skuDetailsINAPMap.get(productId) : this.skuDetailsSubsMap.get(productId);
        if (skuDetails == null) {
            return 0.0d;
        }
        if (typeIAP == 1) {
            return skuDetails.getOneTimePurchaseOfferDetails().getPriceAmountMicros();
        }
        List<ProductDetails.SubscriptionOfferDetails> subsDetail = skuDetails.getSubscriptionOfferDetails();
        List<ProductDetails.PricingPhase> pricingPhaseList = subsDetail.get(subsDetail.size() - 1).getPricingPhases().getPricingPhaseList();
        return pricingPhaseList.get(pricingPhaseList.size() - 1).getPriceAmountMicros();
    }

    public String getPriceWithCurrency(String productId, int typeIAP) {
        try {
            double price = getInstance().getPriceWithoutCurrency(productId, typeIAP) / 1000000.0d;
            return formatCurrency(price, getCurrency(productId, typeIAP));
        } catch (Exception e) {
            return "";
        }
    }

    public String getPriceWithCurrency(String productId, int typeIAP, double sale) {
        try {
            double price = getInstance().getPriceWithoutCurrency(productId, typeIAP) / 1000000.0d;
            double priceOrigin = price / sale;
            return formatCurrency(priceOrigin, getCurrency(productId, typeIAP));
        } catch (Exception e) {
            return "";
        }
    }

    private String formatCurrency(double price, String currency) {
        if (currency == null || currency.isEmpty()) {
            return "";
        }
        NumberFormat format = NumberFormat.getCurrencyInstance();
        format.setMaximumFractionDigits(0);
        format.setCurrency(Currency.getInstance(currency));
        return format.format(price);
    }

    @Deprecated
    private ArrayList<QueryProductDetailsParams.Product> listIdToListProduct(List<String> listId, String styleBilling) {
        ArrayList<QueryProductDetailsParams.Product> listProduct = new ArrayList<>();
        for (String id : listId) {
            QueryProductDetailsParams.Product product = QueryProductDetailsParams.Product.newBuilder().setProductId(id).setProductType(styleBilling).build();
            listProduct.add(product);
        }
        return listProduct;
    }

    private void syncPurchaseItemsToListProduct(List<PurchaseItem> purchaseItems) {
        ArrayList<QueryProductDetailsParams.Product> listInAppProduct = new ArrayList<>();
        ArrayList<QueryProductDetailsParams.Product> listSubsProduct = new ArrayList<>();
        for (PurchaseItem item : purchaseItems) {
            if (item.getType() == 1) {
                QueryProductDetailsParams.Product product = QueryProductDetailsParams.Product.newBuilder().setProductId(item.getItemId()).setProductType("inapp").build();
                listInAppProduct.add(product);
            } else {
                QueryProductDetailsParams.Product product2 = QueryProductDetailsParams.Product.newBuilder().setProductId(item.getItemId()).setProductType("subs").build();
                listSubsProduct.add(product2);
            }
        }
        this.listINAPId = listInAppProduct;
        AppLogger.INSTANCE.d(TAG, "syncPurchaseItemsToListProduct: listINAPId " + this.listINAPId.size());
        this.listSubscriptionId = listSubsProduct;
        AppLogger.INSTANCE.d(TAG, "syncPurchaseItemsToListProduct: listSubscriptionId " + this.listSubscriptionId.size());
    }
}
