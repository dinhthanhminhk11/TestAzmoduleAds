package com.ads.control.billing;

import androidx.annotation.NonNull;

/* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/billing/PurchaseItem.class */
public class PurchaseItem {
    private String itemId;

    @Deprecated
    private String trialId;
    private String offerId;
    private int type;
    private boolean isConsumable;

    public PurchaseItem(String itemId, int type) {
        this.isConsumable = false;
        this.itemId = itemId;
        this.type = type;
    }

    @Deprecated
    public PurchaseItem(String itemId, String trialId, int type) {
        this.isConsumable = false;
        this.itemId = itemId;
        this.trialId = trialId;
        this.offerId = trialId;
        this.type = type;
    }

    public PurchaseItem(String itemId, String offerId, int type, boolean ignored) {
        this.isConsumable = false;
        this.itemId = itemId;
        this.offerId = offerId;
        this.type = type;
    }

    public PurchaseItem(String itemId, int type, boolean isConsumable) {
        this.isConsumable = false;
        this.itemId = itemId;
        this.type = type;
        this.isConsumable = isConsumable;
    }

    public String getItemId() {
        return this.itemId;
    }

    public void setItemId(String itemId) {
        this.itemId = itemId;
    }

    @Deprecated
    public String getTrialId() {
        return this.trialId;
    }

    @Deprecated
    public void setTrialId(String trialId) {
        this.trialId = trialId;
        this.offerId = trialId;
    }

    public String getOfferId() {
        return this.offerId != null ? this.offerId : this.trialId;
    }

    public void setOfferId(String offerId) {
        this.offerId = offerId;
    }

    public int getType() {
        return this.type;
    }

    public void setType(int type) {
        this.type = type;
    }

    public boolean isConsumable() {
        return this.isConsumable;
    }

    public void setConsumable(boolean consumable) {
        this.isConsumable = consumable;
    }

    @NonNull
    public String toString() {
        return "PurchaseItem{itemId='" + this.itemId + "', trialId='" + this.trialId + "', offerId='" + this.offerId + "', type=" + this.type + ", isConsumable=" + this.isConsumable + '}';
    }
}
