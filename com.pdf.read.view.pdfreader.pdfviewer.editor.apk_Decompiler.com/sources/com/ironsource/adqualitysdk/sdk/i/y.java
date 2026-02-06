package com.ironsource.adqualitysdk.sdk.i;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

public final class y {

    /* renamed from: ﱡ  reason: contains not printable characters */
    private static int f3083 = 1;

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static long f3084 = -1199201337393076760L;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static int f3085;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private Map<String, aa> f3086 = new HashMap();

    /* renamed from: ｋ  reason: contains not printable characters */
    private Map<String, z> f3087 = new HashMap();

    /* renamed from: ﾇ  reason: contains not printable characters */
    private Map<String, v> f3088 = new HashMap();

    /* renamed from: ﻐ  reason: contains not printable characters */
    public static /* synthetic */ Map m4232(y yVar) {
        int i = f3085;
        f3083 = (i + 55) % 128;
        Map<String, aa> map = yVar.f3086;
        int i2 = i + 93;
        f3083 = i2 % 128;
        if (i2 % 2 != 0) {
            return map;
        }
        throw null;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public static /* synthetic */ Map m4233(y yVar) {
        int i = f3085;
        int i2 = i + 119;
        f3083 = i2 % 128;
        int i3 = i2 % 2;
        Map<String, v> map = yVar.f3088;
        if (i3 != 0) {
            f3083 = (i + 5) % 128;
            return map;
        }
        throw null;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public static /* synthetic */ Map m4236(y yVar) {
        int i = f3085 + 43;
        f3083 = i % 128;
        int i2 = i % 2;
        Map<String, z> map = yVar.f3087;
        if (i2 != 0) {
            return map;
        }
        throw null;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public static /* synthetic */ String m4237(JSONObject jSONObject) {
        int i = f3083 + 95;
        f3085 = i % 128;
        if (i % 2 == 0) {
            return m4235(jSONObject);
        }
        m4235(jSONObject);
        throw null;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final void m4240(final JSONObject jSONObject, final u uVar) {
        s.m4070(new it() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final void m4245() {
                String r0 = y.m4237(jSONObject);
                aa aaVar = (aa) y.m4232(y.this).get(r0);
                if (aaVar == null) {
                    aaVar = new aa(jSONObject);
                    y.m4232(y.this).put(r0, aaVar);
                } else {
                    aaVar.m283(jSONObject);
                }
                aaVar.m4219(uVar);
            }
        });
        f3083 = (f3085 + 111) % 128;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final void m4238() {
        s.m4070(new it() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final void m4249() {
                ArrayList arrayList = new ArrayList(y.m4233(y.this).values());
                y.m4233(y.this).clear();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    ((v) it2.next()).m4131();
                }
            }
        });
        int i = f3083 + 107;
        f3085 = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final void m4239() {
        s.m4070(new it() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final void m4247() {
                ArrayList arrayList = new ArrayList(y.m4232(y.this).values());
                y.m4232(y.this).clear();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    ((aa) it2.next()).m278();
                }
            }
        });
        int i = f3085 + Sdk$SDKError.Reason.TPAT_ERROR_VALUE;
        f3083 = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final void m4242(final JSONObject jSONObject, final t tVar, final is isVar) {
        s.m4070(new it() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final void m4246() {
                String r0 = y.m4237(jSONObject);
                z zVar = (z) y.m4236(y.this).get(r0);
                if (zVar == null) {
                    zVar = new z(jSONObject, isVar);
                    y.m4236(y.this).put(r0, zVar);
                } else {
                    zVar.m4268(jSONObject, isVar);
                }
                zVar.m4219(tVar);
            }
        });
        int i = f3083 + 19;
        f3085 = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public final void m4243(JSONObject jSONObject, l lVar, jf jfVar, iq iqVar) {
        final JSONObject jSONObject2 = jSONObject;
        final iq iqVar2 = iqVar;
        final l lVar2 = lVar;
        final jf jfVar2 = jfVar;
        s.m4070(new it() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final void m4248() {
                String r0 = y.m4237(jSONObject2);
                v vVar = (v) y.m4233(y.this).get(r0);
                if (vVar == null) {
                    vVar = new v(jSONObject2, iqVar2);
                    y.m4233(y.this).put(r0, vVar);
                } else {
                    vVar.m4185(iqVar2);
                    vVar.m4144(jSONObject2);
                }
                vVar.m4219(lVar2);
                vVar.m4137((jh) jfVar2);
            }
        });
        int i = f3085 + 81;
        f3083 = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v5, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v6, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ｋ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m4234(java.lang.String r6, int r7) {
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
            long r4 = f3084     // Catch:{ all -> 0x002d }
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
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.y.m4234(java.lang.String, int):java.lang.String");
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final void m4241() {
        s.m4070(new it() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final void m4250() {
                ArrayList arrayList = new ArrayList(y.m4236(y.this).values());
                y.m4236(y.this).clear();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    ((z) it2.next()).m4270();
                }
            }
        });
        f3083 = (f3085 + 93) % 128;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public final void m4244(JSONObject jSONObject, t tVar) {
        int i = f3085 + 57;
        f3083 = i % 128;
        int i2 = i % 2;
        m4242(jSONObject, tVar, (is) null);
        if (i2 == 0) {
            throw null;
        }
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static String m4235(JSONObject jSONObject) {
        StringBuilder sb = new StringBuilder();
        sb.append(jSONObject.optString(m4234("▁좁ﾒ醓蒹ꮣ庭䶹炸柀૮㧙Ⳋ", 60679 - TextUtils.getTrimmedLength("")).intern()));
        sb.append(m4234("◆", 32490 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1))).intern());
        sb.append(jSONObject.optString(m4234("▉﮷駟뼺嵰犦ჼ㘜푄诨꤀佁浲", 56891 - View.resolveSize(0, 0)).intern()));
        sb.append(jSONObject.optString(m4234("▞?횷쥈쏟얕ﰧ鰺雑", (ViewConfiguration.getJumpTapTimeout() >> 16) + 63901).intern()));
        sb.append(jSONObject.optString(m4234("▉캽襉뉪ꚍ䯓簁愢ੱ㺽⏅퓸藍", 60209 - View.resolveSizeAndState(0, 0, 0)).intern()));
        String obj = sb.toString();
        int i = f3085 + 47;
        f3083 = i % 128;
        if (i % 2 != 0) {
            return obj;
        }
        throw null;
    }
}
