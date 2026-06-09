package com.ads.control.billing

import android.annotation.SuppressLint
import android.app.Activity
import android.app.Application
import android.content.Context
import android.os.Handler
import android.os.Looper
import android.view.View
import com.ads.control.event.AzLogEventManager
import com.ads.control.event.FirebaseAnalyticsUtil
import com.ads.control.funtion.BillingListener
import com.ads.control.funtion.PurchaseListener
import com.ads.control.funtion.UpdatePurchaseListener
import com.ads.control.util.AppLogger
import com.ads.control.util.AppUtil
import com.android.billingclient.api.AcknowledgePurchaseParams
import com.android.billingclient.api.BillingClient
import com.android.billingclient.api.BillingClientStateListener
import com.android.billingclient.api.BillingFlowParams
import com.android.billingclient.api.BillingResult
import com.android.billingclient.api.ConsumeParams
import com.android.billingclient.api.PendingPurchasesParams
import com.android.billingclient.api.ProductDetails
import com.android.billingclient.api.Purchase
import com.android.billingclient.api.PurchasesUpdatedListener
import com.android.billingclient.api.QueryProductDetailsParams
import com.android.billingclient.api.QueryPurchasesParams
import org.json.JSONException
import org.json.JSONObject
import java.text.NumberFormat
import java.util.Currency

class AppPurchase private constructor() {

    object TYPE_IAP {
        const val PURCHASE = 1
        const val SUBSCRIPTION = 2
    }

    private var listSubscriptionId: ArrayList<QueryProductDetailsParams.Product>? = null
    private var listINAPId: ArrayList<QueryProductDetailsParams.Product>? = null
    private val listINAPIdStr = ArrayList<String>()
    private val listSubscriptionIdStr = ArrayList<String>()
    private var purchaseItems: List<PurchaseItem>? = null
    private var purchaseListener: PurchaseListener? = null
    private var updatePurchaseListener: UpdatePurchaseListener? = null
    private var billingListener: BillingListener? = null
    private var billingClient: BillingClient? = null
    private var skuListINAPFromStore: List<ProductDetails>? = null
    private var skuListSubsFromStore: List<ProductDetails>? = null
    private var isAvailable = false
    private var typeIap = 0
    private var handlerTimeout: Handler? = null
    private var rdTimeout: Runnable? = null
    private var isInitBillingFinish = false
    private val skuDetailsINAPMap: MutableMap<String, ProductDetails> = HashMap()
    private val skuDetailsSubsMap: MutableMap<String, ProductDetails> = HashMap()
    private var retryConsumeTimes = 0
    private val MAX_RETRY_CONSUME_TIMES = 1
    private var idPurchaseCurrent = ""
    private var isVerifyINAP = false
    private var isVerifySUBS = false
    private var isUpdateInapps = false
    private var isUpdateSubs = false
    private var isPurchase = false
    private val ownerIdSubs: MutableList<PurchaseResult> = ArrayList()
    private val ownerIdInApp: MutableList<PurchaseResult> = ArrayList()
    private var enableTrackingRevenue = false

    private val purchasesUpdatedListener = PurchasesUpdatedListener { billingResult, list ->
        AppLogger.e(TAG, "onPurchasesUpdated code: " + billingResult.responseCode)
        if (billingResult.responseCode == 0 && list != null) {
            for (purchase in list) {
                handlePurchase(purchase)
            }
        } else if (billingResult.responseCode == 1) {
            purchaseListener?.onUserCancelBilling()
            AppLogger.d(TAG, "onPurchasesUpdated:USER_CANCELED ")
        } else {
            AppLogger.d(TAG, "onPurchasesUpdated:... ")
        }
    }

