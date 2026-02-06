package oOOO0O0O.oOOO00Oo;

import com.inmobi.commons.core.configs.AdConfig;
import com.ironsource.d9;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;

public final class DxDJysLV5r {
    private int[] perm;

    public DxDJysLV5r(byte[] bArr) {
        int i;
        if (bArr.length > 4) {
            int R7N8DF4OVS = HISPj7KHQ7.R7N8DF4OVS(0, bArr);
            int i2 = R7N8DF4OVS - 1;
            int i3 = eyd3OXAZgV.HISPj7KHQ7;
            if (i2 == 0) {
                i = 1;
            } else {
                i = 0;
                for (i2 = i2 < 0 ? -i2 : i2; i2 > 0; i2 >>>= 8) {
                    i++;
                }
            }
            if (bArr.length == (R7N8DF4OVS * i) + 4) {
                this.perm = new int[R7N8DF4OVS];
                for (int i4 = 0; i4 < R7N8DF4OVS; i4++) {
                    int[] iArr = this.perm;
                    int i5 = (i4 * i) + 4;
                    int i6 = 0;
                    for (int i7 = i - 1; i7 >= 0; i7--) {
                        i6 |= (bArr[i5 + i7] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << (i7 * 8);
                    }
                    iArr[i4] = i6;
                }
                boolean[] zArr = new boolean[r3];
                for (int i8 : this.perm) {
                    if (i8 < 0 || i8 >= r3 || zArr[i8]) {
                        throw new IllegalArgumentException("invalid encoding");
                    }
                    zArr[i8] = true;
                }
                return;
            }
            throw new IllegalArgumentException("invalid encoding");
        }
        throw new IllegalArgumentException("invalid encoding");
    }

    public final byte[] HISPj7KHQ7() {
        int i;
        int length = this.perm.length;
        int i2 = length - 1;
        int i3 = eyd3OXAZgV.HISPj7KHQ7;
        if (i2 == 0) {
            i = 1;
        } else {
            if (i2 < 0) {
                i2 = -i2;
            }
            i = 0;
            while (i2 > 0) {
                i++;
                i2 >>>= 8;
            }
        }
        byte[] bArr = new byte[((length * i) + 4)];
        HISPj7KHQ7.eyd3OXAZgV(length, 0, bArr);
        for (int i4 = 0; i4 < length; i4++) {
            int i5 = this.perm[i4];
            int i6 = (i4 * i) + 4;
            for (int i7 = i - 1; i7 >= 0; i7--) {
                bArr[i6 + i7] = (byte) (i5 >>> (i7 * 8));
            }
        }
        return bArr;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof DxDJysLV5r)) {
            return false;
        }
        return oOOO0O0O.o0000O0.DxDJysLV5r.OooO0Oo(this.perm, ((DxDJysLV5r) obj).perm);
    }

    public final int hashCode() {
        return C3607eyd3OXAZgV.OooOoOO(this.perm);
    }

    public final String toString() {
        String str = d9.i.d + this.perm[0];
        for (int i = 1; i < this.perm.length; i++) {
            StringBuilder OooOO0o = C2371HISPj7KHQ7.OooOO0o(str, ", ");
            OooOO0o.append(this.perm[i]);
            str = OooOO0o.toString();
        }
        return C2371HISPj7KHQ7.OyIbF7L6XB(str, d9.i.e);
    }
}
