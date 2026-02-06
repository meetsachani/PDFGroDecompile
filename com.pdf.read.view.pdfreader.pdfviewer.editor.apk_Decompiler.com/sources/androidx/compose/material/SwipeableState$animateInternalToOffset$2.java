package androidx.compose.material;

import androidx.compose.animation.core.HISPj7KHQ7;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$FloatRef;
import oOOO0O0O.Ooooo00.C0832DxDJysLV5r;
import oOOO0O0O.OooooO0.C0909OooO00o;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.compose.material.SwipeableState$animateInternalToOffset$2", f = "Swipeable.kt", l = {223}, m = "invokeSuspend")
final class SwipeableState$animateInternalToOffset$2 extends SuspendLambda implements Function2<C0909OooO00o, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ C0832DxDJysLV5r $spec;
    final /* synthetic */ float $target;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ C0333OoooO00 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SwipeableState$animateInternalToOffset$2(C0333OoooO00 ooooO00, float f, C0832DxDJysLV5r dxDJysLV5r, C9872eyd3OXAZgV<? super SwipeableState$animateInternalToOffset$2> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.this$0 = ooooO00;
        this.$target = f;
        this.$spec = dxDJysLV5r;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        SwipeableState$animateInternalToOffset$2 swipeableState$animateInternalToOffset$2 = new SwipeableState$animateInternalToOffset$2(this.this$0, this.$target, this.$spec, eyd3oxazgv);
        swipeableState$animateInternalToOffset$2.L$0 = obj;
        return swipeableState$animateInternalToOffset$2;
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            final C0909OooO00o oooO00o = (C0909OooO00o) this.L$0;
            final Ref$FloatRef ref$FloatRef = new Ref$FloatRef();
            ref$FloatRef.element = ((Number) this.this$0.absoluteOffset.getValue()).floatValue();
            this.this$0.animationTarget.setValue(new Float(this.$target));
            C0333OoooO00.BsUTWEAMAI(this.this$0, true);
            HISPj7KHQ7 Wja3o2vx62 = SJowARcXwM.Wja3o2vx62(ref$FloatRef.element);
            Float f = new Float(this.$target);
            C0832DxDJysLV5r dxDJysLV5r = this.$spec;
            AnonymousClass1 r10 = new Function1<HISPj7KHQ7, Unit>() {
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((HISPj7KHQ7) obj);
                    return Unit.INSTANCE;
                }

                public final void invoke(HISPj7KHQ7 hISPj7KHQ7) {
                    C8255OooO0o0.OooOOO0(hISPj7KHQ7, "$this$animateTo");
                    oooO00o.HISPj7KHQ7(((Number) hISPj7KHQ7.OooO00o()).floatValue() - ref$FloatRef.element);
                    ref$FloatRef.element = ((Number) hISPj7KHQ7.OooO00o()).floatValue();
                }
            };
            this.label = 1;
            if (HISPj7KHQ7.BsUTWEAMAI(Wja3o2vx62, f, dxDJysLV5r, (Float) null, r10, this, 4) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            try {
                Wja3o2vx62.Wja3o2vx62(obj);
            } catch (Throwable th) {
                this.this$0.animationTarget.setValue((Object) null);
                C0333OoooO00.BsUTWEAMAI(this.this$0, false);
                throw th;
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        this.this$0.animationTarget.setValue((Object) null);
        C0333OoooO00.BsUTWEAMAI(this.this$0, false);
        return Unit.INSTANCE;
    }

    public final Object invoke(C0909OooO00o oooO00o, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((SwipeableState$animateInternalToOffset$2) create(oooO00o, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
