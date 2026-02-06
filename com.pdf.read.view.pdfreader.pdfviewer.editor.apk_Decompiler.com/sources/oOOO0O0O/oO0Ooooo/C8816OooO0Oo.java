package oOOO0O0O.oO0oooOo;

import com.inmobi.commons.core.configs.AdConfig;
import java.math.BigInteger;
import java.util.Arrays;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oOOO00oO.cWbN6pumKk;

/* renamed from: oOOO0O0O.oO0oooOo.OooO0Oo  reason: case insensitive filesystem */
public final class C8816OooO0Oo extends C8825OooOOO0 {
    public static final C8876Wja3o2vx62 o0000OO0 = new C8876Wja3o2vx62(C8816OooO0Oo.class, 9);
    private final byte[] bytes;
    private final int start;

    public C8816OooO0Oo(long j) {
        this.bytes = BigInteger.valueOf(j).toByteArray();
        this.start = 0;
    }

    public static C8816OooO0Oo OooOO0O(Object obj) {
        if (obj == null || (obj instanceof C8816OooO0Oo)) {
            return (C8816OooO0Oo) obj;
        }
        if (obj instanceof byte[]) {
            try {
                return (C8816OooO0Oo) o0000OO0.OooO0Oo((byte[]) obj);
            } catch (Exception e) {
                throw new IllegalArgumentException("encoding error in getInstance: " + e.toString());
            }
        } else {
            throw new IllegalArgumentException("illegal object in getInstance: ".concat(obj.getClass().getName()));
        }
    }

    public static int OooOOo0(int i, int i2, byte[] bArr) {
        int length = bArr.length;
        int max = Math.max(i, length - 4);
        byte b2 = i2 & bArr[max];
        while (true) {
            max++;
            if (max >= length) {
                return b2;
            }
            b2 = (b2 << 8) | (bArr[max] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
        }
    }

    public static boolean OooOo00(byte[] bArr) {
        int length = bArr.length;
        if (length == 0) {
            return true;
        }
        if (length != 1) {
            return bArr[0] == (bArr[1] >> 7) && !cWbN6pumKk.Wja3o2vx62("org.bouncycastle.asn1.allow_unsafe_integer");
        }
        return false;
    }

    public final boolean OooO00o(C8825OooOOO0 oooOOO0) {
        if (!(oooOOO0 instanceof C8816OooO0Oo)) {
            return false;
        }
        return Arrays.equals(this.bytes, ((C8816OooO0Oo) oooOOO0).bytes);
    }

    public final void OooO0O0(C8823OooOO0o oooOO0o, boolean z) {
        oooOO0o.OooO00o(this.bytes, 2, z);
    }

    public final boolean OooO0OO() {
        return false;
    }

    public final int OooO0o0(boolean z) {
        return C8823OooOO0o.DxDJysLV5r(this.bytes.length, z);
    }

    public final BigInteger OooOO0o() {
        return new BigInteger(1, this.bytes);
    }

    public final boolean OooOOO(int i) {
        byte[] bArr = this.bytes;
        int length = bArr.length;
        int i2 = this.start;
        return length - i2 <= 4 && OooOOo0(i2, -1, bArr) == i;
    }

    public final BigInteger OooOOO0() {
        return new BigInteger(this.bytes);
    }

    public final boolean OooOOOO(BigInteger bigInteger) {
        if (bigInteger != null) {
            return OooOOo0(this.start, -1, this.bytes) == bigInteger.intValue() && OooOOO0().equals(bigInteger);
        }
    }

    public final int OooOOOo() {
        byte[] bArr = this.bytes;
        int length = bArr.length;
        int i = this.start;
        int i2 = length - i;
        if (i2 <= 4 && (i2 != 4 || (bArr[i] & 128) == 0)) {
            return OooOOo0(i, 255, bArr);
        }
        throw new ArithmeticException("ASN.1 Integer out of positive int range");
    }

    public final int OooOOo() {
        byte[] bArr = this.bytes;
        int length = bArr.length;
        int i = this.start;
        if (length - i <= 4) {
            return OooOOo0(i, -1, bArr);
        }
        throw new ArithmeticException("ASN.1 Integer out of int range");
    }

    public final long OooOo0() {
        byte[] bArr = this.bytes;
        int length = bArr.length;
        int i = this.start;
        if (length - i <= 8) {
            int length2 = bArr.length;
            int max = Math.max(i, length2 - 8);
            long j = (long) bArr[max];
            while (true) {
                max++;
                if (max >= length2) {
                    return j;
                }
                j = (j << 8) | ((long) (bArr[max] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
            }
        } else {
            throw new ArithmeticException("ASN.1 Integer out of long range");
        }
    }

    public final int hashCode() {
        return C3607eyd3OXAZgV.OooOoO(this.bytes);
    }

    public final String toString() {
        return OooOOO0().toString();
    }

    public C8816OooO0Oo(BigInteger bigInteger) {
        this.bytes = bigInteger.toByteArray();
        this.start = 0;
    }

    public C8816OooO0Oo(byte[] bArr) {
        if (!OooOo00(bArr)) {
            this.bytes = bArr;
            int length = bArr.length - 1;
            int i = 0;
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
        throw new IllegalArgumentException("malformed integer");
    }
}
