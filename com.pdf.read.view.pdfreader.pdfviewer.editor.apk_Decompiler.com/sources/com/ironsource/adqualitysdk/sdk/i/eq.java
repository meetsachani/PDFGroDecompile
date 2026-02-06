package com.ironsource.adqualitysdk.sdk.i;

import android.text.TextUtils;

public final class eq extends eo {

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static int f1942 = 1;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static int[] f1943 = {797656759, 1562401224, 1784676952, 735941736, 1706411476, -182344892, 1896746434, -1455156712, 1431824416, 1593043335, 3458233, 674547778, 776961446, -327616408, 1079281396, 1927882278, 1075014869, -1975634407};

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static int f1944;

    public eq(ee eeVar, ee eeVar2, dm dmVar) {
        super(eeVar, eeVar2, dmVar);
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static String m2924(int[] iArr, int i) {
        String str;
        synchronized (d.f1608) {
            try {
                char[] cArr = new char[4];
                char[] cArr2 = new char[(iArr.length << 1)];
                int[] iArr2 = (int[]) f1943.clone();
                d.f1606 = 0;
                while (true) {
                    int i2 = d.f1606;
                    if (i2 < iArr.length) {
                        int i3 = iArr[i2];
                        char c = (char) (i3 >> 16);
                        cArr[0] = c;
                        char c2 = (char) i3;
                        cArr[1] = c2;
                        char c3 = (char) (iArr[i2 + 1] >> 16);
                        cArr[2] = c3;
                        char c4 = (char) iArr[i2 + 1];
                        cArr[3] = c4;
                        d.f1609 = (c << 16) + c2;
                        d.f1607 = (c3 << 16) + c4;
                        d.m2565(iArr2);
                        for (int i4 = 0; i4 < 16; i4++) {
                            int i5 = d.f1609 ^ iArr2[i4];
                            d.f1609 = i5;
                            int r7 = d.m2564(i5) ^ d.f1607;
                            int i6 = d.f1609;
                            d.f1609 = r7;
                            d.f1607 = i6;
                        }
                        int i7 = d.f1609;
                        int i8 = d.f1607;
                        d.f1609 = i8;
                        d.f1607 = i7;
                        int i9 = i7 ^ iArr2[16];
                        d.f1607 = i9;
                        int i10 = i8 ^ iArr2[17];
                        d.f1609 = i10;
                        cArr[0] = (char) (i10 >>> 16);
                        cArr[1] = (char) i10;
                        cArr[2] = (char) (i9 >>> 16);
                        cArr[3] = (char) i9;
                        d.m2565(iArr2);
                        int i11 = d.f1606;
                        cArr2[i11 << 1] = cArr[0];
                        cArr2[(i11 << 1) + 1] = cArr[1];
                        cArr2[(i11 << 1) + 2] = cArr[2];
                        cArr2[(i11 << 1) + 3] = cArr[3];
                        d.f1606 = i11 + 2;
                    } else {
                        str = new String(cArr2, 0, i);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final String m2925() {
        f1944 = (f1942 + 87) % 128;
        String intern = m2924(new int[]{242588460, 632900173}, TextUtils.indexOf("", '0', 0, 0) + 3).intern();
        f1942 = (f1944 + 113) % 128;
        return intern;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0010, code lost:
        if (r4 >= 0) goto L_0x0015;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0013, code lost:
        if (r4 >= 0) goto L_0x0015;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x001d, code lost:
        return false;
     */
    /* renamed from: ﻛ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean m2926(int r4) {
        /*
            r3 = this;
            int r0 = f1942
            int r0 = r0 + 53
            int r1 = r0 % 128
            f1944 = r1
            int r0 = r0 % 2
            r2 = 0
            if (r0 == 0) goto L_0x0013
            r0 = 25
            int r0 = r0 / r2
            if (r4 < 0) goto L_0x001d
            goto L_0x0015
        L_0x0013:
            if (r4 < 0) goto L_0x001d
        L_0x0015:
            int r1 = r1 + 17
            int r1 = r1 % 128
            f1942 = r1
            r4 = 1
            return r4
        L_0x001d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.eq.m2926(int):boolean");
    }
}
