package androidx.compose.material;

import androidx.compose.animation.core.HISPj7KHQ7;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.Ooooo00.C0832DxDJysLV5r;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.compose.material.SnackbarHostKt$animatedScale$1", f = "SnackbarHost.kt", l = {363}, m = "invokeSuspend")
final class SnackbarHostKt$animatedScale$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ C0832DxDJysLV5r $animation;
    final /* synthetic */ HISPj7KHQ7 $scale;
    final /* synthetic */ boolean $visible;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SnackbarHostKt$animatedScale$1(HISPj7KHQ7 hISPj7KHQ7, boolean z, C0832DxDJysLV5r dxDJysLV5r, C9872eyd3OXAZgV<? super SnackbarHostKt$animatedScale$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$scale = hISPj7KHQ7;
        this.$visible = z;
        this.$animation = dxDJysLV5r;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new SnackbarHostKt$animatedScale$1(this.$scale, this.$visible, this.$animation, eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            HISPj7KHQ7 hISPj7KHQ7 = this.$scale;
            Float f = new Float(this.$visible ? 1.0f : 0.8f);
            C0832DxDJysLV5r dxDJysLV5r = this.$animation;
            this.label = 1;
            if (HISPj7KHQ7.BsUTWEAMAI(hISPj7KHQ7, f, dxDJysLV5r, (Float) null, (Function1) null, this, 12) == coroutineSingletons) {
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
        return ((SnackbarHostKt$animatedScale$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
