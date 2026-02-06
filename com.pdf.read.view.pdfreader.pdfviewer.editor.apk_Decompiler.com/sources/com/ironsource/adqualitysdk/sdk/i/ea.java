package com.ironsource.adqualitysdk.sdk.i;

import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.vungle.ads.internal.protos.Sdk$SDKError;

public final class ea extends ee {

    /* renamed from: ﻏ  reason: contains not printable characters */
    private static int f1868 = 1;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static long f1869 = -4155701035263706019L;

    /* renamed from: ｋ  reason: contains not printable characters */
    private static char[] f1870 = {'.'};

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static int f1871;

    /* renamed from: ﻐ  reason: contains not printable characters */
    private ee f1872;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private String f1873;

    public ea(ee eeVar, String str, dm dmVar) {
        super(dmVar);
        this.f1872 = eeVar;
        this.f1873 = str;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static String m2871(int i, int i2, char c) {
        String str;
        synchronized (a.f90) {
            try {
                char[] cArr = new char[i];
                a.f91 = 0;
                while (true) {
                    int i3 = a.f91;
                    if (i3 < i) {
                        cArr[i3] = (char) ((int) ((((long) f1870[i2 + i3]) ^ (((long) i3) * f1869)) ^ ((long) c)));
                        a.f91 = i3 + 1;
                    } else {
                        str = new String(cArr);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x003d, code lost:
        if (r2.equals(r5.f1872) == false) goto L_0x0044;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0042, code lost:
        if (r5.f1872 != null) goto L_0x0044;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0045, code lost:
        r2 = r4.f1873;
        r5 = r5.f1873;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0049, code lost:
        if (r2 == null) goto L_0x0050;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x004f, code lost:
        return r2.equals(r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0050, code lost:
        if (r5 != null) goto L_0x005b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0052, code lost:
        f1871 = (f1868 + 19) % 128;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x005a, code lost:
        return true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x005b, code lost:
        return false;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r5) {
        /*
            r4 = this;
            r0 = 1
            r1 = 0
            if (r4 != r5) goto L_0x0012
            int r5 = f1868
            int r5 = r5 + 27
            int r2 = r5 % 128
            f1871 = r2
            int r5 = r5 % 2
            if (r5 == 0) goto L_0x0011
            return r1
        L_0x0011:
            return r0
        L_0x0012:
            if (r5 == 0) goto L_0x005e
            int r2 = f1871
            int r2 = r2 + 5
            int r3 = r2 % 128
            f1868 = r3
            int r2 = r2 % 2
            if (r2 == 0) goto L_0x005c
            java.lang.Class r2 = r5.getClass()
            java.lang.Class<com.ironsource.adqualitysdk.sdk.i.ea> r3 = com.ironsource.adqualitysdk.sdk.i.ea.class
            if (r3 == r2) goto L_0x0029
            goto L_0x005e
        L_0x0029:
            com.ironsource.adqualitysdk.sdk.i.ea r5 = (com.ironsource.adqualitysdk.sdk.i.ea) r5
            com.ironsource.adqualitysdk.sdk.i.ee r2 = r4.f1872
            if (r2 == 0) goto L_0x0040
            int r3 = f1868
            int r3 = r3 + 35
            int r3 = r3 % 128
            f1871 = r3
            com.ironsource.adqualitysdk.sdk.i.ee r3 = r5.f1872
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L_0x0045
            goto L_0x0044
        L_0x0040:
            com.ironsource.adqualitysdk.sdk.i.ee r2 = r5.f1872
            if (r2 == 0) goto L_0x0045
        L_0x0044:
            return r1
        L_0x0045:
            java.lang.String r2 = r4.f1873
            java.lang.String r5 = r5.f1873
            if (r2 == 0) goto L_0x0050
            boolean r5 = r2.equals(r5)
            return r5
        L_0x0050:
            if (r5 != 0) goto L_0x005b
            int r5 = f1868
            int r5 = r5 + 19
            int r5 = r5 % 128
            f1871 = r5
            return r0
        L_0x005b:
            return r1
        L_0x005c:
            r5 = 0
            throw r5
        L_0x005e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ea.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        int i;
        ee eeVar = this.f1872;
        int i2 = 0;
        if (eeVar != null) {
            f1871 = (f1868 + 51) % 128;
            i = eeVar.hashCode();
        } else {
            i = 0;
        }
        int i3 = i * 31;
        String str = this.f1873;
        if (str != null) {
            int i4 = f1871 + 119;
            f1868 = i4 % 128;
            if (i4 % 2 != 0) {
                i2 = str.hashCode();
            } else {
                str.hashCode();
                throw null;
            }
        } else {
            f1871 = (f1868 + Sdk$SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE) % 128;
        }
        return i3 + i2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f1872.toString());
        sb.append(m2871((ViewConfiguration.getScrollBarSize() >> 8) + 1, View.MeasureSpec.makeMeasureSpec(0, 0), (char) KeyEvent.normalizeMetaState(0)).intern());
        sb.append(this.f1873);
        String obj = sb.toString();
        int i = f1871 + 105;
        f1868 = i % 128;
        if (i % 2 != 0) {
            return obj;
        }
        throw null;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final du m2872(dr drVar, cp cpVar) {
        int i = f1868 + 39;
        f1871 = i % 128;
        if (i % 2 == 0) {
            Object r4 = this.f1872.m2890(drVar, cpVar).m2839();
            if (r4 instanceof cp) {
                return new du(((cp) r4).m2298(this.f1873));
            }
            try {
                du duVar = new du(r4.getClass().getDeclaredField(this.f1873).get(r4));
                int i2 = f1868 + 67;
                f1871 = i2 % 128;
                if (i2 % 2 == 0) {
                    return duVar;
                }
                throw null;
            } catch (Exception unused) {
                return new du((Object) null);
            }
        } else {
            boolean z = this.f1872.m2890(drVar, cpVar).m2839() instanceof cp;
            throw null;
        }
    }
}
