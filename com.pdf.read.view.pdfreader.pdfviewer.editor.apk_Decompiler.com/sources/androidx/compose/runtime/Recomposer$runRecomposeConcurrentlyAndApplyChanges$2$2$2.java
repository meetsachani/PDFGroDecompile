package androidx.compose.runtime;

import kotlin.Result;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.OoooOo0.C0781OooOO0O;
import oOOO0O0O.o00oO0o.C3005OooO0oO;
import oOOO0O0O.o00oO0o.C3013OooOOOo;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8346OooO00o;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.compose.runtime.Recomposer$runRecomposeConcurrentlyAndApplyChanges$2$2$2", f = "Recomposer.kt", l = {}, m = "invokeSuspend")
public final class Recomposer$runRecomposeConcurrentlyAndApplyChanges$2$2$2 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ C3013OooOOOo $composition;
    int label;
    final /* synthetic */ C0347OooO0o0 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Recomposer$runRecomposeConcurrentlyAndApplyChanges$2$2$2(C0347OooO0o0 oooO0o0, C3013OooOOOo oooOOOo, C9872eyd3OXAZgV<? super Recomposer$runRecomposeConcurrentlyAndApplyChanges$2$2$2> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.this$0 = oooO0o0;
        this.$composition = oooOOOo;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new Recomposer$runRecomposeConcurrentlyAndApplyChanges$2$2$2(this.this$0, this.$composition, eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        C8346OooO00o Oooo;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            C3005OooO0oO OooOoo0 = C0347OooO0o0.OooOoo0(this.this$0, this.$composition, (C0781OooOO0O) null);
            Object OooOo0o = this.this$0.stateLock;
            C0347OooO0o0 oooO0o0 = this.this$0;
            synchronized (OooOo0o) {
                if (OooOoo0 != null) {
                    try {
                        oooO0o0.compositionsAwaitingApply.add(OooOoo0);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                oooO0o0.concurrentCompositionsOutstanding = oooO0o0.concurrentCompositionsOutstanding - 1;
                Oooo = oooO0o0.Oooo();
            }
            if (Oooo != null) {
                Oooo.resumeWith(Result.m4391constructorimpl(Unit.INSTANCE));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((Recomposer$runRecomposeConcurrentlyAndApplyChanges$2$2$2) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
