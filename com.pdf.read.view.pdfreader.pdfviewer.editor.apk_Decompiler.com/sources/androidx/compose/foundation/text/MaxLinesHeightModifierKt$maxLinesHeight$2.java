package androidx.compose.foundation.text;

import androidx.compose.foundation.layout.OooO;
import androidx.compose.runtime.DxDJysLV5r;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o000000o.OyIbF7L6XB;
import oOOO0O0O.o0000o0O.OooOOO;
import oOOO0O0O.o0000oOo.C1338OooO00o;
import oOOO0O0O.o0000oOo.C1342OooO0o;
import oOOO0O0O.o0000oOo.C1344OooO0oO;
import oOOO0O0O.o0000oOo.C1345OooO0oo;
import oOOO0O0O.o0000oOo.C1358OyIbF7L6XB;
import oOOO0O0O.o000Ooo.C1491Wja3o2vx62;
import oOOO0O0O.o00O0O.C2062OooO0o0;
import oOOO0O0O.o00oO0o.C3058R7N8DF4OVS;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.o00oO0o.o00000O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOOO0OO0.Wja3o2vx62;

final class MaxLinesHeightModifierKt$maxLinesHeight$2 extends Lambda implements Function3<OooO0O0, C3061cWbN6pumKk, Integer, OooO0O0> {
    final /* synthetic */ int $maxLines;
    final /* synthetic */ OooOOO $textStyle;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public MaxLinesHeightModifierKt$maxLinesHeight$2(int i, OooOOO oooOOO) {
        super(3);
        this.$maxLines = i;
        this.$textStyle = oooOOO;
    }

    /* renamed from: invoke$lambda-3  reason: not valid java name */
    private static final Object m117invoke$lambda3(o00000O o00000o) {
        return o00000o.getValue();
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((OooO0O0) obj, (C3061cWbN6pumKk) obj2, ((Number) obj3).intValue());
    }

