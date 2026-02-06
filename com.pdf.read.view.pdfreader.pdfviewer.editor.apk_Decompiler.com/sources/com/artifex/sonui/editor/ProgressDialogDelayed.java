package com.artifex.sonui.editor;

import android.app.ProgressDialog;
import android.content.Context;
import android.os.Handler;

public class ProgressDialogDelayed extends ProgressDialog {
    /* access modifiers changed from: private */
    public boolean a = false;

    /* renamed from: b  reason: collision with root package name */
    private int f3869b;

    public ProgressDialogDelayed(Context context, int i) {
        super(context, R.style.sodk_editor_alert_dialog_style);
        this.f3869b = i;
    }

    public void dismiss() {
        if (super.isShowing()) {
            super.dismiss();
        }
        this.a = true;
    }

    public void show() {
        new Handler().postDelayed(new Runnable() {
            public void run() {
                if (!ProgressDialogDelayed.this.a) {
                    ProgressDialogDelayed.super.show();
                }
            }
        }, (long) this.f3869b);
    }
}
