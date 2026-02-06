package oOOO0O0O.oOOO00Oo;

import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public final class Wja3o2vx62 {
    private int degree = 0;
    private int polynomial;

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v5, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v6, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v0, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v7, resolved type: byte} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public Wja3o2vx62(byte[] r9) {
        /*
            r8 = this;
            r8.<init>()
            r0 = 0
            r8.degree = r0
            int r1 = r9.length
            r2 = 4
            java.lang.String r3 = "byte array is not an encoded finite field"
            if (r1 != r2) goto L_0x0059
            byte r1 = r9[r0]
            r1 = r1 & 255(0xff, float:3.57E-43)
            r2 = 1
            byte r4 = r9[r2]
            r4 = r4 & 255(0xff, float:3.57E-43)
            int r4 = r4 << 8
            r1 = r1 | r4
            r4 = 2
            byte r5 = r9[r4]
            r5 = r5 & 255(0xff, float:3.57E-43)
            int r5 = r5 << 16
            r1 = r1 | r5
            r5 = 3
            byte r9 = r9[r5]
            r9 = r9 & 255(0xff, float:3.57E-43)
            int r9 = r9 << 24
            r9 = r9 | r1
            r8.polynomial = r9
            if (r9 == 0) goto L_0x0053
            int r1 = oOOO0O0O.o00O0O.SJowARcXwM.OooOO0o(r9)
            int r1 = r1 >>> r2
        L_0x0031:
            if (r0 >= r1) goto L_0x004a
            int r4 = oOOO0O0O.o00O0O.SJowARcXwM.OooOo0o(r4, r4, r9)
            r5 = r4 ^ 2
            r6 = r5
            r5 = r9
        L_0x003b:
            if (r5 == 0) goto L_0x0045
            int r6 = oOOO0O0O.o00O0O.SJowARcXwM.OooOoO0(r6, r5)
            r7 = r6
            r6 = r5
            r5 = r7
            goto L_0x003b
        L_0x0045:
            if (r6 != r2) goto L_0x0053
            int r0 = r0 + 1
            goto L_0x0031
        L_0x004a:
            int r9 = r8.polynomial
            int r9 = oOOO0O0O.o00O0O.SJowARcXwM.OooOO0o(r9)
            r8.degree = r9
            return
        L_0x0053:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            r9.<init>(r3)
            throw r9
        L_0x0059:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            r9.<init>(r3)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oOOO00Oo.Wja3o2vx62.<init>(byte[]):void");
    }

    public final boolean BsUTWEAMAI(int i) {
        int i2 = this.degree;
        return i2 == 31 ? i >= 0 : i >= 0 && i < (1 << i2);
    }

    public final int DxDJysLV5r(int i) {
        int i2 = (1 << this.degree) - 2;
        if (i2 == 0) {
            return 1;
        }
        if (i == 0) {
            return 0;
        }
        if (i == 1) {
            return 1;
        }
        if (i2 < 0) {
            i = DxDJysLV5r(i);
            i2 = -i2;
        }
        int i3 = 1;
        while (i2 != 0) {
            if ((i2 & 1) == 1) {
                i3 = SJowARcXwM.OooOo0o(i3, i, this.polynomial);
            }
            i = SJowARcXwM.OooOo0o(i, i, this.polynomial);
            i2 >>>= 1;
        }
        return i3;
    }

    public final String HISPj7KHQ7(int i) {
        String str = "";
        for (int i2 = 0; i2 < this.degree; i2++) {
            str = C0810OooO0o.OooO0o((((byte) i) & 1) == 0 ? "0" : "1", str);
            i >>>= 1;
        }
        return str;
    }

    public final int R7N8DF4OVS(int i, int i2) {
        return SJowARcXwM.OooOo0o(i, i2, this.polynomial);
    }

    public final int Wja3o2vx62() {
        return this.degree;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof Wja3o2vx62)) {
            Wja3o2vx62 wja3o2vx62 = (Wja3o2vx62) obj;
            return this.degree == wja3o2vx62.degree && this.polynomial == wja3o2vx62.polynomial;
        }
    }

    public final byte[] eyd3OXAZgV() {
        int i = this.polynomial;
        return new byte[]{(byte) i, (byte) (i >>> 8), (byte) (i >>> 16), (byte) (i >>> 24)};
    }

    public final int hashCode() {
        return this.polynomial;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Finite Field GF(2^");
        sb.append(this.degree);
        sb.append(") = GF(2)[X]/<");
        int i = this.polynomial;
        if (i == 0) {
            str = "0";
        } else {
            String str2 = ((byte) (i & 1)) == 1 ? "1" : "";
            int i2 = i >>> 1;
            int i3 = 1;
            while (i2 != 0) {
                if (((byte) (i2 & 1)) == 1) {
                    str2 = OooOOO0.OyIbF7L6XB(str2, "+x^", i3);
                }
                i2 >>>= 1;
                i3++;
            }
            str = str2;
        }
        return C2371HISPj7KHQ7.OooO0oO(sb, str, "> ");
    }
}
