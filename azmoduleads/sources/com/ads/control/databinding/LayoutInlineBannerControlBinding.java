package com.ads.control.databinding;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.ads.control.R;

/* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/databinding/LayoutInlineBannerControlBinding.class */
public final class LayoutInlineBannerControlBinding implements ViewBinding {

    @NonNull
    private final RelativeLayout rootView;

    @NonNull
    public final FrameLayout bannerContainer;

    @NonNull
    public final FrameLayout flShimemr;

    @NonNull
    public final RelativeLayout llAds;

    private LayoutInlineBannerControlBinding(@NonNull RelativeLayout rootView, @NonNull FrameLayout bannerContainer, @NonNull FrameLayout flShimemr, @NonNull RelativeLayout llAds) {
        this.rootView = rootView;
        this.bannerContainer = bannerContainer;
        this.flShimemr = flShimemr;
        this.llAds = llAds;
    }

    @NonNull
    /* renamed from: getRoot, reason: merged with bridge method [inline-methods] */
    public RelativeLayout m18getRoot() {
        return this.rootView;
    }

    @NonNull
    public static LayoutInlineBannerControlBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static LayoutInlineBannerControlBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View root = inflater.inflate(R.layout.layout_inline_banner_control, parent, false);
        if (attachToParent) {
            parent.addView(root);
        }
        return bind(root);
    }

    @NonNull
    public static LayoutInlineBannerControlBinding bind(@NonNull View rootView) throws Resources.NotFoundException {
        int id = R.id.banner_container;
        FrameLayout bannerContainer = (FrameLayout) ViewBindings.findChildViewById(rootView, id);
        if (bannerContainer != null) {
            id = R.id.fl_shimemr;
            FrameLayout flShimemr = (FrameLayout) ViewBindings.findChildViewById(rootView, id);
            if (flShimemr != null) {
                RelativeLayout llAds = (RelativeLayout) rootView;
                return new LayoutInlineBannerControlBinding((RelativeLayout) rootView, bannerContainer, flShimemr, llAds);
            }
        }
        String missingId = rootView.getResources().getResourceName(id);
        throw new NullPointerException("Missing required view with ID: ".concat(missingId));
    }
}
