package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;

public final class ed extends eb {

    /* renamed from: ﺙ  reason: contains not printable characters */
    private static int f1886 = 0;

    /* renamed from: ﻏ  reason: contains not printable characters */
    private static int f1887 = 1;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static char f1888 = '\u0000';

    /* renamed from: ｋ  reason: contains not printable characters */
    private static long f1889 = 0;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static int f1890 = -1891578488;

    /* renamed from: ﻐ  reason: contains not printable characters */
    private ee[] f1891;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private ee f1892;

    public ed(ee eeVar, String str, List<ee> list, List<ee> list2, dm dmVar) {
        super(str, list2, dmVar);
        this.f1892 = eeVar;
        if (list != null) {
            ee[] eeVarArr = new ee[list.size()];
            this.f1891 = eeVarArr;
            list.toArray(eeVarArr);
        }
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    private String m2882() {
        if (this.f1891 != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(m2883(View.MeasureSpec.getMode(0) - 112945020, (char) (22203 - AndroidCharacter.getMirror('0')), "萟䒘诹", "ⴉ", "\u0000\u0000\u0000\u0000").intern());
            sb.append(ee.m2887(this.f1891));
            String OooOOOo = C5436HISPj7KHQ7.OooOOOo(sb, m2883((SystemClock.currentThreadTimeMillis() > -1 ? 1 : (SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1)) - 682783218, (char) (20749 - (ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1))), "ྏ䶎೗ꙑ", "ਞ", "\u0000\u0000\u0000\u0000"));
            f1887 = (f1886 + 31) % 128;
            return OooOOOo;
        }
        f1886 = (f1887 + 49) % 128;
        return "";
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v1, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v5, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v5, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v6, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v4, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v7, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v5, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v6, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﾒ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m2883(int r7, char r8, java.lang.String r9, java.lang.String r10, java.lang.String r11) {
        /*
            if (r11 == 0) goto L_0x0006
            char[] r11 = r11.toCharArray()
        L_0x0006:
            char[] r11 = (char[]) r11
            if (r10 == 0) goto L_0x000e
            char[] r10 = r10.toCharArray()
        L_0x000e:
            char[] r10 = (char[]) r10
            if (r9 == 0) goto L_0x0016
            char[] r9 = r9.toCharArray()
        L_0x0016:
            char[] r9 = (char[]) r9
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.j.f2591
            monitor-enter(r0)
            java.lang.Object r9 = r9.clone()     // Catch:{ all -> 0x007c }
            char[] r9 = (char[]) r9     // Catch:{ all -> 0x007c }
            java.lang.Object r11 = r11.clone()     // Catch:{ all -> 0x007c }
            char[] r11 = (char[]) r11     // Catch:{ all -> 0x007c }
            r1 = 0
            char r2 = r9[r1]     // Catch:{ all -> 0x007c }
            r8 = r8 ^ r2
            char r8 = (char) r8     // Catch:{ all -> 0x007c }
            r9[r1] = r8     // Catch:{ all -> 0x007c }
            r8 = 2
            char r2 = r11[r8]     // Catch:{ all -> 0x007c }
            char r7 = (char) r7     // Catch:{ all -> 0x007c }
            int r2 = r2 + r7
            char r7 = (char) r2     // Catch:{ all -> 0x007c }
            r11[r8] = r7     // Catch:{ all -> 0x007c }
            int r7 = r10.length     // Catch:{ all -> 0x007c }
            char[] r8 = new char[r7]     // Catch:{ all -> 0x007c }
            com.ironsource.adqualitysdk.sdk.i.j.f2589 = r1     // Catch:{ all -> 0x007c }
        L_0x003b:
            int r1 = com.ironsource.adqualitysdk.sdk.i.j.f2589     // Catch:{ all -> 0x007c }
            if (r1 >= r7) goto L_0x007e
            int r2 = r1 + 2
            int r2 = r2 % 4
            int r3 = r1 + 3
            int r3 = r3 % 4
            int r1 = r1 % 4
            char r1 = r9[r1]     // Catch:{ all -> 0x007c }
            int r1 = r1 * 32718
            char r2 = r11[r2]     // Catch:{ all -> 0x007c }
            int r1 = r1 + r2
            r4 = 65535(0xffff, float:9.1834E-41)
            int r1 = r1 % r4
            char r1 = (char) r1     // Catch:{ all -> 0x007c }
            com.ironsource.adqualitysdk.sdk.i.j.f2590 = r1     // Catch:{ all -> 0x007c }
            char r5 = r9[r3]     // Catch:{ all -> 0x007c }
            int r5 = r5 * 32718
            int r5 = r5 + r2
            int r5 = r5 / r4
            char r2 = (char) r5     // Catch:{ all -> 0x007c }
            r11[r3] = r2     // Catch:{ all -> 0x007c }
            r9[r3] = r1     // Catch:{ all -> 0x007c }
            int r2 = com.ironsource.adqualitysdk.sdk.i.j.f2589     // Catch:{ all -> 0x007c }
            char r3 = r10[r2]     // Catch:{ all -> 0x007c }
            r1 = r1 ^ r3
            long r3 = (long) r1     // Catch:{ all -> 0x007c }
            long r5 = f1889     // Catch:{ all -> 0x007c }
            long r3 = r3 ^ r5
            int r1 = f1890     // Catch:{ all -> 0x007c }
            long r5 = (long) r1     // Catch:{ all -> 0x007c }
            long r3 = r3 ^ r5
            char r1 = f1888     // Catch:{ all -> 0x007c }
            long r5 = (long) r1     // Catch:{ all -> 0x007c }
            long r3 = r3 ^ r5
            int r1 = (int) r3     // Catch:{ all -> 0x007c }
            char r1 = (char) r1     // Catch:{ all -> 0x007c }
            r8[r2] = r1     // Catch:{ all -> 0x007c }
            int r2 = r2 + 1
            com.ironsource.adqualitysdk.sdk.i.j.f2589 = r2     // Catch:{ all -> 0x007c }
            goto L_0x003b
        L_0x007c:
            r7 = move-exception
            goto L_0x0085
        L_0x007e:
            java.lang.String r7 = new java.lang.String     // Catch:{ all -> 0x007c }
            r7.<init>(r8)     // Catch:{ all -> 0x007c }
            monitor-exit(r0)     // Catch:{ all -> 0x007c }
            return r7
        L_0x0085:
            monitor-exit(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ed.m2883(int, char, java.lang.String, java.lang.String, java.lang.String):java.lang.String");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            f1887 = (f1886 + 77) % 128;
            return true;
        } else if (obj == null || ed.class != obj.getClass() || !super.equals(obj)) {
            return false;
        } else {
            ed edVar = (ed) obj;
            ee eeVar = this.f1892;
            if (eeVar == null ? edVar.f1892 != null : !eeVar.equals(edVar.f1892)) {
                return false;
            }
            ee[] eeVarArr = this.f1891;
            if (eeVarArr == null) {
                return edVar.f1891 == null;
            }
            int i = f1887 + 17;
            f1886 = i % 128;
            int i2 = i % 2;
            ee[] eeVarArr2 = edVar.f1891;
            if (i2 == 0) {
                return eeVarArr.equals(eeVarArr2);
            }
            int i3 = 26 / 0;
            return eeVarArr.equals(eeVarArr2);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x003c, code lost:
        r2 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0015, code lost:
        if (r4.f1892 != null) goto L_0x0022;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0020, code lost:
        if (r4.f1892 != null) goto L_0x0022;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int hashCode() {
        /*
            r4 = this;
            int r0 = f1886
            int r0 = r0 + 55
            int r1 = r0 % 128
            f1887 = r1
            int r0 = r0 % 2
            r1 = 0
            if (r0 != 0) goto L_0x0018
            int r0 = super.hashCode()
            int r0 = r0 + -46
            com.ironsource.adqualitysdk.sdk.i.ee r2 = r4.f1892
            if (r2 == 0) goto L_0x003c
            goto L_0x0022
        L_0x0018:
            int r0 = super.hashCode()
            int r0 = r0 * 31
            com.ironsource.adqualitysdk.sdk.i.ee r2 = r4.f1892
            if (r2 == 0) goto L_0x003c
        L_0x0022:
            int r2 = f1887
            int r2 = r2 + 125
            int r3 = r2 % 128
            f1886 = r3
            int r2 = r2 % 2
            if (r2 != 0) goto L_0x0035
            com.ironsource.adqualitysdk.sdk.i.ee r2 = r4.f1892
            int r2 = r2.hashCode()
            goto L_0x003d
        L_0x0035:
            com.ironsource.adqualitysdk.sdk.i.ee r0 = r4.f1892
            r0.hashCode()
            r0 = 0
            throw r0
        L_0x003c:
            r2 = r1
        L_0x003d:
            int r0 = r0 + r2
            int r0 = r0 * 31
            com.ironsource.adqualitysdk.sdk.i.ee[] r2 = r4.f1891
            if (r2 == 0) goto L_0x0048
            int r1 = r2.hashCode()
        L_0x0048:
            int r0 = r0 + r1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ed.hashCode():int");
    }

    public final String toString() {
        f1887 = (f1886 + 31) % 128;
        String r0 = m2885(m2875());
        f1887 = (f1886 + 71) % 128;
        return r0;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final du m2884(dr drVar, cp cpVar) {
        Method method;
        List<Object> r0 = m2874(drVar, cpVar);
        ee eeVar = this.f1892;
        if ((eeVar instanceof el) && ((el) eeVar).m2912().equals(m2883(View.resolveSize(0, 0) + 579516372, (char) ((ViewConfiguration.getLongPressTimeout() >> 16) + 53322), "퐆誷䨢", "⻚틂慻៟垷", "\u0000\u0000\u0000\u0000").intern())) {
            return cpVar.m2301().m3259().m3260(m2876()).m2832(drVar, cpVar, r0).m2841(false);
        }
        Object r1 = this.f1892.m2890(drVar, cpVar).m2839();
        if (r1 instanceof ck) {
            return new du(((ck) r1).m2193(m2876(), r0, cpVar.m2290()));
        }
        if (r1 instanceof cl) {
            String r3 = m2876();
            cpVar.m2290();
            return new du(((cl) r1).m2194(cpVar, r3, r0, drVar));
        }
        if (r1 instanceof cp) {
            synchronized (r1) {
                try {
                    cp cpVar2 = (cp) r1;
                    dt r5 = cpVar2.m2298(m2876());
                    if (r5 != null) {
                        du r12 = r5.m2832(cpVar2.m2289(), cpVar2, r0).m2841(false);
                        return r12;
                    }
                    String r2 = cpVar.m2291();
                    StringBuilder sb = new StringBuilder();
                    sb.append(m2883(Color.blue(0) + 270451464, (char) (ViewConfiguration.getWindowTouchSlop() >> 8), "ࢧểȐ쯐", "孱㻼參␄컕ﺴ爯ﲗ弽₅쇭㆛㧖膲譮譨༮㶠컞몛挎", "\u0000\u0000\u0000\u0000").intern());
                    sb.append(m2876());
                    cq.m2437(r2, sb.toString(), new NoSuchMethodException());
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        try {
            ee[] eeVarArr = this.f1891;
            if (eeVarArr != null) {
                method = jz.m3824(r1, m2876(), m2881(eeVarArr, drVar, cpVar));
            } else {
                method = jz.m3828(r1, m2876(), r0);
            }
            if (method != null) {
                return new du(method.invoke(r1, r0.toArray()));
            }
            r0.add(0, r1);
            de r22 = cpVar.m2288();
            String r52 = m2876();
            cpVar.m2290();
            return new du(r22.m2592(cpVar, r52, r0, drVar));
        } catch (IllegalAccessException e) {
            String r13 = cpVar.m2291();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(m2883(270451464 - TextUtils.getOffsetBefore("", 0), (char) (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), "ࢧểȐ쯐", "孱㻼參␄컕ﺴ爯ﲗ弽₅쇭㆛㧖膲譮譨༮㶠컞몛挎", "\u0000\u0000\u0000\u0000").intern());
            sb2.append(this);
            cq.m2437(r13, sb2.toString(), e);
            return null;
        } catch (IllegalArgumentException e2) {
            String r132 = cpVar.m2291();
            StringBuilder sb3 = new StringBuilder();
            sb3.append(m2883(270451464 - TextUtils.getTrimmedLength(""), (char) KeyEvent.getDeadChar(0, 0), "ࢧểȐ쯐", "孱㻼參␄컕ﺴ爯ﲗ弽₅쇭㆛㧖膲譮譨༮㶠컞몛挎", "\u0000\u0000\u0000\u0000").intern());
            sb3.append(this);
            cq.m2437(r132, sb3.toString(), e2);
            return null;
        } catch (Exception e3) {
            throw new RuntimeException(e3);
        }
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private static List<Class> m2881(ee[] eeVarArr, dr drVar, cp cpVar) {
        ArrayList arrayList = new ArrayList();
        int length = eeVarArr.length;
        int i = 0;
        while (i < length) {
            f1886 = (f1887 + 41) % 128;
            arrayList.add((Class) eeVarArr[i].m2890(drVar, cpVar).m2839());
            i++;
            f1886 = (f1887 + 111) % 128;
        }
        int i2 = f1886 + 29;
        f1887 = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 75 / 0;
        }
        return arrayList;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final String m2885(Object[] objArr) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f1892);
        sb.append(m2883(ImageFormat.getBitsPerPixel(0) + 464346693, (char) ((ViewConfiguration.getLongPressTimeout() >> 16) + 36009), "䒙굞ꤛ첌", "敳", "\u0000\u0000\u0000\u0000").intern());
        sb.append(m2876());
        sb.append(m2882());
        sb.append(m2883(Color.blue(0) - 957114864, (char) (48544 - ExpandableListView.getPackedPositionType(0)), "ဧꃆ溽", "䗴", "\u0000\u0000\u0000\u0000").intern());
        sb.append(ee.m2887(objArr));
        String OooOOOo = C5436HISPj7KHQ7.OooOOOo(sb, m2883((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 360654155, (char) ((KeyEvent.getMaxKeyCode() >> 16) + 62094), "䬶缥踕磲", "", "\u0000\u0000\u0000\u0000"));
        int i = f1886 + 103;
        f1887 = i % 128;
        if (i % 2 != 0) {
            return OooOOOo;
        }
        throw null;
    }
}
