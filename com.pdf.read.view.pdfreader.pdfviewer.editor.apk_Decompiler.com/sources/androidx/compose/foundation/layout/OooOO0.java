package androidx.compose.foundation.layout;

import androidx.compose.ui.layout.BsUTWEAMAI;
import kotlin.collections.HISPj7KHQ7;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o0000OO.C1178OooOO0o;
import oOOO0O0O.o0000OO.C1179OooOOOo;
import oOOO0O0O.o0000OO.C1186OooOoO;
import oOOO0O0O.o0000OO.OooO0O0;
import oOOO0O0O.o0000OO.OooOOO;
import oOOO0O0O.o0000Oo0.C1239Oooo;
import oOOO0O0O.o000Ooo.C1482DxDJysLV5r;
import oOOO0O0O.o000Ooo.C1483HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;

public final class OooOO0 extends C1239Oooo implements BsUTWEAMAI {
    private final boolean enforceIncoming;
    private final float maxHeight;
    private final float maxWidth;
    private final float minHeight;
    private final float minWidth;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public OooOO0(float f, float f2, float f3, float f4, boolean z, Function1 function1, int i) {
        this((i & 1) != 0 ? C1482DxDJysLV5r.Unspecified : f, (i & 2) != 0 ? C1482DxDJysLV5r.Unspecified : f2, (i & 4) != 0 ? C1482DxDJysLV5r.Unspecified : f3, (i & 8) != 0 ? C1482DxDJysLV5r.Unspecified : f4, z, function1);
    }

    public final int BsUTWEAMAI(C1179OooOOOo oooOOOo, OooO0O0 oooO0O0, int i) {
        C8255OooO0o0.OooOOO0(oooOOOo, "<this>");
        C8255OooO0o0.OooOOO0(oooO0O0, "measurable");
        long R7N8DF4OVS = R7N8DF4OVS(oooOOOo);
        return C1483HISPj7KHQ7.cWbN6pumKk(R7N8DF4OVS) ? C1483HISPj7KHQ7.OyIbF7L6XB(R7N8DF4OVS) : C8275HISPj7KHQ7.OooOOo(oooO0O0.DxDJysLV5r(i), R7N8DF4OVS);
    }

    public final OooOOO HISPj7KHQ7(C1179OooOOOo oooOOOo, C1178OooOO0o oooOO0o, long j) {
        long j2;
        int i;
        int i2;
        int i3;
        int i4;
        C8255OooO0o0.OooOOO0(oooOOOo, "$this$measure");
        C8255OooO0o0.OooOOO0(oooOO0o, "measurable");
        long R7N8DF4OVS = R7N8DF4OVS(oooOOOo);
        if (this.enforceIncoming) {
            j2 = C8275HISPj7KHQ7.OooOOOo(j, R7N8DF4OVS);
        } else {
            if (!C1482DxDJysLV5r.eyd3OXAZgV(this.minWidth, C1482DxDJysLV5r.Unspecified)) {
                i = C1483HISPj7KHQ7.OooO0O0(R7N8DF4OVS);
            } else {
                i = C1483HISPj7KHQ7.OooO0O0(j);
                int OyIbF7L6XB = C1483HISPj7KHQ7.OyIbF7L6XB(R7N8DF4OVS);
                if (i > OyIbF7L6XB) {
                    i = OyIbF7L6XB;
                }
            }
            if (!C1482DxDJysLV5r.eyd3OXAZgV(this.maxWidth, C1482DxDJysLV5r.Unspecified)) {
                i2 = C1483HISPj7KHQ7.OyIbF7L6XB(R7N8DF4OVS);
            } else {
                i2 = C1483HISPj7KHQ7.OyIbF7L6XB(j);
                int OooO0O0 = C1483HISPj7KHQ7.OooO0O0(R7N8DF4OVS);
                if (i2 < OooO0O0) {
                    i2 = OooO0O0;
                }
            }
            if (!C1482DxDJysLV5r.eyd3OXAZgV(this.minHeight, C1482DxDJysLV5r.Unspecified)) {
                i3 = C1483HISPj7KHQ7.OooO00o(R7N8DF4OVS);
            } else {
                i3 = C1483HISPj7KHQ7.OooO00o(j);
                int SJowARcXwM = C1483HISPj7KHQ7.SJowARcXwM(R7N8DF4OVS);
                if (i3 > SJowARcXwM) {
                    i3 = SJowARcXwM;
                }
            }
            if (!C1482DxDJysLV5r.eyd3OXAZgV(this.maxHeight, C1482DxDJysLV5r.Unspecified)) {
                i4 = C1483HISPj7KHQ7.SJowARcXwM(R7N8DF4OVS);
            } else {
                i4 = C1483HISPj7KHQ7.SJowARcXwM(j);
                int OooO00o = C1483HISPj7KHQ7.OooO00o(R7N8DF4OVS);
                if (i4 < OooO00o) {
                    i4 = OooO00o;
                }
            }
            j2 = C8275HISPj7KHQ7.HISPj7KHQ7(i, i2, i3, i4);
        }
        C1186OooOoO cWbN6pumKk = oooOO0o.cWbN6pumKk(j2);
        return oooOOOo.OooOooo(cWbN6pumKk.OooOoOO(), cWbN6pumKk.OooO0oO(), HISPj7KHQ7.BsUTWEAMAI(), new SizeModifier$measure$1(cWbN6pumKk));
    }

