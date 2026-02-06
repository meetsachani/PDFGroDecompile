package androidx.compose.foundation;

import androidx.compose.runtime.C0346OooO0Oo;
import androidx.compose.ui.graphics.painter.HISPj7KHQ7;
import androidx.compose.ui.semantics.eyd3OXAZgV;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000000o.C1079HISPj7KHQ7;
import oOOO0O0O.o000000o.DxDJysLV5r;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o000000o.OyIbF7L6XB;
import oOOO0O0O.o00000Oo.C1093OooOO0o;
import oOOO0O0O.o0000OO.BsUTWEAMAI;
import oOOO0O0O.o0000OO.R7N8DF4OVS;
import oOOO0O0O.o0000OOo.C1197HISPj7KHQ7;
import oOOO0O0O.o0000Oo0.o00O0O;
import oOOO0O0O.o000Ooo.C1491Wja3o2vx62;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C2996DxDJysLV5r;
import oOOO0O0O.o00oO0o.C3058R7N8DF4OVS;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.o00oO0o.o0OoOo0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;
import oOOO0O0O.oOOO0OO0.Wja3o2vx62;

final class ImageKt$Image$3 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ DxDJysLV5r $alignment;
    final /* synthetic */ float $alpha;
    final /* synthetic */ C1093OooOO0o $colorFilter;
    final /* synthetic */ String $contentDescription;
    final /* synthetic */ R7N8DF4OVS $contentScale;
    final /* synthetic */ OooO0O0 $modifier;
    final /* synthetic */ HISPj7KHQ7 $painter;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ImageKt$Image$3(HISPj7KHQ7 hISPj7KHQ7, String str, OooO0O0 oooO0O0, DxDJysLV5r dxDJysLV5r, R7N8DF4OVS r7n8df4ovs, float f, C1093OooOO0o oooOO0o, int i, int i2) {
        super(2);
        this.$painter = hISPj7KHQ7;
        this.$contentDescription = str;
        this.$modifier = oooO0O0;
        this.$alignment = dxDJysLV5r;
        this.$contentScale = r7n8df4ovs;
        this.$alpha = f;
        this.$colorFilter = oooOO0o;
        this.$$changed = i;
        this.$$default = i2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        HISPj7KHQ7 hISPj7KHQ7 = this.$painter;
        String str = this.$contentDescription;
        OooO0O0 oooO0O0 = this.$modifier;
        DxDJysLV5r dxDJysLV5r = this.$alignment;
        R7N8DF4OVS r7n8df4ovs = this.$contentScale;
        float f = this.$alpha;
        C1093OooOO0o oooOO0o = this.$colorFilter;
        int i2 = this.$$changed | 1;
        int i3 = this.$$default;
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "painter");
        androidx.compose.runtime.DxDJysLV5r dxDJysLV5r2 = (androidx.compose.runtime.DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r2.o0ooOOo(1142754848);
        int i4 = i3 & 4;
        OooO0O0 oooO0O02 = OyIbF7L6XB.o0000OO0;
        OooO0O0 oooO0O03 = i4 != 0 ? oooO0O02 : oooO0O0;
        DxDJysLV5r BsUTWEAMAI = (i3 & 8) != 0 ? C1079HISPj7KHQ7.BsUTWEAMAI() : dxDJysLV5r;
        R7N8DF4OVS HISPj7KHQ7 = (i3 & 16) != 0 ? BsUTWEAMAI.HISPj7KHQ7() : r7n8df4ovs;
        float f2 = (i3 & 32) != 0 ? 1.0f : f;
        C1093OooOO0o oooOO0o2 = (i3 & 64) != 0 ? null : oooOO0o;
        dxDJysLV5r2.o0ooOO0(-816794123);
        if (str != null) {
            dxDJysLV5r2.o0ooOO0(1157296644);
            boolean OooO0oO = dxDJysLV5r2.OooO0oO(str);
            Object OooooOo = dxDJysLV5r2.OooooOo();
            if (OooO0oO || OooooOo == C3058R7N8DF4OVS.HISPj7KHQ7()) {
                OooooOo = new ImageKt$Image$semantics$1$1(str);
                dxDJysLV5r2.o000000(OooooOo);
            }
            dxDJysLV5r2.OooOo(false);
            oooO0O02 = eyd3OXAZgV.Wja3o2vx62(oooO0O02, false, (Function1) OooooOo);
        }
        dxDJysLV5r2.OooOo(false);
        OooO0O0 Oooo0O0 = Wja3o2vx62.Oooo0O0(C8368OooOo0o.OooOo00(oooO0O03.OoooO0O(oooO0O02)), hISPj7KHQ7, BsUTWEAMAI, HISPj7KHQ7, f2, oooOO0o2, 2);
        SJowARcXwM sJowARcXwM = SJowARcXwM.HISPj7KHQ7;
        C1491Wja3o2vx62 wja3o2vx62 = (C1491Wja3o2vx62) C2371HISPj7KHQ7.R7N8DF4OVS(dxDJysLV5r2, -1323940314);
        LayoutDirection layoutDirection = (LayoutDirection) dxDJysLV5r2.OooOOOO(androidx.compose.ui.platform.OooO0O0.OooO00o());
        o00O0O o00o0o = (o00O0O) dxDJysLV5r2.OooOOOO(androidx.compose.ui.platform.OooO0O0.OooO0o0());
        C1197HISPj7KHQ7.cWbN6pumKk.getClass();
        Function0 HISPj7KHQ72 = androidx.compose.ui.node.HISPj7KHQ7.HISPj7KHQ7();
        androidx.compose.runtime.internal.HISPj7KHQ7 eyd3OXAZgV = androidx.compose.ui.layout.DxDJysLV5r.eyd3OXAZgV(Oooo0O0);
        if (dxDJysLV5r2.Oooo00O() instanceof C2996DxDJysLV5r) {
            dxDJysLV5r2.o0OOO0o();
            if (dxDJysLV5r2.Oooo()) {
                dxDJysLV5r2.OooOOOo(HISPj7KHQ72);
            } else {
                dxDJysLV5r2.o00000();
            }
            dxDJysLV5r2.OooOOoo();
            androidx.compose.runtime.BsUTWEAMAI.OooO00o(sJowARcXwM, androidx.compose.ui.node.HISPj7KHQ7.DxDJysLV5r(), dxDJysLV5r2);
            androidx.compose.runtime.BsUTWEAMAI.OooO00o(wja3o2vx62, androidx.compose.ui.node.HISPj7KHQ7.Wja3o2vx62(), dxDJysLV5r2);
            androidx.compose.runtime.BsUTWEAMAI.OooO00o(layoutDirection, androidx.compose.ui.node.HISPj7KHQ7.eyd3OXAZgV(), dxDJysLV5r2);
            androidx.compose.runtime.BsUTWEAMAI.OooO00o(o00o0o, androidx.compose.ui.node.HISPj7KHQ7.R7N8DF4OVS(), dxDJysLV5r2);
            dxDJysLV5r2.OooOo0o();
            C2371HISPj7KHQ7.OooOOOo(0, eyd3OXAZgV, new o0OoOo0(dxDJysLV5r2), dxDJysLV5r2, 2058660585);
            dxDJysLV5r2.o0ooOO0(-2077995625);
            dxDJysLV5r2.OooOo(false);
            dxDJysLV5r2.OooOo(false);
            dxDJysLV5r2.OooOo(true);
            dxDJysLV5r2.OooOo(false);
            C0346OooO0Oo OooOoo0 = dxDJysLV5r2.OooOoo0();
            if (OooOoo0 != null) {
                int i5 = i2;
                ImageKt$Image$3 imageKt$Image$3 = r1;
                ImageKt$Image$3 imageKt$Image$32 = new ImageKt$Image$3(hISPj7KHQ7, str, oooO0O03, BsUTWEAMAI, HISPj7KHQ7, f2, oooOO0o2, i5, i3);
                OooOoo0.OooOoO0(imageKt$Image$3);
                return;
            }
            return;
        }
        oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOO0();
        throw null;
    }
}