    private val purchaseClientStateListener: BillingClientStateListener = object : BillingClientStateListener {
        override fun onBillingServiceDisconnected() {
            isAvailable = false
        }

        override fun onBillingSetupFinished(billingResult: BillingResult) {
            AppLogger.d(TAG, "onBillingSetupFinished:  " + billingResult.responseCode)
            if (handlerTimeout != null && rdTimeout != null) {
                handlerTimeout!!.removeCallbacks(rdTimeout!!)
            }
            if (!isInitBillingFinish) {
                verifyPurchased(true)
            }
            isInitBillingFinish = true
            if (billingResult.responseCode == 0) {
                isAvailable = true
                if (!listINAPId.isNullOrEmpty()) {
                    val paramsINAP = QueryProductDetailsParams.newBuilder().setProductList(listINAPId!!).build()
                    billingClient!!.queryProductDetailsAsync(paramsINAP) { _, queryProductDetailsResult ->
                        val productDetailsList = queryProductDetailsResult.productDetailsList
                        skuListINAPFromStore = productDetailsList
                        addSkuINAPToMap(productDetailsList)
                        logSQueryProductDetailsResult(queryProductDetailsResult)
                    }
                }
                if (!listSubscriptionId.isNullOrEmpty()) {
                    val paramsSUBS = QueryProductDetailsParams.newBuilder().setProductList(listSubscriptionId!!).build()
                    for (item in listSubscriptionIdStr) {
                        AppLogger.d(TAG, "onBillingSetupFinished: $item")
                    }
                    billingClient!!.queryProductDetailsAsync(paramsSUBS) { _, queryProductDetailsResult2 ->
                        val productDetailsList = queryProductDetailsResult2.productDetailsList
                        skuListSubsFromStore = productDetailsList
                        addSkuSubsToMap(productDetailsList)
                        logSQueryProductDetailsResult(queryProductDetailsResult2)
                    }
                } else {
                    AppLogger.d(TAG, "onBillingSetupFinished: listSubscriptionId empty")
                }
            } else if (billingResult.responseCode == 2 || billingResult.responseCode == 6) {
                AppLogger.e(TAG, "onBillingSetupFinished:ERROR ")
            }
        }
    }

    fun setPurchaseListener(purchaseListener: PurchaseListener) {
        this.purchaseListener = purchaseListener
    }

    fun setEnableTrackingRevenue(enableTrackingRevenue: Boolean) {
        this.enableTrackingRevenue = enableTrackingRevenue
    }

    fun getEnableTrackingRevenue(): Boolean = enableTrackingRevenue

    fun setUpdatePurchaseListener(listener: UpdatePurchaseListener) {
        this.updatePurchaseListener = listener
    }

    fun setBillingListener(billingListener: BillingListener) {
        this.billingListener = billingListener
        if (isAvailable) {
            billingListener.onInitBillingFinished(0)
            isInitBillingFinish = true
        }
    }

    fun isAvailable(): Boolean = isAvailable

    fun getInitBillingFinish(): Boolean = isInitBillingFinish

    fun setEventConsumePurchaseTest(view: View) {
        view.setOnClickListener {
            if (AppUtil.VARIANT_DEV == true) {
                AppLogger.d(TAG, "setEventConsumePurchaseTest: success")
                getInstance().consumePurchase(PRODUCT_ID_TEST)
            }
        }
    }

    fun setBillingListener(billingListener: BillingListener, timeout: Int) {
        AppLogger.d(TAG, "setBillingListener: timeout $timeout")
        this.billingListener = billingListener
        if (isInitBillingFinish || isAvailable) {
            AppLogger.d(TAG, "setBillingListener: finish")
            billingListener.onInitBillingFinished(0)
            return
        }
        if (handlerTimeout != null && rdTimeout != null) {
            handlerTimeout!!.removeCallbacks(rdTimeout!!)
        }
        handlerTimeout = Handler(Looper.getMainLooper())
        rdTimeout = Runnable {
            AppLogger.d(TAG, "setBillingListener: timeout run ")
            isInitBillingFinish = true
            billingListener.onInitBillingFinished(6)
        }
        handlerTimeout!!.postDelayed(rdTimeout!!, timeout.toLong())
    }

    private fun logSQueryProductDetailsResult(queryProductDetailsResult: com.android.billingclient.api.QueryProductDetailsResult) {
        if (AppLogger.isEnabled) {
            val productDetails = queryProductDetailsResult.productDetailsList
            for (productDetail in productDetails) {
                AppLogger.d(TAG, "logSubscriptionOffer : productDetail: $productDetail")
            }
            val unfetchedProducts = queryProductDetailsResult.unfetchedProductList
            for (unfetchedProduct in unfetchedProducts) {
                AppLogger.d(TAG, "logSubscriptionOffer : unfetchedProduct: $unfetchedProduct")
            }
        }
    }

    fun getOwnerIdSubs(): List<PurchaseResult> = ownerIdSubs

    fun getOwnerIdInApp(): List<PurchaseResult> = ownerIdInApp

    @Deprecated("")
    fun initBilling(application: Application, listINAPId: MutableList<String>, listSubsId: List<String>) {
        if (AppUtil.VARIANT_DEV == true) {
            listINAPId.add(PRODUCT_ID_TEST)
        }
        this.listSubscriptionId = listIdToListProduct(listSubsId, "subs")
        this.listINAPId = listIdToListProduct(listINAPId, "inapp")
        this.listSubscriptionIdStr.clear()
        this.listSubscriptionIdStr.addAll(listSubsId)
        this.listINAPIdStr.clear()
        this.listINAPIdStr.addAll(listINAPId)
        billingClient = BillingClient.newBuilder(application)
            .setListener(purchasesUpdatedListener)
            .enablePendingPurchases(PendingPurchasesParams.newBuilder().enableOneTimeProducts().build())
            .enableAutoServiceReconnection()
            .build()
        billingClient!!.startConnection(purchaseClientStateListener)
    }