    public final int OyIbF7L6XB(C1179OooOOOo oooOOOo, OooO0O0 oooO0O0, int i) {
        C8255OooO0o0.OooOOO0(oooOOOo, "<this>");
        C8255OooO0o0.OooOOO0(oooO0O0, "measurable");
        long R7N8DF4OVS = R7N8DF4OVS(oooOOOo);
        return C1483HISPj7KHQ7.cWbN6pumKk(R7N8DF4OVS) ? C1483HISPj7KHQ7.OyIbF7L6XB(R7N8DF4OVS) : C8275HISPj7KHQ7.OooOOo(oooO0O0.BsUTWEAMAI(i), R7N8DF4OVS);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0070, code lost:
        if (r4 != Integer.MAX_VALUE) goto L_0x0074;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final long R7N8DF4OVS(oOOO0O0O.o000Ooo.C1491Wja3o2vx62 r8) {
        /*
            r7 = this;
            float r0 = r7.maxWidth
            float r1 = oOOO0O0O.o000Ooo.C1482DxDJysLV5r.Unspecified
            boolean r0 = oOOO0O0O.o000Ooo.C1482DxDJysLV5r.eyd3OXAZgV(r0, r1)
            r1 = 2147483647(0x7fffffff, float:NaN)
            r2 = 0
            if (r0 != 0) goto L_0x002d
            float r0 = r7.maxWidth
            oOOO0O0O.o000Ooo.DxDJysLV5r r3 = new oOOO0O0O.o000Ooo.DxDJysLV5r
            r3.<init>(r0)
            float r0 = (float) r2
            oOOO0O0O.o000Ooo.DxDJysLV5r r4 = new oOOO0O0O.o000Ooo.DxDJysLV5r
            r4.<init>(r0)
            int r0 = r3.compareTo(r4)
            if (r0 >= 0) goto L_0x0024
            r3 = r4
        L_0x0024:
            float r0 = r3.BsUTWEAMAI()
            int r0 = r8.OooOo00(r0)
            goto L_0x002e
        L_0x002d:
            r0 = r1
        L_0x002e:
            float r3 = r7.maxHeight
            float r4 = oOOO0O0O.o000Ooo.C1482DxDJysLV5r.Unspecified
            boolean r3 = oOOO0O0O.o000Ooo.C1482DxDJysLV5r.eyd3OXAZgV(r3, r4)
            if (r3 != 0) goto L_0x0057
            float r3 = r7.maxHeight
            oOOO0O0O.o000Ooo.DxDJysLV5r r4 = new oOOO0O0O.o000Ooo.DxDJysLV5r
            r4.<init>(r3)
            float r3 = (float) r2
            oOOO0O0O.o000Ooo.DxDJysLV5r r5 = new oOOO0O0O.o000Ooo.DxDJysLV5r
            r5.<init>(r3)
            int r3 = r4.compareTo(r5)
            if (r3 >= 0) goto L_0x004e
            r4 = r5
        L_0x004e:
            float r3 = r4.BsUTWEAMAI()
            int r3 = r8.OooOo00(r3)
            goto L_0x0058
        L_0x0057:
            r3 = r1
        L_0x0058:
            float r4 = r7.minWidth
            float r5 = oOOO0O0O.o000Ooo.C1482DxDJysLV5r.Unspecified
            boolean r4 = oOOO0O0O.o000Ooo.C1482DxDJysLV5r.eyd3OXAZgV(r4, r5)
            if (r4 != 0) goto L_0x0073
            float r4 = r7.minWidth
            int r4 = r8.OooOo00(r4)
            if (r4 <= r0) goto L_0x006d
            r4 = r0
        L_0x006d:
            if (r4 >= 0) goto L_0x0070
            r4 = r2
        L_0x0070:
            if (r4 == r1) goto L_0x0073
            goto L_0x0074
        L_0x0073:
            r4 = r2
        L_0x0074:
            float r5 = r7.minHeight
            float r6 = oOOO0O0O.o000Ooo.C1482DxDJysLV5r.Unspecified
            boolean r5 = oOOO0O0O.o000Ooo.C1482DxDJysLV5r.eyd3OXAZgV(r5, r6)
            if (r5 != 0) goto L_0x008f
            float r5 = r7.minHeight
            int r8 = r8.OooOo00(r5)
            if (r8 <= r3) goto L_0x0089
            r8 = r3
        L_0x0089:
            if (r8 >= 0) goto L_0x008c
            r8 = r2
        L_0x008c:
            if (r8 == r1) goto L_0x008f
            r2 = r8
        L_0x008f:
            long r0 = oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7.HISPj7KHQ7(r4, r0, r2, r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.layout.OooOO0.R7N8DF4OVS(oOOO0O0O.o000Ooo.Wja3o2vx62):long");
    }

    public final int cWbN6pumKk(C1179OooOOOo oooOOOo, OooO0O0 oooO0O0, int i) {
        C8255OooO0o0.OooOOO0(oooOOOo, "<this>");
        C8255OooO0o0.OooOOO0(oooO0O0, "measurable");
        long R7N8DF4OVS = R7N8DF4OVS(oooOOOo);
        return C1483HISPj7KHQ7.R7N8DF4OVS(R7N8DF4OVS) ? C1483HISPj7KHQ7.SJowARcXwM(R7N8DF4OVS) : C8275HISPj7KHQ7.OooOOo0(oooO0O0.eyd3OXAZgV(i), R7N8DF4OVS);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof OooOO0)) {
            return false;
        }
        OooOO0 oooOO0 = (OooOO0) obj;
        return C1482DxDJysLV5r.eyd3OXAZgV(this.minWidth, oooOO0.minWidth) && C1482DxDJysLV5r.eyd3OXAZgV(this.minHeight, oooOO0.minHeight) && C1482DxDJysLV5r.eyd3OXAZgV(this.maxWidth, oooOO0.maxWidth) && C1482DxDJysLV5r.eyd3OXAZgV(this.maxHeight, oooOO0.maxHeight) && this.enforceIncoming == oooOO0.enforceIncoming;
    }

    public final int eyd3OXAZgV(C1179OooOOOo oooOOOo, OooO0O0 oooO0O0, int i) {
        C8255OooO0o0.OooOOO0(oooOOOo, "<this>");
        C8255OooO0o0.OooOOO0(oooO0O0, "measurable");
        long R7N8DF4OVS = R7N8DF4OVS(oooOOOo);
        return C1483HISPj7KHQ7.R7N8DF4OVS(R7N8DF4OVS) ? C1483HISPj7KHQ7.SJowARcXwM(R7N8DF4OVS) : C8275HISPj7KHQ7.OooOOo0(oooO0O0.HISPj7KHQ7(i), R7N8DF4OVS);
    }

    public final int hashCode() {
        return C0810OooO0o.HISPj7KHQ7(this.maxHeight, C0810OooO0o.HISPj7KHQ7(this.maxWidth, C0810OooO0o.HISPj7KHQ7(this.minHeight, Float.hashCode(this.minWidth) * 31, 31), 31), 31);
    }

    public OooOO0(float f, float f2, float f3, float f4, boolean z, Function1 function1) {
        super(function1);
        this.minWidth = f;
        this.minHeight = f2;
        this.maxWidth = f3;
        this.maxHeight = f4;
        this.enforceIncoming = z;
    }
}
