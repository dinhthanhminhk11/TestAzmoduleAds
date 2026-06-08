package com.ads.control.ads.bannerAds;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ads.control.R;
import com.ads.control.admob.Admob;
import com.ads.control.ads.AzAdCallback;
import com.ads.control.ads.AzAds;
import com.ads.control.funtion.AdCallback;

/* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/ads/bannerAds/AzBannerAdView.class */
public class AzBannerAdView extends RelativeLayout {
    private String TAG;

    public AzBannerAdView(@NonNull Context context) {
        super(context);
        this.TAG = "AzBannerAdView";
        init();
    }

    public AzBannerAdView(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        this.TAG = "AzBannerAdView";
        init(attrs);
    }

    public AzBannerAdView(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.TAG = "AzBannerAdView";
        init(attrs);
    }

    public AzBannerAdView(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        this.TAG = "AzBannerAdView";
        init(attrs);
    }

    private void init(AttributeSet attrs) {
        init();
    }

    private void init() {
        inflate(getContext(), R.layout.layout_banner_control, this);
    }

    public void loadBanner(Activity activity, String idBanner) {
        loadBanner(activity, idBanner, new AzAdCallback());
    }

    public void loadBanner(Activity activity, String idBanner, AzAdCallback azAdCallback) {
        AzAds.getInstance().loadBanner(activity, idBanner, azAdCallback);
    }

    public void loadInlineBanner(Activity activity, String idBanner) {
        Admob.getInstance().loadInlineBanner(activity, idBanner);
    }

    public void loadInlineBanner(Activity activity, String idBanner, AdCallback adCallback) {
        Admob.getInstance().loadInlineBanner(activity, idBanner, adCallback);
    }

    public void loadBannerFragment(Activity activity, String idBanner) {
        AzAds.getInstance().loadBannerFragment(activity, idBanner, getRootView());
    }

    public void loadBannerFragment(Activity activity, String idBanner, AdCallback adCallback) {
        AzAds.getInstance().loadBannerFragment(activity, idBanner, getRootView(), adCallback);
    }

    public void loadInlineBannerFragment(Activity activity, String idBanner) {
        Admob.getInstance().loadInlineBannerFragment(activity, idBanner, getRootView());
    }

    public void loadInlineBannerFragment(Activity activity, String idBanner, AdCallback adCallback) {
        Admob.getInstance().loadInlineBannerFragment(activity, idBanner, getRootView(), adCallback);
    }
}
