package oOOO0O0O.oO0oooOo;

import com.inmobi.commons.core.configs.AdConfig;
import java.math.BigInteger;
import java.util.Arrays;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;

/* renamed from: oOOO0O0O.oO0oooOo.OyIbF7L6XB  reason: case insensitive filesystem */
public class C8873OyIbF7L6XB extends C8825OooOOO0 {
    private static final C8873OyIbF7L6XB[] cache = new C8873OyIbF7L6XB[12];
    private final byte[] contents;
    private final int start;

    static {
        new C8876Wja3o2vx62(C8873OyIbF7L6XB.class, 3);
    }

    public C8873OyIbF7L6XB(BigInteger bigInteger) {
        if (bigInteger.signum() >= 0) {
            this.contents = bigInteger.toByteArray();
            this.start = 0;
            return;
        }
        throw new IllegalArgumentException("enumerated must be non-negative");
    }

    public static C8873OyIbF7L6XB OooOO0O(boolean z, byte[] bArr) {
        if (bArr.length > 1) {
            return new C8873OyIbF7L6XB(z, bArr);
        }
        if (bArr.length != 0) {
            byte b2 = bArr[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
            C8873OyIbF7L6XB[] oyIbF7L6XBArr = cache;
            if (b2 >= oyIbF7L6XBArr.length) {
                return new C8873OyIbF7L6XB(z, bArr);
            }
            C8873OyIbF7L6XB oyIbF7L6XB = oyIbF7L6XBArr[b2];
            if (oyIbF7L6XB != null) {
                return oyIbF7L6XB;
            }
            C8873OyIbF7L6XB oyIbF7L6XB2 = new C8873OyIbF7L6XB(z, bArr);
            oyIbF7L6XBArr[b2] = oyIbF7L6XB2;
            return oyIbF7L6XB2;
        }
        throw new IllegalArgumentException("ENUMERATED has zero length");
    }

    public final boolean OooO00o(C8825OooOOO0 oooOOO0) {
        if (!(oooOOO0 instanceof C8873OyIbF7L6XB)) {
            return false;
        }
        return Arrays.equals(this.contents, ((C8873OyIbF7L6XB) oooOOO0).contents);
    }

    public final void OooO0O0(C8823OooOO0o oooOO0o, boolean z) {
        oooOO0o.OooO00o(this.contents, 10, z);
    }

    public final boolean OooO0OO() {
        return false;
    }

    public final int OooO0o0(boolean z) {
        return C8823OooOO0o.DxDJysLV5r(this.contents.length, z);
    }

    public final BigInteger OooOO0o() {
        return new BigInteger(this.contents);
    }

    public final int OooOOO0() {
        byte[] bArr = this.contents;
        int length = bArr.length;
        int i = this.start;
        if (length - i <= 4) {
            return C8816OooO0Oo.OooOOo0(i, -1, bArr);
        }
        throw new ArithmeticException("ASN.1 Enumerated out of int range");
    }

    public final int hashCode() {
        return C3607eyd3OXAZgV.OooOoO(this.contents);
    }

    public C8873OyIbF7L6XB(boolean z, byte[] bArr) {
        if (!C8816OooO0Oo.OooOo00(bArr)) {
            int i = 0;
            if ((bArr[0] & 128) == 0) {
                this.contents = z ? C3607eyd3OXAZgV.OooO0o(bArr) : bArr;
                int length = bArr.length - 1;
                while (i < length) {
                    int i2 = i + 1;
                    if (bArr[i] != (bArr[i2] >> 7)) {
                        break;
                    }
                    i = i2;
                }
                this.start = i;
                return;
            }
            throw new IllegalArgumentException("enumerated must be non-negative");
        }
        throw new IllegalArgumentException("malformed enumerated");
    }
}
