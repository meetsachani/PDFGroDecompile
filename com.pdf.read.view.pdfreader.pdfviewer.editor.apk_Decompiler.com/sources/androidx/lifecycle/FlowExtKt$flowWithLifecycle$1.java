package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoo0.C8507R7N8DF4OVS;
import oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk;
import oOOO0O0O.oO0oOooo.C8524OooO0o0;
import oOOO0O0O.oO0oOooo.C8529R7N8DF4OVS;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.lifecycle.FlowExtKt$flowWithLifecycle$1", f = "FlowExt.kt", l = {91}, m = "invokeSuspend")
public final class FlowExtKt$flowWithLifecycle$1 extends SuspendLambda implements Function2<C8524OooO0o0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ Lifecycle $lifecycle;
    final /* synthetic */ Lifecycle.State $minActiveState;
    final /* synthetic */ C8507R7N8DF4OVS $this_flowWithLifecycle;
    private /* synthetic */ Object L$0;
    int label;

    @C8241eyd3OXAZgV(c = "androidx.lifecycle.FlowExtKt$flowWithLifecycle$1$1", f = "FlowExt.kt", l = {92}, m = "invokeSuspend")
    /* renamed from: androidx.lifecycle.FlowExtKt$flowWithLifecycle$1$1  reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
        int label;

        public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
            return new AnonymousClass1(r7n8df4ovs, oooO0o02, eyd3oxazgv);
        }

        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                Wja3o2vx62.Wja3o2vx62(obj);
                C8507R7N8DF4OVS r7n8df4ovs = r7n8df4ovs;
                final C8524OooO0o0 oooO0o0 = oooO0o02;
                AnonymousClass1 r1 = new C8510cWbN6pumKk() {
                    public final Object emit(T t, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
                        Object OooO0Oo = ((C8529R7N8DF4OVS) oooO0o0).OooO0Oo(t, eyd3oxazgv);
                        return OooO0Oo == CoroutineSingletons.COROUTINE_SUSPENDED ? OooO0Oo : Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (r7n8df4ovs.collect(r1, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else if (i == 1) {
                Wja3o2vx62.Wja3o2vx62(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
            return ((AnonymousClass1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public FlowExtKt$flowWithLifecycle$1(Lifecycle lifecycle, Lifecycle.State state, C8507R7N8DF4OVS r7n8df4ovs, C9872eyd3OXAZgV<? super FlowExtKt$flowWithLifecycle$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$lifecycle = lifecycle;
        this.$minActiveState = state;
        this.$this_flowWithLifecycle = r7n8df4ovs;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        FlowExtKt$flowWithLifecycle$1 flowExtKt$flowWithLifecycle$1 = new FlowExtKt$flowWithLifecycle$1(this.$lifecycle, this.$minActiveState, this.$this_flowWithLifecycle, eyd3oxazgv);
        flowExtKt$flowWithLifecycle$1.L$0 = obj;
        return flowExtKt$flowWithLifecycle$1;
    }

    public final Object invokeSuspend(Object obj) {
        C8524OooO0o0 oooO0o0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            final C8524OooO0o0 oooO0o02 = (C8524OooO0o0) this.L$0;
            Lifecycle lifecycle = this.$lifecycle;
            Lifecycle.State state = this.$minActiveState;
            final C8507R7N8DF4OVS r7n8df4ovs = this.$this_flowWithLifecycle;
            AnonymousClass1 r5 = new AnonymousClass1((C9872eyd3OXAZgV<? super AnonymousClass1>) null);
            this.L$0 = oooO0o02;
            this.label = 1;
            if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycle, state, (Function2<? super C8365OooOo0, ? super C9872eyd3OXAZgV<? super Unit>, ? extends Object>) r5, (C9872eyd3OXAZgV<? super Unit>) this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            oooO0o0 = oooO0o02;
        } else if (i == 1) {
            oooO0o0 = (C8524OooO0o0) this.L$0;
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ((C8529R7N8DF4OVS) oooO0o0).BsUTWEAMAI((Throwable) null);
        return Unit.INSTANCE;
    }

    public final Object invoke(C8524OooO0o0 oooO0o0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((FlowExtKt$flowWithLifecycle$1) create(oooO0o0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
