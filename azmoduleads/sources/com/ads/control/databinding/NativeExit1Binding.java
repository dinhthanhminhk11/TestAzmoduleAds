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
import com.google.android.gms.ads.nativead.MediaView;
import com.google.android.gms.ads.nativead.NativeAdView;

/* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/databinding/NativeExit1Binding.class */
public final class NativeExit1Binding implements ViewBinding {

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
    public final MediaView adMedia;

    @NonNull
    public final RelativeLayout adUnitContent;

    @NonNull
    public final LinearLayout linearLayout;

    @NonNull
    public final TextView textAd;

    private NativeExit1Binding(@NonNull NativeAdView rootView, @NonNull ImageView adAppIcon, @NonNull TextView adBody, @NonNull Button adCallToAction, @NonNull TextView adHeadline, @NonNull MediaView adMedia, @NonNull RelativeLayout adUnitContent, @NonNull LinearLayout linearLayout, @NonNull TextView textAd) {
        this.rootView = rootView;
        this.adAppIcon = adAppIcon;
        this.adBody = adBody;
        this.adCallToAction = adCallToAction;
        this.adHeadline = adHeadline;
        this.adMedia = adMedia;
        this.adUnitContent = adUnitContent;
        this.linearLayout = linearLayout;
        this.textAd = textAd;
    }

    @NonNull
    /* renamed from: getRoot, reason: merged with bridge method [inline-methods] */
    public NativeAdView m31getRoot() {
        return this.rootView;
    }

    @NonNull
    public static NativeExit1Binding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static NativeExit1Binding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View root = inflater.inflate(R.layout.native_exit1, parent, false);
        if (attachToParent) {
            parent.addView(root);
        }
        return bind(root);
    }

    @NonNull
    public static NativeExit1Binding bind(@NonNull View rootView) throws Resources.NotFoundException {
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
                        id = R.id.ad_media;
                        MediaView adMedia = ViewBindings.findChildViewById(rootView, id);
                        if (adMedia != null) {
                            id = R.id.ad_unit_content;
                            RelativeLayout adUnitContent = (RelativeLayout) ViewBindings.findChildViewById(rootView, id);
                            if (adUnitContent != null) {
                                id = R.id.linearLayout;
                                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, id);
                                if (linearLayout != null) {
                                    id = R.id.textAd;
                                    TextView textAd = (TextView) ViewBindings.findChildViewById(rootView, id);
                                    if (textAd != null) {
                                        return new NativeExit1Binding((NativeAdView) rootView, adAppIcon, adBody, adCallToAction, adHeadline, adMedia, adUnitContent, linearLayout, textAd);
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
