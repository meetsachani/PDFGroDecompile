package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0000Ooo.C1283OooO0Oo;
import oOOO0O0O.o0000Ooo.C1286SJowARcXwM;
import oOOO0O0O.o00oO0o.o00000O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class ProgressIndicatorKt$CircularProgressIndicator$3 extends Lambda implements Function1<C1286SJowARcXwM, Unit> {
    final /* synthetic */ o00000O $baseRotation$delegate;
    final /* synthetic */ long $color;
    final /* synthetic */ o00000O $currentRotation$delegate;
    final /* synthetic */ o00000O $endAngle$delegate;
    final /* synthetic */ o00000O $startAngle$delegate;
    final /* synthetic */ C1283OooO0Oo $stroke;
    final /* synthetic */ float $strokeWidth;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ProgressIndicatorKt$CircularProgressIndicator$3(float f, long j, C1283OooO0Oo oooO0Oo, o00000O o00000o, o00000O o00000o2, o00000O o00000o3, o00000O o00000o4) {
        super(1);
        this.$strokeWidth = f;
        this.$color = j;
        this.$stroke = oooO0Oo;
        this.$currentRotation$delegate = o00000o;
        this.$endAngle$delegate = o00000o2;
        this.$startAngle$delegate = o00000o3;
        this.$baseRotation$delegate = o00000o4;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((C1286SJowARcXwM) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(C1286SJowARcXwM sJowARcXwM) {
        C8255OooO0o0.OooOOO0(sJowARcXwM, "$this$Canvas");
        o00000O o00000o = this.$currentRotation$delegate;
        int i = C0318OooOoo.HISPj7KHQ7;
        C1286SJowARcXwM sJowARcXwM2 = sJowARcXwM;
        C0318OooOoo.BsUTWEAMAI(sJowARcXwM2, ((Number) this.$startAngle$delegate.getValue()).floatValue() + ((Number) this.$baseRotation$delegate.getValue()).floatValue() + (((((float) ((Number) o00000o.getValue()).intValue()) * 216.0f) % 360.0f) - 0.049804688f), this.$strokeWidth, Math.abs(((Number) this.$endAngle$delegate.getValue()).floatValue() - ((Number) this.$startAngle$delegate.getValue()).floatValue()), this.$color, this.$stroke);
    }
}
