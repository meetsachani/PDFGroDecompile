package com.ironsource.adqualitysdk.sdk.i;

import android.os.Process;
import android.text.TextUtils;
import android.view.KeyEvent;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;

public final class da extends cz {

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static int f1610 = 1;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static long f1611 = -5546091287408753775L;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static int f1612;

    /* renamed from: ﻐ  reason: contains not printable characters */
    public static Object m2566(cp cpVar, List<Object> list) {
        List list2;
        Class cls = (Class) cz.m2562(list, 0, Class.class);
        List arrayList = new ArrayList();
        Class cls2 = List.class;
        if (list.size() > 1) {
            f1612 = (f1610 + 75) % 128;
            arrayList = (List) cz.m2562(list, 1, cls2);
        }
        if (list.size() > 2) {
            f1612 = (f1610 + 19) % 128;
            list2 = (List) cz.m2562(list, 2, cls2);
        } else {
            list2 = null;
        }
        if (list2 != null) {
            int i = f1610 + 89;
            f1612 = i % 128;
            if (i % 2 == 0) {
                try {
                    Class[] clsArr = new Class[list2.size()];
                    list2.toArray(clsArr);
                    return jz.m3831(cls, arrayList, clsArr);
                } catch (Exception e) {
                    String r9 = cpVar.m2293().m2228();
                    StringBuilder sb = new StringBuilder();
                    sb.append(m2569("臤膡撒쐢ꝱㅭ迒䍲箱的홷⌴鴉䜉᳣ꭆ䥋ຠ뢑宧荠", 1 - ((Process.getThreadPriority(0) + 20) >> 6)).intern());
                    sb.append(cls.getName());
                    String str = "";
                    sb.append(m2569("魾魞歬䖉ꢊ끉镒싂搜祿埅ꈋ螑䣠慈", -TextUtils.lastIndexOf(str, '0')).intern());
                    sb.append(arrayList);
                    if (list2 != null) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(m2569("쒞쒾䅋芻ኲ쫺拞塥匍ó?拑섑㼭", KeyEvent.normalizeMetaState(0) + 1).intern());
                        sb2.append(list2);
                        str = sb2.toString();
                    }
                    sb.append(str);
                    cq.m2437(r9, sb.toString(), e);
                    return null;
                }
            } else {
                Class[] clsArr2 = new Class[list2.size()];
                list2.toArray(clsArr2);
                jz.m3831(cls, arrayList, clsArr2);
                throw null;
            }
        } else {
            Object r92 = jz.m3823(cls, arrayList);
            int i2 = f1610 + 53;
            f1612 = i2 % 128;
            if (i2 % 2 == 0) {
                return r92;
            }
            throw null;
        }
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public static boolean m2567(List<Object> list) {
        int i = f1610 + 65;
        f1612 = i % 128;
        Class cls = List.class;
        Class cls2 = String.class;
        Class<Object> cls3 = Object.class;
        if (i % 2 == 0 ? jz.m3828(cz.m2562(list, 0, cls3), (String) cz.m2562(list, 1, cls2), (List) cz.m2562(list, 2, cls)) != null : jz.m3828(cz.m2562(list, 1, cls3), (String) cz.m2562(list, 0, cls2), (List) cz.m2562(list, 5, cls)) != null) {
            return true;
        }
        int i2 = f1610 + 83;
        f1612 = i2 % 128;
        if (i2 % 2 == 0) {
            return false;
        }
        throw null;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public static Class m2568(List<Object> list) {
        f1612 = (f1610 + 101) % 128;
        Class<?> cls = Array.newInstance((Class) cz.m2562(list, 0, Class.class), 0).getClass();
        int i = f1610 + 7;
        f1612 = i % 128;
        if (i % 2 == 0) {
            return cls;
        }
        throw null;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public static char m2570(List<Object> list) {
        int i = f1610 + 31;
        f1612 = i % 128;
        int i2 = i % 2;
        char intValue = (char) ((Number) cz.m2562(list, 0, Number.class)).intValue();
        f1612 = (f1610 + 39) % 128;
        return intValue;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v5, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v6, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﾇ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m2569(java.lang.String r9, int r10) {
        /*
            if (r9 == 0) goto L_0x0006
            char[] r9 = r9.toCharArray()
        L_0x0006:
            char[] r9 = (char[]) r9
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.f.f1977
            monitor-enter(r0)
            long r1 = f1611     // Catch:{ all -> 0x0034 }
            char[] r9 = com.ironsource.adqualitysdk.sdk.i.f.m2954(r1, r9, r10)     // Catch:{ all -> 0x0034 }
            r10 = 4
            com.ironsource.adqualitysdk.sdk.i.f.f1976 = r10     // Catch:{ all -> 0x0034 }
        L_0x0014:
            int r1 = com.ironsource.adqualitysdk.sdk.i.f.f1976     // Catch:{ all -> 0x0034 }
            int r2 = r9.length     // Catch:{ all -> 0x0034 }
            if (r1 >= r2) goto L_0x0036
            int r2 = r1 + -4
            com.ironsource.adqualitysdk.sdk.i.f.f1975 = r2     // Catch:{ all -> 0x0034 }
            char r3 = r9[r1]     // Catch:{ all -> 0x0034 }
            int r4 = r1 % 4
            char r4 = r9[r4]     // Catch:{ all -> 0x0034 }
            r3 = r3 ^ r4
            long r3 = (long) r3     // Catch:{ all -> 0x0034 }
            long r5 = (long) r2     // Catch:{ all -> 0x0034 }
            long r7 = f1611     // Catch:{ all -> 0x0034 }
            long r5 = r5 * r7
            long r2 = r3 ^ r5
            int r2 = (int) r2     // Catch:{ all -> 0x0034 }
            char r2 = (char) r2     // Catch:{ all -> 0x0034 }
            r9[r1] = r2     // Catch:{ all -> 0x0034 }
            int r1 = r1 + 1
            com.ironsource.adqualitysdk.sdk.i.f.f1976 = r1     // Catch:{ all -> 0x0034 }
            goto L_0x0014
        L_0x0034:
            r9 = move-exception
            goto L_0x003f
        L_0x0036:
            java.lang.String r1 = new java.lang.String     // Catch:{ all -> 0x0034 }
            int r2 = r9.length     // Catch:{ all -> 0x0034 }
            int r2 = r2 - r10
            r1.<init>(r9, r10, r2)     // Catch:{ all -> 0x0034 }
            monitor-exit(r0)     // Catch:{ all -> 0x0034 }
            return r1
        L_0x003f:
            monitor-exit(r0)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.da.m2569(java.lang.String, int):java.lang.String");
    }
}
