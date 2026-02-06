package com.bytedance.sdk.component.utils;

import java.io.UnsupportedEncodingException;

public class PLq {
    private static final byte[] Is = Is("VP8X");

    private static byte[] Is(String str) {
        try {
            return str.getBytes("ASCII");
        } catch (UnsupportedEncodingException unused) {
            return new byte[1];
        }
    }

    public static boolean Is(byte[] bArr, int i) {
        try {
            boolean Is2 = Is(bArr, i + 12, Is);
            int i2 = i + 20;
            if (bArr.length <= i2) {
                return false;
            }
            boolean z = (bArr[i2] & 2) == 2;
            if (!Is2 || !z) {
                return false;
            }
            return true;
        } catch (Throwable unused) {
        }
    }

    private static boolean Is(byte[] bArr, int i, byte[] bArr2) {
        if (bArr2 == null || bArr == null || bArr2.length + i > bArr.length) {
            return false;
        }
        for (int i2 = 0; i2 < bArr2.length; i2++) {
            if (bArr[i2 + i] != bArr2[i2]) {
                return false;
            }
        }
        return true;
    }
}
