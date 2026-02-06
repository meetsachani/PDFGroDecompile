package com.pdf.read.view.pdfreader.pdfviewer.editor.base.extantion;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.HISPj7KHQ7;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoO0.C8374OooOooO;
import oOOO0O0O.oO0oOoO0.o00O0O;
import oOOO0O0O.oO0oo00O.C8562OooO0oo;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "com.pdf.read.view.pdfreader.pdfviewer.editor.base.extantion.BackgroundTaskKt$callInCoroutine$1", f = "BackgroundTask.kt", l = {25}, m = "invokeSuspend")
public final class BackgroundTaskKt$callInCoroutine$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ Function0<Object> $backgroundThread;
    final /* synthetic */ Function1<Object, Unit> $uiThread;
    int label;

    @C8241eyd3OXAZgV(c = "com.pdf.read.view.pdfreader.pdfviewer.editor.base.extantion.BackgroundTaskKt$callInCoroutine$1$1", f = "BackgroundTask.kt", l = {}, m = "invokeSuspend")
    /* renamed from: com.pdf.read.view.pdfreader.pdfviewer.editor.base.extantion.BackgroundTaskKt$callInCoroutine$1$1  reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
        int label;

        public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
            return new AnonymousClass1(r2, r5, eyd3oxazgv);
        }

        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label == 0) {
                Wja3o2vx62.Wja3o2vx62(obj);
                r2.invoke(r5);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invokeSuspend$$forInline(Object obj) {
            r2.invoke(r5);
            return Unit.INSTANCE;
        }

        public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
            return ((AnonymousClass1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public BackgroundTaskKt$callInCoroutine$1(Function0<Object> function0, Function1<Object, Unit> function1, C9872eyd3OXAZgV<? super BackgroundTaskKt$callInCoroutine$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$backgroundThread = function0;
        this.$uiThread = function1;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new BackgroundTaskKt$callInCoroutine$1(this.$backgroundThread, this.$uiThread, eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            final Object invoke = this.$backgroundThread.invoke();
            int i2 = C8374OooOooO.HISPj7KHQ7;
            o00O0O o00o0o = C8562OooO0oo.HISPj7KHQ7;
            final Function1<Object, Unit> function1 = this.$uiThread;
            AnonymousClass1 r3 = new AnonymousClass1((C9872eyd3OXAZgV<? super AnonymousClass1>) null);
            this.label = 1;
            if (HISPj7KHQ7.OooO0Oo(o00o0o, r3, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final Object invokeSuspend$$forInline(Object obj) {
        final Object invoke = this.$backgroundThread.invoke();
        int i = C8374OooOooO.HISPj7KHQ7;
        o00O0O o00o0o = C8562OooO0oo.HISPj7KHQ7;
        final Function1<Object, Unit> function1 = this.$uiThread;
        HISPj7KHQ7.OooO0Oo(o00o0o, new AnonymousClass1((C9872eyd3OXAZgV<? super AnonymousClass1>) null), this);
        return Unit.INSTANCE;
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((BackgroundTaskKt$callInCoroutine$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
