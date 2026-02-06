package com.pdf.read.view.pdfreader.pdfviewer.editor.activities;

import com.pdf.read.view.pdfreader.pdfviewer.editor.base.activity.ParentBaseActivity;
import kotlin.jvm.functions.Function0;

public final /* synthetic */ class BsUTWEAMAI implements Function0 {
    public final /* synthetic */ ParentBaseActivity o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ BsUTWEAMAI(ParentBaseActivity parentBaseActivity, int i) {
        this.o0000OO0 = i;
        this.o0000OO = parentBaseActivity;
    }

    public final Object invoke() {
        switch (this.o0000OO0) {
            case 0:
                return HomeActivity$checkAndShowOverlayPermissionDialog$1.invokeSuspend$lambda$1((HomeActivity) this.o0000OO);
            default:
                return OnBoardingAllSetActivity$redirectToPurchase$1$1.invokeSuspend$lambda$0((OnBoardingAllSetActivity) this.o0000OO);
        }
    }
}
