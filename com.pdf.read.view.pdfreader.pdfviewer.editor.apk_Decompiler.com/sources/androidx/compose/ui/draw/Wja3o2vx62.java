package androidx.compose.ui.draw;

import androidx.compose.ui.graphics.painter.HISPj7KHQ7;
import androidx.compose.ui.layout.BsUTWEAMAI;
import com.moloco.sdk.acm.eventprocessing.eyd3OXAZgV;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000000o.DxDJysLV5r;
import oOOO0O0O.o000000o.cWbN6pumKk;
import oOOO0O0O.o00000O0.R7N8DF4OVS;
import oOOO0O0O.o00000Oo.C1093OooOO0o;
import oOOO0O0O.o0000OO.C1178OooOO0o;
import oOOO0O0O.o0000OO.C1179OooOOOo;
import oOOO0O0O.o0000OO.C1186OooOoO;
import oOOO0O0O.o0000OO.OooO0O0;
import oOOO0O0O.o0000OO.OooOOO;
import oOOO0O0O.o0000OOo.C1200OooO0oO;
import oOOO0O0O.o0000Oo0.C1239Oooo;
import oOOO0O0O.o0000Ooo.C1287Wja3o2vx62;
import oOOO0O0O.o000Ooo.C1483HISPj7KHQ7;
import oOOO0O0O.o000Ooo.C1492cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;