    fun initBilling(application: Application, purchaseItemList: MutableList<PurchaseItem>) {
        if (AppUtil.VARIANT_DEV == true) {
            purchaseItemList.add(PurchaseItem(PRODUCT_ID_TEST, "", 1))
        }
        this.purchaseItems = purchaseItemList
        syncPurchaseItemsToListProduct(purchaseItems!!)
        billingClient = BillingClient.newBuilder(application)
            .setListener(purchasesUpdatedListener)
            .enablePendingPurchases(PendingPurchasesParams.newBuilder().enableOneTimeProducts().build())
            .enableAutoServiceReconnection()
            .build()
        billingClient!!.startConnection(purchaseClientStateListener)
    }

    private fun addSkuSubsToMap(skuList: List<ProductDetails>) {
        for (skuDetails in skuList) {
            skuDetailsSubsMap[skuDetails.productId] = skuDetails
        }
    }

    private fun addSkuINAPToMap(skuList: List<ProductDetails>) {
        for (skuDetails in skuList) {
            skuDetailsINAPMap[skuDetails.productId] = skuDetails
        }
    }

    fun setPurchase(purchase: Boolean) {
        this.isPurchase = purchase
    }

    fun isPurchased(): Boolean = isPurchase

    fun isPurchased(context: Context): Boolean = isPurchase

    private fun addOrUpdateOwnerIdInApp(purchaseResult: PurchaseResult, id: String) {
        var isExistId = false
        for (p in ownerIdInApp) {
            if (p.productId?.contains(id) == true) {
                isExistId = true
                ownerIdInApp.remove(p)
                ownerIdInApp.add(purchaseResult)
                break
            }
        }
        if (!isExistId) {
            ownerIdInApp.add(purchaseResult)
        }
    }

    private fun addOrUpdateOwnerIdSub(purchaseResult: PurchaseResult, id: String) {
        var isExistId = false
        for (p in ownerIdSubs) {
            if (p.productId?.contains(id) == true) {
                isExistId = true
                ownerIdSubs.remove(p)
                ownerIdSubs.add(purchaseResult)
                break
            }
        }
        if (!isExistId) {
            ownerIdSubs.add(purchaseResult)
        }
    }

    fun verifyPurchased(isCallback: Boolean) {
        isVerifyINAP = false
        isVerifySUBS = false
        if (listINAPId != null) {
            billingClient!!.queryPurchasesAsync(
                QueryPurchasesParams.newBuilder().setProductType("inapp").build()
            ) { billingResult, list ->
                AppLogger.d(TAG, "verifyPurchased INAPP  code:" + billingResult.responseCode + " ===   size:" + list.size)
                if (billingResult.responseCode == 0) {
                    for (purchase in list) {
                        for (id in listINAPIdStr) {
                            if (purchase.products.contains(id)) {
                                AppLogger.i(TAG, "verifyPurchased INAPP: Order Id: " + purchase.orderId)
                                addOrUpdateOwnerIdInApp(PurchaseResult.fromPurchase(purchase), id)
                                val item = findPurchaseItem(id)
                                if (item == null || !item.isConsumable) {
                                    isPurchase = true
                                }
                            }
                        }
                    }
                }
                isVerifyINAP = true
                if (isVerifySUBS && billingListener != null && isCallback) {
                    billingListener!!.onInitBillingFinished(billingResult.responseCode)
                    if (handlerTimeout != null && rdTimeout != null) {
                        handlerTimeout!!.removeCallbacks(rdTimeout!!)
                    }
                }
            }
        }
        if (listSubscriptionId != null) {
            billingClient!!.queryPurchasesAsync(
                QueryPurchasesParams.newBuilder().setProductType("subs").build()
            ) { billingResult2, list2 ->
                AppLogger.d(TAG, "verifyPurchased SUBS  code:" + billingResult2.responseCode + " ===   size:" + list2.size)
                if (billingResult2.responseCode == 0) {
                    for (purchase in list2) {
                        for (id in listSubscriptionIdStr) {
                            if (purchase.products.contains(id)) {
                                addOrUpdateOwnerIdSub(PurchaseResult.fromPurchase(purchase), id)
                                AppLogger.d(TAG, "verifyPurchased SUBS: true")
                                isPurchase = true
                            }
                        }
                    }
                }
                isVerifySUBS = true
                if (isVerifyINAP && billingListener != null && isCallback) {
                    billingListener!!.onInitBillingFinished(billingResult2.responseCode)
                    if (handlerTimeout != null && rdTimeout != null) {
                        handlerTimeout!!.removeCallbacks(rdTimeout!!)
                    }
                }
            }
        }
    }

