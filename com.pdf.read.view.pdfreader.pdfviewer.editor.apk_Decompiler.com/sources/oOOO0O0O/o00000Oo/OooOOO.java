package oOOO0O0O.o00000Oo;

import com.moloco.sdk.acm.db.HISPj7KHQ7;

public abstract class OooOOO implements Comparable {
    private static final short Epsilon = 5120;
    private static final int FP16_COMBINED = 32767;
    private static final int FP16_EXPONENT_BIAS = 15;
    private static final int FP16_EXPONENT_MASK = 31;
    private static final int FP16_EXPONENT_MAX = 31744;
    private static final int FP16_EXPONENT_SHIFT = 10;
    private static final int FP16_SIGNIFICAND_MASK = 1023;
    private static final int FP16_SIGN_MASK = 32768;
    private static final int FP16_SIGN_SHIFT = 15;
    private static final float FP32_DENORMAL_FLOAT = Float.intBitsToFloat(FP32_DENORMAL_MAGIC);
    private static final int FP32_DENORMAL_MAGIC = 1056964608;
    private static final int FP32_EXPONENT_BIAS = 127;
    private static final int FP32_EXPONENT_MASK = 255;
    private static final int FP32_EXPONENT_SHIFT = 23;
    private static final int FP32_QNAN_MASK = 4194304;
    private static final int FP32_SIGNIFICAND_MASK = 8388607;
    private static final int FP32_SIGN_SHIFT = 31;
    private static final short LowestValue = -1025;
    private static final short MaxValue = 31743;
    private static final short MinNormal = 1024;
    private static final short MinValue = 1;
    private static final short NaN = 32256;
    private static final short NegativeInfinity = -1024;
    private static final short NegativeOne = HISPj7KHQ7(-1.0f);
    private static final short NegativeZero = Short.MIN_VALUE;
    private static final short One = HISPj7KHQ7(1.0f);
    private static final short PositiveInfinity = 31744;
    private static final short PositiveZero = 0;
    public static final HISPj7KHQ7 o0000OO0 = new HISPj7KHQ7(27);

    public static short HISPj7KHQ7(float f) {
        int i;
        o0000OO0.getClass();
        int floatToRawIntBits = Float.floatToRawIntBits(f);
        int i2 = floatToRawIntBits >>> 31;
        int i3 = (floatToRawIntBits >>> 23) & 255;
        int i4 = FP32_SIGNIFICAND_MASK & floatToRawIntBits;
        int i5 = 31;
        int i6 = 0;
        if (i3 == 255) {
            if (i4 != 0) {
                i6 = 512;
            }
            i = (i2 << 15) | (i5 << 10) | i6;
        } else {
            int i7 = i3 - 112;
            if (i7 >= 31) {
                i5 = 49;
            } else if (i7 > 0) {
                i6 = i4 >> 13;
                if ((floatToRawIntBits & 4096) != 0) {
                    i = (((i7 << 10) | i6) + 1) | (i2 << 15);
                } else {
                    i5 = i7;
                }
            } else if (i7 >= -10) {
                int i8 = (8388608 | i4) >> (1 - i7);
                if ((i8 & 4096) != 0) {
                    i8 += 8192;
                }
                i5 = 0;
                i6 = i8 >> 13;
            } else {
                i5 = 0;
            }
            i = (i2 << 15) | (i5 << 10) | i6;
        }
        return (short) i;
    }

    public static final float Wja3o2vx62(short s) {
        int i;
        int i2;
        int i3;
        short s2 = 32768 & s;
        int i4 = ((65535 & s) >>> 10) & 31;
        short s3 = s & 1023;
        if (i4 != 0) {
            int i5 = s3 << 13;
            if (i4 == 31) {
                i3 = 255;
                if (i5 != 0) {
                    i5 |= 4194304;
                }
            } else {
                i3 = i4 + 112;
            }
            int i6 = i3;
            i2 = i5;
            i = i6;
        } else if (s3 != 0) {
            float intBitsToFloat = Float.intBitsToFloat(s3 + FP32_DENORMAL_MAGIC) - FP32_DENORMAL_FLOAT;
            return s2 == 0 ? intBitsToFloat : -intBitsToFloat;
        } else {
            i = 0;
            i2 = 0;
        }
        return Float.intBitsToFloat((i << 23) | (s2 << 16) | i2);
    }
}
