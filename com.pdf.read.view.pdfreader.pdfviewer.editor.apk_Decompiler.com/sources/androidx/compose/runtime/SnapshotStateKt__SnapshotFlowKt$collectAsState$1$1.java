package androidx.compose.runtime;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C3043OoooOOO;
import oOOO0O0O.o00oO0o.o000OOo;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoo0.C8507R7N8DF4OVS;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.compose.runtime.SnapshotStateKt__SnapshotFlowKt$collectAsState$1$1", f = "SnapshotFlow.kt", l = {66, 67}, m = "invokeSuspend")
final class SnapshotStateKt__SnapshotFlowKt$collectAsState$1$1 extends SuspendLambda implements Function2<C3043OoooOOO, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ C9869SJowARcXwM $context;
    final /* synthetic */ C8507R7N8DF4OVS $this_collectAsState;
    private /* synthetic */ Object L$0;
    int label;

    @C8241eyd3OXAZgV(c = "androidx.compose.runtime.SnapshotStateKt__SnapshotFlowKt$collectAsState$1$1$2", f = "SnapshotFlow.kt", l = {68}, m = "invokeSuspend")
    /* renamed from: androidx.compose.runtime.SnapshotStateKt__SnapshotFlowKt$collectAsState$1$1$2  reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
        int label;

        public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
            return new AnonymousClass2(r7n8df4ovs2, ooooOOO, eyd3oxazgv);
        }

        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                Wja3o2vx62.Wja3o2vx62(obj);
                C8507R7N8DF4OVS r7n8df4ovs = r7n8df4ovs2;
                o000OOo o000ooo = new o000OOo(ooooOOO, 1);
                this.label = 1;
                if (r7n8df4ovs.collect(o000ooo, this) == coroutineSingletons) {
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
            return ((AnonymousClass2) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SnapshotStateKt__SnapshotFlowKt$collectAsState$1$1(C9869SJowARcXwM sJowARcXwM, C8507R7N8DF4OVS r7n8df4ovs, C9872eyd3OXAZgV<? super SnapshotStateKt__SnapshotFlowKt$collectAsState$1$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$context = sJowARcXwM;
        this.$this_collectAsState = r7n8df4ovs;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        SnapshotStateKt__SnapshotFlowKt$collectAsState$1$1 snapshotStateKt__SnapshotFlowKt$collectAsState$1$1 = new SnapshotStateKt__SnapshotFlowKt$collectAsState$1$1(this.$context, this.$this_collectAsState, eyd3oxazgv);
        snapshotStateKt__SnapshotFlowKt$collectAsState$1$1.L$0 = obj;
        return snapshotStateKt__SnapshotFlowKt$collectAsState$1$1;
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            final C3043OoooOOO ooooOOO = (C3043OoooOOO) this.L$0;
            if (C8255OooO0o0.OooO0o(this.$context, EmptyCoroutineContext.INSTANCE)) {
                C8507R7N8DF4OVS r7n8df4ovs = this.$this_collectAsState;
                o000OOo o000ooo = new o000OOo(ooooOOO, 0);
                this.label = 1;
                if (r7n8df4ovs.collect(o000ooo, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                C9869SJowARcXwM sJowARcXwM = this.$context;
                final C8507R7N8DF4OVS r7n8df4ovs2 = this.$this_collectAsState;
                AnonymousClass2 r3 = new AnonymousClass2((C9872eyd3OXAZgV<? super AnonymousClass2>) null);
                this.label = 2;
                if (HISPj7KHQ7.OooO0Oo(sJowARcXwM, r3, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        } else if (i == 1 || i == 2) {
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(C3043OoooOOO ooooOOO, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((SnapshotStateKt__SnapshotFlowKt$collectAsState$1$1) create(ooooOOO, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
