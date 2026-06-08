package com.ads.control.databinding;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.ads.control.R;
import com.facebook.shimmer.ShimmerFrameLayout;

/* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/databinding/LoadingNativeMediumBinding.class */
public final class LoadingNativeMediumBinding implements ViewBinding {

    @NonNull
    private final ShimmerFrameLayout rootView;

    @NonNull
    public final LinearLayout adChoicesContainerLoad;

    @NonNull
    public final ImageView nativeAdIconLoad;

    @NonNull
    public final TextView nativeAdSponsoredLabelLoad;

    @NonNull
    public final TextView nativeAdTitle;

    @NonNull
    public final ShimmerFrameLayout shimmerContainerNative;

    private LoadingNativeMediumBinding(@NonNull ShimmerFrameLayout rootView, @NonNull LinearLayout adChoicesContainerLoad, @NonNull ImageView nativeAdIconLoad, @NonNull TextView nativeAdSponsoredLabelLoad, @NonNull TextView nativeAdTitle, @NonNull ShimmerFrameLayout shimmerContainerNative) {
        this.rootView = rootView;
        this.adChoicesContainerLoad = adChoicesContainerLoad;
        this.nativeAdIconLoad = nativeAdIconLoad;
        this.nativeAdSponsoredLabelLoad = nativeAdSponsoredLabelLoad;
        this.nativeAdTitle = nativeAdTitle;
        this.shimmerContainerNative = shimmerContainerNative;
    }

    @NonNull
    /* renamed from: getRoot, reason: merged with bridge method [inline-methods] */
    public ShimmerFrameLayout m29getRoot() {
        return this.rootView;
    }

    @NonNull
    public static LoadingNativeMediumBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static LoadingNativeMediumBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View root = inflater.inflate(R.layout.loading_native_medium, parent, false);
        if (attachToParent) {
            parent.addView(root);
        }
        return bind(root);
    }

    @NonNull
    public static LoadingNativeMediumBinding bind(@NonNull View rootView) throws Resources.NotFoundException {
        int id = R.id.ad_choices_container_load;
        LinearLayout adChoicesContainerLoad = (LinearLayout) ViewBindings.findChildViewById(rootView, id);
        if (adChoicesContainerLoad != null) {
            id = R.id.native_ad_icon_load;
            ImageView nativeAdIconLoad = (ImageView) ViewBindings.findChildViewById(rootView, id);
            if (nativeAdIconLoad != null) {
                id = R.id.native_ad_sponsored_label_load;
                TextView nativeAdSponsoredLabelLoad = (TextView) ViewBindings.findChildViewById(rootView, id);
                if (nativeAdSponsoredLabelLoad != null) {
                    id = R.id.native_ad_title;
                    TextView nativeAdTitle = (TextView) ViewBindings.findChildViewById(rootView, id);
                    if (nativeAdTitle != null) {
                        ShimmerFrameLayout shimmerContainerNative = (ShimmerFrameLayout) rootView;
                        return new LoadingNativeMediumBinding((ShimmerFrameLayout) rootView, adChoicesContainerLoad, nativeAdIconLoad, nativeAdSponsoredLabelLoad, nativeAdTitle, shimmerContainerNative);
                    }
                }
            }
        }
        String missingId = rootView.getResources().getResourceName(id);
        throw new NullPointerException("Missing required view with ID: ".concat(missingId));
    }
}
