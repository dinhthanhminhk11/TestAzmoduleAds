package com.ads.control.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.ads.control.R;
import com.facebook.shimmer.ShimmerFrameLayout;

/* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/databinding/LoadFbBannerBinding.class */
public final class LoadFbBannerBinding implements ViewBinding {

    @NonNull
    private final ShimmerFrameLayout rootView;

    @NonNull
    public final ShimmerFrameLayout shimmerContainerBanner;

    private LoadFbBannerBinding(@NonNull ShimmerFrameLayout rootView, @NonNull ShimmerFrameLayout shimmerContainerBanner) {
        this.rootView = rootView;
        this.shimmerContainerBanner = shimmerContainerBanner;
    }

    @NonNull
    /* renamed from: getRoot, reason: merged with bridge method [inline-methods] */
    public ShimmerFrameLayout m24getRoot() {
        return this.rootView;
    }

    @NonNull
    public static LoadFbBannerBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static LoadFbBannerBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View root = inflater.inflate(R.layout.load_fb_banner, parent, false);
        if (attachToParent) {
            parent.addView(root);
        }
        return bind(root);
    }

    @NonNull
    public static LoadFbBannerBinding bind(@NonNull View rootView) {
        if (rootView == null) {
            throw new NullPointerException("rootView");
        }
        ShimmerFrameLayout shimmerContainerBanner = (ShimmerFrameLayout) rootView;
        return new LoadFbBannerBinding((ShimmerFrameLayout) rootView, shimmerContainerBanner);
    }
}
