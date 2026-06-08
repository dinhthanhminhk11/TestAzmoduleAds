package com.ads.control.databinding;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.ads.control.R;
import com.facebook.shimmer.ShimmerFrameLayout;

/* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/databinding/LoadingNativeFreeSizeBinding.class */
public final class LoadingNativeFreeSizeBinding implements ViewBinding {

    @NonNull
    private final ShimmerFrameLayout rootView;

    @NonNull
    public final LinearLayout adChoicesContainerLoad;

    @NonNull
    public final Button button2;

    @NonNull
    public final View imageView2;

    @NonNull
    public final ImageView nativeAdIconLoad;

    @NonNull
    public final TextView nativeAdSponsoredLabelLoad;

    @NonNull
    public final TextView nativeAdTitle;

    @NonNull
    public final RelativeLayout relativeLayout;

    @NonNull
    public final RelativeLayout relativeLayout2;

    @NonNull
    public final ShimmerFrameLayout shimmerContainerNative;

    private LoadingNativeFreeSizeBinding(@NonNull ShimmerFrameLayout rootView, @NonNull LinearLayout adChoicesContainerLoad, @NonNull Button button2, @NonNull View imageView2, @NonNull ImageView nativeAdIconLoad, @NonNull TextView nativeAdSponsoredLabelLoad, @NonNull TextView nativeAdTitle, @NonNull RelativeLayout relativeLayout, @NonNull RelativeLayout relativeLayout2, @NonNull ShimmerFrameLayout shimmerContainerNative) {
        this.rootView = rootView;
        this.adChoicesContainerLoad = adChoicesContainerLoad;
        this.button2 = button2;
        this.imageView2 = imageView2;
        this.nativeAdIconLoad = nativeAdIconLoad;
        this.nativeAdSponsoredLabelLoad = nativeAdSponsoredLabelLoad;
        this.nativeAdTitle = nativeAdTitle;
        this.relativeLayout = relativeLayout;
        this.relativeLayout2 = relativeLayout2;
        this.shimmerContainerNative = shimmerContainerNative;
    }

    @NonNull
    /* renamed from: getRoot, reason: merged with bridge method [inline-methods] */
    public ShimmerFrameLayout m28getRoot() {
        return this.rootView;
    }

    @NonNull
    public static LoadingNativeFreeSizeBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static LoadingNativeFreeSizeBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View root = inflater.inflate(R.layout.loading_native_free_size, parent, false);
        if (attachToParent) {
            parent.addView(root);
        }
        return bind(root);
    }

    @NonNull
    public static LoadingNativeFreeSizeBinding bind(@NonNull View rootView) throws Resources.NotFoundException {
        int id = R.id.ad_choices_container_load;
        LinearLayout adChoicesContainerLoad = (LinearLayout) ViewBindings.findChildViewById(rootView, id);
        if (adChoicesContainerLoad != null) {
            id = R.id.button2;
            Button button2 = (Button) ViewBindings.findChildViewById(rootView, id);
            if (button2 != null) {
                id = R.id.imageView2;
                View imageView2 = ViewBindings.findChildViewById(rootView, id);
                if (imageView2 != null) {
                    id = R.id.native_ad_icon_load;
                    ImageView nativeAdIconLoad = (ImageView) ViewBindings.findChildViewById(rootView, id);
                    if (nativeAdIconLoad != null) {
                        id = R.id.native_ad_sponsored_label_load;
                        TextView nativeAdSponsoredLabelLoad = (TextView) ViewBindings.findChildViewById(rootView, id);
                        if (nativeAdSponsoredLabelLoad != null) {
                            id = R.id.native_ad_title;
                            TextView nativeAdTitle = (TextView) ViewBindings.findChildViewById(rootView, id);
                            if (nativeAdTitle != null) {
                                id = R.id.relativeLayout;
                                RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(rootView, id);
                                if (relativeLayout != null) {
                                    id = R.id.relativeLayout2;
                                    RelativeLayout relativeLayout2 = (RelativeLayout) ViewBindings.findChildViewById(rootView, id);
                                    if (relativeLayout2 != null) {
                                        ShimmerFrameLayout shimmerContainerNative = (ShimmerFrameLayout) rootView;
                                        return new LoadingNativeFreeSizeBinding((ShimmerFrameLayout) rootView, adChoicesContainerLoad, button2, imageView2, nativeAdIconLoad, nativeAdSponsoredLabelLoad, nativeAdTitle, relativeLayout, relativeLayout2, shimmerContainerNative);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        String missingId = rootView.getResources().getResourceName(id);
        throw new NullPointerException("Missing required view with ID: ".concat(missingId));
    }
}
