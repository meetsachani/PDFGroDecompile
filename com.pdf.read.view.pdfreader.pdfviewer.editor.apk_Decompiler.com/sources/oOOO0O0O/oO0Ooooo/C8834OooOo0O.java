package oOOO0O0O.oO0oooOo;

import java.util.Arrays;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;

/* renamed from: oOOO0O0O.oO0oooOo.OooOo0O  reason: case insensitive filesystem */
public abstract class C8834OooOo0O extends C8825OooOOO0 implements C8830OooOOoo {
    private static final char[] table = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    public final byte[] o0000OO0;

    static {
        new C8876Wja3o2vx62(C8834OooOo0O.class, 22);
    }

    public C8834OooOo0O(byte[] bArr) {
        this.o0000OO0 = bArr;
    }

    public static void OooOO0O(StringBuffer stringBuffer, int i) {
        char[] cArr = table;
        stringBuffer.append(cArr[(i >>> 4) & 15]);
        stringBuffer.append(cArr[i & 15]);
    }

    public final boolean OooO00o(C8825OooOOO0 oooOOO0) {
        if (!(oooOOO0 instanceof C8834OooOo0O)) {
            return false;
        }
        return Arrays.equals(this.o0000OO0, ((C8834OooOo0O) oooOOO0).o0000OO0);
    }

    public final void OooO0O0(C8823OooOO0o oooOO0o, boolean z) {
        oooOO0o.OooO00o(this.o0000OO0, 28, z);
    }

    public final boolean OooO0OO() {
        return false;
    }

    public final int OooO0o0(boolean z) {
        return C8823OooOO0o.DxDJysLV5r(this.o0000OO0.length, z);
    }

    public final String R7N8DF4OVS() {
        int i;
        StringBuffer stringBuffer = new StringBuffer(((C8823OooOO0o.eyd3OXAZgV(r1) + r1) * 2) + 3);
        stringBuffer.append("#1C");
        if (r1 < 128) {
            OooOO0O(stringBuffer, r1);
        } else {
            byte[] bArr = new byte[5];
            int i2 = r1;
            int i3 = 5;
            while (true) {
                i = i3 - 1;
                bArr[i] = (byte) i2;
                i2 >>>= 8;
                if (i2 == 0) {
                    break;
                }
                i3 = i;
            }
            int i4 = i3 - 2;
            bArr[i4] = (byte) (128 | (5 - i));
            while (true) {
                int i5 = i4 + 1;
                OooOO0O(stringBuffer, bArr[i4]);
                if (i5 >= 5) {
                    break;
                }
                i4 = i5;
            }
        }
        for (byte OooOO0O : this.o0000OO0) {
            OooOO0O(stringBuffer, OooOO0O);
        }
        return stringBuffer.toString();
    }

    public final int hashCode() {
        return C3607eyd3OXAZgV.OooOoO(this.o0000OO0);
    }

    public final String toString() {
        return R7N8DF4OVS();
    }
}
