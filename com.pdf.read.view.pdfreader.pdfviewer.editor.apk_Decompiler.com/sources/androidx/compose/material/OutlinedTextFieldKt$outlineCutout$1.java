package androidx.compose.material;

import androidx.compose.ui.unit.LayoutDirection;
import com.moloco.sdk.acm.eventprocessing.eyd3OXAZgV;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OooooOo.C0971OooOoO;
import oOOO0O0O.OooooOo.C0973OooOoOO;
import oOOO0O0O.o00000OO.R7N8DF4OVS;
import oOOO0O0O.o00000Oo.OooOO0;
import oOOO0O0O.o0000OOo.C1200OooO0oO;
import oOOO0O0O.o0000Ooo.C1277BsUTWEAMAI;
import oOOO0O0O.o0000Ooo.C1285R7N8DF4OVS;
import oOOO0O0O.o0000Ooo.C1287Wja3o2vx62;
import oOOO0O0O.o00Ooo.C2584OoooO;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class OutlinedTextFieldKt$outlineCutout$1 extends Lambda implements Function1<C1277BsUTWEAMAI, Unit> {
    final /* synthetic */ long $labelSize;
    final /* synthetic */ C0971OooOoO $paddingValues;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public OutlinedTextFieldKt$outlineCutout$1(long j, C0971OooOoO oooOoO) {
        super(1);
        this.$labelSize = j;
        this.$paddingValues = oooOoO;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((C1277BsUTWEAMAI) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(C1277BsUTWEAMAI bsUTWEAMAI) {
        float Oooo0o0;
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "$this$drawWithContent");
        float cWbN6pumKk = R7N8DF4OVS.cWbN6pumKk(this.$labelSize);
        if (cWbN6pumKk > 0.0f) {
            C1200OooO0oO oooO0oO = (C1200OooO0oO) bsUTWEAMAI;
            float Oooo = oooO0oO.Oooo(C0317OooOoOO.OutlinedTextFieldInnerPadding);
            float Oooo2 = oooO0oO.Oooo(((C0973OooOoOO) this.$paddingValues).Wja3o2vx62(oooO0oO.getLayoutDirection())) - Oooo;
            float f = (float) 2;
            float f2 = (Oooo * f) + cWbN6pumKk + Oooo2;
            LayoutDirection layoutDirection = oooO0oO.getLayoutDirection();
            int[] iArr = C2584OoooO.HISPj7KHQ7;
            if (iArr[layoutDirection.ordinal()] == 1) {
                Oooo0o0 = R7N8DF4OVS.cWbN6pumKk(oooO0oO.SJowARcXwM()) - f2;
            } else {
                Oooo0o0 = C6676OooO0o.Oooo0o0(Oooo2, 0.0f);
            }
            float f3 = Oooo0o0;
            if (iArr[oooO0oO.getLayoutDirection().ordinal()] == 1) {
                f2 = R7N8DF4OVS.cWbN6pumKk(oooO0oO.SJowARcXwM()) - C6676OooO0o.Oooo0o0(Oooo2, 0.0f);
            }
            float BsUTWEAMAI = R7N8DF4OVS.BsUTWEAMAI(this.$labelSize);
            float f4 = (-BsUTWEAMAI) / f;
            float f5 = BsUTWEAMAI / f;
            int HISPj7KHQ7 = OooOO0.Difference;
            C1287Wja3o2vx62 wja3o2vx62 = (C1287Wja3o2vx62) oooO0oO.OoooO0();
            long Wja3o2vx62 = wja3o2vx62.Wja3o2vx62();
            wja3o2vx62.HISPj7KHQ7().OooO0OO();
            ((C1287Wja3o2vx62) ((C1285R7N8DF4OVS) ((eyd3OXAZgV) wja3o2vx62.eyd3OXAZgV()).o0000OO)).HISPj7KHQ7().R7N8DF4OVS(f3, f4, f2, f5, HISPj7KHQ7);
            oooO0oO.DxDJysLV5r();
            wja3o2vx62.HISPj7KHQ7().OyIbF7L6XB();
            wja3o2vx62.DxDJysLV5r(Wja3o2vx62);
            return;
        }
        ((C1200OooO0oO) bsUTWEAMAI).DxDJysLV5r();
    }
}