public final class Wja3o2vx62 extends C1239Oooo implements BsUTWEAMAI, R7N8DF4OVS {
    private final DxDJysLV5r alignment;
    private final float alpha;
    private final C1093OooOO0o colorFilter;
    private final oOOO0O0O.o0000OO.R7N8DF4OVS contentScale;
    private final HISPj7KHQ7 painter;
    private final boolean sizeToIntrinsics;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Wja3o2vx62(HISPj7KHQ7 hISPj7KHQ7, boolean z, DxDJysLV5r dxDJysLV5r, oOOO0O0O.o0000OO.R7N8DF4OVS r7n8df4ovs, float f, C1093OooOO0o oooOO0o, Function1 function1) {
        super(function1);
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "painter");
        C8255OooO0o0.OooOOO0(function1, "inspectorInfo");
        this.painter = hISPj7KHQ7;
        this.sizeToIntrinsics = z;
        this.alignment = dxDJysLV5r;
        this.contentScale = r7n8df4ovs;
        this.alpha = f;
        this.colorFilter = oooOO0o;
    }

    public static boolean OooO0O0(long j) {
        if (!oOOO0O0O.o00000OO.R7N8DF4OVS.DxDJysLV5r(j, oOOO0O0O.o00000OO.R7N8DF4OVS.Unspecified)) {
            float cWbN6pumKk = oOOO0O0O.o00000OO.R7N8DF4OVS.cWbN6pumKk(j);
            return !Float.isInfinite(cWbN6pumKk) && !Float.isNaN(cWbN6pumKk);
        }
    }

    public static boolean SJowARcXwM(long j) {
        if (!oOOO0O0O.o00000OO.R7N8DF4OVS.DxDJysLV5r(j, oOOO0O0O.o00000OO.R7N8DF4OVS.Unspecified)) {
            float BsUTWEAMAI = oOOO0O0O.o00000OO.R7N8DF4OVS.BsUTWEAMAI(j);
            return !Float.isInfinite(BsUTWEAMAI) && !Float.isNaN(BsUTWEAMAI);
        }
    }

    public final int BsUTWEAMAI(C1179OooOOOo oooOOOo, OooO0O0 oooO0O0, int i) {
        C8255OooO0o0.OooOOO0(oooOOOo, "<this>");
        C8255OooO0o0.OooOOO0(oooO0O0, "measurable");
        if (!R7N8DF4OVS()) {
            return oooO0O0.DxDJysLV5r(i);
        }
        long OooO0Oo = OooO0Oo(C8275HISPj7KHQ7.Wja3o2vx62(0, i, 7));
        return Math.max(C1483HISPj7KHQ7.OooO0O0(OooO0Oo), oooO0O0.DxDJysLV5r(i));
    }

    public final OooOOO HISPj7KHQ7(C1179OooOOOo oooOOOo, C1178OooOO0o oooOO0o, long j) {
        C8255OooO0o0.OooOOO0(oooOOOo, "$this$measure");
        C8255OooO0o0.OooOOO0(oooOO0o, "measurable");
        C1186OooOoO cWbN6pumKk = oooOO0o.cWbN6pumKk(OooO0Oo(j));
        return oooOOOo.OooOooo(cWbN6pumKk.OooOoOO(), cWbN6pumKk.OooO0oO(), kotlin.collections.HISPj7KHQ7.BsUTWEAMAI(), new PainterModifier$measure$1(cWbN6pumKk));
    }

    public final long OooO0Oo(long j) {
        boolean z = false;
        boolean z2 = C1483HISPj7KHQ7.BsUTWEAMAI(j) && C1483HISPj7KHQ7.DxDJysLV5r(j);
        if (C1483HISPj7KHQ7.cWbN6pumKk(j) && C1483HISPj7KHQ7.R7N8DF4OVS(j)) {
            z = true;
        }
        if ((R7N8DF4OVS() || !z2) && !z) {
            long SJowARcXwM = this.painter.SJowARcXwM();
            long SJowARcXwM2 = oOOO0O0O.o00O00O.HISPj7KHQ7.SJowARcXwM((float) C8275HISPj7KHQ7.OooOOo(OooO0O0(SJowARcXwM) ? C8275HISPj7KHQ7.OoooOO0(oOOO0O0O.o00000OO.R7N8DF4OVS.cWbN6pumKk(SJowARcXwM)) : C1483HISPj7KHQ7.OooO0O0(j), j), (float) C8275HISPj7KHQ7.OooOOo0(SJowARcXwM(SJowARcXwM) ? C8275HISPj7KHQ7.OoooOO0(oOOO0O0O.o00000OO.R7N8DF4OVS.BsUTWEAMAI(SJowARcXwM)) : C1483HISPj7KHQ7.OooO00o(j), j));
            if (R7N8DF4OVS()) {
                long SJowARcXwM3 = oOOO0O0O.o00O00O.HISPj7KHQ7.SJowARcXwM(!OooO0O0(this.painter.SJowARcXwM()) ? oOOO0O0O.o00000OO.R7N8DF4OVS.cWbN6pumKk(SJowARcXwM2) : oOOO0O0O.o00000OO.R7N8DF4OVS.cWbN6pumKk(this.painter.SJowARcXwM()), !SJowARcXwM(this.painter.SJowARcXwM()) ? oOOO0O0O.o00000OO.R7N8DF4OVS.BsUTWEAMAI(SJowARcXwM2) : oOOO0O0O.o00000OO.R7N8DF4OVS.BsUTWEAMAI(this.painter.SJowARcXwM()));
                SJowARcXwM2 = (oOOO0O0O.o00000OO.R7N8DF4OVS.cWbN6pumKk(SJowARcXwM2) == 0.0f || oOOO0O0O.o00000OO.R7N8DF4OVS.BsUTWEAMAI(SJowARcXwM2) == 0.0f) ? oOOO0O0O.o00000OO.R7N8DF4OVS.Zero : oOOO0O0O.o00O00O.HISPj7KHQ7.OooOoO(SJowARcXwM3, this.contentScale.HISPj7KHQ7(SJowARcXwM3, SJowARcXwM2));
            }
            return C1483HISPj7KHQ7.Wja3o2vx62(j, C8275HISPj7KHQ7.OooOOo(C8275HISPj7KHQ7.OoooOO0(oOOO0O0O.o00000OO.R7N8DF4OVS.cWbN6pumKk(SJowARcXwM2)), j), 0, C8275HISPj7KHQ7.OooOOo0(C8275HISPj7KHQ7.OoooOO0(oOOO0O0O.o00000OO.R7N8DF4OVS.BsUTWEAMAI(SJowARcXwM2)), j), 0, 10);
        }
        return C1483HISPj7KHQ7.Wja3o2vx62(j, C1483HISPj7KHQ7.OyIbF7L6XB(j), 0, C1483HISPj7KHQ7.SJowARcXwM(j), 0, 10);
    }

    public final void OooOOO(C1200OooO0oO oooO0oO) {
        long SJowARcXwM = this.painter.SJowARcXwM();
        long SJowARcXwM2 = oOOO0O0O.o00O00O.HISPj7KHQ7.SJowARcXwM(OooO0O0(SJowARcXwM) ? oOOO0O0O.o00000OO.R7N8DF4OVS.cWbN6pumKk(SJowARcXwM) : oOOO0O0O.o00000OO.R7N8DF4OVS.cWbN6pumKk(oooO0oO.SJowARcXwM()), SJowARcXwM(SJowARcXwM) ? oOOO0O0O.o00000OO.R7N8DF4OVS.BsUTWEAMAI(SJowARcXwM) : oOOO0O0O.o00000OO.R7N8DF4OVS.BsUTWEAMAI(oooO0oO.SJowARcXwM()));
        long Wja3o2vx62 = (oOOO0O0O.o00000OO.R7N8DF4OVS.cWbN6pumKk(oooO0oO.SJowARcXwM()) == 0.0f || oOOO0O0O.o00000OO.R7N8DF4OVS.BsUTWEAMAI(oooO0oO.SJowARcXwM()) == 0.0f) ? oOOO0O0O.o00000OO.R7N8DF4OVS.Zero : oOOO0O0O.o00O00O.HISPj7KHQ7.OooOoO(SJowARcXwM2, this.contentScale.HISPj7KHQ7(SJowARcXwM2, oooO0oO.SJowARcXwM()));
        long HISPj7KHQ7 = ((cWbN6pumKk) this.alignment).HISPj7KHQ7(C9591OooOO0o.eyd3OXAZgV(C8275HISPj7KHQ7.OoooOO0(oOOO0O0O.o00000OO.R7N8DF4OVS.cWbN6pumKk(Wja3o2vx62)), C8275HISPj7KHQ7.OoooOO0(oOOO0O0O.o00000OO.R7N8DF4OVS.BsUTWEAMAI(Wja3o2vx62))), C9591OooOO0o.eyd3OXAZgV(C8275HISPj7KHQ7.OoooOO0(oOOO0O0O.o00000OO.R7N8DF4OVS.cWbN6pumKk(oooO0oO.SJowARcXwM())), C8275HISPj7KHQ7.OoooOO0(oOOO0O0O.o00000OO.R7N8DF4OVS.BsUTWEAMAI(oooO0oO.SJowARcXwM()))), oooO0oO.getLayoutDirection());
        int i = C1492cWbN6pumKk.HISPj7KHQ7;
        float f = (float) ((int) (HISPj7KHQ7 >> 32));
        float f2 = (float) ((int) (HISPj7KHQ7 & 4294967295L));
        ((eyd3OXAZgV) ((C1287Wja3o2vx62) oooO0oO.OoooO0()).eyd3OXAZgV()).OooOOOO(f, f2);
        this.painter.cWbN6pumKk(oooO0oO, Wja3o2vx62, this.alpha, this.colorFilter);
        ((eyd3OXAZgV) ((C1287Wja3o2vx62) oooO0oO.OoooO0()).eyd3OXAZgV()).OooOOOO(-f, -f2);
        oooO0oO.DxDJysLV5r();
    }

    public final int OyIbF7L6XB(C1179OooOOOo oooOOOo, OooO0O0 oooO0O0, int i) {
        C8255OooO0o0.OooOOO0(oooOOOo, "<this>");
        C8255OooO0o0.OooOOO0(oooO0O0, "measurable");
        if (!R7N8DF4OVS()) {
            return oooO0O0.BsUTWEAMAI(i);
        }
        long OooO0Oo = OooO0Oo(C8275HISPj7KHQ7.Wja3o2vx62(0, i, 7));
        return Math.max(C1483HISPj7KHQ7.OooO0O0(OooO0Oo), oooO0O0.BsUTWEAMAI(i));
    }

    public final boolean R7N8DF4OVS() {
        if (this.sizeToIntrinsics) {
            long SJowARcXwM = this.painter.SJowARcXwM();
            int i = oOOO0O0O.o00000OO.R7N8DF4OVS.HISPj7KHQ7;
            if (SJowARcXwM != oOOO0O0O.o00000OO.R7N8DF4OVS.Unspecified) {
                return true;
            }
        }
        return false;
    }

    public final int cWbN6pumKk(C1179OooOOOo oooOOOo, OooO0O0 oooO0O0, int i) {
        C8255OooO0o0.OooOOO0(oooOOOo, "<this>");
        C8255OooO0o0.OooOOO0(oooO0O0, "measurable");
        if (!R7N8DF4OVS()) {
            return oooO0O0.eyd3OXAZgV(i);
        }
        long OooO0Oo = OooO0Oo(C8275HISPj7KHQ7.Wja3o2vx62(i, 0, 13));
        return Math.max(C1483HISPj7KHQ7.OooO00o(OooO0Oo), oooO0O0.eyd3OXAZgV(i));
    }

    public final boolean equals(Object obj) {
        Wja3o2vx62 wja3o2vx62 = obj instanceof Wja3o2vx62 ? (Wja3o2vx62) obj : null;
        return wja3o2vx62 != null && C8255OooO0o0.OooO0o(this.painter, wja3o2vx62.painter) && this.sizeToIntrinsics == wja3o2vx62.sizeToIntrinsics && C8255OooO0o0.OooO0o(this.alignment, wja3o2vx62.alignment) && C8255OooO0o0.OooO0o(this.contentScale, wja3o2vx62.contentScale) && this.alpha == wja3o2vx62.alpha && C8255OooO0o0.OooO0o(this.colorFilter, wja3o2vx62.colorFilter);
    }

    public final int eyd3OXAZgV(C1179OooOOOo oooOOOo, OooO0O0 oooO0O0, int i) {
        C8255OooO0o0.OooOOO0(oooOOOo, "<this>");
        C8255OooO0o0.OooOOO0(oooO0O0, "measurable");
        if (!R7N8DF4OVS()) {
            return oooO0O0.HISPj7KHQ7(i);
        }
        long OooO0Oo = OooO0Oo(C8275HISPj7KHQ7.Wja3o2vx62(i, 0, 13));
        return Math.max(C1483HISPj7KHQ7.OooO00o(OooO0Oo), oooO0O0.HISPj7KHQ7(i));
    }

    public final int hashCode() {
        int R7N8DF4OVS = C0810OooO0o.R7N8DF4OVS(this.painter.hashCode() * 31, 31, this.sizeToIntrinsics);
        int HISPj7KHQ7 = C0810OooO0o.HISPj7KHQ7(this.alpha, (this.contentScale.hashCode() + ((this.alignment.hashCode() + R7N8DF4OVS) * 31)) * 31, 31);
        C1093OooOO0o oooOO0o = this.colorFilter;
        return HISPj7KHQ7 + (oooOO0o != null ? oooOO0o.hashCode() : 0);
    }

    public final String toString() {
        return "PainterModifier(painter=" + this.painter + ", sizeToIntrinsics=" + this.sizeToIntrinsics + ", alignment=" + this.alignment + ", alpha=" + this.alpha + ", colorFilter=" + this.colorFilter + ')';
    }
}
