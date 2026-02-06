package oOOO0O0O.oOOO00oO;

import java.util.Arrays;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oOO00o0.OooO0O0;

/* renamed from: oOOO0O0O.oOOO00oO.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C9190BsUTWEAMAI {
    private static char[] encodingTable = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    private final byte[] fingerprint;

    public C9190BsUTWEAMAI(byte[] bArr) {
        this(bArr, 160);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C9190BsUTWEAMAI) {
            return Arrays.equals(((C9190BsUTWEAMAI) obj).fingerprint, this.fingerprint);
        }
        return false;
    }

    public final int hashCode() {
        return C3607eyd3OXAZgV.OooOoO(this.fingerprint);
    }

    public final String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i != this.fingerprint.length; i++) {
            if (i > 0) {
                stringBuffer.append(":");
            }
            stringBuffer.append(encodingTable[(this.fingerprint[i] >>> 4) & 15]);
            stringBuffer.append(encodingTable[this.fingerprint[i] & 15]);
        }
        return stringBuffer.toString();
    }

    public C9190BsUTWEAMAI(byte[] bArr, int i) {
        if (i % 8 == 0) {
            OooO0O0 oooO0O0 = new OooO0O0(256);
            oooO0O0.cWbN6pumKk(0, bArr.length, bArr);
            int i2 = i / 8;
            byte[] bArr2 = new byte[i2];
            oooO0O0.OooO0OO(0, i2, bArr2);
            this.fingerprint = bArr2;
            return;
        }
        throw new IllegalArgumentException("bitLength must be a multiple of 8");
    }
}
