package com.pdf.read.view.pdfreader.pdfviewer.editor.activities;

import android.content.Intent;
import android.view.View;
import kotlin.jvm.functions.Function1;

public final /* synthetic */ class eyd3OXAZgV implements Function1 {
    public final /* synthetic */ AppScanningActivity o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ eyd3OXAZgV(AppScanningActivity appScanningActivity, int i) {
        this.o0000OO0 = i;
        this.o0000OO = appScanningActivity;
    }

    public final Object invoke(Object obj) {
        switch (this.o0000OO0) {
            case 0:
                return AppScanningActivity$loadAdmobTopNative$1.invokeSuspend$lambda$4$lambda$3$lambda$2(this.o0000OO, (View) obj);
            default:
                return AppScanningActivity$loadAdmobTopNative$1.invokeSuspend$lambda$4$lambda$3$lambda$2$lambda$1(this.o0000OO, (Intent) obj);
        }
    }
}