    fun updatePurchaseStatus() {
        isUpdateInapps = false
        isUpdateSubs = false
        if (listINAPId != null) {
            billingClient!!.queryPurchasesAsync(
                QueryPurchasesParams.newBuilder().setProductType("inapp").build()
            ) { billingResult, list ->
                if (billingResult.responseCode == 0) {
                    for (purchase in list) {
                        for (id in listINAPIdStr) {
                            if (purchase.products.contains(id)) {
                                addOrUpdateOwnerIdInApp(PurchaseResult.fromPurchase(purchase), id)
                            }
                        }
                    }
                }
                isUpdateInapps = true
                isPurchase = !(ownerIdSubs.isEmpty() && ownerIdInApp.isEmpty())
                if (isUpdateSubs && updatePurchaseListener != null) {
                    updatePurchaseListener!!.onUpdateFinished()
                }
            }
        }
        if (listSubscriptionId != null) {
            billingClient!!.queryPurchasesAsync(
                QueryPurchasesParams.newBuilder().setProductType("subs").build()
            ) { billingResult2, list2 ->
                if (billingResult2.responseCode == 0) {
                    for (purchase in list2) {
                        for (id in listSubscriptionIdStr) {
                            if (purchase.products.contains(id)) {
                                addOrUpdateOwnerIdSub(PurchaseResult.fromPurchase(purchase), id)
                            }
                        }
                    }
                }
                isUpdateSubs = true
                isPurchase = !(ownerIdSubs.isEmpty() && ownerIdInApp.isEmpty())
                if (isUpdateInapps && updatePurchaseListener != null) {
                    updatePurchaseListener!!.onUpdateFinished()
                }
            }
        }
    }

    @Throws(JSONException::class)
    private fun getPurchaseStatus(purchase: Purchase): Int {
        var purchaseState: Int
        AppLogger.i(TAG, "verifyPurchased: Original json: " + purchase.originalJson)
        try {
            val jsonObject = JSONObject(purchase.originalJson)
            purchaseState = jsonObject.getInt("purchaseState")
        } catch (e: JSONException) {
            AppLogger.e(TAG, "verifyPurchased: Convert original json object failed, exception's  message: " + e.message)
            purchaseState = purchase.purchaseState
        }
        AppLogger.i(TAG, "verifyPurchased: Purchase state after verify: $purchaseState")
        return purchaseState
    }

    fun purchase(activity: Activity, productId: String): String {
        if (skuListINAPFromStore == null) {
            purchaseListener?.displayErrorMessage("Billing error init")
            return ""
        }
        val productDetails = skuDetailsINAPMap[productId]
        if (AppUtil.VARIANT_DEV == true) {
            val purchaseDevBottomSheet = PurchaseDevBottomSheet(1, productDetails, activity, purchaseListener)
            purchaseDevBottomSheet.show()
            return ""
        }
        if (productDetails == null) {
            return "Not found item with id: $productId"
        }
        AppLogger.d(TAG, "purchase: $productDetails")
        idPurchaseCurrent = productId
        typeIap = 1
        val productDetailsParamsList = listOf(
            BillingFlowParams.ProductDetailsParams.newBuilder().setProductDetails(productDetails).build()
        )
        val billingFlowParams = BillingFlowParams.newBuilder().setProductDetailsParamsList(productDetailsParamsList).build()
        val billingResult = billingClient!!.launchBillingFlow(activity, billingFlowParams)
        when (billingResult.responseCode) {
            1 -> purchaseListener?.displayErrorMessage("Request Canceled")
            TYPE_IAP.SUBSCRIPTION -> purchaseListener?.displayErrorMessage("Network error.")
            3 -> purchaseListener?.displayErrorMessage("Billing not supported for type of request")
            6 -> purchaseListener?.displayErrorMessage("Error completing request")
        }
        return ""
    }

