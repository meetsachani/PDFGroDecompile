package com.ironsource.adqualitysdk.sdk.i;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;

public class eb extends ee {

    /* renamed from: ﮐ  reason: contains not printable characters */
    private static int f1874 = 1;

    /* renamed from: ﱟ  reason: contains not printable characters */
    private static int f1875 = 0;

    /* renamed from: ﱡ  reason: contains not printable characters */
    private static boolean f1876 = true;

    /* renamed from: ｋ  reason: contains not printable characters */
    private static boolean f1877 = true;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static char[] f1878 = {400, 403, 395, 375, 374, 368, 339, 332, 333};

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static int f1879 = 292;

    /* renamed from: ﻐ  reason: contains not printable characters */
    private String f1880;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private ee[] f1881;

    public eb(String str, List<ee> list, dm dmVar) {
        super(dmVar);
        this.f1880 = dw.m2847(str);
        ee[] eeVarArr = new ee[list.size()];
        this.f1881 = eeVarArr;
        list.toArray(eeVarArr);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x001d, code lost:
        if (getClass() != r5.getClass()) goto L_0x004f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0028, code lost:
        if (getClass() != r5.getClass()) goto L_0x004f;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean equals(java.lang.Object r5) {
        /*
            r4 = this;
            if (r4 != r5) goto L_0x0004
            r5 = 1
            return r5
        L_0x0004:
            r0 = 0
            if (r5 == 0) goto L_0x004f
            int r1 = f1875
            int r1 = r1 + 115
            int r2 = r1 % 128
            f1874 = r2
            int r1 = r1 % 2
            if (r1 != 0) goto L_0x0020
            java.lang.Class r1 = r4.getClass()
            java.lang.Class r2 = r5.getClass()
            r3 = 6
            int r3 = r3 / r0
            if (r1 == r2) goto L_0x002b
            goto L_0x004f
        L_0x0020:
            java.lang.Class r1 = r4.getClass()
            java.lang.Class r2 = r5.getClass()
            if (r1 == r2) goto L_0x002b
            goto L_0x004f
        L_0x002b:
            com.ironsource.adqualitysdk.sdk.i.eb r5 = (com.ironsource.adqualitysdk.sdk.i.eb) r5
            java.lang.String r1 = r4.f1880
            java.lang.String r2 = r5.f1880
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L_0x0038
            return r0
        L_0x0038:
            com.ironsource.adqualitysdk.sdk.i.ee[] r0 = r4.f1881
            com.ironsource.adqualitysdk.sdk.i.ee[] r5 = r5.f1881
            boolean r5 = java.util.Arrays.equals(r0, r5)
            int r0 = f1875
            int r0 = r0 + 87
            int r1 = r0 % 128
            f1874 = r1
            int r0 = r0 % 2
            if (r0 == 0) goto L_0x004d
            return r5
        L_0x004d:
            r5 = 0
            throw r5
        L_0x004f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.eb.equals(java.lang.Object):boolean");
    }

    public int hashCode() {
        int i;
        int i2 = f1874;
        f1875 = (i2 + 85) % 128;
        String str = this.f1880;
        if (str != null) {
            f1875 = (i2 + 27) % 128;
            i = str.hashCode();
        } else {
            i = 0;
        }
        int hashCode = Arrays.hashCode(this.f1881) + (i * 31);
        int i3 = f1875 + 111;
        f1874 = i3 % 128;
        if (i3 % 2 != 0) {
            return hashCode;
        }
        throw null;
    }

    public String toString() {
        int i = f1875 + 101;
        f1874 = i % 128;
        if (i % 2 != 0) {
            String r0 = m2878(this.f1881);
            int i2 = f1875 + 19;
            f1874 = i2 % 128;
            if (i2 % 2 != 0) {
                return r0;
            }
            throw null;
        }
        m2878(this.f1881);
        throw null;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final ee[] m2875() {
        int i = (f1875 + 35) % 128;
        f1874 = i;
        ee[] eeVarArr = this.f1881;
        f1875 = (i + 103) % 128;
        return eeVarArr;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final String m2876() {
        int i = f1875;
        int i2 = i + 15;
        f1874 = i2 % 128;
        if (i2 % 2 != 0) {
            String str = this.f1880;
            f1874 = (i + 65) % 128;
            return str;
        }
        throw null;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public du m2877(dr drVar, cp cpVar) {
        f1875 = (f1874 + 61) % 128;
        List<Object> r0 = m2874(drVar, cpVar);
        if (m2876().equals(m2873((String) null, (int[]) null, ExpandableListView.getPackedPositionGroup(0) + 127, "").intern())) {
            StringBuilder sb = new StringBuilder();
            sb.append(m2873((String) null, (int[]) null, (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 127, "").intern());
            sb.append(cpVar.m2291());
            String obj = sb.toString();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(r0.get(0));
            n.m3961(obj, sb2.toString());
            du duVar = new du((Object) null);
            int i = f1875 + 5;
            f1874 = i % 128;
            if (i % 2 != 0) {
                return duVar;
            }
            throw null;
        }
        try {
            return new du(((dt) drVar.m2775(m2876())).m2832(drVar, cpVar, r0));
        } catch (Exception unused) {
            if (cpVar.m2301().m3260(m2876()) != null) {
                return cpVar.m2301().m3260(m2876()).m2832(drVar, cpVar, r0).m2841(false);
            }
            de r2 = cpVar.m2288();
            String r3 = m2876();
            cpVar.m2290();
            du duVar2 = new du(r2.m2592(cpVar, r3, r0, drVar));
            int i2 = f1875 + 5;
            f1874 = i2 % 128;
            if (i2 % 2 != 0) {
                return duVar2;
            }
            throw null;
        }
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final List<Object> m2874(dr drVar, cp cpVar) {
        ArrayList arrayList = new ArrayList();
        for (ee r4 : this.f1881) {
            f1875 = (f1874 + 79) % 128;
            arrayList.add(r4.m2890(drVar, cpVar).m2839());
        }
        int i = f1875 + 1;
        f1874 = i % 128;
        if (i % 2 != 0) {
            return arrayList;
        }
        throw null;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v9, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v8, resolved type: byte[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v10, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v11, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v9, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﻐ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m2873(java.lang.String r5, int[] r6, int r7, java.lang.String r8) {
        /*
            if (r8 == 0) goto L_0x0008
            java.lang.String r0 = "ISO-8859-1"
            byte[] r8 = r8.getBytes(r0)
        L_0x0008:
            byte[] r8 = (byte[]) r8
            if (r5 == 0) goto L_0x0010
            char[] r5 = r5.toCharArray()
        L_0x0010:
            char[] r5 = (char[]) r5
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.o.f2899
            monitor-enter(r0)
            char[] r1 = f1878     // Catch:{ all -> 0x0042 }
            int r2 = f1879     // Catch:{ all -> 0x0042 }
            boolean r3 = f1876     // Catch:{ all -> 0x0042 }
            r4 = 0
            if (r3 == 0) goto L_0x004b
            int r5 = r8.length     // Catch:{ all -> 0x0042 }
            com.ironsource.adqualitysdk.sdk.i.o.f2900 = r5     // Catch:{ all -> 0x0042 }
            char[] r5 = new char[r5]     // Catch:{ all -> 0x0042 }
            com.ironsource.adqualitysdk.sdk.i.o.f2901 = r4     // Catch:{ all -> 0x0042 }
        L_0x0025:
            int r6 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
            int r3 = com.ironsource.adqualitysdk.sdk.i.o.f2900     // Catch:{ all -> 0x0042 }
            if (r6 >= r3) goto L_0x0044
            int r6 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
            int r3 = com.ironsource.adqualitysdk.sdk.i.o.f2900     // Catch:{ all -> 0x0042 }
            int r3 = r3 + -1
            int r4 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
            int r3 = r3 - r4
            byte r3 = r8[r3]     // Catch:{ all -> 0x0042 }
            int r3 = r3 + r7
            char r3 = r1[r3]     // Catch:{ all -> 0x0042 }
            int r3 = r3 - r2
            char r3 = (char) r3     // Catch:{ all -> 0x0042 }
            r5[r6] = r3     // Catch:{ all -> 0x0042 }
            int r4 = r4 + 1
            com.ironsource.adqualitysdk.sdk.i.o.f2901 = r4     // Catch:{ all -> 0x0042 }
            goto L_0x0025
        L_0x0042:
            r5 = move-exception
            goto L_0x00a5
        L_0x0044:
            java.lang.String r6 = new java.lang.String     // Catch:{ all -> 0x0042 }
            r6.<init>(r5)     // Catch:{ all -> 0x0042 }
            monitor-exit(r0)     // Catch:{ all -> 0x0042 }
            return r6
        L_0x004b:
            boolean r8 = f1877     // Catch:{ all -> 0x0042 }
            if (r8 == 0) goto L_0x007a
            int r6 = r5.length     // Catch:{ all -> 0x0042 }
            com.ironsource.adqualitysdk.sdk.i.o.f2900 = r6     // Catch:{ all -> 0x0042 }
            char[] r6 = new char[r6]     // Catch:{ all -> 0x0042 }
            com.ironsource.adqualitysdk.sdk.i.o.f2901 = r4     // Catch:{ all -> 0x0042 }
        L_0x0056:
            int r8 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
            int r3 = com.ironsource.adqualitysdk.sdk.i.o.f2900     // Catch:{ all -> 0x0042 }
            if (r8 >= r3) goto L_0x0073
            int r8 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
            int r3 = com.ironsource.adqualitysdk.sdk.i.o.f2900     // Catch:{ all -> 0x0042 }
            int r3 = r3 + -1
            int r4 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
            int r3 = r3 - r4
            char r3 = r5[r3]     // Catch:{ all -> 0x0042 }
            int r3 = r3 - r7
            char r3 = r1[r3]     // Catch:{ all -> 0x0042 }
            int r3 = r3 - r2
            char r3 = (char) r3     // Catch:{ all -> 0x0042 }
            r6[r8] = r3     // Catch:{ all -> 0x0042 }
            int r4 = r4 + 1
            com.ironsource.adqualitysdk.sdk.i.o.f2901 = r4     // Catch:{ all -> 0x0042 }
            goto L_0x0056
        L_0x0073:
            java.lang.String r5 = new java.lang.String     // Catch:{ all -> 0x0042 }
            r5.<init>(r6)     // Catch:{ all -> 0x0042 }
            monitor-exit(r0)     // Catch:{ all -> 0x0042 }
            return r5
        L_0x007a:
            int r5 = r6.length     // Catch:{ all -> 0x0042 }
            com.ironsource.adqualitysdk.sdk.i.o.f2900 = r5     // Catch:{ all -> 0x0042 }
            char[] r5 = new char[r5]     // Catch:{ all -> 0x0042 }
            com.ironsource.adqualitysdk.sdk.i.o.f2901 = r4     // Catch:{ all -> 0x0042 }
        L_0x0081:
            int r8 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
            int r3 = com.ironsource.adqualitysdk.sdk.i.o.f2900     // Catch:{ all -> 0x0042 }
            if (r8 >= r3) goto L_0x009e
            int r8 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
            int r3 = com.ironsource.adqualitysdk.sdk.i.o.f2900     // Catch:{ all -> 0x0042 }
            int r3 = r3 + -1
            int r4 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
            int r3 = r3 - r4
            r3 = r6[r3]     // Catch:{ all -> 0x0042 }
            int r3 = r3 - r7
            char r3 = r1[r3]     // Catch:{ all -> 0x0042 }
            int r3 = r3 - r2
            char r3 = (char) r3     // Catch:{ all -> 0x0042 }
            r5[r8] = r3     // Catch:{ all -> 0x0042 }
            int r4 = r4 + 1
            com.ironsource.adqualitysdk.sdk.i.o.f2901 = r4     // Catch:{ all -> 0x0042 }
            goto L_0x0081
        L_0x009e:
            java.lang.String r6 = new java.lang.String     // Catch:{ all -> 0x0042 }
            r6.<init>(r5)     // Catch:{ all -> 0x0042 }
            monitor-exit(r0)     // Catch:{ all -> 0x0042 }
            return r6
        L_0x00a5:
            monitor-exit(r0)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.eb.m2873(java.lang.String, int[], int, java.lang.String):java.lang.String");
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public String m2878(Object[] objArr) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f1880);
        sb.append(m2873((String) null, (int[]) null, TextUtils.getOffsetBefore("", 0) + 127, "").intern());
        sb.append(ee.m2887(objArr));
        String OooOOOo = C5436HISPj7KHQ7.OooOOOo(sb, m2873((String) null, (int[]) null, View.MeasureSpec.getSize(0) + 127, ""));
        int i = f1875 + 39;
        f1874 = i % 128;
        if (i % 2 != 0) {
            return OooOOOo;
        }
        throw null;
    }
}
