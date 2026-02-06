package androidx.compose.ui.draw;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00000Oo.C1111Oooo0O0;
import oOOO0O0O.o00000Oo.C1113Oooo0o;
import oOOO0O0O.o00000Oo.OooOOOO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class ShadowKt$shadow$2$1 extends Lambda implements Function1<OooOOOO, Unit> {
    final /* synthetic */ long $ambientColor;
    final /* synthetic */ boolean $clip;
    final /* synthetic */ float $elevation;
    final /* synthetic */ C1113Oooo0o $shape;
    final /* synthetic */ long $spotColor;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ShadowKt$shadow$2$1(float f, C1113Oooo0o oooo0o, boolean z, long j, long j2) {
        super(1);
        this.$elevation = f;
        this.$shape = oooo0o;
        this.$clip = z;
        this.$ambientColor = j;
        this.$spotColor = j2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((OooOOOO) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(OooOOOO oooOOOO) {
        C8255OooO0o0.OooOOO0(oooOOOO, "$this$graphicsLayer");
        C1111Oooo0O0 oooo0O0 = (C1111Oooo0O0) oooOOOO;
        oooo0O0.ooOO(oooo0O0.R7N8DF4OVS() * this.$elevation);
        oooo0O0.o00O0O(this.$shape);
        oooo0O0.OooooO0(this.$clip);
        oooo0O0.OoooO0O(this.$ambientColor);
        oooo0O0.o00Oo0(this.$spotColor);
    }
}
