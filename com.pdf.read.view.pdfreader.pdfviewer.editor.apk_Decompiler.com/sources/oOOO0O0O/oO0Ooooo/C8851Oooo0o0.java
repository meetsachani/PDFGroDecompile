package oOOO0O0O.oO0oooOo;

import com.inmobi.commons.core.configs.AdConfig;
import java.util.Arrays;

/* renamed from: oOOO0O0O.oO0oooOo.Oooo0o0  reason: case insensitive filesystem */
public final class C8851Oooo0o0 extends C8825OooOOO0 implements C8830OooOOoo {
    public final char[] o0000OO0;

    static {
        new C8876Wja3o2vx62(C8851Oooo0o0.class, 0);
    }

    public C8851Oooo0o0(byte[] bArr) {
        if (bArr != null) {
            int length = bArr.length;
            if ((length & 1) == 0) {
                int i = length / 2;
                char[] cArr = new char[i];
                for (int i2 = 0; i2 != i; i2++) {
                    int i3 = i2 * 2;
                    cArr[i2] = (char) ((bArr[i3 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | (bArr[i3] << 8));
                }
                this.o0000OO0 = cArr;
                return;
            }
            throw new IllegalArgumentException("malformed BMPString encoding encountered");
        }
        throw new NullPointerException("'string' cannot be null");
    }

    public final boolean OooO00o(C8825OooOOO0 oooOOO0) {
        if (!(oooOOO0 instanceof C8851Oooo0o0)) {
            return false;
        }
        return Arrays.equals(this.o0000OO0, ((C8851Oooo0o0) oooOOO0).o0000OO0);
    }

    public final void OooO0O0(C8823OooOO0o oooOO0o, boolean z) {
        char[] cArr = this.o0000OO0;
        int length = cArr.length;
        oooOO0o.OooO0Oo(30, z);
        oooOO0o.SJowARcXwM(length * 2);
        byte[] bArr = new byte[8];
        int i = length & -4;
        int i2 = 0;
        while (i2 < i) {
            char c = cArr[i2];
            char c2 = cArr[i2 + 1];
            char c3 = cArr[i2 + 2];
            char c4 = cArr[i2 + 3];
            i2 += 4;
            bArr[0] = (byte) (c >> 8);
            bArr[1] = (byte) c;
            bArr[2] = (byte) (c2 >> 8);
            bArr[3] = (byte) c2;
            bArr[4] = (byte) (c3 >> 8);
            bArr[5] = (byte) c3;
            bArr[6] = (byte) (c4 >> 8);
            bArr[7] = (byte) c4;
            oooOO0o.cWbN6pumKk(bArr, 0, 8);
        }
        if (i2 < length) {
            int i3 = 0;
            do {
                char c5 = cArr[i2];
                i2++;
                int i4 = i3 + 1;
                bArr[i3] = (byte) (c5 >> 8);
                i3 += 2;
                bArr[i4] = (byte) c5;
            } while (i2 < length);
            oooOO0o.cWbN6pumKk(bArr, 0, i3);
        }
    }

    public final boolean OooO0OO() {
        return false;
    }

    public final int OooO0o0(boolean z) {
        return C8823OooOO0o.DxDJysLV5r(this.o0000OO0.length * 2, z);
    }

    public final String R7N8DF4OVS() {
        return new String(this.o0000OO0);
    }

    public final int hashCode() {
        char[] cArr = this.o0000OO0;
        if (cArr == null) {
            return 0;
        }
        int length = cArr.length;
        int i = length + 1;
        while (true) {
            length--;
            if (length < 0) {
                return i;
            }
            i = (i * 257) ^ cArr[length];
        }
    }

    public final String toString() {
        return R7N8DF4OVS();
    }

    public C8851Oooo0o0(char[] cArr) {
        this.o0000OO0 = cArr;
    }
}
