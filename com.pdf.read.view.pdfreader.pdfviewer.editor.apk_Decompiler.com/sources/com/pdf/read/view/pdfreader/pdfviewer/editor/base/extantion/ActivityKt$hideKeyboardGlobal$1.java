package com.pdf.read.view.pdfreader.pdfviewer.editor.base.extantion;

import android.app.Activity;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "com.pdf.read.view.pdfreader.pdfviewer.editor.base.extantion.ActivityKt$hideKeyboardGlobal$1", f = "Activity.kt", l = {}, m = "invokeSuspend")
final class ActivityKt$hideKeyboardGlobal$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ Activity $this_hideKeyboardGlobal;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ActivityKt$hideKeyboardGlobal$1(Activity activity, C9872eyd3OXAZgV<? super ActivityKt$hideKeyboardGlobal$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$this_hideKeyboardGlobal = activity;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new ActivityKt$hideKeyboardGlobal$1(this.$this_hideKeyboardGlobal, eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            HISPj7KHQ7.Wja3o2vx62(this.$this_hideKeyboardGlobal);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((ActivityKt$hideKeyboardGlobal$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
