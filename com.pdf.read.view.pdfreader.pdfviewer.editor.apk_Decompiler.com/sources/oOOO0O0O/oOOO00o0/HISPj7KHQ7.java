package oOOO0O0O.oOOO00o0;

import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00oo000.OooO0O0;

public final class HISPj7KHQ7 {
    private int degree = 1;
    private int polynomial;

    public HISPj7KHQ7() {
        int i = 3;
        loop0:
        while (true) {
            if (i >= 4) {
                i = 0;
                break;
            }
            if (i != 0) {
                int OooO = OooO0O0.OooO(i) >>> 1;
                int i2 = 2;
                int i3 = 0;
                while (i3 < OooO) {
                    int OooOo0o = OooO0O0.OooOo0o(i2, i);
                    int OooOo0o2 = OooO0O0.OooOo0o(i2, i);
                    if (OooOo0o2 != 0) {
                        int OooO2 = 1 << OooO0O0.OooO(i);
                        int i4 = 0;
                        while (OooOo0o != 0) {
                            i4 = ((byte) (OooOo0o & 1)) == 1 ? i4 ^ OooOo0o2 : i4;
                            OooOo0o >>>= 1;
                            OooOo0o2 <<= 1;
                            if (OooOo0o2 >= OooO2) {
                                OooOo0o2 ^= i;
                            }
                        }
                        i2 = i4;
                    } else {
                        i2 = 0;
                    }
                    int i5 = i2 ^ 2;
                    int i6 = i;
                    while (i6 != 0) {
                        int OooOo0o3 = OooO0O0.OooOo0o(i5, i6);
                        i5 = i6;
                        i6 = OooOo0o3;
                    }
                    if (i5 == 1) {
                        i3++;
                    }
                }
                break loop0;
            }
            i += 2;
        }
        this.polynomial = i;
    }

    public final String HISPj7KHQ7(int i) {
        String str = "";
        for (int i2 = 0; i2 < this.degree; i2++) {
            str = C0810OooO0o.OooO0o((((byte) i) & 1) == 0 ? "0" : "1", str);
            i >>>= 1;
        }
        return str;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof HISPj7KHQ7)) {
            HISPj7KHQ7 hISPj7KHQ7 = (HISPj7KHQ7) obj;
            return this.degree == hISPj7KHQ7.degree && this.polynomial == hISPj7KHQ7.polynomial;
        }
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
