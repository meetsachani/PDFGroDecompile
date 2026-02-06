package com.facebook.internal;

import android.content.DialogInterface;
import com.facebook.internal.WebDialog;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.facebook.internal.OooOOo  reason: case insensitive filesystem */
public final /* synthetic */ class C3569OooOOo implements DialogInterface.OnCancelListener {
    public final /* synthetic */ WebDialog o0000OO0;

    public /* synthetic */ C3569OooOOo(WebDialog webDialog) {
        this.o0000OO0 = webDialog;
    }

    public final void onCancel(DialogInterface dialogInterface) {
        WebDialog.Companion companion = WebDialog.Companion;
        WebDialog webDialog = this.o0000OO0;
        C8255OooO0o0.OooOOO0(webDialog, "this$0");
        webDialog.cancel();
    }
}
