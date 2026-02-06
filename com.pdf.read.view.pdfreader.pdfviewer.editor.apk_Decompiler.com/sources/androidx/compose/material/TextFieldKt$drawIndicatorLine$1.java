package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.HISPj7KHQ7.Wja3o2vx62;
import oOOO0O0O.Ooooo0o.C0886BsUTWEAMAI;
import oOOO0O0O.o00000OO.R7N8DF4OVS;
import oOOO0O0O.o0000OOo.C1200OooO0oO;
import oOOO0O0O.o0000Ooo.C1277BsUTWEAMAI;
import oOOO0O0O.o0000Ooo.C1286SJowARcXwM;
import oOOO0O0O.o000Ooo.C1482DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class TextFieldKt$drawIndicatorLine$1 extends Lambda implements Function1<C1277BsUTWEAMAI, Unit> {
    final /* synthetic */ C0886BsUTWEAMAI $indicatorBorder;
    final /* synthetic */ float $strokeWidthDp;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TextFieldKt$drawIndicatorLine$1(float f, C0886BsUTWEAMAI bsUTWEAMAI) {
        super(1);
        this.$strokeWidthDp = f;
        this.$indicatorBorder = bsUTWEAMAI;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((C1277BsUTWEAMAI) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(C1277BsUTWEAMAI bsUTWEAMAI) {
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "$this$drawWithContent");
        C1200OooO0oO oooO0oO = (C1200OooO0oO) bsUTWEAMAI;
        oooO0oO.DxDJysLV5r();
        if (!C1482DxDJysLV5r.eyd3OXAZgV(this.$strokeWidthDp, C1482DxDJysLV5r.Hairline)) {
            float R7N8DF4OVS = oooO0oO.R7N8DF4OVS() * this.$strokeWidthDp;
            float BsUTWEAMAI = R7N8DF4OVS.BsUTWEAMAI(oooO0oO.SJowARcXwM()) - (R7N8DF4OVS / ((float) 2));
            C1286SJowARcXwM.OooOo(bsUTWEAMAI, this.$indicatorBorder.HISPj7KHQ7(), Wja3o2vx62.BsUTWEAMAI(0.0f, BsUTWEAMAI), Wja3o2vx62.BsUTWEAMAI(R7N8DF4OVS.cWbN6pumKk(oooO0oO.SJowARcXwM()), BsUTWEAMAI), R7N8DF4OVS, 0.0f, 496);
        }
    }
}
