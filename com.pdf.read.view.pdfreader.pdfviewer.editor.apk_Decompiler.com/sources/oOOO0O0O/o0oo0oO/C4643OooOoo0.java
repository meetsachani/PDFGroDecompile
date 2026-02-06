package oOOO0O0O.o0Oo0Oo;

import com.inmobi.commons.core.configs.AdConfig;
import java.nio.charset.Charset;
import java.util.Arrays;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0Ooo0oO.C5391OyIbF7L6XB;

/* renamed from: oOOO0O0O.o0Oo0Oo.OooOoo0  reason: case insensitive filesystem */
public final class C4643OooOoo0 {
    private byte[] data;
    private int limit;
    private int position;

    public C4643OooOoo0() {
        this.data = C4650Oooo0o0.R7N8DF4OVS;
    }

    public final int BsUTWEAMAI() {
        return this.position;
    }

    public final byte[] DxDJysLV5r() {
        return this.data;
    }

    public final int HISPj7KHQ7() {
        return this.limit - this.position;
    }

    public final int OooO() {
        byte[] bArr = this.data;
        int i = this.position;
        int i2 = i + 1;
        this.position = i2;
        byte b2 = bArr[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        this.position = i + 2;
        return ((bArr[i2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | b2;
    }

    public final int OooO00o() {
        byte[] bArr = this.data;
        int i = this.position;
        int i2 = i + 1;
        this.position = i2;
        int i3 = i + 2;
        this.position = i3;
        byte b2 = ((bArr[i2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16) | ((bArr[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24);
        int i4 = i + 3;
        this.position = i4;
        this.position = i + 4;
        return (bArr[i4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | b2 | ((bArr[i3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8);
    }

    public final int OooO0O0() {
        byte[] bArr = this.data;
        int i = this.position;
        int i2 = i + 1;
        this.position = i2;
        int i3 = i + 2;
        this.position = i3;
        int i4 = (bArr[i2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8;
        this.position = i + 3;
        return (bArr[i3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | i4 | (((bArr[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) >> 8);
    }

    public final String OooO0OO() {
        if (HISPj7KHQ7() == 0) {
            return null;
        }
        int i = this.position;
        while (i < this.limit) {
            byte b2 = this.data[i];
            int i2 = C4650Oooo0o0.HISPj7KHQ7;
            if (b2 == 10 || b2 == 13) {
                break;
            }
            i++;
        }
        int i3 = this.position;
        if (i - i3 >= 3) {
            byte[] bArr = this.data;
            if (bArr[i3] == -17 && bArr[i3 + 1] == -69 && bArr[i3 + 2] == -65) {
                this.position = i3 + 3;
            }
        }
        byte[] bArr2 = this.data;
        int i4 = this.position;
        int i5 = C4650Oooo0o0.HISPj7KHQ7;
        String str = new String(bArr2, i4, i - i4, C5391OyIbF7L6XB.eyd3OXAZgV);
        this.position = i;
        int i6 = this.limit;
        if (i == i6) {
            return str;
        }
        byte[] bArr3 = this.data;
        if (bArr3[i] == 13) {
            int i7 = i + 1;
            this.position = i7;
            if (i7 == i6) {
                return str;
            }
        }
        int i8 = this.position;
        if (bArr3[i8] == 10) {
            this.position = i8 + 1;
        }
        return str;
    }

    public final int OooO0Oo() {
        byte[] bArr = this.data;
        int i = this.position;
        int i2 = i + 1;
        this.position = i2;
        byte b2 = bArr[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int i3 = i + 2;
        this.position = i3;
        byte b3 = ((bArr[i2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | b2;
        int i4 = i + 3;
        this.position = i4;
        this.position = i + 4;
        return ((bArr[i4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | b3 | ((bArr[i3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16);
    }

    public final short OooO0o() {
        byte[] bArr = this.data;
        int i = this.position;
        int i2 = i + 1;
        this.position = i2;
        byte b2 = bArr[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        this.position = i + 2;
        return (short) (((bArr[i2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | b2);
    }

    public final long OooO0o0() {
        byte[] bArr = this.data;
        int i = this.position;
        int i2 = i + 1;
        this.position = i2;
        int i3 = i + 2;
        this.position = i3;
        long j = (((long) bArr[i]) & 255) | ((((long) bArr[i2]) & 255) << 8);
        int i4 = i + 3;
        this.position = i4;
        int i5 = i + 4;
        this.position = i5;
        long j2 = j | ((((long) bArr[i3]) & 255) << 16) | ((((long) bArr[i4]) & 255) << 24);
        int i6 = i + 5;
        this.position = i6;
        int i7 = i + 6;
        this.position = i7;
        long j3 = j2 | ((((long) bArr[i5]) & 255) << 32) | ((((long) bArr[i6]) & 255) << 40);
        int i8 = i + 7;
        this.position = i8;
        this.position = i + 8;
        return ((((long) bArr[i8]) & 255) << 56) | j3 | ((((long) bArr[i7]) & 255) << 48);
    }

    public final long OooO0oO() {
        byte[] bArr = this.data;
        int i = this.position;
        int i2 = i + 1;
        this.position = i2;
        int i3 = i + 2;
        this.position = i3;
        int i4 = i + 3;
        this.position = i4;
        this.position = i + 4;
        return ((((long) bArr[i4]) & 255) << 24) | (((long) bArr[i]) & 255) | ((((long) bArr[i2]) & 255) << 8) | ((((long) bArr[i3]) & 255) << 16);
    }

    public final int OooO0oo() {
        int OooO0Oo = OooO0Oo();
        if (OooO0Oo >= 0) {
            return OooO0Oo;
        }
        throw new IllegalStateException(C2371HISPj7KHQ7.cWbN6pumKk(OooO0Oo, "Top bit not zero: "));
    }

    public final long OooOO0() {
        byte[] bArr = this.data;
        int i = this.position;
        int i2 = i + 1;
        this.position = i2;
        int i3 = i + 2;
        this.position = i3;
        int i4 = i + 3;
        this.position = i4;
        long j = ((((long) bArr[i]) & 255) << 56) | ((((long) bArr[i2]) & 255) << 48) | ((((long) bArr[i3]) & 255) << 40);
        int i5 = i + 4;
        this.position = i5;
        int i6 = i + 5;
        this.position = i6;
        long j2 = j | ((((long) bArr[i4]) & 255) << 32) | ((((long) bArr[i5]) & 255) << 24);
        int i7 = i + 6;
        this.position = i7;
        int i8 = i + 7;
        this.position = i8;
        this.position = i + 8;
        return (((long) bArr[i8]) & 255) | j2 | ((((long) bArr[i6]) & 255) << 16) | ((((long) bArr[i7]) & 255) << 8);
    }

    public final String OooOO0O() {
        if (HISPj7KHQ7() == 0) {
            return null;
        }
        int i = this.position;
        while (i < this.limit && this.data[i] != 0) {
            i++;
        }
        byte[] bArr = this.data;
        int i2 = this.position;
        int i3 = C4650Oooo0o0.HISPj7KHQ7;
        String str = new String(bArr, i2, i - i2, C5391OyIbF7L6XB.eyd3OXAZgV);
        this.position = i;
        if (i < this.limit) {
            this.position = i + 1;
        }
        return str;
    }

    public final String OooOO0o(int i) {
        if (i == 0) {
            return "";
        }
        int i2 = this.position;
        int i3 = (i2 + i) - 1;
        int i4 = (i3 >= this.limit || this.data[i3] != 0) ? i : i - 1;
        byte[] bArr = this.data;
        int i5 = C4650Oooo0o0.HISPj7KHQ7;
        String str = new String(bArr, i2, i4, C5391OyIbF7L6XB.eyd3OXAZgV);
        this.position += i;
        return str;
    }

    public final String OooOOO(int i, Charset charset) {
        String str = new String(this.data, this.position, i, charset);
        this.position += i;
        return str;
    }

    public final short OooOOO0() {
        byte[] bArr = this.data;
        int i = this.position;
        int i2 = i + 1;
        this.position = i2;
        this.position = i + 2;
        return (short) ((bArr[i2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((bArr[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8));
    }

    public final int OooOOOO() {
        return (OooOOOo() << 21) | (OooOOOo() << 14) | (OooOOOo() << 7) | OooOOOo();
    }

    public final int OooOOOo() {
        byte[] bArr = this.data;
        int i = this.position;
        this.position = i + 1;
        return bArr[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
    }

    public final long OooOOo() {
        byte[] bArr = this.data;
        int i = this.position;
        int i2 = i + 1;
        this.position = i2;
        int i3 = i + 2;
        this.position = i3;
        int i4 = i + 3;
        this.position = i4;
        this.position = i + 4;
        return (((long) bArr[i4]) & 255) | ((((long) bArr[i]) & 255) << 24) | ((((long) bArr[i2]) & 255) << 16) | ((((long) bArr[i3]) & 255) << 8);
    }

    public final int OooOOo0() {
        byte[] bArr = this.data;
        int i = this.position;
        int i2 = i + 1;
        this.position = i2;
        this.position = i + 2;
        byte b2 = (bArr[i2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((bArr[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8);
        this.position = i + 4;
        return b2;
    }

    public final int OooOOoo() {
        byte[] bArr = this.data;
        int i = this.position;
        int i2 = i + 1;
        this.position = i2;
        int i3 = i + 2;
        this.position = i3;
        int i4 = (bArr[i2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8;
        this.position = i + 3;
        return (bArr[i3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | i4 | ((bArr[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16);
    }

    public final void OooOo(int i) {
        byte[] bArr = this.data;
        if (bArr.length < i) {
            bArr = new byte[i];
        }
        OooOoO0(bArr, i);
    }

    public final long OooOo0() {
        long OooOO0 = OooOO0();
        if (OooOO0 >= 0) {
            return OooOO0;
        }
        throw new IllegalStateException(OooOOO0.BsUTWEAMAI(OooOO0, "Top bit not zero: "));
    }

    public final int OooOo00() {
        int OooO00o = OooO00o();
        if (OooO00o >= 0) {
            return OooO00o;
        }
        throw new IllegalStateException(C2371HISPj7KHQ7.cWbN6pumKk(OooO00o, "Top bit not zero: "));
    }

    public final int OooOo0O() {
        byte[] bArr = this.data;
        int i = this.position;
        int i2 = i + 1;
        this.position = i2;
        this.position = i + 2;
        return (bArr[i2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((bArr[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8);
    }

    public final long OooOo0o() {
        int i;
        int i2;
        long j = (long) this.data[this.position];
        int i3 = 7;
        while (true) {
            i = 1;
            if (i3 < 0) {
                break;
            }
            int i4 = 1 << i3;
            if ((((long) i4) & j) != 0) {
                i3--;
            } else if (i3 < 6) {
                j &= (long) (i4 - 1);
                i2 = 7 - i3;
            } else if (i3 == 7) {
                i2 = 1;
            }
        }
        i2 = 0;
        if (i2 != 0) {
            while (i < i2) {
                byte b2 = this.data[this.position + i];
                if ((b2 & 192) == 128) {
                    j = (j << 6) | ((long) (b2 & 63));
                    i++;
                } else {
                    throw new NumberFormatException(OooOOO0.BsUTWEAMAI(j, "Invalid UTF-8 sequence continuation byte: "));
                }
            }
            this.position += i2;
            return j;
        }
        throw new NumberFormatException(OooOOO0.BsUTWEAMAI(j, "Invalid UTF-8 sequence first byte: "));
    }

    public final void OooOoO(int i) {
        C3607eyd3OXAZgV.OooO00o(i >= 0 && i <= this.data.length);
        this.limit = i;
    }

    public final void OooOoO0(byte[] bArr, int i) {
        this.data = bArr;
        this.limit = i;
        this.position = 0;
    }

    public final void OooOoOO(int i) {
        C3607eyd3OXAZgV.OooO00o(i >= 0 && i <= this.limit);
        this.position = i;
    }

    public final void OooOoo0(int i) {
        OooOoOO(this.position + i);
    }

    public final void OyIbF7L6XB(byte[] bArr, int i, int i2) {
        System.arraycopy(this.data, this.position, bArr, i, i2);
        this.position += i2;
    }

    public final int R7N8DF4OVS() {
        return this.limit;
    }

    public final int SJowARcXwM() {
        return this.data[this.position] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
    }

    public final int Wja3o2vx62() {
        return this.data.length;
    }

    public final char cWbN6pumKk() {
        byte[] bArr = this.data;
        int i = this.position;
        return (char) ((bArr[i + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((bArr[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8));
    }

    public final void eyd3OXAZgV(int i) {
        byte[] bArr = this.data;
        if (i > bArr.length) {
            this.data = Arrays.copyOf(bArr, i);
        }
    }

    public C4643OooOoo0(int i) {
        this.data = new byte[i];
        this.limit = i;
    }

    public C4643OooOoo0(byte[] bArr) {
        this.data = bArr;
        this.limit = bArr.length;
    }

    public C4643OooOoo0(byte[] bArr, int i) {
        this.data = bArr;
        this.limit = i;
    }
}
