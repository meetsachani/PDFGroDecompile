package com.mbridge.msdk.foundation.tools;

import com.inmobi.ads.controllers.PublisherCallbacks;
import com.inmobi.commons.core.configs.AdConfig;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import java.nio.charset.StandardCharsets;

public class z {
    public byte[] a;

    /* renamed from: b  reason: collision with root package name */
    public int f5652b;
    private char[] c;

    public z(int i) {
        this(new byte[i], 0);
    }

    public static int b(String str) {
        int length = str.length();
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int i3 = i + 1;
            char charAt = str.charAt(i);
            if (charAt < 128) {
                i2++;
            } else if (charAt < 2048) {
                i2 += 2;
            } else if (charAt < 55296 || charAt > 57343) {
                i2 += 3;
            } else {
                i += 2;
                i2 += 4;
            }
            i = i3;
        }
        return i2;
    }

    public static int f(int i) {
        if ((i >> 7) == 0) {
            return 1;
        }
        if ((i >> 14) == 0) {
            return 2;
        }
        if ((i >> 21) == 0) {
            return 3;
        }
        return (i >> 28) == 0 ? 4 : 5;
    }

    public byte a() {
        byte[] bArr = this.a;
        int i = this.f5652b;
        this.f5652b = i + 1;
        return bArr[i];
    }

    public float c() {
        return Float.intBitsToFloat(d());
    }

    public long d(int i) {
        byte[] bArr = this.a;
        return (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48) | (((long) bArr[i + 7]) << 56);
    }

    public long e() {
        long d = d(this.f5652b);
        this.f5652b += 8;
        return d;
    }

    public int g() {
        byte[] bArr = this.a;
        int i = this.f5652b;
        int i2 = i + 1;
        this.f5652b = i2;
        byte b2 = bArr[i];
        if ((b2 >> 7) == 0) {
            return b2;
        }
        int i3 = i + 2;
        this.f5652b = i3;
        byte b3 = (bArr[i2] << 7) | (b2 & Byte.MAX_VALUE);
        if ((b3 >> 14) == 0) {
            return b3;
        }
        byte b4 = b3 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int i4 = i + 3;
        this.f5652b = i4;
        byte b5 = b4 | (bArr[i3] << 14);
        if ((b5 >> 21) == 0) {
            return b5;
        }
        byte b6 = b5 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int i5 = i + 4;
        this.f5652b = i5;
        byte b7 = b6 | (bArr[i4] << 21);
        if ((b7 >> 28) == 0) {
            return b7;
        }
        byte b8 = b7 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        this.f5652b = i + 5;
        return (bArr[i5] << 28) | b8;
    }

    public void h(int i) {
        this.f5652b = c(this.f5652b, i);
    }

    public z(byte[] bArr, int i) {
        this.c = null;
        this.a = bArr;
        this.f5652b = i;
    }

    private char[] c(int i) {
        char[] cArr = this.c;
        if (cArr == null) {
            if (i <= 256) {
                this.c = new char[256];
            } else {
                this.c = new char[2048];
            }
        } else if (cArr.length < i) {
            this.c = new char[2048];
        }
        return this.c;
    }

    public long a(int i, int i2) {
        long j = 0;
        if (i2 <= 0) {
            return 0;
        }
        int i3 = i2 >> 3;
        int i4 = i2 & 7;
        int i5 = 0;
        int i6 = i;
        for (int i7 = 0; i7 < i3; i7++) {
            j ^= d(i6);
            i6 += 8;
        }
        int i8 = i4 << 3;
        while (i5 < i8) {
            j ^= (((long) this.a[i6]) & 255) << i5;
            i5 += 8;
            i6++;
        }
        int i9 = (i & 7) << 3;
        return (j >>> (64 - i9)) | (j << i9);
    }

    public int d() {
        byte[] bArr = this.a;
        int i = this.f5652b;
        byte b2 = ((bArr[i + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | (bArr[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
        this.f5652b = i + 4;
        return (bArr[i + 3] << 24) | b2 | ((bArr[i + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16);
    }

    public short f() {
        byte[] bArr = this.a;
        int i = this.f5652b;
        int i2 = i + 1;
        byte b2 = bArr[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        this.f5652b = i + 2;
        return (short) ((bArr[i2] << 8) | b2);
    }

    public byte[] b(int i) {
        byte[] bArr = new byte[i];
        System.arraycopy(this.a, this.f5652b, bArr, 0, i);
        this.f5652b += i;
        return bArr;
    }

    public String e(int i) {
        if (i < 0) {
            return null;
        }
        if (i == 0) {
            return "";
        }
        String a2 = a(i);
        this.f5652b += i;
        return a2;
    }

    private String a(int i) {
        if (i > 2048) {
            return new String(this.a, this.f5652b, i, StandardCharsets.UTF_8);
        }
        char[] c2 = c(i);
        byte[] bArr = this.a;
        int i2 = this.f5652b;
        int i3 = i + i2;
        int i4 = 0;
        while (i2 < i3) {
            int i5 = i2 + 1;
            byte b2 = bArr[i2];
            if (b2 > 0) {
                c2[i4] = (char) b2;
                i4++;
                i2 = i5;
            } else if (b2 < -32) {
                i2 += 2;
                c2[i4] = (char) ((bArr[i5] & 63) | ((b2 & 31) << 6));
                i4++;
            } else if (b2 < -16) {
                int i6 = i2 + 2;
                i2 += 3;
                c2[i4] = (char) (((bArr[i5] & 63) << 6) | ((b2 & 15) << 12) | (bArr[i6] & 63));
                i4++;
            } else {
                byte b3 = bArr[i5];
                int i7 = i2 + 3;
                byte b4 = bArr[i2 + 2];
                i2 += 4;
                byte b5 = ((b3 & 63) << 12) | ((b2 & 7) << 18) | ((b4 & 63) << 6) | (bArr[i7] & 63);
                int i8 = i4 + 1;
                c2[i4] = (char) ((b5 >>> 10) + 55232);
                i4 += 2;
                c2[i8] = (char) ((b5 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) + PublisherCallbacks.NORMAL_FLOW);
            }
        }
        if (i2 <= i3) {
            return new String(c2, 0, i4);
        }
        throw new IllegalArgumentException("Invalid String");
    }

    public z(byte[] bArr) {
        this(bArr, 0);
    }

    public double b() {
        return Double.longBitsToDouble(e());
    }

    public void g(int i) {
        byte[] bArr = this.a;
        int i2 = this.f5652b;
        bArr[i2] = (byte) i;
        bArr[i2 + 1] = (byte) (i >> 8);
        bArr[i2 + 2] = (byte) (i >> 16);
        this.f5652b = i2 + 4;
        bArr[i2 + 3] = (byte) (i >> 24);
    }

    public void b(int i, int i2) {
        byte[] bArr = this.a;
        bArr[i] = (byte) i2;
        bArr[i + 1] = (byte) (i2 >> 8);
        bArr[i + 2] = (byte) (i2 >> 16);
        bArr[i + 3] = (byte) (i2 >> 24);
    }

    public void c(String str) {
        if (str != null && !str.isEmpty()) {
            a(str);
        }
    }

    public int c(int i, int i2) {
        while ((i2 & -128) != 0) {
            this.a[i] = (byte) ((i2 & 127) | 128);
            i2 >>>= 7;
            i++;
        }
        int i3 = i + 1;
        this.a[i] = (byte) i2;
        return i3;
    }

    public final void a(byte b2) {
        byte[] bArr = this.a;
        int i = this.f5652b;
        this.f5652b = i + 1;
        bArr[i] = b2;
    }

    public void a(byte[] bArr) {
        int length = bArr.length;
        if (length > 0) {
            System.arraycopy(bArr, 0, this.a, this.f5652b, length);
            this.f5652b += length;
        }
    }

    public void a(long j) {
        a(this.f5652b, j);
        this.f5652b += 8;
    }

    public void a(int i, long j) {
        byte[] bArr = this.a;
        bArr[i] = (byte) ((int) j);
        bArr[i + 1] = (byte) ((int) (j >> 8));
        bArr[i + 2] = (byte) ((int) (j >> 16));
        bArr[i + 3] = (byte) ((int) (j >> 24));
        bArr[i + 4] = (byte) ((int) (j >> 32));
        bArr[i + 5] = (byte) ((int) (j >> 40));
        bArr[i + 6] = (byte) ((int) (j >> 48));
        bArr[i + 7] = (byte) ((int) (j >> 56));
    }

    public void a(short s) {
        byte[] bArr = this.a;
        int i = this.f5652b;
        bArr[i] = (byte) s;
        this.f5652b = i + 2;
        bArr[i + 1] = (byte) (s >> 8);
    }

    private void a(String str) {
        byte[] bArr = this.a;
        int i = this.f5652b;
        int length = str.length();
        int i2 = 0;
        while (i2 < length) {
            int i3 = i2 + 1;
            char charAt = str.charAt(i2);
            if (charAt < 128) {
                bArr[i] = (byte) charAt;
                i++;
            } else if (charAt < 2048) {
                int i4 = i + 1;
                bArr[i] = (byte) ((charAt >>> 6) | PsExtractor.AUDIO_STREAM);
                i += 2;
                bArr[i4] = (byte) ((charAt & '?') | 128);
            } else if (charAt < 55296 || charAt > 57343) {
                bArr[i] = (byte) ((charAt >>> 12) | 224);
                int i5 = i + 2;
                bArr[i + 1] = (byte) (((charAt >>> 6) & 63) | 128);
                i += 3;
                bArr[i5] = (byte) ((charAt & '?') | 128);
            } else {
                i2 += 2;
                int charAt2 = ((charAt << 10) + str.charAt(i3)) - 56613888;
                bArr[i] = (byte) ((charAt2 >>> 18) | PsExtractor.VIDEO_STREAM_MASK);
                bArr[i + 1] = (byte) (((charAt2 >>> 12) & 63) | 128);
                int i6 = i + 3;
                bArr[i + 2] = (byte) (((charAt2 >>> 6) & 63) | 128);
                i += 4;
                bArr[i6] = (byte) ((charAt2 & 63) | 128);
            }
            i2 = i3;
        }
        this.f5652b = i;
    }
}
