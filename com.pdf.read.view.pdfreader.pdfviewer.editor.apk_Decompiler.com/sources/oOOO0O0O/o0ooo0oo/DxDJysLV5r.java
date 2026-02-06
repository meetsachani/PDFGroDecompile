package oOOO0O0O.o0OOO0oO;

import oOOO0O0O.OoooOoo.C0810OooO0o;

public final class DxDJysLV5r {
    public final boolean BsUTWEAMAI;
    public final float DxDJysLV5r;
    public final int HISPj7KHQ7;
    public final boolean R7N8DF4OVS;
    public final int Wja3o2vx62;
    public final boolean cWbN6pumKk;
    public final int eyd3OXAZgV;

    public DxDJysLV5r(int i, int i2, int i3, float f, boolean z, boolean z2, boolean z3) {
        this.HISPj7KHQ7 = i;
        this.eyd3OXAZgV = i2;
        this.Wja3o2vx62 = i3;
        this.DxDJysLV5r = f;
        this.BsUTWEAMAI = z;
        this.R7N8DF4OVS = z2;
        this.cWbN6pumKk = z3;
    }

    public static DxDJysLV5r HISPj7KHQ7(int i, int i2, boolean z, boolean z2, boolean z3) {
        float f;
        int i3;
        int min;
        float f2;
        if (z) {
            f = 1.0f;
            i3 = i2;
        } else {
            if (i2 <= 0) {
                min = 0;
                f2 = 0.0f;
            } else {
                min = Math.min(i, i2);
                f2 = ((float) min) / ((float) i2);
            }
            i3 = min;
            f = f2;
        }
        return new DxDJysLV5r(i3, i2, i2 - i3, f, z, z2, z3);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0006, code lost:
        r4 = (oOOO0O0O.o0OOO0oO.DxDJysLV5r) r4;
        r0 = r4.HISPj7KHQ7;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r4) {
        /*
            r3 = this;
            boolean r0 = r4 instanceof oOOO0O0O.o0OOO0oO.DxDJysLV5r
            r1 = 0
            if (r0 != 0) goto L_0x0006
            return r1
        L_0x0006:
            oOOO0O0O.o0OOO0oO.DxDJysLV5r r4 = (oOOO0O0O.o0OOO0oO.DxDJysLV5r) r4
            int r0 = r4.HISPj7KHQ7
            int r2 = r3.HISPj7KHQ7
            if (r2 != r0) goto L_0x0027
            int r0 = r3.eyd3OXAZgV
            int r2 = r4.eyd3OXAZgV
            if (r0 != r2) goto L_0x0027
            boolean r0 = r3.BsUTWEAMAI
            boolean r2 = r4.BsUTWEAMAI
            if (r0 != r2) goto L_0x0027
            boolean r0 = r3.R7N8DF4OVS
            boolean r2 = r4.R7N8DF4OVS
            if (r0 != r2) goto L_0x0027
            boolean r0 = r3.cWbN6pumKk
            boolean r4 = r4.cWbN6pumKk
            if (r0 != r4) goto L_0x0027
            r1 = 1
        L_0x0027:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OOO0oO.DxDJysLV5r.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        return Boolean.hashCode(this.cWbN6pumKk) + C0810OooO0o.R7N8DF4OVS(C0810OooO0o.R7N8DF4OVS(((this.HISPj7KHQ7 * 13) + this.eyd3OXAZgV) * 13, 13, this.BsUTWEAMAI), 13, this.R7N8DF4OVS);
    }
}
