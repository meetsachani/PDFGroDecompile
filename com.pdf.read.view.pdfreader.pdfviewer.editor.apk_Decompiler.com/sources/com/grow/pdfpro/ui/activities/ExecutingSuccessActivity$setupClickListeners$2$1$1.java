package com.grow.pdfpro.ui.activities;

import com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "com.grow.pdfpro.ui.activities.ExecutingSuccessActivity$setupClickListeners$2$1$1", f = "ExecutingSuccessActivity.kt", l = {}, m = "invokeSuspend")
final class ExecutingSuccessActivity$setupClickListeners$2$1$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    int label;
    final /* synthetic */ ExecutingSuccessActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ExecutingSuccessActivity$setupClickListeners$2$1$1(ExecutingSuccessActivity executingSuccessActivity, C9872eyd3OXAZgV<? super ExecutingSuccessActivity$setupClickListeners$2$1$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.this$0 = executingSuccessActivity;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new ExecutingSuccessActivity$setupClickListeners$2$1$1(this.this$0, eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            MasterDocsEntity OooOOO = this.this$0.OooOOO();
            C8255OooO0o0.OooOooo(this.this$0).updateLastOpenDocs(OooOOO != null ? OooOOO.getId() : 0, System.currentTimeMillis());
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((ExecutingSuccessActivity$setupClickListeners$2$1$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
