package com.pdf.read.view.pdfreader.pdfviewer.editor.base;

import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "com.pdf.read.view.pdfreader.pdfviewer.editor.base.BaseApplication$initializeAdmobMediation$1", f = "BaseApplication.kt", l = {}, m = "invokeSuspend")
public final class BaseApplication$initializeAdmobMediation$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    int label;
    final /* synthetic */ BaseApplication this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public BaseApplication$initializeAdmobMediation$1(BaseApplication baseApplication, C9872eyd3OXAZgV<? super BaseApplication$initializeAdmobMediation$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.this$0 = baseApplication;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new BaseApplication$initializeAdmobMediation$1(this.this$0, eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            BaseApplication baseApplication = this.this$0;
            String string = baseApplication.getResources().getString(R.string.app_lovin_sdk_key);
            C8255OooO0o0.OooOO0o(string, "getString(...)");
            baseApplication.initialiseAppLovinMediation(string);
            this.this$0.initialiseMintegralMediation();
            this.this$0.initialiseLiftOffMediation();
            this.this$0.initialiseIronSourceMediation();
            this.this$0.initialiseInMobiMediation();
            this.this$0.initialiseLineMediation();
            this.this$0.initialiseMolocoMediation();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((BaseApplication$initializeAdmobMediation$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
