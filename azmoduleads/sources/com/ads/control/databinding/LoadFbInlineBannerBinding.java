package com.ads.control.databinding;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.ads.control.R;
import com.facebook.shimmer.ShimmerFrameLayout;

/* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/databinding/LoadFbInlineBannerBinding.class */
public final class LoadFbInlineBannerBinding implements ViewBinding {

    @NonNull
    private final ShimmerFrameLayout rootView;

    @NonNull
    public final LinearLayout line1;

    @NonNull
    public final ShimmerFrameLayout shimmerContainerBanner;

    @NonNull
    public final TextView textView;

    private LoadFbInlineBannerBinding(@NonNull ShimmerFrameLayout rootView, @NonNull LinearLayout line1, @NonNull ShimmerFrameLayout shimmerContainerBanner, @NonNull TextView textView) {
        this.rootView = rootView;
        this.line1 = line1;
        this.shimmerContainerBanner = shimmerContainerBanner;
        this.textView = textView;
    }

    @NonNull
    /* renamed from: getRoot, reason: merged with bridge method [inline-methods] */
    public ShimmerFrameLayout m25getRoot() {
        return this.rootView;
    }

    @NonNull
    public static LoadFbInlineBannerBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static LoadFbInlineBannerBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View root = inflater.inflate(R.layout.load_fb_inline_banner, parent, false);
        if (attachToParent) {
            parent.addView(root);
        }
        return bind(root);
    }

    @NonNull
    public static LoadFbInlineBannerBinding bind(@NonNull View rootView) throws Resources.NotFoundException {
        int id = R.id.line1;
        LinearLayout line1 = (LinearLayout) ViewBindings.findChildViewById(rootView, id);
        if (line1 != null) {
            ShimmerFrameLayout shimmerContainerBanner = (ShimmerFrameLayout) rootView;
            id = R.id.textView;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, id);
            if (textView != null) {
                return new LoadFbInlineBannerBinding((ShimmerFrameLayout) rootView, line1, shimmerContainerBanner, textView);
            }
        }
        String missingId = rootView.getResources().getResourceName(id);
        throw new NullPointerException("Missing required view with ID: ".concat(missingId));
    }
}
