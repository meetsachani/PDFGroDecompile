package androidx.compose.ui.draw;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00000Oo.C1111Oooo0O0;
import oOOO0O0O.o00000Oo.C1113Oooo0o;
import oOOO0O0O.o00000Oo.OooO0OO;
import oOOO0O0O.o00000Oo.OooOOOO;
import oOOO0O0O.o00000Oo.Oooo000;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class BlurKt$blur$1 extends Lambda implements Function1<OooOOOO, Unit> {
    final /* synthetic */ boolean $clip;
    final /* synthetic */ C1113Oooo0o $edgeTreatment;
    final /* synthetic */ float $radiusX;
    final /* synthetic */ float $radiusY;
    final /* synthetic */ int $tileMode;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public BlurKt$blur$1(float f, float f2, int i, C1113Oooo0o oooo0o, boolean z) {
        super(1);
        this.$radiusX = f;
        this.$radiusY = f2;
        this.$tileMode = i;
        this.$edgeTreatment = oooo0o;
        this.$clip = z;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((OooOOOO) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(OooOOOO oooOOOO) {
        C8255OooO0o0.OooOOO0(oooOOOO, "$this$graphicsLayer");
        C1111Oooo0O0 oooo0O0 = (C1111Oooo0O0) oooOOOO;
        float R7N8DF4OVS = oooo0O0.R7N8DF4OVS() * this.$radiusX;
        float R7N8DF4OVS2 = oooo0O0.R7N8DF4OVS() * this.$radiusY;
        oooo0O0.OooooOo((R7N8DF4OVS <= 0.0f || R7N8DF4OVS2 <= 0.0f) ? null : new OooO0OO(R7N8DF4OVS, R7N8DF4OVS2, this.$tileMode));
        C1113Oooo0o oooo0o = this.$edgeTreatment;
        if (oooo0o == null) {
            oooo0o = Oooo000.HISPj7KHQ7();
        }
        oooo0O0.o00O0O(oooo0o);
        oooo0O0.OooooO0(this.$clip);
    }
}
