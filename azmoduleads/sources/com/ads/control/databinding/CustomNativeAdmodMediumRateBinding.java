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

/* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/databinding/CustomNativeAdmodMediumRateBinding.class */
public final class CustomNativeAdmodMediumRateBinding implements ViewBinding {

    @NonNull
    private final NativeAdView rootView;

    @NonNull
    public final TextView adAdvertiser;

    @NonNull
    public final ImageView adAppIcon;

    @NonNull
    public final TextView adBody;

    @NonNull
    public final Button adCallToAction;

    @NonNull
    public final TextView adHeadline;

    @NonNull
    public final TextView adPrice;

    @NonNull
    public final LinearLayout linearLayout3;

    @NonNull
    public final TextView textView3;

    private CustomNativeAdmodMediumRateBinding(@NonNull NativeAdView rootView, @NonNull TextView adAdvertiser, @NonNull ImageView adAppIcon, @NonNull TextView adBody, @NonNull Button adCallToAction, @NonNull TextView adHeadline, @NonNull TextView adPrice, @NonNull LinearLayout linearLayout3, @NonNull TextView textView3) {
        this.rootView = rootView;
        this.adAdvertiser = adAdvertiser;
        this.adAppIcon = adAppIcon;
        this.adBody = adBody;
        this.adCallToAction = adCallToAction;
        this.adHeadline = adHeadline;
        this.adPrice = adPrice;
        this.linearLayout3 = linearLayout3;
        this.textView3 = textView3;
    }

    @NonNull
    /* renamed from: getRoot, reason: merged with bridge method [inline-methods] */
    public NativeAdView m13getRoot() {
        return this.rootView;
    }

    @NonNull
    public static CustomNativeAdmodMediumRateBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static CustomNativeAdmodMediumRateBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View root = inflater.inflate(R.layout.custom_native_admod_medium_rate, parent, false);
        if (attachToParent) {
            parent.addView(root);
        }
        return bind(root);
    }

    @NonNull
    public static CustomNativeAdmodMediumRateBinding bind(@NonNull View rootView) throws Resources.NotFoundException {
        int id = R.id.ad_advertiser;
        TextView adAdvertiser = (TextView) ViewBindings.findChildViewById(rootView, id);
        if (adAdvertiser != null) {
            id = R.id.ad_app_icon;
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
                            id = R.id.ad_price;
                            TextView adPrice = (TextView) ViewBindings.findChildViewById(rootView, id);
                            if (adPrice != null) {
                                id = R.id.linearLayout3;
                                LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(rootView, id);
                                if (linearLayout3 != null) {
                                    id = R.id.textView3;
                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, id);
                                    if (textView3 != null) {
                                        return new CustomNativeAdmodMediumRateBinding((NativeAdView) rootView, adAdvertiser, adAppIcon, adBody, adCallToAction, adHeadline, adPrice, linearLayout3, textView3);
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
