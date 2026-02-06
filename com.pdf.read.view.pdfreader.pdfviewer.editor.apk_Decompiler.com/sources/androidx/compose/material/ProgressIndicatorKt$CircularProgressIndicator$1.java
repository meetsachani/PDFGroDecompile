package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0000Ooo.C1283OooO0Oo;
import oOOO0O0O.o0000Ooo.C1286SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class ProgressIndicatorKt$CircularProgressIndicator$1 extends Lambda implements Function1<C1286SJowARcXwM, Unit> {
    final /* synthetic */ long $color;
    final /* synthetic */ float $progress;
    final /* synthetic */ C1283OooO0Oo $stroke;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ProgressIndicatorKt$CircularProgressIndicator$1(float f, long j, C1283OooO0Oo oooO0Oo) {
        super(1);
        this.$progress = f;
        this.$color = j;
        this.$stroke = oooO0Oo;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((C1286SJowARcXwM) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(C1286SJowARcXwM sJowARcXwM) {
        C8255OooO0o0.OooOOO0(sJowARcXwM, "$this$Canvas");
        C0318OooOoo.OooO0O0(sJowARcXwM, 270.0f, this.$progress * 360.0f, this.$color, this.$stroke);
    }
}
