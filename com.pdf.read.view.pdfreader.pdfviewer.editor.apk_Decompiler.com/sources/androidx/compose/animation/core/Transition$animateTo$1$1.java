package androidx.compose.animation.core;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.compose.animation.core.Transition$animateTo$1$1", f = "Transition.kt", l = {434}, m = "invokeSuspend")
final class Transition$animateTo$1$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ cWbN6pumKk this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Transition$animateTo$1$1(cWbN6pumKk cwbn6pumkk, C9872eyd3OXAZgV<? super Transition$animateTo$1$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.this$0 = cwbn6pumkk;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        Transition$animateTo$1$1 transition$animateTo$1$1 = new Transition$animateTo$1$1(this.this$0, eyd3oxazgv);
        transition$animateTo$1$1.L$0 = obj;
        return transition$animateTo$1$1;
    }

    public final Object invokeSuspend(Object obj) {
        C8365OooOo0 oooOo0;
        AnonymousClass1 r3;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            oooOo0 = (C8365OooOo0) this.L$0;
        } else if (i == 1) {
            oooOo0 = (C8365OooOo0) this.L$0;
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        do {
            final float OooO0O0 = BsUTWEAMAI.OooO0O0(oooOo0.getCoroutineContext());
            final cWbN6pumKk cwbn6pumkk = this.this$0;
            r3 = new Function1<Long, Unit>() {
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke(((Number) obj).longValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(long j) {
                    if (!cwbn6pumkk.OooO0o0()) {
                        cwbn6pumkk.OooO0o(j, OooO0O0);
                    }
                }
            };
            this.L$0 = oooOo0;
            this.label = 1;
        } while (HISPj7KHQ7.OooOOOo(getContext()).o0Oo0oo(r3, this) != coroutineSingletons);
        return coroutineSingletons;
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((Transition$animateTo$1$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
