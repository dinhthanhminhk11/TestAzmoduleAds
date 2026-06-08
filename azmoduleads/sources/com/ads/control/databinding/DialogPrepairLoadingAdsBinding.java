package com.ads.control.databinding;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.ads.control.R;

/* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/databinding/DialogPrepairLoadingAdsBinding.class */
public final class DialogPrepairLoadingAdsBinding implements ViewBinding {

    @NonNull
    private final RelativeLayout rootView;

    @NonNull
    public final TextView loadingDialogTv;

    @NonNull
    public final ProgressBar progressBar;

    private DialogPrepairLoadingAdsBinding(@NonNull RelativeLayout rootView, @NonNull TextView loadingDialogTv, @NonNull ProgressBar progressBar) {
        this.rootView = rootView;
        this.loadingDialogTv = loadingDialogTv;
        this.progressBar = progressBar;
    }

    @NonNull
    /* renamed from: getRoot, reason: merged with bridge method [inline-methods] */
    public RelativeLayout m15getRoot() {
        return this.rootView;
    }

    @NonNull
    public static DialogPrepairLoadingAdsBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static DialogPrepairLoadingAdsBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View root = inflater.inflate(R.layout.dialog_prepair_loading_ads, parent, false);
        if (attachToParent) {
            parent.addView(root);
        }
        return bind(root);
    }

    @NonNull
    public static DialogPrepairLoadingAdsBinding bind(@NonNull View rootView) throws Resources.NotFoundException {
        int id = R.id.loading_dialog_tv;
        TextView loadingDialogTv = (TextView) ViewBindings.findChildViewById(rootView, id);
        if (loadingDialogTv != null) {
            id = R.id.progressBar;
            ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(rootView, id);
            if (progressBar != null) {
                return new DialogPrepairLoadingAdsBinding((RelativeLayout) rootView, loadingDialogTv, progressBar);
            }
        }
        String missingId = rootView.getResources().getResourceName(id);
        throw new NullPointerException("Missing required view with ID: ".concat(missingId));
    }
}
