package oOOO0O0O.ooOOO00O;

import com.inmobi.commons.core.configs.AdConfig;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.OooOO0;

/* renamed from: oOOO0O0O.ooOOO00O.Wja3o2vx62  reason: case insensitive filesystem */
public abstract class C9945Wja3o2vx62 {
    private static final int HighSurrogateMagic = 55232;
    private static final int MaxCodePoint = 1114111;
    private static final int MinHighSurrogate = 55296;
    private static final int MinLowSurrogate = 56320;
    private static final int MinSupplementary = 65536;

    public static final void DxDJysLV5r(byte b2) {
        StringBuilder sb = new StringBuilder("Unsupported byte code, first byte is 0x");
        byte b3 = b2 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        C8253OooO0Oo.OooOO0o(16);
        String num = Integer.toString(b3, 16);
        C8255OooO0o0.OooOO0o(num, "toString(this, checkRadix(radix))");
        sb.append(OooOO0.o0000O00(2, num));
        throw new IllegalStateException(sb.toString().toString());
    }

    public static final long HISPj7KHQ7(int i, int i2) {
        return (((long) i2) & 4294967295L) | (((long) i) << 32);
    }

    public static final IndexOutOfBoundsException Wja3o2vx62(int i, int i2) {
        return new IndexOutOfBoundsException(C5436HISPj7KHQ7.BsUTWEAMAI(i, i2, "0 (offset) + ", " (length) > ", " (array.length)"));
    }

    public static final void eyd3OXAZgV(int i) {
        throw new IllegalArgumentException("Malformed code-point " + Integer.toHexString(i) + " found");
    }
}
