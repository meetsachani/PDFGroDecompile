package com.ping.comed.hash;

import com.inmobi.commons.core.configs.AdConfig;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.security.MessageDigest;
import oOOO0O0O.oO00OOoO.C7318Wja3o2vx62;

public abstract class Wja3o2vx62 {
    private static final char[] hexDigits = "0123456789abcdef".toCharArray();

    public static int HISPj7KHQ7(char c) {
        if (c >= '0' && c <= '9') {
            return c - '0';
        }
        if (c >= 'a' && c <= 'f') {
            return c - 'W';
        }
        throw new IllegalArgumentException("Illegal hexadecimal character: " + c);
    }

    public static Wja3o2vx62 fromBytes(byte[] bArr) {
        boolean z = true;
        if (bArr.length < 1) {
            z = false;
        }
        C6887OooO0oo.OooOO0(z, "A HashCode must contain at least 1 byte.");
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
        C6887OooO0oo.OooOO0O(str.length() >= 2, "input string (%s) must have at least 2 characters", str);
        if (str.length() % 2 != 0) {
            z = false;
        }
        C6887OooO0oo.OooOO0O(z, "input string (%s) must have an even number of characters", str);
        byte[] bArr = new byte[(str.length() / 2)];
        for (int i = 0; i < str.length(); i += 2) {
            bArr[i / 2] = (byte) ((byte) ((byte) ((byte) ((byte) ((HISPj7KHQ7(str.charAt(i)) << 4) + HISPj7KHQ7(str.charAt(i + 1)))))));
        }
        return fromBytesNoCopy(bArr);
    }

    public abstract byte[] asBytes();

    public abstract int asInt();

    public abstract long asLong();

    public abstract int bits();

    public final boolean equals(Object obj) {
        if (obj instanceof Wja3o2vx62) {
            return MessageDigest.isEqual(asBytes(), ((Wja3o2vx62) obj).asBytes());
        }
        return false;
    }

    public byte[] getBytesInternal() {
        return asBytes();
    }

    public final int hashCode() {
        if (bits() >= 32) {
            return asInt();
        }
        byte[] asBytes = asBytes();
        byte b2 = asBytes[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        for (int i = 1; i < asBytes.length; i++) {
            b2 |= (asBytes[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << (i * 8);
        }
        return b2;
    }

    public final String toString() {
        byte[] asBytes = asBytes();
        StringBuilder sb = new StringBuilder(asBytes.length * 2);
        for (byte b2 : asBytes) {
            char[] cArr = hexDigits;
            sb.append(cArr[(b2 >> 4) & 15]);
            sb.append(cArr[b2 & 15]);
        }
        return sb.toString();
    }

    public int writeBytesTo(byte[] bArr, int i, int i2) {
        int[] iArr = {i2, bits() / 8};
        int i3 = C7318Wja3o2vx62.HISPj7KHQ7;
        int i4 = iArr[0];
        for (int i5 = 1; i5 < 2; i5++) {
            int i6 = iArr[i5];
            if (i6 < i4) {
                i4 = i6;
            }
        }
        C6887OooO0oo.OooOOOo(i, i + i4, bArr.length);
        writeBytesToImpl(bArr, i, i4);
        return i4;
    }

    public abstract void writeBytesToImpl(byte[] bArr, int i, int i2);
}
