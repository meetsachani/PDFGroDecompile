package oOOO0O0O.OoooOoo;

import androidx.compose.animation.core.cWbN6pumKk;
import androidx.compose.runtime.BsUTWEAMAI;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.LinkedHashMap;
import java.util.Map;
import oOOO0O0O.Ooooo00.C0861OooOoo0;
import oOOO0O0O.Ooooo00.C0862OooOooO;
import oOOO0O0O.o000000o.DxDJysLV5r;
import oOOO0O0O.o000Ooo.C1488OyIbF7L6XB;
import oOOO0O0O.o00oO0o.C3031Oooo00o;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.o00oO0o.o00000O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.OoooOoo.DxDJysLV5r  reason: case insensitive filesystem */
public final class C0803DxDJysLV5r implements C0862OooOooO {
    private o00000O animatedSize;
    private DxDJysLV5r contentAlignment;
    private LayoutDirection layoutDirection;
    private final C3036Oooo0oO measuredSize$delegate = BsUTWEAMAI.cWbN6pumKk(new C1488OyIbF7L6XB(C1488OyIbF7L6XB.Zero), C3031Oooo00o.o0000Oo);
    private final Map<Object, o00000O> targetSizeMap = new LinkedHashMap();
    private final cWbN6pumKk transition;

    public C0803DxDJysLV5r(cWbN6pumKk cwbn6pumkk, DxDJysLV5r dxDJysLV5r, LayoutDirection layoutDirection2) {
        C8255OooO0o0.OooOOO0(cwbn6pumkk, "transition");
        C8255OooO0o0.OooOOO0(dxDJysLV5r, "contentAlignment");
        C8255OooO0o0.OooOOO0(layoutDirection2, "layoutDirection");
        this.transition = cwbn6pumkk;
        this.contentAlignment = dxDJysLV5r;
        this.layoutDirection = layoutDirection2;
    }

    public static final long BsUTWEAMAI(C0803DxDJysLV5r dxDJysLV5r) {
        o00000O o00000o = dxDJysLV5r.animatedSize;
        return o00000o != null ? ((C1488OyIbF7L6XB) o00000o.getValue()).DxDJysLV5r() : ((C1488OyIbF7L6XB) dxDJysLV5r.measuredSize$delegate.getValue()).DxDJysLV5r();
    }

    public static final long DxDJysLV5r(C0803DxDJysLV5r dxDJysLV5r, long j, long j2) {
        return ((oOOO0O0O.o000000o.cWbN6pumKk) dxDJysLV5r.contentAlignment).HISPj7KHQ7(j, j2, LayoutDirection.Ltr);
    }

    public final Object HISPj7KHQ7() {
        return this.transition.OooO0O0().HISPj7KHQ7();
    }

    public final void OooO00o(C0861OooOoo0 oooOoo0) {
        this.animatedSize = oooOoo0;
    }

    public final void OooO0O0(DxDJysLV5r dxDJysLV5r) {
        C8255OooO0o0.OooOOO0(dxDJysLV5r, "<set-?>");
        this.contentAlignment = dxDJysLV5r;
    }

    public final void OooO0OO(LayoutDirection layoutDirection2) {
        C8255OooO0o0.OooOOO0(layoutDirection2, "<set-?>");
        this.layoutDirection = layoutDirection2;
    }

    public final void OooO0Oo(long j) {
        this.measuredSize$delegate.setValue(new C1488OyIbF7L6XB(j));
    }

