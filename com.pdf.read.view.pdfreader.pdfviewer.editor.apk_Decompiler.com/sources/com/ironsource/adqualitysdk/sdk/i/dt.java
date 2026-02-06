package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.ironsource.adqualitysdk.sdk.i.kc;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

public class dt {

    /* renamed from: ﱟ  reason: contains not printable characters */
    private static boolean f1817 = true;

    /* renamed from: ﱡ  reason: contains not printable characters */
    private static int f1818 = 0;

    /* renamed from: ﺙ  reason: contains not printable characters */
    private static boolean f1819 = true;

    /* renamed from: ﻏ  reason: contains not printable characters */
    private static int f1820 = 1;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static char[] f1821 = {377, 394, 383, 395, 378, 391, 380, 401, 349, 312, 392, 385, 390, 389, 381, 396, 384, 357, 397, 388, 400, 379, 398};

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static int f1822 = 280;

    /* renamed from: ﻐ  reason: contains not printable characters */
    private String[] f1823;

    /* renamed from: ｋ  reason: contains not printable characters */
    private String f1824;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private fq f1825;

    public dt(String str, String str2, JSONObject jSONObject) {
        this.f1824 = dw.m2847(str2);
        List r1 = kc.m3867(jSONObject.optJSONArray(m2830((String) null, (int[]) null, Color.alpha(0) + 127, "").intern()), new kc.b<String>() {
            /* renamed from: ｋ  reason: contains not printable characters */
            public final /* synthetic */ Object m2834(JSONArray jSONArray, int i) {
                return dw.m2847(jSONArray.optString(i));
            }
        });
        String[] strArr = new String[r1.size()];
        this.f1823 = strArr;
        r1.toArray(strArr);
        try {
            this.f1825 = new ds(str, str2).m2820(dq.m2765(str, str2, jSONObject.optString(m2830((String) null, (int[]) null, 128 - (SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1)), "").intern())));
        } catch (Throwable th) {
            StringBuilder sb = new StringBuilder();
            sb.append(m2830((String) null, (int[]) null, View.MeasureSpec.getMode(0) + 127, "").intern());
            sb.append(this.f1824);
            cq.m2437(str, sb.toString(), th);
        }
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
    private static java.lang.String m2830(java.lang.String r5, int[] r6, int r7, java.lang.String r8) {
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
            char[] r1 = f1821     // Catch:{ all -> 0x0042 }
            int r2 = f1822     // Catch:{ all -> 0x0042 }
            boolean r3 = f1819     // Catch:{ all -> 0x0042 }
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
            boolean r8 = f1817     // Catch:{ all -> 0x0042 }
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
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.dt.m2830(java.lang.String, int[], int, java.lang.String):java.lang.String");
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private Map<String, Object> m2831(cp cpVar, List<Object> list, List<String> list2) {
        if (list.size() != list2.size()) {
            String r6 = cpVar.m2291();
            StringBuilder sb = new StringBuilder();
            sb.append(this.f1824);
            sb.append(m2830((String) null, (int[]) null, KeyEvent.getDeadChar(0, 0) + 127, "").intern());
            sb.append(list2.size());
            sb.append(m2830((String) null, (int[]) null, 127 - View.MeasureSpec.getSize(0), "").intern());
            sb.append(list.size());
            cq.m2437(r6, sb.toString(), (Throwable) null);
            return null;
        }
        HashMap hashMap = new HashMap();
        f1818 = (f1820 + 81) % 128;
        for (int i = 0; i < list.size(); i++) {
            f1818 = (f1820 + Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE) % 128;
            hashMap.put(list2.get(i), list.get(i));
        }
        return hashMap;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public final String m2833() {
        int i = f1820;
        int i2 = i + 25;
        f1818 = i2 % 128;
        if (i2 % 2 == 0) {
            String str = this.f1824;
            f1818 = (i + 95) % 128;
            return str;
        }
        throw null;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public final du m2832(dr drVar, cp cpVar, List<Object> list) {
        dr drVar2 = new dr(m2831(cpVar, list, Arrays.asList(this.f1823)), drVar.m2774());
        fq fqVar = this.f1825;
        if (fqVar != null) {
            f1820 = (f1818 + 39) % 128;
            du r3 = fqVar.m2982(drVar2, cpVar);
            f1818 = (f1820 + 57) % 128;
            return r3;
        }
        String r32 = cpVar.m2291();
        StringBuilder sb = new StringBuilder();
        sb.append(m2830((String) null, (int[]) null, (ViewConfiguration.getLongPressTimeout() >> 16) + 127, "").intern());
        sb.append(this.f1824);
        sb.append(m2830((String) null, (int[]) null, MotionEvent.axisFromString("") + 128, "").intern());
        cq.m2437(r32, sb.toString(), (Throwable) null);
        return null;
    }
}
