package com.ads.control.application;

import androidx.multidex.MultiDexApplication;
import com.ads.control.config.AzAdConfig;
import com.ads.control.event.FirebaseAnalyticsUtil;
import com.ads.control.util.AppUtil;
import com.ads.control.util.SharePreferenceUtils;
import java.util.ArrayList;
import java.util.List;

/* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/application/AdsMultiDexApplication.class */
public abstract class AdsMultiDexApplication extends MultiDexApplication {
    protected AzAdConfig azAdConfig;
    protected List<String> listTestDevice;

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate() {
        super.onCreate();
        this.listTestDevice = new ArrayList();
        this.azAdConfig = new AzAdConfig(this);
        if (SharePreferenceUtils.getInstallTime(this) == 0) {
            SharePreferenceUtils.setInstallTime(this);
        }
        FirebaseAnalyticsUtil.init(this);
        AppUtil.currentTotalRevenue001Ad = SharePreferenceUtils.getCurrentTotalRevenue001Ad(this);
    }
}