    fun subscribe(activity: Activity, SubsId: String): String {
        if (skuListSubsFromStore == null) {
            purchaseListener?.displayErrorMessage("Billing error init")
            return ""
        }
        if (AppUtil.VARIANT_DEV == true) {
            purchase(activity, PRODUCT_ID_TEST)
            return "Billing test"
        }
        val skuDetails = skuDetailsSubsMap[SubsId] ?: return "Product ID invalid"
        val subsDetail = skuDetails.subscriptionOfferDetails
        if (subsDetail == null || subsDetail.isEmpty()) {
            return "Can't found offer for this subscription!"
        }
        var configuredOfferId: String? = null
        purchaseItems?.let {
            for (item in it) {
                if (item.itemId == SubsId) {
                    configuredOfferId = item.getOfferId()
                    break
                }
            }
        }
        var offerToken = ""
        for (item2 in subsDetail) {
            val offerId = item2.offerId
            if (offerId != null && offerId == configuredOfferId) {
                offerToken = item2.offerToken
                break
            }
        }
        if (offerToken.isEmpty()) {
            offerToken = subsDetail[subsDetail.size - 1].offerToken
        }
        AppLogger.d(TAG, "subscribe: offerToken: $offerToken")
        idPurchaseCurrent = SubsId
        typeIap = 2
        val productDetailsParamsList = listOf(
            BillingFlowParams.ProductDetailsParams.newBuilder()
                .setProductDetails(skuDetails)
                .setOfferToken(offerToken)
                .build()
        )
        val billingFlowParams = BillingFlowParams.newBuilder().setProductDetailsParamsList(productDetailsParamsList).build()
        val billingResult = billingClient!!.launchBillingFlow(activity, billingFlowParams)
        return when (billingResult.responseCode) {
            -3 -> "Timeout"
            -2 -> "Error processing request."
            -1 -> "Play Store service is not connected now"
            0 -> "Subscribed Successfully"
            1 -> {
                purchaseListener?.displayErrorMessage("Request Canceled")
                "Request Canceled"
            }
            TYPE_IAP.SUBSCRIPTION -> {
                purchaseListener?.displayErrorMessage("Network error.")
                "Network Connection down"
            }
            3 -> {
                purchaseListener?.displayErrorMessage("Billing not supported for type of request")
                "Billing not supported for type of request"
            }
            4 -> "Item not available"
            5, 8 -> ""
            6 -> {
                purchaseListener?.displayErrorMessage("Error completing request")
                "Error completing request"
            }
            7 -> "Selected item is already owned"
            else -> ""
        }
    }

    fun consumePurchase(productId: String) {
        AppLogger.d(TAG, "consumePurchase: $productId")
        retryConsumeTimes = 0
        val queryPurchasesParams = QueryPurchasesParams.newBuilder().setProductType("inapp").build()
        billingClient!!.queryPurchasesAsync(queryPurchasesParams) { billingResult, list ->
            var pc: Purchase? = null
            if (billingResult.responseCode == 0) {
                for (purchase in list) {
                    if (purchase.products.contains(productId)) {
                        pc = purchase
                    }
                }
            }
            if (pc == null) {
                return@queryPurchasesAsync
            }
            try {
                val consumeParams = ConsumeParams.newBuilder().setPurchaseToken(pc.purchaseToken).build()
                billingClient!!.consumeAsync(consumeParams) { billingResult1, _ ->
                    if (billingResult1.responseCode == 0) {
                        AppLogger.e(TAG, "onConsumeResponse: OK")
                        retryConsumeTimes = 0
                        updatePurchaseStatus()
                    } else {
                        AppLogger.e(TAG, "consumePurchase: error $billingResult1")
                        if (retryConsumeTimes >= 1) {
                            retryConsumeTimes = 0
                        } else {
                            retryConsumeTimes++
                            consumePurchase(productId)
                        }
                    }
                }
            } catch (e: Exception) {
                AppLogger.e(TAG, "consumePurchase: error " + e.message)
            }
        }
    }

    private fun getListInAppId(): List<String> = ArrayList(listINAPIdStr)

    private fun getListSubId(): List<String> = ArrayList(listSubscriptionIdStr)

    private fun handlePurchase(purchase: Purchase) {
        val priceMicros = getPriceWithoutCurrency(idPurchaseCurrent, typeIap).toLong()
        val price = priceMicros / 1000000.0
        val currency = getCurrency(idPurchaseCurrent, typeIap)
        if (typeIap == 2) {
            AzLogEventManager.onTrackRevenuePurchase(
                price.toFloat(), currency, idPurchaseCurrent, typeIap,
                purchase.purchaseToken, purchase.orderId ?: "", purchase.signature, priceMicros
            )
        } else {
            AzLogEventManager.onTrackRevenuePurchase(
                price.toFloat(), currency, idPurchaseCurrent, typeIap, purchase.purchaseToken
            )
        }
        val currentItem = findPurchaseItem(idPurchaseCurrent)
        val isConsumable = currentItem != null && currentItem.isConsumable
        if (!isConsumable) {
            isPurchase = true
        }
        purchaseListener?.onProductPurchased(purchase.orderId, purchase.originalJson)
        if (isConsumable) {
            val consumeParams = ConsumeParams.newBuilder().setPurchaseToken(purchase.purchaseToken).build()
            billingClient!!.consumeAsync(consumeParams) { billingResult, _ ->
                AppLogger.d(TAG, "onConsumeResponse: " + billingResult.debugMessage)
            }
        } else if (purchase.purchaseState == 1) {
            val acknowledgePurchaseParams = AcknowledgePurchaseParams.newBuilder().setPurchaseToken(purchase.purchaseToken).build()
            if (!purchase.isAcknowledged) {
                billingClient!!.acknowledgePurchase(acknowledgePurchaseParams) { billingResult2 ->
                    AppLogger.d(TAG, "onAcknowledgePurchaseResponse: " + billingResult2.debugMessage)
                    if (billingResult2.responseCode == 0) {
                        FirebaseAnalyticsUtil.logConfirmPurchaseGoogle(purchase.orderId, idPurchaseCurrent, purchase.purchaseToken)
                    }
                }
            }
        }
    }

