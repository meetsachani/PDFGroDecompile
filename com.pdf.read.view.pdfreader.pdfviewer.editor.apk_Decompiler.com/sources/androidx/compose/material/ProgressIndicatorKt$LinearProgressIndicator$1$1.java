package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00000OO.R7N8DF4OVS;
import oOOO0O0O.o0000Ooo.C1286SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class ProgressIndicatorKt$LinearProgressIndicator$1$1 extends Lambda implements Function1<C1286SJowARcXwM, Unit> {
    final /* synthetic */ long $backgroundColor;
    final /* synthetic */ long $color;
    final /* synthetic */ float $progress;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ProgressIndicatorKt$LinearProgressIndicator$1$1(long j, float f, long j2) {
        super(1);
        this.$backgroundColor = j;
        this.$progress = f;
        this.$color = j2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((C1286SJowARcXwM) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(C1286SJowARcXwM sJowARcXwM) {
        C8255OooO0o0.OooOOO0(sJowARcXwM, "$this$Canvas");
        float BsUTWEAMAI = R7N8DF4OVS.BsUTWEAMAI(sJowARcXwM.SJowARcXwM());
        C0318OooOoo.OooO0OO(sJowARcXwM, 0.0f, 1.0f, this.$backgroundColor, BsUTWEAMAI);
        C0318OooOoo.OooO0OO(sJowARcXwM, 0.0f, this.$progress, this.$color, BsUTWEAMAI);
    }
}
