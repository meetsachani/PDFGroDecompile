package androidx.compose.foundation.gestures;

import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.OooO0O0;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.OooooO0.C0908OooO;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.compose.foundation.gestures.DefaultScrollableState$scroll$2", f = "ScrollableState.kt", l = {147}, m = "invokeSuspend")
final class DefaultScrollableState$scroll$2 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ Function2<C0908OooO, C9872eyd3OXAZgV<? super Unit>, Object> $block;
    final /* synthetic */ MutatePriority $scrollPriority;
    int label;
    final /* synthetic */ DxDJysLV5r this$0;

    @C8241eyd3OXAZgV(c = "androidx.compose.foundation.gestures.DefaultScrollableState$scroll$2$1", f = "ScrollableState.kt", l = {150}, m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.gestures.DefaultScrollableState$scroll$2$1  reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<C0908OooO, C9872eyd3OXAZgV<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
            AnonymousClass1 r0 = new AnonymousClass1(dxDJysLV5r, function2, eyd3oxazgv);
            r0.L$0 = obj;
            return r0;
        }

        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                Wja3o2vx62.Wja3o2vx62(obj);
                C0908OooO oooO = (C0908OooO) this.L$0;
                dxDJysLV5r.isScrollingState.setValue(Boolean.TRUE);
                Function2<C0908OooO, C9872eyd3OXAZgV<? super Unit>, Object> function2 = function2;
                this.label = 1;
                if (function2.invoke(oooO, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else if (i == 1) {
                try {
                    Wja3o2vx62.Wja3o2vx62(obj);
                } catch (Throwable th) {
                    dxDJysLV5r.isScrollingState.setValue(Boolean.FALSE);
                    throw th;
                }
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            dxDJysLV5r.isScrollingState.setValue(Boolean.FALSE);
            return Unit.INSTANCE;
        }

        public final Object invoke(C0908OooO oooO, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
            return ((AnonymousClass1) create(oooO, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DefaultScrollableState$scroll$2(DxDJysLV5r dxDJysLV5r, MutatePriority mutatePriority, Function2<? super C0908OooO, ? super C9872eyd3OXAZgV<? super Unit>, ? extends Object> function2, C9872eyd3OXAZgV<? super DefaultScrollableState$scroll$2> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.this$0 = dxDJysLV5r;
        this.$scrollPriority = mutatePriority;
        this.$block = function2;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new DefaultScrollableState$scroll$2(this.this$0, this.$scrollPriority, this.$block, eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            OooO0O0 DxDJysLV5r = this.this$0.scrollMutex;
            C0908OooO BsUTWEAMAI = this.this$0.scrollScope;
            MutatePriority mutatePriority = this.$scrollPriority;
            final DxDJysLV5r dxDJysLV5r = this.this$0;
            final Function2<C0908OooO, C9872eyd3OXAZgV<? super Unit>, Object> function2 = this.$block;
            AnonymousClass1 r4 = new AnonymousClass1((C9872eyd3OXAZgV<? super AnonymousClass1>) null);
            this.label = 1;
            if (DxDJysLV5r.DxDJysLV5r(BsUTWEAMAI, mutatePriority, r4, this) == coroutineSingletons) {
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
        return ((DefaultScrollableState$scroll$2) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
