package com.ads.control.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.ads.control.R;

/* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/databinding/DialogResumeLoadingBinding.class */
public final class DialogResumeLoadingBinding implements ViewBinding {

    @NonNull
    private final LinearLayout rootView;

    private DialogResumeLoadingBinding(@NonNull LinearLayout rootView) {
        this.rootView = rootView;
    }

    @NonNull
    /* renamed from: getRoot, reason: merged with bridge method [inline-methods] */
    public LinearLayout m16getRoot() {
        return this.rootView;
    }

    @NonNull
    public static DialogResumeLoadingBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static DialogResumeLoadingBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View root = inflater.inflate(R.layout.dialog_resume_loading, parent, false);
        if (attachToParent) {
            parent.addView(root);
        }
        return bind(root);
    }

    @NonNull
    public static DialogResumeLoadingBinding bind(@NonNull View rootView) {
        if (rootView == null) {
            throw new NullPointerException("rootView");
        }
        return new DialogResumeLoadingBinding((LinearLayout) rootView);
    }
}