    private fun findPurchaseItem(productId: String): PurchaseItem? {
        val items = purchaseItems ?: return null
        for (item in items) {
            if (item.itemId == productId) {
                return item
            }
        }
        return null
    }

    fun getPrice(productId: String): String {
        val skuDetails = skuDetailsINAPMap[productId] ?: return ""
        AppLogger.e(TAG, "getPrice: " + skuDetails.oneTimePurchaseOfferDetails!!.formattedPrice)
        return skuDetails.oneTimePurchaseOfferDetails!!.formattedPrice
    }

    fun getName(productId: String, typeIap: Int): String {
        val productDetails = if (typeIap == 2) skuDetailsSubsMap[productId] else skuDetailsINAPMap[productId]
        return productDetails?.name ?: ""
    }

    fun getPeriod(productId: String): String {
        return try {
            val productDetails = skuDetailsSubsMap[productId]
            val offerDetails = productDetails?.subscriptionOfferDetails
            if (productDetails != null && offerDetails != null) {
                val pricingPhase = offerDetails[offerDetails.size - 1].pricingPhases.pricingPhaseList[0]
                pricingPhase.billingPeriod
            } else {
                ""
            }
        } catch (e: Exception) {
            e.printStackTrace()
            ""
        }
    }

    fun getTrialPeriod(productId: String): String {
        return try {
            val productDetails = skuDetailsSubsMap[productId] ?: return ""
            val offerDetails = productDetails.subscriptionOfferDetails
            if (offerDetails != null) {
                for (offerDetail in offerDetails) {
                    for (pricingPhase in offerDetail.pricingPhases.pricingPhaseList) {
                        if (pricingPhase.priceAmountMicros == 0L && pricingPhase.billingCycleCount == 1) {
                            return pricingPhase.billingPeriod
                        }
                    }
                }
            }
            ""
        } catch (e: Exception) {
            e.printStackTrace()
            ""
        }
    }

    private fun findIntroPricingPhase(productId: String): ProductDetails.PricingPhase? {
        val productDetails = skuDetailsSubsMap[productId] ?: return null
        val offerDetails = productDetails.subscriptionOfferDetails
        if (offerDetails == null || offerDetails.isEmpty()) {
            return null
        }
        val selectedOffer = getSubscriptionOfferDetails(productId, offerDetails)
        for (phase in selectedOffer.pricingPhases.pricingPhaseList) {
            val mode = phase.recurrenceMode
            if (phase.priceAmountMicros > 0 && (mode == 2 || mode == 3)) {
                return phase
            }
        }
        return null
    }

    fun hasIntroductoryPrice(productId: String): Boolean = findIntroPricingPhase(productId) != null

    fun getIntroPriceWithoutCurrency(productId: String): Double {
        val phase = findIntroPricingPhase(productId)
        return if (phase != null) phase.priceAmountMicros / 1000000.0 else 0.0
    }

    fun getIntroCurrency(productId: String): String {
        val phase = findIntroPricingPhase(productId)
        return phase?.priceCurrencyCode ?: ""
    }

    fun getIntroPeriod(productId: String): String {
        val phase = findIntroPricingPhase(productId)
        return phase?.billingPeriod ?: ""
    }

    fun getIntroCycleCount(productId: String): Int {
        val phase = findIntroPricingPhase(productId)
        return phase?.billingCycleCount ?: 0
    }

