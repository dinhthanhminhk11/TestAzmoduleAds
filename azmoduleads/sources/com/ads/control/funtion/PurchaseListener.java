package com.ads.control.funtion;

/* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/funtion/PurchaseListener.class */
public interface PurchaseListener {
    void onProductPurchased(String str, String str2);

    void displayErrorMessage(String str);

    void onUserCancelBilling();
}
