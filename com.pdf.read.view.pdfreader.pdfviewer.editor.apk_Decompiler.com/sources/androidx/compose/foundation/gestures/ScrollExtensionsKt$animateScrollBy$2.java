package androidx.compose.foundation.gestures;

import androidx.compose.animation.core.BsUTWEAMAI;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$FloatRef;
import oOOO0O0O.Ooooo00.C0832DxDJysLV5r;
import oOOO0O0O.OooooO0.C0908OooO;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.compose.foundation.gestures.ScrollExtensionsKt$animateScrollBy$2", f = "ScrollExtensions.kt", l = {41}, m = "invokeSuspend")
final class ScrollExtensionsKt$animateScrollBy$2 extends SuspendLambda implements Function2<C0908OooO, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ C0832DxDJysLV5r $animationSpec;
    final /* synthetic */ Ref$FloatRef $previousValue;
    final /* synthetic */ float $value;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ScrollExtensionsKt$animateScrollBy$2(float f, C0832DxDJysLV5r dxDJysLV5r, Ref$FloatRef ref$FloatRef, C9872eyd3OXAZgV<? super ScrollExtensionsKt$animateScrollBy$2> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$value = f;
        this.$animationSpec = dxDJysLV5r;
        this.$previousValue = ref$FloatRef;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        ScrollExtensionsKt$animateScrollBy$2 scrollExtensionsKt$animateScrollBy$2 = new ScrollExtensionsKt$animateScrollBy$2(this.$value, this.$animationSpec, this.$previousValue, eyd3oxazgv);
        scrollExtensionsKt$animateScrollBy$2.L$0 = obj;
        return scrollExtensionsKt$animateScrollBy$2;
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            final C0908OooO oooO = (C0908OooO) this.L$0;
            float f = this.$value;
            C0832DxDJysLV5r dxDJysLV5r = this.$animationSpec;
            final Ref$FloatRef ref$FloatRef = this.$previousValue;
            AnonymousClass1 r4 = new Function2<Float, Float, Unit>() {
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(float f, float f2) {
                    Ref$FloatRef ref$FloatRef = ref$FloatRef;
                    float f3 = ref$FloatRef.element;
                    ref$FloatRef.element = oooO.HISPj7KHQ7(f - f3) + f3;
                }
            };
            this.label = 1;
            if (BsUTWEAMAI.Wja3o2vx62(f, dxDJysLV5r, r4, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(C0908OooO oooO, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((ScrollExtensionsKt$animateScrollBy$2) create(oooO, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