    fun getPaywallInfo(productId: String, type: Int): PaywallInfo {
        if (type == 2) {
            val productDetails = skuDetailsSubsMap[productId]
            if (productDetails == null) {
                AppLogger.e(TAG, "getPaywallInfo: subscription not loaded yet: $productId")
                return PaywallInfo.getDefault()
            }
            val allOffers = productDetails.subscriptionOfferDetails
            if (allOffers == null || allOffers.isEmpty()) {
                AppLogger.e(TAG, "getPaywallInfo: no offers for subscription: $productId")
                return PaywallInfo.getDefault()
            }
            val selectedOffer = getSubscriptionOfferDetails(productId, allOffers)
            var trialPhase: ProductDetails.PricingPhase? = null
            var introPhase: ProductDetails.PricingPhase? = null
            var basePhase: ProductDetails.PricingPhase? = null
            for (phase in selectedOffer.pricingPhases.pricingPhaseList) {
                val mode = phase.recurrenceMode
                if (mode == 1) {
                    basePhase = phase
                } else if (phase.priceAmountMicros == 0L) {
                    trialPhase = phase
                } else {
                    introPhase = phase
                }
            }
            if (basePhase == null) {
                AppLogger.e(TAG, "getPaywallInfo: no INFINITE_RECURRING base phase found for $productId")
                return PaywallInfo.getDefault()
            }
            val currency = basePhase.priceCurrencyCode
            val discountPrice = if (introPhase != null) introPhase.priceAmountMicros / 1000000.0 else null
            val discountPriceWithFormatedCurrency =
                if (discountPrice != null) formatCurrency(discountPrice, introPhase!!.priceCurrencyCode) else null
            val originalPrice = basePhase.priceAmountMicros / 1000000.0
            val originalPriceWithFormatedCurrency = formatCurrency(originalPrice, currency)
            return PaywallInfo(
                !(trialPhase == null && introPhase == null),
                productDetails.title,
                productDetails.description,
                trialPhase?.billingPeriod,
                introPhase?.billingPeriod,
                discountPrice,
                discountPriceWithFormatedCurrency,
                originalPrice,
                originalPriceWithFormatedCurrency,
                basePhase.priceCurrencyCode,
                productDetails.name
            )
        }
        val productDetails2 = skuDetailsINAPMap[productId]
        if (productDetails2 == null) {
            AppLogger.e(TAG, "getPaywallInfo: IAP product not loaded yet: $productId")
            return PaywallInfo.getDefault()
        }
        val offer = productDetails2.oneTimePurchaseOfferDetails
        if (offer == null) {
            AppLogger.e(TAG, "getPaywallInfo: no one-time purchase offer for: $productId")
            return PaywallInfo.getDefault()
        }
        val originalPrice2 = offer.priceAmountMicros / 1000000.0
        return PaywallInfo(
            false,
            productDetails2.title,
            productDetails2.description,
            null, null, null, null,
            originalPrice2,
            formatCurrency(originalPrice2, offer.priceCurrencyCode),
            offer.priceCurrencyCode,
            productDetails2.name
        )
    }

    private fun getSubscriptionOfferDetails(
        productId: String,
        allOffers: List<ProductDetails.SubscriptionOfferDetails>
    ): ProductDetails.SubscriptionOfferDetails {
        var targetOfferId: String? = null
        purchaseItems?.let {
            for (item in it) {
                if (item.itemId == productId) {
                    targetOfferId = item.getOfferId()
                    break
                }
            }
        }
        var selectedOffer: ProductDetails.SubscriptionOfferDetails? = null
        if (!targetOfferId.isNullOrEmpty()) {
            for (offer in allOffers) {
                if (targetOfferId == offer.offerId) {
                    selectedOffer = offer
                    break
                }
            }
        }
        if (selectedOffer == null) {
            selectedOffer = allOffers[allOffers.size - 1]
        }
        return selectedOffer
    }

    fun getPriceSub(productId: String): String {
        val skuDetails = skuDetailsSubsMap[productId] ?: return ""
        val subsDetail = skuDetails.subscriptionOfferDetails!!
        val pricingPhaseList = subsDetail[subsDetail.size - 1].pricingPhases.pricingPhaseList
        AppLogger.e(TAG, "getPriceSub: " + pricingPhaseList[pricingPhaseList.size - 1].formattedPrice)
        return pricingPhaseList[pricingPhaseList.size - 1].formattedPrice
    }

    fun getPricePricingPhaseList(productId: String): List<ProductDetails.PricingPhase>? {
        val skuDetails = skuDetailsSubsMap[productId] ?: return null
        val subsDetail = skuDetails.subscriptionOfferDetails!!
        return subsDetail[subsDetail.size - 1].pricingPhases.pricingPhaseList
    }

    fun getIntroductorySubPrice(productId: String): String {
        val skuDetails = skuDetailsSubsMap[productId] ?: return ""
        if (skuDetails.oneTimePurchaseOfferDetails != null) {
            return skuDetails.oneTimePurchaseOfferDetails!!.formattedPrice
        }
        if (skuDetails.subscriptionOfferDetails != null) {
            val subsDetail = skuDetails.subscriptionOfferDetails!!
            val pricingPhaseList = subsDetail[subsDetail.size - 1].pricingPhases.pricingPhaseList
            return pricingPhaseList[pricingPhaseList.size - 1].formattedPrice
        }
        return ""
    }

