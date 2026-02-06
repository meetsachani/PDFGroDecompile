package oOOO0O0O.o00O00O;

import com.google.common.collect.ImmutableSet;
import com.inmobi.commons.core.configs.AdConfig;
import java.nio.charset.Charset;
import java.util.Arrays;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0Ooo0oO.C5391OyIbF7L6XB;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;
import okhttp3.internal.http2.Settings;

/* renamed from: oOOO0O0O.o00O00O.OooOOOo  reason: case insensitive filesystem */
public final class C1913OooOOOo {
    private static final char[] CR_AND_LF = {13, 10};
    private static final char[] LF = {10};
    private static final ImmutableSet<Charset> SUPPORTED_CHARSETS_FOR_READLINE = ImmutableSet.of(C5391OyIbF7L6XB.HISPj7KHQ7, C5391OyIbF7L6XB.eyd3OXAZgV, C5391OyIbF7L6XB.R7N8DF4OVS, C5391OyIbF7L6XB.DxDJysLV5r, C5391OyIbF7L6XB.BsUTWEAMAI);
    private byte[] data;
    private int limit;
    private int position;

    public C1913OooOOOo() {
        this.data = C1919OooOo0o.R7N8DF4OVS;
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

    public final long OooO() {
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

    public final void OooO00o(byte[] bArr, int i, int i2) {
        System.arraycopy(this.data, this.position, bArr, i, i2);
        this.position += i2;
    }

    public final char OooO0O0(Charset charset, char[] cArr) {
        int SJowARcXwM = SJowARcXwM(charset);
        if (SJowARcXwM != 0) {
            char c = (char) (SJowARcXwM >> 16);
            for (char c2 : cArr) {
                if (c2 == c) {
                    this.position += SJowARcXwM & Settings.DEFAULT_INITIAL_WINDOW_SIZE;
                    return c;
                }
            }
        }
        return 0;
    }

    public final int OooO0OO() {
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

    public final int OooO0Oo() {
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

    public final int OooO0o() {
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

    public final String OooO0o0(Charset charset) {
        int i;
        C8253OooO0Oo.OooO(SUPPORTED_CHARSETS_FOR_READLINE.contains(charset), "Unsupported charset: " + charset);
        if (HISPj7KHQ7() == 0) {
            return null;
        }
        Charset charset2 = C5391OyIbF7L6XB.HISPj7KHQ7;
        if (!charset.equals(charset2)) {
            OooOoO();
        }
        if (charset.equals(C5391OyIbF7L6XB.eyd3OXAZgV) || charset.equals(charset2)) {
            i = 1;
        } else if (charset.equals(C5391OyIbF7L6XB.R7N8DF4OVS) || charset.equals(C5391OyIbF7L6XB.BsUTWEAMAI) || charset.equals(C5391OyIbF7L6XB.DxDJysLV5r)) {
            i = 2;
        } else {
            throw new IllegalArgumentException("Unsupported charset: " + charset);
        }
        int i2 = this.position;
        while (true) {
            int i3 = this.limit;
            if (i2 >= i3 - (i - 1)) {
                i2 = i3;
                break;
            }
            if (charset.equals(C5391OyIbF7L6XB.eyd3OXAZgV) || charset.equals(C5391OyIbF7L6XB.HISPj7KHQ7)) {
                byte b2 = this.data[i2];
                int i4 = C1919OooOo0o.HISPj7KHQ7;
                if (b2 != 10) {
                    if (b2 == 13) {
                        break;
                    }
                } else {
                    break;
                }
            }
            if (charset.equals(C5391OyIbF7L6XB.R7N8DF4OVS) || charset.equals(C5391OyIbF7L6XB.DxDJysLV5r)) {
                byte[] bArr = this.data;
                if (bArr[i2] == 0) {
                    byte b3 = bArr[i2 + 1];
                    int i5 = C1919OooOo0o.HISPj7KHQ7;
                    if (b3 != 10) {
                        if (b3 == 13) {
                            break;
                        }
                    } else {
                        break;
                    }
                }
            }
            if (charset.equals(C5391OyIbF7L6XB.BsUTWEAMAI)) {
                byte[] bArr2 = this.data;
                if (bArr2[i2 + 1] == 0) {
                    byte b4 = bArr2[i2];
                    int i6 = C1919OooOo0o.HISPj7KHQ7;
                    if (b4 == 10 || b4 == 13) {
                        break;
                    }
                } else {
                    continue;
                }
            }
            i2 += i;
        }
        String OooOOOo = OooOOOo(i2 - this.position, charset);
        if (this.position != this.limit && OooO0O0(charset, CR_AND_LF) == 13) {
            OooO0O0(charset, LF);
        }
        return OooOOOo;
    }

    public final long OooO0oO() {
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

    public final short OooO0oo() {
        byte[] bArr = this.data;
        int i = this.position;
        int i2 = i + 1;
        this.position = i2;
        byte b2 = bArr[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        this.position = i + 2;
        return (short) (((bArr[i2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | b2);
    }

    public final int OooOO0() {
        int OooO0o = OooO0o();
        if (OooO0o >= 0) {
            return OooO0o;
        }
        throw new IllegalStateException(C2371HISPj7KHQ7.cWbN6pumKk(OooO0o, "Top bit not zero: "));
    }

    public final int OooOO0O() {
        byte[] bArr = this.data;
        int i = this.position;
        int i2 = i + 1;
        this.position = i2;
        byte b2 = bArr[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        this.position = i + 2;
        return ((bArr[i2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | b2;
    }

    public final long OooOO0o() {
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

    public final String OooOOO(int i) {
        if (i == 0) {
            return "";
        }
        int i2 = this.position;
        int i3 = (i2 + i) - 1;
        int i4 = (i3 >= this.limit || this.data[i3] != 0) ? i : i - 1;
        byte[] bArr = this.data;
        int i5 = C1919OooOo0o.HISPj7KHQ7;
        String str = new String(bArr, i2, i4, C5391OyIbF7L6XB.eyd3OXAZgV);
        this.position += i;
        return str;
    }

    public final String OooOOO0() {
        if (HISPj7KHQ7() == 0) {
            return null;
        }
        int i = this.position;
        while (i < this.limit && this.data[i] != 0) {
            i++;
        }
        byte[] bArr = this.data;
        int i2 = this.position;
        int i3 = C1919OooOo0o.HISPj7KHQ7;
        String str = new String(bArr, i2, i - i2, C5391OyIbF7L6XB.eyd3OXAZgV);
        this.position = i;
        if (i < this.limit) {
            this.position = i + 1;
        }
        return str;
    }

    public final short OooOOOO() {
        byte[] bArr = this.data;
        int i = this.position;
        int i2 = i + 1;
        this.position = i2;
        this.position = i + 2;
        return (short) ((bArr[i2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((bArr[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8));
    }

    public final String OooOOOo(int i, Charset charset) {
        String str = new String(this.data, this.position, i, charset);
        this.position += i;
        return str;
    }

    public final int OooOOo() {
        byte[] bArr = this.data;
        int i = this.position;
        this.position = i + 1;
        return bArr[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
    }

    public final int OooOOo0() {
        return (OooOOo() << 21) | (OooOOo() << 14) | (OooOOo() << 7) | OooOOo();
    }

    public final int OooOOoo() {
        byte[] bArr = this.data;
        int i = this.position;
        int i2 = i + 1;
        this.position = i2;
        this.position = i + 2;
        byte b2 = (bArr[i2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((bArr[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8);
        this.position = i + 4;
        return b2;
    }

    public final int OooOo() {
        byte[] bArr = this.data;
        int i = this.position;
        int i2 = i + 1;
        this.position = i2;
        this.position = i + 2;
        return (bArr[i2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((bArr[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8);
    }

    public final int OooOo0() {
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

    public final long OooOo00() {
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

    public final int OooOo0O() {
        int OooO0OO = OooO0OO();
        if (OooO0OO >= 0) {
            return OooO0OO;
        }
        throw new IllegalStateException(C2371HISPj7KHQ7.cWbN6pumKk(OooO0OO, "Top bit not zero: "));
    }

    public final long OooOo0o() {
        long OooOO0o = OooOO0o();
        if (OooOO0o >= 0) {
            return OooOO0o;
        }
        throw new IllegalStateException(OooOOO0.BsUTWEAMAI(OooOO0o, "Top bit not zero: "));
    }

    public final Charset OooOoO() {
        if (HISPj7KHQ7() >= 3) {
            byte[] bArr = this.data;
            int i = this.position;
            if (bArr[i] == -17 && bArr[i + 1] == -69 && bArr[i + 2] == -65) {
                this.position = i + 3;
                return C5391OyIbF7L6XB.eyd3OXAZgV;
            }
        }
        if (HISPj7KHQ7() < 2) {
            return null;
        }
        byte[] bArr2 = this.data;
        int i2 = this.position;
        byte b2 = bArr2[i2];
        if (b2 == -2 && bArr2[i2 + 1] == -1) {
            this.position = i2 + 2;
            return C5391OyIbF7L6XB.DxDJysLV5r;
        } else if (b2 != -1 || bArr2[i2 + 1] != -2) {
            return null;
        } else {
            this.position = i2 + 2;
            return C5391OyIbF7L6XB.BsUTWEAMAI;
        }
    }

    public final long OooOoO0() {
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

    public final void OooOoOO(int i) {
        byte[] bArr = this.data;
        if (bArr.length < i) {
            bArr = new byte[i];
        }
        OooOoo0(bArr, i);
    }

    public final void OooOoo(int i) {
        C8253OooO0Oo.OooO0oo(i >= 0 && i <= this.data.length);
        this.limit = i;
    }

    public final void OooOoo0(byte[] bArr, int i) {
        this.data = bArr;
        this.limit = i;
        this.position = 0;
    }

    public final void OooOooO(int i) {
        C8253OooO0Oo.OooO0oo(i >= 0 && i <= this.limit);
        this.position = i;
    }

    public final void OooOooo(int i) {
        OooOooO(this.position + i);
    }

    public final int OyIbF7L6XB() {
        return this.data[this.position] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
    }

    public final int R7N8DF4OVS() {
        return this.limit;
    }

    public final int SJowARcXwM(Charset charset) {
        byte b2;
        int i;
        byte b3;
        byte b4;
        boolean z = false;
        if ((charset.equals(C5391OyIbF7L6XB.eyd3OXAZgV) || charset.equals(C5391OyIbF7L6XB.HISPj7KHQ7)) && HISPj7KHQ7() >= 1) {
            long j = (long) (this.data[this.position] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
            char c = (char) ((int) j);
            C5505OooOOO0.Oooo0oo(((long) c) == j, "Out of range: %s", j);
            b2 = (byte) c;
            i = 1;
        } else {
            i = 2;
            if ((charset.equals(C5391OyIbF7L6XB.R7N8DF4OVS) || charset.equals(C5391OyIbF7L6XB.DxDJysLV5r)) && HISPj7KHQ7() >= 2) {
                byte[] bArr = this.data;
                int i2 = this.position;
                b3 = bArr[i2];
                b4 = bArr[i2 + 1];
            } else if (!charset.equals(C5391OyIbF7L6XB.BsUTWEAMAI) || HISPj7KHQ7() < 2) {
                return 0;
            } else {
                byte[] bArr2 = this.data;
                int i3 = this.position;
                b3 = bArr2[i3 + 1];
                b4 = bArr2[i3];
            }
            b2 = (byte) ((char) ((b4 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | (b3 << 8)));
        }
        long j2 = (long) b2;
        char c2 = (char) ((int) j2);
        if (((long) c2) == j2) {
            z = true;
        }
        C5505OooOOO0.Oooo0oo(z, "Out of range: %s", j2);
        return (c2 << 16) + i;
    }

    public final int Wja3o2vx62() {
        return this.data.length;
    }

    public final char cWbN6pumKk(Charset charset) {
        boolean contains = SUPPORTED_CHARSETS_FOR_READLINE.contains(charset);
        C8253OooO0Oo.OooO(contains, "Unsupported charset: " + charset);
        return (char) (SJowARcXwM(charset) >> 16);
    }

    public final void eyd3OXAZgV(int i) {
        byte[] bArr = this.data;
        if (i > bArr.length) {
            this.data = Arrays.copyOf(bArr, i);
        }
    }

    public C1913OooOOOo(int i) {
        this.data = new byte[i];
        this.limit = i;
    }

    public C1913OooOOOo(byte[] bArr) {
        this.data = bArr;
        this.limit = bArr.length;
    }

    public C1913OooOOOo(byte[] bArr, int i) {
        this.data = bArr;
        this.limit = i;
    }
}
