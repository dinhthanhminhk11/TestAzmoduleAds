package com.ads.control.ads.nativeAds;

import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ads.control.R;
import com.ads.control.ads.AzAdCallback;
import com.ads.control.ads.AzAds;
import com.ads.control.ads.wrapper.ApNativeAd;
import com.ads.control.util.AppLogger;
import com.facebook.shimmer.ShimmerFrameLayout;

/* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/ads/nativeAds/AzNativeAdView.class */
public class AzNativeAdView extends RelativeLayout {
    private int layoutCustomNativeAd;
    private ShimmerFrameLayout layoutLoading;
    private FrameLayout layoutPlaceHolder;
    private String TAG;

    public AzNativeAdView(@NonNull Context context) {
        super(context);
        this.layoutCustomNativeAd = 0;
        this.TAG = "AzNativeAdView";
        init();
    }

    public AzNativeAdView(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        this.layoutCustomNativeAd = 0;
        this.TAG = "AzNativeAdView";
        init(attrs);
    }

    public AzNativeAdView(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.layoutCustomNativeAd = 0;
        this.TAG = "AzNativeAdView";
        init(attrs);
    }

    public AzNativeAdView(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        this.layoutCustomNativeAd = 0;
        this.TAG = "AzNativeAdView";
        init(attrs);
    }

    private void init(AttributeSet attrs) {
        TypedArray typedArray = getContext().obtainStyledAttributes(attrs, R.styleable.AzNativeAdView, 0, 0);
        this.layoutCustomNativeAd = typedArray.getResourceId(R.styleable.AzNativeAdView_layoutCustomNativeAd, 0);
        int idLayoutLoading = typedArray.getResourceId(R.styleable.AzNativeAdView_layoutLoading, 0);
        if (idLayoutLoading != 0) {
            this.layoutLoading = LayoutInflater.from(getContext()).inflate(idLayoutLoading, (ViewGroup) null);
        }
        init();
    }

    private void init() {
        this.layoutPlaceHolder = new FrameLayout(getContext());
        addView(this.layoutPlaceHolder);
        if (this.layoutLoading != null) {
            addView(this.layoutLoading);
        }
    }

    public void setLayoutCustomNativeAd(int layoutCustomNativeAd) {
        this.layoutCustomNativeAd = layoutCustomNativeAd;
    }

    public void setLayoutLoading(int idLayoutLoading) {
        this.layoutLoading = LayoutInflater.from(getContext()).inflate(idLayoutLoading, (ViewGroup) null);
        addView(this.layoutLoading);
    }

    public void populateNativeAdView(Activity activity, ApNativeAd nativeAd) {
        if (this.layoutLoading == null) {
            AppLogger.INSTANCE.e(this.TAG, "populateNativeAdView error : layoutLoading not set");
        } else {
            AzAds.getInstance().populateNativeAdView(activity, nativeAd, this.layoutPlaceHolder, this.layoutLoading);
        }
    }

    public void loadNativeAd(Activity activity, String idAd) {
        loadNativeAd(activity, idAd, new AzAdCallback() { // from class: com.ads.control.ads.nativeAds.AzNativeAdView.1
        });
    }

    public void loadNativeAd(Activity activity, String idAd, AzAdCallback azAdCallback) {
        if (this.layoutLoading == null) {
            setLayoutLoading(R.layout.loading_native_medium);
        }
        if (this.layoutCustomNativeAd == 0) {
            this.layoutCustomNativeAd = R.layout.custom_native_admod_medium_rate;
            setLayoutCustomNativeAd(this.layoutCustomNativeAd);
        }
        AzAds.getInstance().loadNativeAd(activity, idAd, this.layoutCustomNativeAd, this.layoutPlaceHolder, this.layoutLoading, azAdCallback);
    }

    public void loadNativeAd(Activity activity, String idAd, int layoutCustomNativeAd, int idLayoutLoading) {
        setLayoutLoading(idLayoutLoading);
        setLayoutCustomNativeAd(layoutCustomNativeAd);
        loadNativeAd(activity, idAd);
    }

    public void loadNativeAd(Activity activity, String idAd, int layoutCustomNativeAd, int idLayoutLoading, AzAdCallback azAdCallback) {
        setLayoutLoading(idLayoutLoading);
        setLayoutCustomNativeAd(layoutCustomNativeAd);
        loadNativeAd(activity, idAd, azAdCallback);
    }
}
