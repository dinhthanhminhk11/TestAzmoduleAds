package com.ads.control.databinding;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.ads.control.R;

/* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/databinding/LayoutNativeMediumBinding.class */
public final class LayoutNativeMediumBinding implements ViewBinding {

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final FrameLayout flAdplaceholder;

    private LayoutNativeMediumBinding(@NonNull LinearLayout rootView, @NonNull FrameLayout flAdplaceholder) {
        this.rootView = rootView;
        this.flAdplaceholder = flAdplaceholder;
    }

    @NonNull
    /* renamed from: getRoot, reason: merged with bridge method [inline-methods] */
    public LinearLayout m22getRoot() {
        return this.rootView;
    }

    @NonNull
    public static LayoutNativeMediumBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static LayoutNativeMediumBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View root = inflater.inflate(R.layout.layout_native_medium, parent, false);
        if (attachToParent) {
            parent.addView(root);
        }
        return bind(root);
    }

    @NonNull
    public static LayoutNativeMediumBinding bind(@NonNull View rootView) throws Resources.NotFoundException {
        int id = R.id.fl_adplaceholder;
        FrameLayout flAdplaceholder = (FrameLayout) ViewBindings.findChildViewById(rootView, id);
        if (flAdplaceholder != null) {
            return new LayoutNativeMediumBinding((LinearLayout) rootView, flAdplaceholder);
        }
        String missingId = rootView.getResources().getResourceName(id);
        throw new NullPointerException("Missing required view with ID: ".concat(missingId));
    }
}