    fun getCurrency(productId: String, typeIAP: Int): String {
        val skuDetails = (if (typeIAP == 1) skuDetailsINAPMap[productId] else skuDetailsSubsMap[productId]) ?: return ""
        if (typeIAP == 1) {
            return skuDetails.oneTimePurchaseOfferDetails!!.priceCurrencyCode
        }
        val subsDetail = skuDetails.subscriptionOfferDetails!!
        val pricingPhaseList = subsDetail[subsDetail.size - 1].pricingPhases.pricingPhaseList
        return pricingPhaseList[pricingPhaseList.size - 1].priceCurrencyCode
    }

    fun getPriceWithoutCurrency(productId: String, typeIAP: Int): Double {
        val skuDetails = (if (typeIAP == 1) skuDetailsINAPMap[productId] else skuDetailsSubsMap[productId]) ?: return 0.0
        if (typeIAP == 1) {
            return skuDetails.oneTimePurchaseOfferDetails!!.priceAmountMicros.toDouble()
        }
        val subsDetail = skuDetails.subscriptionOfferDetails!!
        val pricingPhaseList = subsDetail[subsDetail.size - 1].pricingPhases.pricingPhaseList
        return pricingPhaseList[pricingPhaseList.size - 1].priceAmountMicros.toDouble()
    }

    fun getPriceWithCurrency(productId: String, typeIAP: Int): String {
        return try {
            val price = getInstance().getPriceWithoutCurrency(productId, typeIAP) / 1000000.0
            formatCurrency(price, getCurrency(productId, typeIAP))
        } catch (e: Exception) {
            ""
        }
    }

    fun getPriceWithCurrency(productId: String, typeIAP: Int, sale: Double): String {
        return try {
            val price = getInstance().getPriceWithoutCurrency(productId, typeIAP) / 1000000.0
            val priceOrigin = price / sale
            formatCurrency(priceOrigin, getCurrency(productId, typeIAP))
        } catch (e: Exception) {
            ""
        }
    }

    private fun formatCurrency(price: Double, currency: String?): String {
        if (currency.isNullOrEmpty()) {
            return ""
        }
        val format = NumberFormat.getCurrencyInstance()
        format.maximumFractionDigits = 0
        format.currency = Currency.getInstance(currency)
        return format.format(price)
    }

    @Deprecated("")
    private fun listIdToListProduct(listId: List<String>, styleBilling: String): ArrayList<QueryProductDetailsParams.Product> {
        val listProduct = ArrayList<QueryProductDetailsParams.Product>()
        for (id in listId) {
            val product = QueryProductDetailsParams.Product.newBuilder().setProductId(id).setProductType(styleBilling).build()
            listProduct.add(product)
        }
        return listProduct
    }

    private fun syncPurchaseItemsToListProduct(purchaseItems: List<PurchaseItem>) {
        val listInAppProduct = ArrayList<QueryProductDetailsParams.Product>()
        val listSubsProduct = ArrayList<QueryProductDetailsParams.Product>()
        listINAPIdStr.clear()
        listSubscriptionIdStr.clear()
        for (item in purchaseItems) {
            if (item.type == 1) {
                val product = QueryProductDetailsParams.Product.newBuilder()
                    .setProductId(item.itemId!!).setProductType("inapp").build()
                listInAppProduct.add(product)
                listINAPIdStr.add(item.itemId!!)
            } else {
                val product2 = QueryProductDetailsParams.Product.newBuilder()
                    .setProductId(item.itemId!!).setProductType("subs").build()
                listSubsProduct.add(product2)
                listSubscriptionIdStr.add(item.itemId!!)
            }
        }
        listINAPId = listInAppProduct
        AppLogger.d(TAG, "syncPurchaseItemsToListProduct: listINAPId " + listINAPId!!.size)
        listSubscriptionId = listSubsProduct
        AppLogger.d(TAG, "syncPurchaseItemsToListProduct: listSubscriptionId " + listSubscriptionId!!.size)
    }

    companion object {
        private const val TAG = "PurchaseEG"
        const val PRODUCT_ID_TEST = "android.test.purchased"

        @SuppressLint("StaticFieldLeak")
        @Volatile
        private var instance: AppPurchase? = null

        @JvmStatic
        fun getInstance(): AppPurchase {
            if (instance == null) {
                synchronized(AppPurchase::class.java) {
                    if (instance == null) {
                        instance = AppPurchase()
                    }
                }
            }
            return instance!!
        }
    }
}
