package com.ads.control.databinding;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.ads.control.R;
import com.google.android.gms.ads.nativead.NativeAdView;

/* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/databinding/CustomNativeAdmobSmallBinding.class */
public final class CustomNativeAdmobSmallBinding implements ViewBinding {

    @NonNull
    private final NativeAdView rootView;

    @NonNull
    public final ImageView adAppIcon;

    @NonNull
    public final TextView adBody;

    @NonNull
    public final Button adCallToAction;

    @NonNull
    public final TextView adHeadline;

    @NonNull
    public final LinearLayout linearLayout2;

    private CustomNativeAdmobSmallBinding(@NonNull NativeAdView rootView, @NonNull ImageView adAppIcon, @NonNull TextView adBody, @NonNull Button adCallToAction, @NonNull TextView adHeadline, @NonNull LinearLayout linearLayout2) {
        this.rootView = rootView;
        this.adAppIcon = adAppIcon;
        this.adBody = adBody;
        this.adCallToAction = adCallToAction;
        this.adHeadline = adHeadline;
        this.linearLayout2 = linearLayout2;
    }

    @NonNull
    /* renamed from: getRoot, reason: merged with bridge method [inline-methods] */
    public NativeAdView m10getRoot() {
        return this.rootView;
    }

    @NonNull
    public static CustomNativeAdmobSmallBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static CustomNativeAdmobSmallBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View root = inflater.inflate(R.layout.custom_native_admob_small, parent, false);
        if (attachToParent) {
            parent.addView(root);
        }
        return bind(root);
    }

    @NonNull
    public static CustomNativeAdmobSmallBinding bind(@NonNull View rootView) throws Resources.NotFoundException {
        int id = R.id.ad_app_icon;
        ImageView adAppIcon = (ImageView) ViewBindings.findChildViewById(rootView, id);
        if (adAppIcon != null) {
            id = R.id.ad_body;
            TextView adBody = (TextView) ViewBindings.findChildViewById(rootView, id);
            if (adBody != null) {
                id = R.id.ad_call_to_action;
                Button adCallToAction = (Button) ViewBindings.findChildViewById(rootView, id);
                if (adCallToAction != null) {
                    id = R.id.ad_headline;
                    TextView adHeadline = (TextView) ViewBindings.findChildViewById(rootView, id);
                    if (adHeadline != null) {
                        id = R.id.linearLayout2;
                        LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, id);
                        if (linearLayout2 != null) {
                            return new CustomNativeAdmobSmallBinding((NativeAdView) rootView, adAppIcon, adBody, adCallToAction, adHeadline, linearLayout2);
                        }
                    }
                }
            }
        }
        String missingId = rootView.getResources().getResourceName(id);
        throw new NullPointerException("Missing required view with ID: ".concat(missingId));
    }
}
