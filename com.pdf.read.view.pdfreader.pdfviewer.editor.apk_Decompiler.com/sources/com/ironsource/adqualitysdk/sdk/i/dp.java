package com.ironsource.adqualitysdk.sdk.i;

import android.text.TextUtils;
import android.view.View;
import android.widget.ExpandableListView;
import com.ironsource.adqualitysdk.sdk.i.kc;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

public final class dp {

    /* renamed from: ﮐ  reason: contains not printable characters */
    private static int f1757 = 0;

    /* renamed from: ﱡ  reason: contains not printable characters */
    private static long f1758 = 5895669425122557311L;

    /* renamed from: ﻏ  reason: contains not printable characters */
    private static int f1759 = 1;

    /* renamed from: ﱟ  reason: contains not printable characters */
    private Map<String, dt> f1760;

    /* renamed from: ﺙ  reason: contains not printable characters */
    private Map<String, Cdo> f1761;

    /* renamed from: ﻐ  reason: contains not printable characters */
    private List<dn> f1762;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private boolean f1763;

    /* renamed from: ｋ  reason: contains not printable characters */
    private String f1764;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private List<String> f1765;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private String f1766;

    public dp(final String str, String str2, JSONObject jSONObject) {
        this.f1766 = dw.m2847(str2);
        this.f1764 = dw.m2847(jSONObject.optString(m2750("봌菫샍ƹ䚉", 16097 - ExpandableListView.getPackedPositionGroup(0)).intern()));
        this.f1763 = jSONObject.optBoolean(m2750("봞䙐䮖䳬倹喟廒成", 64333 - ExpandableListView.getPackedPositionType(0)).intern());
        this.f1765 = m2751(kc.m3867(jSONObject.optJSONArray(m2750("봒妵瑌ጐ⾦쩦", 58543 - TextUtils.indexOf("", "")).intern()), new kc.b<String>() {
            /* renamed from: ｋ  reason: contains not printable characters */
            public final /* synthetic */ Object m2763(JSONArray jSONArray, int i) {
                return dw.m2847(jSONArray.optString(i));
            }
        }));
        this.f1762 = m2751(kc.m3867(jSONObject.optJSONArray(m2750("봌ս췅鐿岓", TextUtils.lastIndexOf("", '0') + 47208).intern()), new kc.b<dn>() {
            /* renamed from: ｋ  reason: contains not printable characters */
            public final /* synthetic */ Object m2762(JSONArray jSONArray, int i) {
                return new dn(jSONArray.optJSONObject(i));
            }
        }));
        this.f1761 = m2752(kc.m3868(jSONObject.optJSONObject(m2750("봚ׄꡜ첷猧", View.MeasureSpec.makeMeasureSpec(0, 0) + 23663).intern()), new kc.c<Cdo>() {
            /* renamed from: ﻛ  reason: contains not printable characters */
            public final /* synthetic */ Object m2760(JSONObject jSONObject, String str) {
                return new Cdo(jSONObject.optJSONObject(str));
            }
        }));
        this.f1760 = m2752(kc.m3868(jSONObject.optJSONObject(m2750("봒樻ፉ㡴躾럊", TextUtils.lastIndexOf("", '0', 0) + 55074).intern()), new kc.c<dt>() {
            /* renamed from: ﻛ  reason: contains not printable characters */
            public final /* synthetic */ Object m2761(JSONObject jSONObject, String str) {
                return new dt(str, str, jSONObject.optJSONObject(str));
            }
        }));
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static <T> List<T> m2751(List<T> list) {
        if (list != null) {
            f1759 = (f1757 + 33) % 128;
            return list;
        }
        ArrayList arrayList = new ArrayList();
        int i = f1759 + 7;
        f1757 = i % 128;
        if (i % 2 != 0) {
            int i2 = 34 / 0;
        }
        return arrayList;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0010, code lost:
        if (r2 != null) goto L_0x0015;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0013, code lost:
        if (r2 != null) goto L_0x0015;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0016, code lost:
        r2 = new java.util.HashMap();
        f1757 = (f1759 + 25) % 128;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0023, code lost:
        return r2;
     */
    /* renamed from: ｋ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static <K, V> java.util.Map<K, V> m2752(java.util.Map<K, V> r2) {
        /*
            int r0 = f1757
            int r0 = r0 + 31
            int r1 = r0 % 128
            f1759 = r1
            int r0 = r0 % 2
            if (r0 != 0) goto L_0x0013
            r0 = 22
            int r0 = r0 / 0
            if (r2 == 0) goto L_0x0016
            goto L_0x0015
        L_0x0013:
            if (r2 == 0) goto L_0x0016
        L_0x0015:
            return r2
        L_0x0016:
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            int r0 = f1759
            int r0 = r0 + 25
            int r0 = r0 % 128
            f1757 = r0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.dp.m2752(java.util.Map):java.util.Map");
    }

    /* renamed from: ﱡ  reason: contains not printable characters */
    public final List<dn> m2753() {
        int i = (f1757 + 101) % 128;
        f1759 = i;
        List<dn> list = this.f1762;
        int i2 = i + 95;
        f1757 = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 94 / 0;
        }
        return list;
    }

    /* renamed from: ﺙ  reason: contains not printable characters */
    public final Map<String, Cdo> m2754() {
        int i = (f1759 + Sdk$SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE) % 128;
        f1757 = i;
        Map<String, Cdo> map = this.f1761;
        f1759 = (i + 77) % 128;
        return map;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final String m2756() {
        int i = f1757 + 101;
        int i2 = i % 128;
        f1759 = i2;
        if (i % 2 != 0) {
            String str = this.f1764;
            f1757 = (i2 + 49) % 128;
            return str;
        }
        throw null;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final Map<String, dt> m2758() {
        Map<String, dt> map;
        int i = f1759;
        int i2 = i + 117;
        f1757 = i2 % 128;
        if (i2 % 2 != 0) {
            map = this.f1760;
            int i3 = 4 / 0;
        } else {
            map = this.f1760;
        }
        f1757 = (i + 33) % 128;
        return map;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public final boolean m2759() {
        int i = (f1757 + 19) % 128;
        f1759 = i;
        boolean z = this.f1763;
        int i2 = i + 111;
        f1757 = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 9 / 0;
        }
        return z;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final List<String> m2755() {
        int i = f1759 + 111;
        f1757 = i % 128;
        if (i % 2 == 0) {
            return this.f1765;
        }
        int i2 = 58 / 0;
        return this.f1765;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v5, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v6, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﻐ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m2750(java.lang.String r6, int r7) {
        /*
            if (r6 == 0) goto L_0x0006
            char[] r6 = r6.toCharArray()
        L_0x0006:
            char[] r6 = (char[]) r6
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.g.f2077
            monitor-enter(r0)
            com.ironsource.adqualitysdk.sdk.i.g.f2078 = r7     // Catch:{ all -> 0x002d }
            int r7 = r6.length     // Catch:{ all -> 0x002d }
            char[] r7 = new char[r7]     // Catch:{ all -> 0x002d }
            r1 = 0
            com.ironsource.adqualitysdk.sdk.i.g.f2076 = r1     // Catch:{ all -> 0x002d }
        L_0x0013:
            int r1 = com.ironsource.adqualitysdk.sdk.i.g.f2076     // Catch:{ all -> 0x002d }
            int r2 = r6.length     // Catch:{ all -> 0x002d }
            if (r1 >= r2) goto L_0x002f
            char r2 = r6[r1]     // Catch:{ all -> 0x002d }
            int r3 = com.ironsource.adqualitysdk.sdk.i.g.f2078     // Catch:{ all -> 0x002d }
            int r3 = r3 * r1
            r2 = r2 ^ r3
            long r2 = (long) r2     // Catch:{ all -> 0x002d }
            long r4 = f1758     // Catch:{ all -> 0x002d }
            long r2 = r2 ^ r4
            int r2 = (int) r2     // Catch:{ all -> 0x002d }
            char r2 = (char) r2     // Catch:{ all -> 0x002d }
            r7[r1] = r2     // Catch:{ all -> 0x002d }
            int r1 = com.ironsource.adqualitysdk.sdk.i.g.f2076     // Catch:{ all -> 0x002d }
            int r1 = r1 + 1
            com.ironsource.adqualitysdk.sdk.i.g.f2076 = r1     // Catch:{ all -> 0x002d }
            goto L_0x0013
        L_0x002d:
            r6 = move-exception
            goto L_0x0036
        L_0x002f:
            java.lang.String r6 = new java.lang.String     // Catch:{ all -> 0x002d }
            r6.<init>(r7)     // Catch:{ all -> 0x002d }
            monitor-exit(r0)     // Catch:{ all -> 0x002d }
            return r6
        L_0x0036:
            monitor-exit(r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.dp.m2750(java.lang.String, int):java.lang.String");
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final String m2757() {
        String str;
        int i = f1759;
        int i2 = i + 93;
        f1757 = i2 % 128;
        if (i2 % 2 != 0) {
            str = this.f1766;
            int i3 = 78 / 0;
        } else {
            str = this.f1766;
        }
        f1757 = (i + 33) % 128;
        return str;
    }
}
