package com.pdf.read.view.pdfreader.pdfviewer.editor.utils;

import android.content.Context;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO000oOo.C7243HISPj7KHQ7;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "com.pdf.read.view.pdfreader.pdfviewer.editor.utils.DummyFileInitializer$initialize$1$1", f = "DummyFileInitializer.kt", l = {}, m = "invokeSuspend")
final class DummyFileInitializer$initialize$1$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DummyFileInitializer$initialize$1$1(Context context, C9872eyd3OXAZgV<? super DummyFileInitializer$initialize$1$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$context = context;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new DummyFileInitializer$initialize$1$1(this.$context, eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            C7243HISPj7KHQ7.eyd3OXAZgV(this.$context);
            HISPj7KHQ7.isInitialized = true;
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((DummyFileInitializer$initialize$1$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
