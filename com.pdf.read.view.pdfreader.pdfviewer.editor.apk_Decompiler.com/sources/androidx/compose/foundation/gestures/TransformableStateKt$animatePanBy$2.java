package androidx.compose.foundation.gestures;

import androidx.compose.animation.core.BsUTWEAMAI;
import androidx.compose.animation.core.SJowARcXwM;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$LongRef;
import oOOO0O0O.Ooooo00.C0831BsUTWEAMAI;
import oOOO0O0O.Ooooo00.C0832DxDJysLV5r;
import oOOO0O0O.Ooooo00.C0880OyIbF7L6XB;
import oOOO0O0O.Ooooo00.C0885eyd3OXAZgV;
import oOOO0O0O.OooooO0.C0921OooOOO0;
import oOOO0O0O.o00000OO.eyd3OXAZgV;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.compose.foundation.gestures.TransformableStateKt$animatePanBy$2", f = "TransformableState.kt", l = {182}, m = "invokeSuspend")
final class TransformableStateKt$animatePanBy$2 extends SuspendLambda implements Function2<C0921OooOOO0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ C0832DxDJysLV5r $animationSpec;
    final /* synthetic */ long $offset;
    final /* synthetic */ Ref$LongRef $previous;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TransformableStateKt$animatePanBy$2(Ref$LongRef ref$LongRef, long j, C0832DxDJysLV5r dxDJysLV5r, C9872eyd3OXAZgV<? super TransformableStateKt$animatePanBy$2> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$previous = ref$LongRef;
        this.$offset = j;
        this.$animationSpec = dxDJysLV5r;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        TransformableStateKt$animatePanBy$2 transformableStateKt$animatePanBy$2 = new TransformableStateKt$animatePanBy$2(this.$previous, this.$offset, this.$animationSpec, eyd3oxazgv);
        transformableStateKt$animatePanBy$2.L$0 = obj;
        return transformableStateKt$animatePanBy$2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        C2371HISPj7KHQ7.OooOo00(obj);
        return invoke((C0921OooOOO0) null, (C9872eyd3OXAZgV<? super Unit>) (C9872eyd3OXAZgV) obj2);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            C2371HISPj7KHQ7.OooOo00(this.L$0);
            int i2 = eyd3OXAZgV.HISPj7KHQ7;
            C0831BsUTWEAMAI bsUTWEAMAI = new C0831BsUTWEAMAI(SJowARcXwM.SJowARcXwM(), new eyd3OXAZgV(this.$previous.element), (C0880OyIbF7L6XB) null, 60);
            eyd3OXAZgV eyd3oxazgv = new eyd3OXAZgV(this.$offset);
            C0832DxDJysLV5r dxDJysLV5r = this.$animationSpec;
            AnonymousClass1 r7 = new Function1<C0885eyd3OXAZgV, Unit>(this.$previous, (C0921OooOOO0) null) {
                final /* synthetic */ C0921OooOOO0 $$this$transform;
                final /* synthetic */ Ref$LongRef $previous;

                {
                    this.$previous = r1;
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((C0885eyd3OXAZgV) obj);
                    return Unit.INSTANCE;
                }

                public final void invoke(C0885eyd3OXAZgV eyd3oxazgv) {
                    C8255OooO0o0.OooOOO0(eyd3oxazgv, "$this$animateTo");
                    C0921OooOOO0.HISPj7KHQ7(0.0f, eyd3OXAZgV.SJowARcXwM(((eyd3OXAZgV) eyd3oxazgv.BsUTWEAMAI()).OooO0OO(), this.$previous.element), 0.0f, 5);
                    throw null;
                }
            };
            this.label = 1;
            if (BsUTWEAMAI.BsUTWEAMAI(bsUTWEAMAI, eyd3oxazgv, dxDJysLV5r, false, r7, this, 4) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(C0921OooOOO0 oooOOO0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((TransformableStateKt$animatePanBy$2) create(oooOOO0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
