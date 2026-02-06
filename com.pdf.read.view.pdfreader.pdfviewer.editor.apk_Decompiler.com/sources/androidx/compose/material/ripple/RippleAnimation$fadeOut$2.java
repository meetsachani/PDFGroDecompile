package androidx.compose.material.ripple;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.HISPj7KHQ7;
import oOOO0O0O.Ooooo00.C0843OooOO0;
import oOOO0O0O.Ooooo00.C0866Oooo00o;
import oOOO0O0O.o00oo000.OooO0O0;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoO0.C8395OoooOoO;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.compose.material.ripple.RippleAnimation$fadeOut$2", f = "RippleAnimation.kt", l = {}, m = "invokeSuspend")
final class RippleAnimation$fadeOut$2 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super C8395OoooOoO>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ DxDJysLV5r this$0;

    @C8241eyd3OXAZgV(c = "androidx.compose.material.ripple.RippleAnimation$fadeOut$2$1", f = "RippleAnimation.kt", l = {112}, m = "invokeSuspend")
    /* renamed from: androidx.compose.material.ripple.RippleAnimation$fadeOut$2$1  reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
        int label;

        public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
            return new AnonymousClass1(dxDJysLV5r, eyd3oxazgv);
        }

        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                Wja3o2vx62.Wja3o2vx62(obj);
                androidx.compose.animation.core.HISPj7KHQ7 HISPj7KHQ7 = dxDJysLV5r.animatedAlpha;
                Float f = new Float(0.0f);
                C0866Oooo00o Oooo00o = OooO0O0.Oooo00o(150, 0, C0843OooOO0.Wja3o2vx62(), 2);
                this.label = 1;
                if (androidx.compose.animation.core.HISPj7KHQ7.BsUTWEAMAI(HISPj7KHQ7, f, Oooo00o, (Float) null, (Function1) null, this, 12) == coroutineSingletons) {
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
    public RippleAnimation$fadeOut$2(DxDJysLV5r dxDJysLV5r, C9872eyd3OXAZgV<? super RippleAnimation$fadeOut$2> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.this$0 = dxDJysLV5r;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        RippleAnimation$fadeOut$2 rippleAnimation$fadeOut$2 = new RippleAnimation$fadeOut$2(this.this$0, eyd3oxazgv);
        rippleAnimation$fadeOut$2.L$0 = obj;
        return rippleAnimation$fadeOut$2;
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            final DxDJysLV5r dxDJysLV5r = this.this$0;
            return HISPj7KHQ7.SJowARcXwM((C8365OooOo0) this.L$0, (C9869SJowARcXwM) null, (CoroutineStart) null, new AnonymousClass1((C9872eyd3OXAZgV<? super AnonymousClass1>) null), 3);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super C8395OoooOoO> eyd3oxazgv) {
        return ((RippleAnimation$fadeOut$2) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
