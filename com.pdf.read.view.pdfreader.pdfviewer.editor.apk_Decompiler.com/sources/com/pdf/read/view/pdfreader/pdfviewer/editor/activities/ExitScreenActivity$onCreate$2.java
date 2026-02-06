package com.pdf.read.view.pdfreader.pdfviewer.editor.activities;

import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.EventKeys;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.HISPj7KHQ7;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "com.pdf.read.view.pdfreader.pdfviewer.editor.activities.ExitScreenActivity$onCreate$2", f = "ExitScreenActivity.kt", l = {41}, m = "invokeSuspend")
final class ExitScreenActivity$onCreate$2 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    int label;
    final /* synthetic */ ExitScreenActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ExitScreenActivity$onCreate$2(ExitScreenActivity exitScreenActivity, C9872eyd3OXAZgV<? super ExitScreenActivity$onCreate$2> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.this$0 = exitScreenActivity;
    }

    /* access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(ExitScreenActivity exitScreenActivity, int i) {
        ExitScreenActivity.OooO0o0(exitScreenActivity);
        return Unit.INSTANCE;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new ExitScreenActivity$onCreate$2(this.this$0, eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            this.label = 1;
            if (HISPj7KHQ7.DxDJysLV5r(1500, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        if (!this.this$0.isFinishing() || !this.this$0.isDestroyed()) {
            ExitScreenActivity exitScreenActivity = this.this$0;
            DxDJysLV5r dxDJysLV5r = new DxDJysLV5r(exitScreenActivity, 0);
            String string = exitScreenActivity.getResources().getString(R.string.screen_exit);
            C8255OooO0o0.OooOO0o(string, "getString(...)");
            eyd3OXAZgV.OooOOo(exitScreenActivity, string, EventKeys.homeExit, true, false, false, false, dxDJysLV5r);
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((ExitScreenActivity$onCreate$2) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
