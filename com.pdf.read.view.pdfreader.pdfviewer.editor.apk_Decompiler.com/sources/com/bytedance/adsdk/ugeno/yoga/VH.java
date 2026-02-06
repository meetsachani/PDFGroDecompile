package com.bytedance.adsdk.ugeno.yoga;

public class VH {
    public static long Is(float f, float f2) {
        int floatToRawIntBits = Float.floatToRawIntBits(f);
        return ((long) Float.floatToRawIntBits(f2)) | (((long) floatToRawIntBits) << 32);
    }

    public static long Is(int i, int i2) {
        return Is((float) i, (float) i2);
    }
}
