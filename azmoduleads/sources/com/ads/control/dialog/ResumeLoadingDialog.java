package com.ads.control.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import com.ads.control.R;

/* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/dialog/ResumeLoadingDialog.class */
public class ResumeLoadingDialog extends Dialog {
    public ResumeLoadingDialog(Context context) {
        super(context, R.style.AppTheme);
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.dialog_resume_loading);
    }
}
