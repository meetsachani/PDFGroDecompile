package androidx.lifecycle.compose;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.RepeatOnLifecycleKt;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o00oO0o.C3043OoooOOO;
import oOOO0O0O.o00oO0o.C3044OoooOOo;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoo0.C8507R7N8DF4OVS;
import oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.lifecycle.compose.FlowExtKt$collectAsStateWithLifecycle$1$1", f = "FlowExt.kt", l = {172}, m = "invokeSuspend")
public final class FlowExtKt$collectAsStateWithLifecycle$1$1 extends SuspendLambda implements Function2<C3043OoooOOO, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ C9869SJowARcXwM $context;
    final /* synthetic */ Lifecycle $lifecycle;
    final /* synthetic */ Lifecycle.State $minActiveState;
    final /* synthetic */ C8507R7N8DF4OVS $this_collectAsStateWithLifecycle;
    private /* synthetic */ Object L$0;
    int label;

    @C8241eyd3OXAZgV(c = "androidx.lifecycle.compose.FlowExtKt$collectAsStateWithLifecycle$1$1$1", f = "FlowExt.kt", l = {174, 175}, m = "invokeSuspend")
    /* renamed from: androidx.lifecycle.compose.FlowExtKt$collectAsStateWithLifecycle$1$1$1  reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
        int label;

        public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
            return new AnonymousClass1(sJowARcXwM, r7n8df4ovs, ooooOOO, eyd3oxazgv);
        }

        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                Wja3o2vx62.Wja3o2vx62(obj);
                if (C8255OooO0o0.OooO0o(sJowARcXwM, EmptyCoroutineContext.INSTANCE)) {
                    C8507R7N8DF4OVS r7n8df4ovs = r7n8df4ovs;
                    final C3043OoooOOO ooooOOO = ooooOOO;
                    AnonymousClass1 r1 = new C8510cWbN6pumKk() {
                        public final Object emit(T t, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
                            ((C3044OoooOOo) ooooOOO).setValue(t);
                            return Unit.INSTANCE;
                        }
                    };
                    this.label = 1;
                    if (r7n8df4ovs.collect(r1, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    C9869SJowARcXwM sJowARcXwM = sJowARcXwM;
                    final C8507R7N8DF4OVS r7n8df4ovs2 = r7n8df4ovs;
                    final C3043OoooOOO ooooOOO2 = ooooOOO;
                    AnonymousClass2 r12 = new Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object>((C9872eyd3OXAZgV<? super AnonymousClass2>) null) {
                        int label;

                        public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
                            return 

                            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
                            public FlowExtKt$collectAsStateWithLifecycle$1$1(Lifecycle lifecycle, Lifecycle.State state, C9869SJowARcXwM sJowARcXwM, C8507R7N8DF4OVS r7n8df4ovs, C9872eyd3OXAZgV<? super FlowExtKt$collectAsStateWithLifecycle$1$1> eyd3oxazgv) {
                                super(2, eyd3oxazgv);
                                this.$lifecycle = lifecycle;
                                this.$minActiveState = state;
                                this.$context = sJowARcXwM;
                                this.$this_collectAsStateWithLifecycle = r7n8df4ovs;
                            }

                            public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
                                FlowExtKt$collectAsStateWithLifecycle$1$1 flowExtKt$collectAsStateWithLifecycle$1$1 = new FlowExtKt$collectAsStateWithLifecycle$1$1(this.$lifecycle, this.$minActiveState, this.$context, this.$this_collectAsStateWithLifecycle, eyd3oxazgv);
                                flowExtKt$collectAsStateWithLifecycle$1$1.L$0 = obj;
                                return flowExtKt$collectAsStateWithLifecycle$1$1;
                            }

                            public final Object invokeSuspend(Object obj) {
                                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                                int i = this.label;
                                if (i == 0) {
                                    Wja3o2vx62.Wja3o2vx62(obj);
                                    final C3043OoooOOO ooooOOO = (C3043OoooOOO) this.L$0;
                                    Lifecycle lifecycle = this.$lifecycle;
                                    Lifecycle.State state = this.$minActiveState;
                                    final C9869SJowARcXwM sJowARcXwM = this.$context;
                                    final C8507R7N8DF4OVS r7n8df4ovs = this.$this_collectAsStateWithLifecycle;
                                    AnonymousClass1 r4 = new AnonymousClass1((C9872eyd3OXAZgV<? super AnonymousClass1>) null);
                                    this.label = 1;
                                    if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycle, state, (Function2<? super C8365OooOo0, ? super C9872eyd3OXAZgV<? super Unit>, ? extends Object>) r4, (C9872eyd3OXAZgV<? super Unit>) this) == coroutineSingletons) {
                                        return coroutineSingletons;
                                    }
                                } else if (i == 1) {
                                    Wja3o2vx62.Wja3o2vx62(obj);
                                } else {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                return Unit.INSTANCE;
                            }

                            public final Object invoke(C3043OoooOOO ooooOOO, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
                                return ((FlowExtKt$collectAsStateWithLifecycle$1$1) create(ooooOOO, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
                            }
                        }
