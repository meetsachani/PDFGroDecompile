package com.google.common.hash;

import com.inmobi.commons.core.configs.AdConfig;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

public abstract class Wja3o2vx62 {
    private static final char[] hexDigits = "0123456789abcdef".toCharArray();

    public static int HISPj7KHQ7(char c) {
        if (c >= '0' && c <= '9') {
            return c - '0';
        }
        if (c >= 'a' && c <= 'f') {
            return c - 'W';
        }
        throw new IllegalArgumentException(C0810OooO0o.OooO0OO("Illegal hexadecimal character: ", c));
    }

    public static Wja3o2vx62 fromBytes(byte[] bArr) {
        boolean z = true;
        if (bArr.length < 1) {
            z = false;
        }
        C5505OooOOO0.Oooo0oO(z, "A HashCode must contain at least 1 byte.");
        return fromBytesNoCopy((byte[]) bArr.clone());
    }

    public static Wja3o2vx62 fromBytesNoCopy(byte[] bArr) {
        return new HashCode$BytesHashCode(bArr);
    }

    public static Wja3o2vx62 fromInt(int i) {
        return new HashCode$IntHashCode(i);
    }

    public static Wja3o2vx62 fromLong(long j) {
        return new HashCode$LongHashCode(j);
    }

    public static Wja3o2vx62 fromString(String str) {
        boolean z = true;
        C5505OooOOO0.Oooo0o0(str, "input string (%s) must have at least 2 characters", str.length() >= 2);
        if (str.length() % 2 != 0) {
            z = false;
        }
        C5505OooOOO0.Oooo0o0(str, "input string (%s) must have an even number of characters", z);
        byte[] bArr = new byte[(str.length() / 2)];
        for (int i = 0; i < str.length(); i += 2) {
            bArr[i / 2] = (byte) ((HISPj7KHQ7(str.charAt(i)) << 4) + HISPj7KHQ7(str.charAt(i + 1)));
        }
        return fromBytesNoCopy(bArr);
    }

    public abstract byte[] asBytes();

    public abstract int asInt();

    public abstract long asLong();

    public abstract int bits();

    public final boolean equals(Object obj) {
        if (!(obj instanceof Wja3o2vx62)) {
            return false;
        }
        Wja3o2vx62 wja3o2vx62 = (Wja3o2vx62) obj;
        return bits() == wja3o2vx62.bits() && equalsSameBits(wja3o2vx62);
    }

    public abstract boolean equalsSameBits(Wja3o2vx62 wja3o2vx62);

    public byte[] getBytesInternal() {
        return asBytes();
    }

    public final int hashCode() {
        if (bits() >= 32) {
            return asInt();
        }
        byte[] bytesInternal = getBytesInternal();
        byte b2 = bytesInternal[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        for (int i = 1; i < bytesInternal.length; i++) {
            b2 |= (bytesInternal[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << (i * 8);
        }
        return b2;
    }

    public final String toString() {
        byte[] bytesInternal = getBytesInternal();
        StringBuilder sb = new StringBuilder(bytesInternal.length * 2);
        for (byte b2 : bytesInternal) {
            char[] cArr = hexDigits;
            sb.append(cArr[(b2 >> 4) & 15]);
            sb.append(cArr[b2 & 15]);
        }
        return sb.toString();
    }

    public int writeBytesTo(byte[] bArr, int i, int i2) {
        int[] iArr = {i2, bits() / 8};
        int i3 = iArr[0];
        for (int i4 = 1; i4 < 2; i4++) {
            int i5 = iArr[i4];
            if (i5 < i3) {
                i3 = i5;
            }
        }
        C5505OooOOO0.OoooOO0(i, i + i3, bArr.length);
        writeBytesToImpl(bArr, i, i3);
        return i3;
    }

    public abstract void writeBytesToImpl(byte[] bArr, int i, int i2);
}