    public final OooO0O0 invoke(OooO0O0 oooO0O0, C3061cWbN6pumKk cwbn6pumkk, int i) {
        int i2;
        int i3;
        C8255OooO0o0.OooOOO0(oooO0O0, "$this$composed");
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOO0(-1027014173);
        int i4 = this.$maxLines;
        if (i4 > 0) {
            OyIbF7L6XB oyIbF7L6XB = OyIbF7L6XB.o0000OO0;
            if (i4 == Integer.MAX_VALUE) {
                dxDJysLV5r.OooOo(false);
                return oyIbF7L6XB;
            }
            C1491Wja3o2vx62 wja3o2vx62 = (C1491Wja3o2vx62) dxDJysLV5r.OooOOOO(androidx.compose.ui.platform.OooO0O0.BsUTWEAMAI());
            C1358OyIbF7L6XB oyIbF7L6XB2 = (C1358OyIbF7L6XB) dxDJysLV5r.OooOOOO(androidx.compose.ui.platform.OooO0O0.cWbN6pumKk());
            LayoutDirection layoutDirection = (LayoutDirection) dxDJysLV5r.OooOOOO(androidx.compose.ui.platform.OooO0O0.OooO00o());
            OooOOO oooOOO = this.$textStyle;
            dxDJysLV5r.o0ooOO0(511388516);
            boolean OooO0oO = dxDJysLV5r.OooO0oO(oooOOO) | dxDJysLV5r.OooO0oO(layoutDirection);
            Object OooooOo = dxDJysLV5r.OooooOo();
            if (OooO0oO || OooooOo == C3058R7N8DF4OVS.HISPj7KHQ7()) {
                OooooOo = Wja3o2vx62.OoooO00(oooOOO, layoutDirection);
                dxDJysLV5r.o000000(OooooOo);
            }
            dxDJysLV5r.OooOo(false);
            OooOOO oooOOO2 = (OooOOO) OooooOo;
            dxDJysLV5r.o0ooOO0(511388516);
            boolean OooO0oO2 = dxDJysLV5r.OooO0oO(oyIbF7L6XB2) | dxDJysLV5r.OooO0oO(oooOOO2);
            Object OooooOo2 = dxDJysLV5r.OooooOo();
            if (OooO0oO2 || OooooOo2 == C3058R7N8DF4OVS.HISPj7KHQ7()) {
                C1338OooO00o BsUTWEAMAI = oooOOO2.BsUTWEAMAI();
                C1345OooO0oo SJowARcXwM = oooOOO2.SJowARcXwM();
                if (SJowARcXwM == null) {
                    SJowARcXwM = C1345OooO0oo.Normal;
                }
                C1342OooO0o R7N8DF4OVS = oooOOO2.R7N8DF4OVS();
                if (R7N8DF4OVS != null) {
                    i2 = R7N8DF4OVS.BsUTWEAMAI();
                } else {
                    i2 = C1342OooO0o.Normal;
                }
                C1344OooO0oO cWbN6pumKk = oooOOO2.cWbN6pumKk();
                if (cWbN6pumKk != null) {
                    i3 = cWbN6pumKk.cWbN6pumKk();
                } else {
                    i3 = C1344OooO0oO.All;
                }
                OooooOo2 = ((androidx.compose.ui.text.font.Wja3o2vx62) oyIbF7L6XB2).R7N8DF4OVS(BsUTWEAMAI, SJowARcXwM, i2, i3);
                dxDJysLV5r.o000000(OooooOo2);
            }
            dxDJysLV5r.OooOo(false);
            o00000O o00000o = (o00000O) OooooOo2;
            Object[] objArr = {wja3o2vx62, oyIbF7L6XB2, this.$textStyle, layoutDirection, m117invoke$lambda3(o00000o)};
            dxDJysLV5r.o0ooOO0(-568225417);
            boolean z = false;
            for (int i5 = 0; i5 < 5; i5++) {
                z |= dxDJysLV5r.OooO0oO(objArr[i5]);
            }
            Object OooooOo3 = dxDJysLV5r.OooooOo();
            if (z || OooooOo3 == C3058R7N8DF4OVS.HISPj7KHQ7()) {
                OooooOo3 = Integer.valueOf((int) (C2062OooO0o0.HISPj7KHQ7(oooOOO2, wja3o2vx62, oyIbF7L6XB2, C2062OooO0o0.eyd3OXAZgV(), 1) & 4294967295L));
                dxDJysLV5r.o000000(OooooOo3);
            }
            dxDJysLV5r.OooOo(false);
            int intValue = ((Number) OooooOo3).intValue();
            Object[] objArr2 = {wja3o2vx62, oyIbF7L6XB2, this.$textStyle, layoutDirection, m117invoke$lambda3(o00000o)};
            dxDJysLV5r.o0ooOO0(-568225417);
            boolean z2 = false;
            for (int i6 = 0; i6 < 5; i6++) {
                z2 |= dxDJysLV5r.OooO0oO(objArr2[i6]);
            }
            Object OooooOo4 = dxDJysLV5r.OooooOo();
            if (z2 || OooooOo4 == C3058R7N8DF4OVS.HISPj7KHQ7()) {
                OooooOo4 = Integer.valueOf((int) (C2062OooO0o0.HISPj7KHQ7(oooOOO2, wja3o2vx62, oyIbF7L6XB2, C2062OooO0o0.eyd3OXAZgV() + 10 + C2062OooO0o0.eyd3OXAZgV(), 2) & 4294967295L));
                dxDJysLV5r.o000000(OooooOo4);
            }
            dxDJysLV5r.OooOo(false);
            OooO0O0 SJowARcXwM2 = OooO.SJowARcXwM(oyIbF7L6XB, 0.0f, wja3o2vx62.Oooo0o0(((this.$maxLines - 1) * (((Number) OooooOo4).intValue() - intValue)) + intValue), 1);
            dxDJysLV5r.OooOo(false);
            return SJowARcXwM2;
        }
        throw new IllegalArgumentException("maxLines must be greater than 0".toString());
    }
}
