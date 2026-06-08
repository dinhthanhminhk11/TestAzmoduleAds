package com.ads.control.model;

import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.google.gson.annotations.SerializedName;

@Keep
/* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/model/ConvertCurrencyResponseModel.class */
public class ConvertCurrencyResponseModel {

    @SerializedName("new_amount")
    private double newAmount;

    @SerializedName("new_currency")
    private String targetCurrency;

    @SerializedName("old_currency")
    private String sourceCurrency;

    @SerializedName("old_amount")
    private double oldAmount;

    public double getNewAmount() {
        return this.newAmount;
    }

    public void setNewAmount(double newAmount) {
        this.newAmount = newAmount;
    }

    public String getTargetCurrency() {
        return this.targetCurrency;
    }

    public void setTargetCurrency(String targetCurrency) {
        this.targetCurrency = targetCurrency;
    }

    public String getSourceCurrency() {
        return this.sourceCurrency;
    }

    public void setSourceCurrency(String sourceCurrency) {
        this.sourceCurrency = sourceCurrency;
    }

    public double getOldAmount() {
        return this.oldAmount;
    }

    public void setOldAmount(double oldAmount) {
        this.oldAmount = oldAmount;
    }

    @NonNull
    public String toString() {
        return "oldAmount: " + this.oldAmount + "" + this.sourceCurrency + " newAmount: " + this.newAmount + "" + this.targetCurrency;
    }
}
