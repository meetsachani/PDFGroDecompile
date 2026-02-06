package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.dc;
import com.vungle.ads.internal.protos.Sdk$SDKError;

public class ic {

    /* renamed from: ﱡ  reason: contains not printable characters */
    private static int f2378 = 1;

    /* renamed from: ﻏ  reason: contains not printable characters */
    private static int f2379 = ((f2378 + 31) % 128);

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static /* synthetic */ boolean f2380 = true;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static final byte[] f2381 = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};

    /* renamed from: ｋ  reason: contains not printable characters */
    private static final byte[] f2382 = {-9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -5, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, 62, -9, -9, -9, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -9, -9, -9, -1, -9, -9, -9, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -9, -9, -9, -9, -9, -9, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -9, -9, -9, -9, -9};

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static char f2383;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static char[] f2384;

    static {
        m3404();
    }

    private ic() {
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public static void m3404() {
        f2383 = 6;
        f2384 = new char[]{'i', 'n', 'v', 'a', 'l', 'd', ' ', 'p', 'g', 'b', 'y', 't', 'e', '\'', dc.T, 'o', 'f', 's', 'c', 'u', 'h', 'r', 'B', '6', '4', ':', '(', 'm', ')', 'j', 'k', 'q', 'w', 'x', 'z', '{'};
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static byte[] m3406(byte[] bArr, int i, int i2, byte[] bArr2) {
        byte[] bArr3;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7 = f2379 + 119;
        f2378 = i7 % 128;
        if (i7 % 2 == 0) {
            int i8 = (i2 - 5) % 3;
            bArr3 = new byte[(i8 - (i8 % Integer.MAX_VALUE))];
            i6 = i2 / 2;
            i4 = 0;
            i3 = 0;
            i5 = 1;
        } else {
            int i9 = ((i2 + 2) / 3) << 2;
            bArr3 = new byte[((i9 / Integer.MAX_VALUE) + i9)];
            i6 = i2 - 2;
            i5 = 0;
            i4 = 0;
            i3 = 0;
        }
        while (i5 < i6) {
            int i10 = ((bArr[i5] << 24) >>> 8) | ((bArr[i5 + 1] << 24) >>> 16) | ((bArr[i5 + 2] << 24) >>> 24);
            bArr3[i4] = bArr2[i10 >>> 18];
            int i11 = i4 + 1;
            bArr3[i11] = bArr2[(i10 >>> 12) & 63];
            bArr3[i4 + 2] = bArr2[(i10 >>> 6) & 63];
            bArr3[i4 + 3] = bArr2[i10 & 63];
            int i12 = i3 + 4;
            if (i12 == Integer.MAX_VALUE) {
                int i13 = (f2378 + 21) % 128;
                f2379 = i13;
                bArr3[i4 + 4] = 10;
                f2378 = (i13 + Sdk$SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE) % 128;
                i12 = 0;
                i4 = i11;
            }
            i5 += 3;
            i4 += 4;
        }
        if (i5 < i2) {
            m3410(bArr, i5, i2 - i5, bArr3, i4, bArr2);
            if (i3 + 4 == Integer.MAX_VALUE) {
                bArr3[i4 + 4] = 10;
                i4++;
            }
            i4 += 4;
            f2379 = (f2378 + 95) % 128;
        }
        if (f2380 || i4 == bArr3.length) {
            return bArr3;
        }
        throw new AssertionError();
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private static byte[] m3410(byte[] bArr, int i, int i2, byte[] bArr2, int i3, byte[] bArr3) {
        int i4;
        int i5;
        int i6 = f2379;
        f2378 = (i6 + 51) % 128;
        int i7 = 0;
        if (i2 > 0) {
            int i8 = i6 + 81;
            f2378 = i8 % 128;
            i4 = i8 % 2 == 0 ? (bArr[i] / 49) >> 15 : (bArr[i] << 24) >>> 8;
        } else {
            i4 = 0;
        }
        if (i2 > 1) {
            i5 = (bArr[i + 1] << 24) >>> 16;
        } else {
            f2379 = (f2378 + 83) % 128;
            i5 = 0;
        }
        int i9 = i4 | i5;
        if (i2 > 2) {
            f2378 = (f2379 + 93) % 128;
            i7 = (bArr[i + 2] << 24) >>> 24;
        }
        int i10 = i9 | i7;
        if (i2 == 1) {
            bArr2[i3] = bArr3[i10 >>> 18];
            bArr2[i3 + 1] = bArr3[(i10 >>> 12) & 63];
            bArr2[i3 + 2] = 61;
            bArr2[i3 + 3] = 61;
            return bArr2;
        } else if (i2 == 2) {
            bArr2[i3] = bArr3[i10 >>> 18];
            bArr2[i3 + 1] = bArr3[(i10 >>> 12) & 63];
            bArr2[i3 + 2] = bArr3[(i10 >>> 6) & 63];
            bArr2[i3 + 3] = 61;
            return bArr2;
        } else if (i2 != 3) {
            return bArr2;
        } else {
            bArr2[i3] = bArr3[i10 >>> 18];
            bArr2[i3 + 1] = bArr3[(i10 >>> 12) & 63];
            bArr2[i3 + 2] = bArr3[(i10 >>> 6) & 63];
            bArr2[i3 + 3] = bArr3[i10 & 63];
            return bArr2;
        }
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public static String m3411(byte[] bArr) {
        f2378 = (f2379 + 19) % 128;
        String r2 = m3408(bArr, bArr.length, f2381);
        int i = f2379 + 29;
        f2378 = i % 128;
        if (i % 2 == 0) {
            int i2 = 75 / 0;
        }
        return r2;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v3, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v4, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﻐ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m3403(byte r8, java.lang.String r9, int r10) {
        /*
            if (r9 == 0) goto L_0x0006
            char[] r9 = r9.toCharArray()
        L_0x0006:
            char[] r9 = (char[]) r9
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.i.f2365
            monitor-enter(r0)
            char[] r1 = f2384     // Catch:{ all -> 0x001e }
            char r2 = f2383     // Catch:{ all -> 0x001e }
            char[] r3 = new char[r10]     // Catch:{ all -> 0x001e }
            int r4 = r10 % 2
            if (r4 == 0) goto L_0x0021
            int r10 = r10 + -1
            char r4 = r9[r10]     // Catch:{ all -> 0x001e }
            int r4 = r4 - r8
            char r4 = (char) r4     // Catch:{ all -> 0x001e }
            r3[r10] = r4     // Catch:{ all -> 0x001e }
            goto L_0x0021
        L_0x001e:
            r8 = move-exception
            goto L_0x00e8
        L_0x0021:
            r4 = 1
            if (r10 <= r4) goto L_0x00e1
            r5 = 0
            com.ironsource.adqualitysdk.sdk.i.i.f2370 = r5     // Catch:{ all -> 0x001e }
        L_0x0027:
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
            if (r5 >= r10) goto L_0x00e1
            char r5 = r9[r5]     // Catch:{ all -> 0x001e }
            com.ironsource.adqualitysdk.sdk.i.i.f2369 = r5     // Catch:{ all -> 0x001e }
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
            int r5 = r5 + r4
            char r5 = r9[r5]     // Catch:{ all -> 0x001e }
            com.ironsource.adqualitysdk.sdk.i.i.f2367 = r5     // Catch:{ all -> 0x001e }
            char r5 = com.ironsource.adqualitysdk.sdk.i.i.f2369     // Catch:{ all -> 0x001e }
            char r6 = com.ironsource.adqualitysdk.sdk.i.i.f2367     // Catch:{ all -> 0x001e }
            if (r5 != r6) goto L_0x004f
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
            char r6 = com.ironsource.adqualitysdk.sdk.i.i.f2369     // Catch:{ all -> 0x001e }
            int r6 = r6 - r8
            char r6 = (char) r6     // Catch:{ all -> 0x001e }
            r3[r5] = r6     // Catch:{ all -> 0x001e }
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
            int r5 = r5 + r4
            char r6 = com.ironsource.adqualitysdk.sdk.i.i.f2367     // Catch:{ all -> 0x001e }
            int r6 = r6 - r8
            char r6 = (char) r6     // Catch:{ all -> 0x001e }
            r3[r5] = r6     // Catch:{ all -> 0x001e }
            goto L_0x00d9
        L_0x004f:
            char r5 = com.ironsource.adqualitysdk.sdk.i.i.f2369     // Catch:{ all -> 0x001e }
            int r5 = r5 / r2
            com.ironsource.adqualitysdk.sdk.i.i.f2368 = r5     // Catch:{ all -> 0x001e }
            char r5 = com.ironsource.adqualitysdk.sdk.i.i.f2369     // Catch:{ all -> 0x001e }
            int r5 = r5 % r2
            com.ironsource.adqualitysdk.sdk.i.i.f2364 = r5     // Catch:{ all -> 0x001e }
            char r5 = com.ironsource.adqualitysdk.sdk.i.i.f2367     // Catch:{ all -> 0x001e }
            int r5 = r5 / r2
            com.ironsource.adqualitysdk.sdk.i.i.f2366 = r5     // Catch:{ all -> 0x001e }
            char r5 = com.ironsource.adqualitysdk.sdk.i.i.f2367     // Catch:{ all -> 0x001e }
            int r5 = r5 % r2
            com.ironsource.adqualitysdk.sdk.i.i.f2363 = r5     // Catch:{ all -> 0x001e }
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2364     // Catch:{ all -> 0x001e }
            int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2363     // Catch:{ all -> 0x001e }
            if (r5 != r6) goto L_0x0092
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2368     // Catch:{ all -> 0x001e }
            int r5 = oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7.Wja3o2vx62(r5, r2, r4, r2)     // Catch:{ all -> 0x001e }
            com.ironsource.adqualitysdk.sdk.i.i.f2368 = r5     // Catch:{ all -> 0x001e }
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2366     // Catch:{ all -> 0x001e }
            int r5 = oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7.Wja3o2vx62(r5, r2, r4, r2)     // Catch:{ all -> 0x001e }
            com.ironsource.adqualitysdk.sdk.i.i.f2366 = r5     // Catch:{ all -> 0x001e }
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2368     // Catch:{ all -> 0x001e }
            int r5 = r5 * r2
            int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2364     // Catch:{ all -> 0x001e }
            int r5 = r5 + r6
            int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2366     // Catch:{ all -> 0x001e }
            int r6 = r6 * r2
            int r7 = com.ironsource.adqualitysdk.sdk.i.i.f2363     // Catch:{ all -> 0x001e }
            int r6 = r6 + r7
            int r7 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
            char r5 = r1[r5]     // Catch:{ all -> 0x001e }
            r3[r7] = r5     // Catch:{ all -> 0x001e }
            int r7 = r7 + 1
            char r5 = r1[r6]     // Catch:{ all -> 0x001e }
            r3[r7] = r5     // Catch:{ all -> 0x001e }
            goto L_0x00d9
        L_0x0092:
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2368     // Catch:{ all -> 0x001e }
            int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2366     // Catch:{ all -> 0x001e }
            if (r5 != r6) goto L_0x00c1
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2364     // Catch:{ all -> 0x001e }
            int r5 = oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7.Wja3o2vx62(r5, r2, r4, r2)     // Catch:{ all -> 0x001e }
            com.ironsource.adqualitysdk.sdk.i.i.f2364 = r5     // Catch:{ all -> 0x001e }
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2363     // Catch:{ all -> 0x001e }
            int r5 = oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7.Wja3o2vx62(r5, r2, r4, r2)     // Catch:{ all -> 0x001e }
            com.ironsource.adqualitysdk.sdk.i.i.f2363 = r5     // Catch:{ all -> 0x001e }
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2368     // Catch:{ all -> 0x001e }
            int r5 = r5 * r2
            int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2364     // Catch:{ all -> 0x001e }
            int r5 = r5 + r6
            int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2366     // Catch:{ all -> 0x001e }
            int r6 = r6 * r2
            int r7 = com.ironsource.adqualitysdk.sdk.i.i.f2363     // Catch:{ all -> 0x001e }
            int r6 = r6 + r7
            int r7 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
            char r5 = r1[r5]     // Catch:{ all -> 0x001e }
            r3[r7] = r5     // Catch:{ all -> 0x001e }
            int r7 = r7 + 1
            char r5 = r1[r6]     // Catch:{ all -> 0x001e }
            r3[r7] = r5     // Catch:{ all -> 0x001e }
            goto L_0x00d9
        L_0x00c1:
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2368     // Catch:{ all -> 0x001e }
            int r5 = r5 * r2
            int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2363     // Catch:{ all -> 0x001e }
            int r5 = r5 + r6
            int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2366     // Catch:{ all -> 0x001e }
            int r6 = r6 * r2
            int r7 = com.ironsource.adqualitysdk.sdk.i.i.f2364     // Catch:{ all -> 0x001e }
            int r6 = r6 + r7
            int r7 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
            char r5 = r1[r5]     // Catch:{ all -> 0x001e }
            r3[r7] = r5     // Catch:{ all -> 0x001e }
            int r7 = r7 + 1
            char r5 = r1[r6]     // Catch:{ all -> 0x001e }
            r3[r7] = r5     // Catch:{ all -> 0x001e }
        L_0x00d9:
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
            int r5 = r5 + 2
            com.ironsource.adqualitysdk.sdk.i.i.f2370 = r5     // Catch:{ all -> 0x001e }
            goto L_0x0027
        L_0x00e1:
            java.lang.String r8 = new java.lang.String     // Catch:{ all -> 0x001e }
            r8.<init>(r3)     // Catch:{ all -> 0x001e }
            monitor-exit(r0)     // Catch:{ all -> 0x001e }
            return r8
        L_0x00e8:
            monitor-exit(r0)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ic.m3403(byte, java.lang.String, int):java.lang.String");
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static byte[] m3412(byte[] bArr, int i) throws ie {
        int i2 = f2378 + 51;
        f2379 = i2 % 128;
        return i2 % 2 != 0 ? m3409(bArr, 0, i, f2382) : m3409(bArr, 0, i, f2382);
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private static String m3408(byte[] bArr, int i, byte[] bArr2) {
        byte[] r1 = m3406(bArr, 0, i, bArr2);
        String str = new String(r1, 0, r1.length);
        int i2 = f2379 + 29;
        f2378 = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 86 / 0;
        }
        return str;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public static byte[] m3405(String str) throws ie {
        f2379 = (f2378 + 47) % 128;
        byte[] bytes = str.getBytes();
        byte[] r2 = m3412(bytes, bytes.length);
        int i = f2378 + 95;
        f2379 = i % 128;
        if (i % 2 == 0) {
            return r2;
        }
        throw null;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private static int m3407(byte[] bArr, byte[] bArr2, int i, byte[] bArr3) {
        byte b2 = bArr[2];
        if (b2 == 61) {
            int i2 = (f2379 + 23) % 128;
            f2378 = i2;
            bArr2[i] = (byte) ((((bArr3[bArr[1]] << 24) >>> 12) | ((bArr3[bArr[0]] << 24) >>> 6)) >>> 16);
            f2379 = (i2 + 47) % 128;
            return 1;
        }
        byte b3 = bArr[3];
        if (b3 == 61) {
            int i3 = ((bArr3[bArr[1]] << 24) >>> 12) | ((bArr3[bArr[0]] << 24) >>> 6) | ((bArr3[b2] << 24) >>> 18);
            bArr2[i] = (byte) (i3 >>> 16);
            bArr2[i + 1] = (byte) (i3 >>> 8);
            return 2;
        }
        int i4 = ((bArr3[bArr[1]] << 24) >>> 12) | ((bArr3[bArr[0]] << 24) >>> 6) | ((bArr3[b2] << 24) >>> 18) | ((bArr3[b3] << 24) >>> 24);
        bArr2[i] = (byte) (i4 >> 16);
        bArr2[i + 1] = (byte) (i4 >> 8);
        bArr2[i + 2] = (byte) i4;
        return 3;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x004e, code lost:
        if (r13 <= 2) goto L_0x0050;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x005a, code lost:
        if (r13 <= 1) goto L_0x008d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x005d, code lost:
        r1 = new java.lang.StringBuilder();
        r1.append(m3403((byte) ((android.view.ViewConfiguration.getWindowTouchSlop() >> 8) + 114), "\t\u0001ÖÖ\u0001\u0002\t\u0007\n\u000b\u0006\u0011\u0007\f\u000f\u000e\n\f\u0004\u0005\f\r\n\u0010\u000b\f\u0002\u0006\u0002\u0004\u0005\u0010\f\u0012\u0002\u0000\t\f\f\n\r\u0000\u0015\f\u0000\u0011\u0000\u000b\u0003\u0004\u0001\u0016\u0012\f\u0005\t\t\fØØ\f\r\u0006\u0007", 64 - (android.view.ViewConfiguration.getScrollBarFadeDuration() >> 16)).intern());
        r1.append(r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x008c, code lost:
        throw new com.ironsource.adqualitysdk.sdk.i.ie(r1.toString());
     */
    /* renamed from: ｋ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static byte[] m3409(byte[] r16, int r17, int r18, byte[] r19) throws com.ironsource.adqualitysdk.sdk.i.ie {
        /*
            r0 = r18
            r1 = r19
            int r2 = f2378
            int r2 = r2 + 21
            int r2 = r2 % 128
            f2379 = r2
            r2 = 3
            r3 = 4
            r4 = 2
            int r2 = oOOO0O0O.OoooOoo.C0810OooO0o.eyd3OXAZgV(r0, r2, r3, r4)
            byte[] r2 = new byte[r2]
            byte[] r5 = new byte[r3]
            r7 = 0
            r8 = 0
            r9 = 0
        L_0x001a:
            r10 = 61
            java.lang.String r11 = ""
            r12 = 1
            if (r7 >= r0) goto L_0x016c
            byte r13 = r16[r7]
            r13 = r13 & 127(0x7f, float:1.78E-43)
            byte r13 = (byte) r13
            byte r14 = r1[r13]
            r15 = -5
            if (r14 < r15) goto L_0x0106
            r15 = -1
            if (r14 < r15) goto L_0x0102
            if (r13 != r10) goto L_0x00f4
            int r13 = r0 - r7
            int r14 = r0 + -1
            byte r14 = r16[r14]
            r14 = r14 & 127(0x7f, float:1.78E-43)
            byte r14 = (byte) r14
            if (r8 == 0) goto L_0x00c6
            int r15 = f2378
            int r15 = r15 + 27
            int r15 = r15 % 128
            f2379 = r15
            if (r8 == r12) goto L_0x00c6
            r6 = 3
            if (r8 != r6) goto L_0x0050
            int r15 = r15 + 45
            int r15 = r15 % 128
            f2378 = r15
            if (r13 > r4) goto L_0x005d
        L_0x0050:
            if (r8 != r3) goto L_0x008d
            int r3 = f2378
            int r3 = r3 + 93
            int r3 = r3 % 128
            f2379 = r3
            if (r13 > r12) goto L_0x005d
            goto L_0x008d
        L_0x005d:
            com.ironsource.adqualitysdk.sdk.i.ie r0 = new com.ironsource.adqualitysdk.sdk.i.ie
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            int r2 = android.view.ViewConfiguration.getWindowTouchSlop()
            int r2 = r2 >> 8
            int r2 = r2 + 114
            byte r2 = (byte) r2
            int r3 = android.view.ViewConfiguration.getScrollBarFadeDuration()
            int r3 = r3 >> 16
            int r3 = 64 - r3
            java.lang.String r4 = "\t\u0001ÖÖ\u0001\u0002\t\u0007\n\u000b\u0006\u0011\u0007\f\u000f\u000e\n\f\u0004\u0005\f\r\n\u0010\u000b\f\u0002\u0006\u0002\u0004\u0005\u0010\f\u0012\u0002\u0000\t\f\f\n\r\u0000\u0015\f\u0000\u0011\u0000\u000b\u0003\u0004\u0001\u0016\u0012\f\u0005\t\t\fØØ\f\r\u0006\u0007"
            java.lang.String r2 = m3403(r2, r4, r3)
            java.lang.String r2 = r2.intern()
            r1.append(r2)
            r1.append(r7)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x008d:
            if (r14 == r10) goto L_0x016c
            int r3 = f2378
            int r3 = r3 + 63
            int r6 = r3 % 128
            f2379 = r6
            int r3 = r3 % r4
            if (r3 == 0) goto L_0x00a0
            r3 = 107(0x6b, float:1.5E-43)
            if (r14 != r3) goto L_0x00a6
            goto L_0x016c
        L_0x00a0:
            r3 = 10
            if (r14 != r3) goto L_0x00a6
            goto L_0x016c
        L_0x00a6:
            com.ironsource.adqualitysdk.sdk.i.ie r0 = new com.ironsource.adqualitysdk.sdk.i.ie
            int r1 = android.view.ViewConfiguration.getScrollBarFadeDuration()
            int r1 = r1 >> 16
            int r1 = r1 + 5
            byte r1 = (byte) r1
            r2 = 0
            int r2 = android.view.View.MeasureSpec.getSize(r2)
            int r2 = 39 - r2
            java.lang.String r3 = "\r\u0000\u0015\f\u0000\u0011\u0000\u000b\u0003\u0004\u0001\u0016\u0012\f\u0015\u0002\f\u000b\u0001\u0002\u0003\u0004\u0005\u0001\u0000\u000b\t\u0017\u0004\u0001\u0005\u0001\u0002\u0007\u0007\n\u000b\u0006j"
            java.lang.String r1 = m3403(r1, r3, r2)
            java.lang.String r1 = r1.intern()
            r0.<init>(r1)
            throw r0
        L_0x00c6:
            com.ironsource.adqualitysdk.sdk.i.ie r0 = new com.ironsource.adqualitysdk.sdk.i.ie
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r2 = 0
            int r2 = android.view.Gravity.getAbsoluteGravity(r2, r2)
            int r2 = 23 - r2
            byte r2 = (byte) r2
            int r3 = android.view.KeyEvent.getModifierMetaStateMask()
            byte r3 = (byte) r3
            int r3 = r3 + 41
            java.lang.String r4 = "\u0001\u0002\u0003\u0004\u0005\u0001\u0000\u000b\t\u0001{{\u0001\u0002\t\u0007\n\u000b\u0006\u0011\u0007\f\u000f\u000e\t\u0000\u0006\u0007\n\u000b\u0006\u0011\t\f}}\f\r\u0006\u0007"
            java.lang.String r2 = m3403(r2, r4, r3)
            java.lang.String r2 = r2.intern()
            r1.append(r2)
            r1.append(r7)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x00f4:
            int r6 = r8 + 1
            r5[r8] = r13
            if (r6 != r3) goto L_0x0101
            int r6 = m3407((byte[]) r5, (byte[]) r2, (int) r9, (byte[]) r1)
            int r9 = r9 + r6
            r8 = 0
            goto L_0x0102
        L_0x0101:
            r8 = r6
        L_0x0102:
            int r7 = r7 + 1
            goto L_0x001a
        L_0x0106:
            com.ironsource.adqualitysdk.sdk.i.ie r0 = new com.ironsource.adqualitysdk.sdk.i.ie
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r2 = 48
            char r3 = android.text.AndroidCharacter.getMirror(r2)
            int r3 = 50 - r3
            byte r3 = (byte) r3
            r5 = 0
            int r2 = android.text.TextUtils.indexOf(r11, r2, r5)
            int r2 = r2 + 31
            java.lang.String r5 = "\u0015\u0004\u0000\u000b\u0015\u0004\f\r\u0012\u001d\f\u0006\u0007\r\u0017\u0007\f\u0018\u0015\u0002\u001b\t\u0017\u0006\u000f\u0012\t\u0000\u0006\u0007"
            java.lang.String r2 = m3403(r3, r5, r2)
            java.lang.String r2 = r2.intern()
            r1.append(r2)
            r1.append(r7)
            int r2 = android.view.ViewConfiguration.getFadingEdgeLength()
            int r2 = r2 >> 16
            int r2 = 38 - r2
            byte r2 = (byte) r2
            int r3 = android.view.ViewConfiguration.getTouchSlop()
            int r3 = r3 >> 8
            int r4 = r4 - r3
            java.lang.String r3 = "\u0018\u0007"
            java.lang.String r2 = m3403(r2, r3, r4)
            java.lang.String r2 = r2.intern()
            r1.append(r2)
            byte r2 = r16[r7]
            r1.append(r2)
            r2 = 0
            int r2 = android.view.View.combineMeasuredStates(r2, r2)
            int r2 = 92 - r2
            byte r2 = (byte) r2
            int r3 = android.view.MotionEvent.axisFromString(r11)
            r4 = 10
            int r3 = r3 + r4
            java.lang.String r4 = "\u001d\u0002\u0012\u0018\u0003\u0018\u0004\u0005"
            java.lang.String r2 = m3403(r2, r4, r3)
            java.lang.String r1 = oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7.OooOOOo(r1, r2)
            r0.<init>(r1)
            throw r0
        L_0x016c:
            if (r8 == 0) goto L_0x01b3
            int r3 = f2378
            int r3 = r3 + r12
            int r6 = r3 % 128
            f2379 = r6
            int r3 = r3 % r4
            if (r3 == 0) goto L_0x017b
            if (r8 == r12) goto L_0x0185
            goto L_0x017d
        L_0x017b:
            if (r8 == r12) goto L_0x0185
        L_0x017d:
            r5[r8] = r10
            int r0 = m3407((byte[]) r5, (byte[]) r2, (int) r9, (byte[]) r1)
            int r9 = r9 + r0
            goto L_0x01b3
        L_0x0185:
            com.ironsource.adqualitysdk.sdk.i.ie r1 = new com.ironsource.adqualitysdk.sdk.i.ie
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r3 = 0
            int r4 = android.text.TextUtils.indexOf(r11, r11, r3)
            int r4 = r4 + 14
            byte r4 = (byte) r4
            int r3 = android.text.TextUtils.indexOf(r11, r11, r3, r3)
            int r3 = r3 + 36
            java.lang.String r5 = "\f\u0005\u0002\u0007\u0000\u0010\u0007\u0006\u001b\t\u0001\u0005\u0001\u0002\t\u0007\u0013\u0015\t\u001b\u0000\u0015\u0006\u0011\u0012\t\u0005\t\t\ftt\f\r\u0006\u0007"
            java.lang.String r3 = m3403(r4, r5, r3)
            java.lang.String r3 = r3.intern()
            r2.append(r3)
            int r0 = r0 - r12
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.<init>(r0)
            throw r1
        L_0x01b3:
            byte[] r0 = new byte[r9]
            r1 = 0
            java.lang.System.arraycopy(r2, r1, r0, r1, r9)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ic.m3409(byte[], int, int, byte[]):byte[]");
    }
}
