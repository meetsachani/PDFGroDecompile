package androidx.compose.foundation.text;

import androidx.compose.ui.text.input.Wja3o2vx62;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00000Oo.OooO0o;
import oOOO0O0O.o00000Oo.OooOo;
import oOOO0O0O.o0000Ooo.C1286SJowARcXwM;
import oOOO0O0O.o0000Ooo.C1287Wja3o2vx62;
import oOOO0O0O.o0000o0O.OooOO0O;
import oOOO0O0O.o0000o0O.OooOOO0;
import oOOO0O0O.o0000oo0.C1377OooO0oO;
import oOOO0O0O.o00O0O.OooO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;

final class CoreTextFieldKt$CoreTextField$drawModifier$1 extends Lambda implements Function1<C1286SJowARcXwM, Unit> {
    final /* synthetic */ C1377OooO0oO $offsetMapping;
    final /* synthetic */ OooO0o $state;
    final /* synthetic */ Wja3o2vx62 $value;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public CoreTextFieldKt$CoreTextField$drawModifier$1(OooO0o oooO0o, Wja3o2vx62 wja3o2vx62, C1377OooO0oO oooO0oO) {
        super(1);
        this.$state = oooO0o;
        this.$value = wja3o2vx62;
        this.$offsetMapping = oooO0oO;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((C1286SJowARcXwM) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(C1286SJowARcXwM sJowARcXwM) {
        int BsUTWEAMAI;
        int DxDJysLV5r;
        C8255OooO0o0.OooOOO0(sJowARcXwM, "$this$drawBehind");
        OooO cWbN6pumKk = this.$state.cWbN6pumKk();
        if (cWbN6pumKk != null) {
            Wja3o2vx62 wja3o2vx62 = this.$value;
            C1377OooO0oO oooO0oO = this.$offsetMapping;
            OooO0o oooO0o = this.$state;
            OooO0o HISPj7KHQ7 = ((C1287Wja3o2vx62) sJowARcXwM.OoooO0()).HISPj7KHQ7();
            OooOO0O cWbN6pumKk2 = cWbN6pumKk.cWbN6pumKk();
            OooOo OooO0OO = oooO0o.OooO0OO();
            C8255OooO0o0.OooOOO0(HISPj7KHQ7, "canvas");
            C8255OooO0o0.OooOOO0(wja3o2vx62, "value");
            C8255OooO0o0.OooOOO0(oooO0oO, "offsetMapping");
            C8255OooO0o0.OooOOO0(cWbN6pumKk2, "textLayoutResult");
            C8255OooO0o0.OooOOO0(OooO0OO, "selectionPaint");
            if (!OooOOO0.eyd3OXAZgV(wja3o2vx62.BsUTWEAMAI()) && (BsUTWEAMAI = OooOOO0.BsUTWEAMAI(wja3o2vx62.BsUTWEAMAI())) != (DxDJysLV5r = OooOOO0.DxDJysLV5r(wja3o2vx62.BsUTWEAMAI()))) {
                HISPj7KHQ7.Wja3o2vx62(cWbN6pumKk2.OooOOO(BsUTWEAMAI, DxDJysLV5r), OooO0OO);
            }
            C8275HISPj7KHQ7.OoooO0O(HISPj7KHQ7, cWbN6pumKk2);
        }
    }
}
