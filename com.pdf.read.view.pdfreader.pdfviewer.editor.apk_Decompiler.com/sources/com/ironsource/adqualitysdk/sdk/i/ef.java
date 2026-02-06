package com.ironsource.adqualitysdk.sdk.i;

import android.view.ViewConfiguration;

public abstract class ef extends ee {

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static int f1900 = 1;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static int f1901;

    /* renamed from: ｋ  reason: contains not printable characters */
    private static int[] f1902 = {1978848276, -1772754001, 1135313326, 1227918279, 2061939814, -1246222404, -469958609, -695790088, 812985192, 1537411016, -136664330, -205113409, -115843049, 1692977033, -2046416064, 529317177, 1491226857, -707705953};

    /* renamed from: ﾇ  reason: contains not printable characters */
    private ee f1903;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private ee f1904;

    public ef(ee eeVar, ee eeVar2, dm dmVar) {
        super(dmVar);
        this.f1904 = eeVar;
        this.f1903 = eeVar2;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static String m2892(int[] iArr, int i) {
        String str;
        synchronized (d.f1608) {
            try {
                char[] cArr = new char[4];
                char[] cArr2 = new char[(iArr.length << 1)];
                int[] iArr2 = (int[]) f1902.clone();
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

    public boolean equals(Object obj) {
        if (this == obj) {
            f1901 = (f1900 + 109) % 128;
            return true;
        }
        if (obj != null) {
            f1901 = (f1900 + 115) % 128;
            if (getClass() == obj.getClass()) {
                ef efVar = (ef) obj;
                ee eeVar = this.f1904;
                if (eeVar == null ? efVar.f1904 != null : !eeVar.equals(efVar.f1904)) {
                    return false;
                }
                ee eeVar2 = this.f1903;
                ee eeVar3 = efVar.f1903;
                if (eeVar2 != null) {
                    return eeVar2.equals(eeVar3);
                }
                if (eeVar3 == null) {
                    f1901 = (f1900 + 65) % 128;
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0012, code lost:
        if (r4.f1904 != null) goto L_0x0019;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0017, code lost:
        if (r4.f1904 != null) goto L_0x0019;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0020, code lost:
        r0 = 0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int hashCode() {
        /*
            r4 = this;
            int r0 = f1900
            int r0 = r0 + 45
            int r1 = r0 % 128
            f1901 = r1
            int r0 = r0 % 2
            r1 = 0
            if (r0 == 0) goto L_0x0015
            com.ironsource.adqualitysdk.sdk.i.ee r0 = r4.f1904
            r2 = 80
            int r2 = r2 / r1
            if (r0 == 0) goto L_0x0020
            goto L_0x0019
        L_0x0015:
            com.ironsource.adqualitysdk.sdk.i.ee r0 = r4.f1904
            if (r0 == 0) goto L_0x0020
        L_0x0019:
            com.ironsource.adqualitysdk.sdk.i.ee r0 = r4.f1904
            int r0 = r0.hashCode()
            goto L_0x0021
        L_0x0020:
            r0 = r1
        L_0x0021:
            int r0 = r0 * 31
            com.ironsource.adqualitysdk.sdk.i.ee r2 = r4.f1903
            if (r2 == 0) goto L_0x003d
            int r1 = f1901
            int r1 = r1 + 105
            int r3 = r1 % 128
            f1900 = r3
            int r1 = r1 % 2
            if (r1 == 0) goto L_0x0038
            int r1 = r2.hashCode()
            goto L_0x0045
        L_0x0038:
            r2.hashCode()
            r0 = 0
            throw r0
        L_0x003d:
            int r2 = f1900
            int r2 = r2 + 43
            int r2 = r2 % 128
            f1901 = r2
        L_0x0045:
            int r0 = r0 + r1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ef.hashCode():int");
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f1904);
        sb.append(m2892(new int[]{-63842335, -2109043621}, 1 - (ViewConfiguration.getTapTimeout() >> 16)).intern());
        sb.append(m2893());
        sb.append(m2892(new int[]{-63842335, -2109043621}, 1 - (ViewConfiguration.getPressedStateDuration() >> 16)).intern());
        sb.append(this.f1903);
        String obj = sb.toString();
        f1901 = (f1900 + 1) % 128;
        return obj;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public abstract String m2893();

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final ee m2894() {
        int i = f1901;
        ee eeVar = this.f1903;
        int i2 = i + 95;
        f1900 = i2 % 128;
        if (i2 % 2 != 0) {
            return eeVar;
        }
        throw null;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final ee m2895() {
        int i = f1900;
        ee eeVar = this.f1904;
        int i2 = i + 93;
        f1901 = i2 % 128;
        if (i2 % 2 == 0) {
            return eeVar;
        }
        throw null;
    }
}
