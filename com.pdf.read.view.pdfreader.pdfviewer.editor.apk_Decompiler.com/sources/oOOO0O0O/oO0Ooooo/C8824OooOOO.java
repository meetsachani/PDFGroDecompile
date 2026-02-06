package oOOO0O0O.oO0oooOo;

import java.io.ByteArrayOutputStream;
import java.math.BigInteger;

/* renamed from: oOOO0O0O.oO0oooOo.OooOOO  reason: case insensitive filesystem */
public final class C8824OooOOO extends C8825OooOOO0 {
    private static final long LONG_LIMIT = 72057594037927808L;
    private byte[] contents;
    private final String identifier;

    static {
        new C8876Wja3o2vx62(C8824OooOOO.class, 16);
    }

    public C8824OooOOO(byte[] bArr) {
        byte[] bArr2 = bArr;
        StringBuffer stringBuffer = new StringBuffer();
        boolean z = true;
        long j = 0;
        BigInteger bigInteger = null;
        for (int i = 0; i != bArr2.length; i++) {
            byte b2 = bArr2[i];
            if (j <= LONG_LIMIT) {
                long j2 = j + ((long) (b2 & Byte.MAX_VALUE));
                if ((b2 & 128) == 0) {
                    if (z) {
                        z = false;
                    } else {
                        stringBuffer.append('.');
                    }
                    stringBuffer.append(j2);
                    j = 0;
                } else {
                    j = j2 << 7;
                }
            } else {
                BigInteger or = (bigInteger == null ? BigInteger.valueOf(j) : bigInteger).or(BigInteger.valueOf((long) (b2 & Byte.MAX_VALUE)));
                if ((b2 & 128) == 0) {
                    if (z) {
                        z = false;
                    } else {
                        stringBuffer.append('.');
                    }
                    stringBuffer.append(or);
                    j = 0;
                    bigInteger = null;
                } else {
                    bigInteger = or.shiftLeft(7);
                }
            }
        }
        this.identifier = stringBuffer.toString();
        this.contents = bArr2;
    }

    public static void OooOOO(ByteArrayOutputStream byteArrayOutputStream, long j) {
        byte[] bArr = new byte[9];
        int i = 8;
        bArr[8] = (byte) (((int) j) & 127);
        while (j >= 128) {
            j >>= 7;
            i--;
            bArr[i] = (byte) (((int) j) | 128);
        }
        byteArrayOutputStream.write(bArr, i, 9 - i);
    }

    public static boolean OooOOO0(int i, String str) {
        int length = str.length();
        int i2 = 0;
        while (true) {
            int i3 = length - 1;
            if (i3 < i) {
                return i2 != 0 && (i2 <= 1 || str.charAt(length) != '0');
            }
            char charAt = str.charAt(i3);
            if (charAt == '.') {
                if (i2 == 0 || (i2 > 1 && str.charAt(length) == '0')) {
                    return false;
                }
                i2 = 0;
            } else if ('0' > charAt || charAt > '9') {
                return false;
            } else {
                i2++;
            }
            length = i3;
        }
        return false;
    }

    public static void OooOOOO(ByteArrayOutputStream byteArrayOutputStream, BigInteger bigInteger) {
        int bitLength = (bigInteger.bitLength() + 6) / 7;
        if (bitLength == 0) {
            byteArrayOutputStream.write(0);
            return;
        }
        byte[] bArr = new byte[bitLength];
        int i = bitLength - 1;
        for (int i2 = i; i2 >= 0; i2--) {
            bArr[i2] = (byte) (bigInteger.intValue() | 128);
            bigInteger = bigInteger.shiftRight(7);
        }
        bArr[i] = (byte) (bArr[i] & Byte.MAX_VALUE);
        byteArrayOutputStream.write(bArr, 0, bitLength);
    }

    public final boolean OooO00o(C8825OooOOO0 oooOOO0) {
        if (this == oooOOO0) {
            return true;
        }
        if (!(oooOOO0 instanceof C8824OooOOO)) {
            return false;
        }
        return this.identifier.equals(((C8824OooOOO) oooOOO0).identifier);
    }

    public final void OooO0O0(C8823OooOO0o oooOO0o, boolean z) {
        oooOO0o.OooO00o(OooOO0O(), 13, z);
    }

    public final boolean OooO0OO() {
        return false;
    }

    public final int OooO0o0(boolean z) {
        return C8823OooOO0o.DxDJysLV5r(OooOO0O().length, z);
    }

    public final synchronized byte[] OooOO0O() {
        try {
            if (this.contents == null) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                o0OO00O o0oo00o = new o0OO00O(this.identifier);
                while (o0oo00o.HISPj7KHQ7()) {
                    String Wja3o2vx62 = o0oo00o.Wja3o2vx62();
                    if (Wja3o2vx62.length() <= 18) {
                        OooOOO(byteArrayOutputStream, Long.parseLong(Wja3o2vx62));
                    } else {
                        OooOOOO(byteArrayOutputStream, new BigInteger(Wja3o2vx62));
                    }
                }
                this.contents = byteArrayOutputStream.toByteArray();
            }
        } finally {
        }
        return this.contents;
    }

    public final String OooOO0o() {
        return this.identifier;
    }

    public final int hashCode() {
        return this.identifier.hashCode();
    }

    public final String toString() {
        return this.identifier;
    }
}
