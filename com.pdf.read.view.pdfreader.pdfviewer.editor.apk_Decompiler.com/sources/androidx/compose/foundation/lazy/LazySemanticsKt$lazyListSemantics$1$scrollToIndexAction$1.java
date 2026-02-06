package androidx.compose.foundation.lazy;

import androidx.compose.foundation.MutatePriority;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.HISPj7KHQ7;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

final class LazySemanticsKt$lazyListSemantics$1$scrollToIndexAction$1 extends Lambda implements Function1<Integer, Boolean> {
    final /* synthetic */ C8365OooOo0 $coroutineScope;
    final /* synthetic */ R7N8DF4OVS $state;

    @C8241eyd3OXAZgV(c = "androidx.compose.foundation.lazy.LazySemanticsKt$lazyListSemantics$1$scrollToIndexAction$1$2", f = "LazySemantics.kt", l = {111}, m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.lazy.LazySemanticsKt$lazyListSemantics$1$scrollToIndexAction$1$2  reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
        int label;

        public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
            return new AnonymousClass2(r7n8df4ovs, i, eyd3oxazgv);
        }

        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                Wja3o2vx62.Wja3o2vx62(obj);
                R7N8DF4OVS r7n8df4ovs = r7n8df4ovs;
                int i2 = i;
                this.label = 1;
                int i3 = R7N8DF4OVS.HISPj7KHQ7;
                r7n8df4ovs.getClass();
                Object HISPj7KHQ7 = r7n8df4ovs.HISPj7KHQ7(MutatePriority.Default, new LazyListState$scrollToItem$2(r7n8df4ovs, i2, 0, (C9872eyd3OXAZgV<? super LazyListState$scrollToItem$2>) null), this);
                if (HISPj7KHQ7 != coroutineSingletons) {
                    HISPj7KHQ7 = Unit.INSTANCE;
                }
                if (HISPj7KHQ7 == coroutineSingletons) {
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
    public LazySemanticsKt$lazyListSemantics$1$scrollToIndexAction$1(R7N8DF4OVS r7n8df4ovs, C8365OooOo0 oooOo0) {
        super(1);
        this.$state = r7n8df4ovs;
        this.$coroutineScope = oooOo0;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return invoke(((Number) obj).intValue());
    }

    public final Boolean invoke(final int i) {
        boolean z = i >= 0 && i < this.$state.OooO0Oo().HISPj7KHQ7();
        final R7N8DF4OVS r7n8df4ovs = this.$state;
        if (z) {
            HISPj7KHQ7.SJowARcXwM(this.$coroutineScope, (C9869SJowARcXwM) null, (CoroutineStart) null, new AnonymousClass2((C9872eyd3OXAZgV<? super AnonymousClass2>) null), 3);
            return Boolean.TRUE;
        }
        StringBuilder OooOO0 = C2371HISPj7KHQ7.OooOO0(i, "Can't scroll to index ", ", it is out of bounds [0, ");
        OooOO0.append(r7n8df4ovs.OooO0Oo().HISPj7KHQ7());
        OooOO0.append(')');
        throw new IllegalArgumentException(OooOO0.toString().toString());
    }
}