    public final cWbN6pumKk OyIbF7L6XB() {
        return this.transition;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v5, resolved type: oOOO0O0O.o000000o.OooO0O0} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.o000000o.OooO0O0 R7N8DF4OVS(androidx.compose.animation.R7N8DF4OVS r8, oOOO0O0O.o00oO0o.C3061cWbN6pumKk r9) {
        /*
            r7 = this;
            java.lang.String r0 = "contentTransform"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r8, r0)
            androidx.compose.runtime.DxDJysLV5r r9 = (androidx.compose.runtime.DxDJysLV5r) r9
            r0 = -1349251863(0xffffffffaf940ce9, float:-2.6930216E-10)
            r9.o0ooOO0(r0)
            r0 = 1157296644(0x44faf204, float:2007.563)
            r9.o0ooOO0(r0)
            boolean r1 = r9.OooO0oO(r7)
            java.lang.Object r2 = r9.OooooOo()
            if (r1 != 0) goto L_0x0023
            java.lang.Object r1 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r2 != r1) goto L_0x002e
        L_0x0023:
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            oOOO0O0O.o00oO0o.Oooo00o r2 = oOOO0O0O.o00oO0o.C3031Oooo00o.o0000Oo
            androidx.compose.runtime.ParcelableSnapshotMutableState r2 = androidx.compose.runtime.BsUTWEAMAI.cWbN6pumKk(r1, r2)
            r9.o000000(r2)
        L_0x002e:
            r1 = 0
            r9.OooOo(r1)
            oOOO0O0O.o00oO0o.Oooo0oO r2 = (oOOO0O0O.o00oO0o.C3036Oooo0oO) r2
            oOOO0O0O.OoooOoo.OooOOO r8 = r8.Wja3o2vx62()
            oOOO0O0O.o00oO0o.Oooo0oO r8 = androidx.compose.runtime.BsUTWEAMAI.OyIbF7L6XB(r8, r9)
            androidx.compose.animation.core.cWbN6pumKk r3 = r7.transition
            java.lang.Object r3 = r3.cWbN6pumKk()
            androidx.compose.animation.core.cWbN6pumKk r4 = r7.transition
            java.lang.Object r4 = r4.OooO0OO()
            boolean r3 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r3, r4)
            if (r3 == 0) goto L_0x0054
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            r2.setValue(r3)
            goto L_0x005f
        L_0x0054:
            java.lang.Object r3 = r8.getValue()
            if (r3 == 0) goto L_0x005f
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            r2.setValue(r3)
        L_0x005f:
            java.lang.Object r2 = r2.getValue()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            oOOO0O0O.o000000o.OyIbF7L6XB r3 = oOOO0O0O.o000000o.OyIbF7L6XB.o0000OO0
            r4 = 0
            if (r2 == 0) goto L_0x00b4
            androidx.compose.animation.core.cWbN6pumKk r2 = r7.transition
            oOOO0O0O.Ooooo00.Oooo0 r5 = androidx.compose.animation.core.SJowARcXwM.OooO00o()
            r6 = 2
            oOOO0O0O.Ooooo00.OooOoo r2 = androidx.compose.animation.core.BsUTWEAMAI.SJowARcXwM(r2, r5, r4, r9, r6)
            r9.o0ooOO0(r0)
            boolean r0 = r9.OooO0oO(r2)
            java.lang.Object r4 = r9.OooooOo()
            if (r0 != 0) goto L_0x008c
            java.lang.Object r0 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r4 != r0) goto L_0x00ad
        L_0x008c:
            java.lang.Object r0 = r8.getValue()
            oOOO0O0O.OoooOoo.OooOOO r0 = (oOOO0O0O.OoooOoo.C0817OooOOO) r0
            if (r0 == 0) goto L_0x009d
            oOOO0O0O.OoooOoo.OooOOOO r0 = (oOOO0O0O.OoooOoo.C0819OooOOOO) r0
            boolean r0 = r0.Wja3o2vx62()
            if (r0 != 0) goto L_0x009d
            goto L_0x00a1
        L_0x009d:
            oOOO0O0O.o000000o.OooO0O0 r3 = oOOO0O0O.oO0oOoO0.C8368OooOo0o.OooOo00(r3)
        L_0x00a1:
            androidx.compose.animation.eyd3OXAZgV r0 = new androidx.compose.animation.eyd3OXAZgV
            r0.<init>(r7, r2, r8)
            oOOO0O0O.o000000o.OooO0O0 r4 = r3.OoooO0O(r0)
            r9.o000000(r4)
        L_0x00ad:
            r9.OooOo(r1)
            r3 = r4
            oOOO0O0O.o000000o.OooO0O0 r3 = (oOOO0O0O.o000000o.OooO0O0) r3
            goto L_0x00b6
        L_0x00b4:
            r7.animatedSize = r4
        L_0x00b6:
            r9.OooOo(r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.OoooOoo.C0803DxDJysLV5r.R7N8DF4OVS(androidx.compose.animation.R7N8DF4OVS, oOOO0O0O.o00oO0o.cWbN6pumKk):oOOO0O0O.o000000o.OooO0O0");
    }

    public final Map SJowARcXwM() {
        return this.targetSizeMap;
    }

    public final Object Wja3o2vx62() {
        return this.transition.OooO0O0().Wja3o2vx62();
    }

    public final DxDJysLV5r cWbN6pumKk() {
        return this.contentAlignment;
    }
}
