package com.ironsource.adqualitysdk.sdk.i;

import android.os.Process;
import android.view.ViewConfiguration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;

public final class dv extends ee {

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static int f1833 = 1;

    /* renamed from: ｋ  reason: contains not printable characters */
    private static int[] f1834 = {1887979786, -1335051371, 661157473, -1453609702, -2060153849, 507214364, 1040902610, -300864089, -1772527112, 1737736699, -1795836688, 1715385225, 2030379516, 612648369, -407088790, -1163277759, 188810067, -620259010};

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static int f1835;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private ee[] f1836;

    public dv(List<ee> list, dm dmVar) {
        super(dmVar);
        ee[] eeVarArr = new ee[list.size()];
        this.f1836 = eeVarArr;
        list.toArray(eeVarArr);
    }

    public final boolean equals(Object obj) {
        int i = f1835;
        int i2 = (i + 19) % 128;
        f1833 = i2;
        if (this == obj) {
            f1835 = (i2 + 109) % 128;
            return true;
        } else if (obj == null) {
            return false;
        } else {
            f1833 = (i + 65) % 128;
            if (dv.class != obj.getClass()) {
                return false;
            }
            return Arrays.equals(this.f1836, ((dv) obj).f1836);
        }
    }

    public final int hashCode() {
        f1833 = (f1835 + 77) % 128;
        int hashCode = Arrays.hashCode(this.f1836);
        f1833 = (f1835 + 5) % 128;
        return hashCode;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(m2845(new int[]{1622603482, 2026269840}, (ViewConfiguration.getLongPressTimeout() >> 16) + 1).intern());
        sb.append(ee.m2887(this.f1836));
        String OooOOOo = C5436HISPj7KHQ7.OooOOOo(sb, m2845(new int[]{-1123341230, -382096324}, -Process.getGidForName("")));
        int i = f1833 + 63;
        f1835 = i % 128;
        if (i % 2 != 0) {
            int i2 = 68 / 0;
        }
        return OooOOOo;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final du m2846(dr drVar, cp cpVar) {
        ArrayList arrayList = new ArrayList();
        ee[] eeVarArr = this.f1836;
        int length = eeVarArr.length;
        int i = 0;
        while (i < length) {
            int i2 = f1835 + 29;
            f1833 = i2 % 128;
            if (i2 % 2 == 0) {
                arrayList.add(eeVarArr[i].m2890(drVar, cpVar).m2839());
                i += 81;
            } else {
                arrayList.add(eeVarArr[i].m2890(drVar, cpVar).m2839());
                i++;
            }
            f1835 = (f1833 + 51) % 128;
        }
        return new du(arrayList);
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private static String m2845(int[] iArr, int i) {
        String str;
        synchronized (d.f1608) {
            try {
                char[] cArr = new char[4];
                char[] cArr2 = new char[(iArr.length << 1)];
                int[] iArr2 = (int[]) f1834.clone();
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
}
