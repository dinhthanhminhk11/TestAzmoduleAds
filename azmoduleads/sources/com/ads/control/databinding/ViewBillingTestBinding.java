package com.ads.control.databinding;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.ads.control.R;

/* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/databinding/ViewBillingTestBinding.class */
public final class ViewBillingTestBinding implements ViewBinding {

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final TextView textView4;

    @NonNull
    public final TextView txtContinuePurchase;

    @NonNull
    public final TextView txtDescription;

    @NonNull
    public final TextView txtId;

    @NonNull
    public final TextView txtPrice;

    @NonNull
    public final TextView txtTitle;

    private ViewBillingTestBinding(@NonNull ConstraintLayout rootView, @NonNull TextView textView4, @NonNull TextView txtContinuePurchase, @NonNull TextView txtDescription, @NonNull TextView txtId, @NonNull TextView txtPrice, @NonNull TextView txtTitle) {
        this.rootView = rootView;
        this.textView4 = textView4;
        this.txtContinuePurchase = txtContinuePurchase;
        this.txtDescription = txtDescription;
        this.txtId = txtId;
        this.txtPrice = txtPrice;
        this.txtTitle = txtTitle;
    }

    @NonNull
    /* renamed from: getRoot, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout m33getRoot() {
        return this.rootView;
    }

    @NonNull
    public static ViewBillingTestBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ViewBillingTestBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View root = inflater.inflate(R.layout.view_billing_test, parent, false);
        if (attachToParent) {
            parent.addView(root);
        }
        return bind(root);
    }

    @NonNull
    public static ViewBillingTestBinding bind(@NonNull View rootView) throws Resources.NotFoundException {
        int id = R.id.textView4;
        TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, id);
        if (textView4 != null) {
            id = R.id.txtContinuePurchase;
            TextView txtContinuePurchase = (TextView) ViewBindings.findChildViewById(rootView, id);
            if (txtContinuePurchase != null) {
                id = R.id.txtDescription;
                TextView txtDescription = (TextView) ViewBindings.findChildViewById(rootView, id);
                if (txtDescription != null) {
                    id = R.id.txtId;
                    TextView txtId = (TextView) ViewBindings.findChildViewById(rootView, id);
                    if (txtId != null) {
                        id = R.id.txtPrice;
                        TextView txtPrice = (TextView) ViewBindings.findChildViewById(rootView, id);
                        if (txtPrice != null) {
                            id = R.id.txtTitle;
                            TextView txtTitle = (TextView) ViewBindings.findChildViewById(rootView, id);
                            if (txtTitle != null) {
                                return new ViewBillingTestBinding((ConstraintLayout) rootView, textView4, txtContinuePurchase, txtDescription, txtId, txtPrice, txtTitle);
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
