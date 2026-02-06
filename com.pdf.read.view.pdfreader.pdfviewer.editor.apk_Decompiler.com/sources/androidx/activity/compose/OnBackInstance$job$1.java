package androidx.activity.compose;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlinx.coroutines.flow.OooO00o;
import oOOO0O0O.Oooo000.OooOo00;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoo0.C8507R7N8DF4OVS;
import oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk;
import oOOO0O0O.oO0oOoo0.C8511eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.activity.compose.OnBackInstance$job$1", f = "PredictiveBackHandler.kt", l = {121}, m = "invokeSuspend")
final class OnBackInstance$job$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ OooOo00 $callback;
    final /* synthetic */ Function2<C8507R7N8DF4OVS, C9872eyd3OXAZgV<? super Unit>, Object> $onBack;
    Object L$0;
    int label;
    final /* synthetic */ BsUTWEAMAI this$0;

    @C8241eyd3OXAZgV(c = "androidx.activity.compose.OnBackInstance$job$1$1", f = "PredictiveBackHandler.kt", l = {}, m = "invokeSuspend")
    /* renamed from: androidx.activity.compose.OnBackInstance$job$1$1  reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function3<C8510cWbN6pumKk, Throwable, C9872eyd3OXAZgV<? super Unit>, Object> {
        int label;

        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label == 0) {
                Wja3o2vx62.Wja3o2vx62(obj);
                ref$BooleanRef2.element = true;
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(C8510cWbN6pumKk cwbn6pumkk, Throwable th, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
            return new AnonymousClass1(ref$BooleanRef2, eyd3oxazgv).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public OnBackInstance$job$1(OooOo00 oooOo00, Function2<? super C8507R7N8DF4OVS, ? super C9872eyd3OXAZgV<? super Unit>, ? extends Object> function2, BsUTWEAMAI bsUTWEAMAI, C9872eyd3OXAZgV<? super OnBackInstance$job$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$callback = oooOo00;
        this.$onBack = function2;
        this.this$0 = bsUTWEAMAI;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new OnBackInstance$job$1(this.$callback, this.$onBack, this.this$0, eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        Ref$BooleanRef ref$BooleanRef;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            if (this.$callback.cWbN6pumKk()) {
                final Ref$BooleanRef ref$BooleanRef2 = new Ref$BooleanRef();
                Function2<C8507R7N8DF4OVS, C9872eyd3OXAZgV<? super Unit>, Object> function2 = this.$onBack;
                OooO00o oooO00o = new OooO00o(new C8511eyd3OXAZgV(this.this$0.eyd3OXAZgV(), true), new AnonymousClass1((C9872eyd3OXAZgV<? super AnonymousClass1>) null));
                this.L$0 = ref$BooleanRef2;
                this.label = 1;
                if (function2.invoke(oooO00o, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                ref$BooleanRef = ref$BooleanRef2;
            }
            return Unit.INSTANCE;
        } else if (i == 1) {
            ref$BooleanRef = (Ref$BooleanRef) this.L$0;
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        if (!ref$BooleanRef.element) {
            throw new IllegalStateException("You must collect the progress flow".toString());
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((OnBackInstance$job$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
