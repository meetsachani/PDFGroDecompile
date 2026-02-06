package com.inmobi.media;

import com.inmobi.ads.core.Trackers;
import com.inmobi.ads.core.TrackingInfo;
import com.mbridge.msdk.foundation.entity.b;

/* renamed from: com.inmobi.media.w0  reason: case insensitive filesystem */
public final class C6053w0 {
    public static U5 a() {
        Class<C5834h> cls = C5834h.class;
        U5 a = new U5().a(new C6036ub(b.JSON_KEY_ADS, C6067x0.class), (C6022tb) new C6045v6(new C5983r0(), cls));
        C6036ub ubVar = new C6036ub("trackingInfo", cls);
        Class<TrackingInfo> cls2 = TrackingInfo.class;
        U5 a2 = a.a(ubVar, (C6022tb) new C6045v6(new C5997s0(), cls2));
        C6036ub ubVar2 = new C6036ub("trackers", cls2);
        Class<Trackers> cls3 = Trackers.class;
        Class<String> cls4 = String.class;
        return a2.a(ubVar2, (C6022tb) new C6045v6(new C6011t0(), cls3)).a(new C6036ub("url", cls3), (C6022tb) new C6045v6(new C6025u0(), cls4)).a(new C6036ub("imExts", cls3), (C6022tb) new C6045v6(new C6039v0(), cls4));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:28:0x00ba, code lost:
        if (r22 == null) goto L_0x00de;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:?, code lost:
        r0 = com.inmobi.media.C6067x0.TAG;
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, "access$getTAG$cp(...)");
        ((com.inmobi.media.C5825g5) r22).a(r0, "inflating ad at index - " + r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x00dc, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x00de, code lost:
        r1 = r10.getJSONObject(r15);
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, "getJSONObject(...)");
        com.inmobi.media.J.a(r16, r1, r20, r8, r22);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x00f2, code lost:
        if (r22 != null) goto L_0x00f4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:?, code lost:
        r1 = com.inmobi.media.C6067x0.TAG;
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, "access$getTAG$cp(...)");
        ((com.inmobi.media.C5825g5) r22).a(r1, "Error inflating ad", r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x0104, code lost:
        r1 = com.inmobi.media.C6058w5.a;
        com.inmobi.media.C6058w5.d.a(new com.inmobi.media.C5777d2(r0));
        r0 = r16;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.inmobi.media.C6067x0 a(org.json.JSONObject r17, long r18, java.lang.String r20, java.lang.String r21, com.inmobi.media.C5810f5 r22) {
        /*
            r0 = r17
            r1 = r21
            java.lang.String r6 = "access$getTAG$cp(...)"
            java.lang.String r2 = "adContent"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r0, r2)
            java.lang.String r2 = "requestId"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r2)
            r7 = 0
            java.lang.String r2 = "expiry"
            r3 = -1
            long r8 = r0.optLong(r2, r3)     // Catch:{ JSONException -> 0x0047 }
            r10 = 0
            int r2 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r2 > 0) goto L_0x0021
        L_0x001f:
            r8 = r3
            goto L_0x0028
        L_0x0021:
            java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.SECONDS     // Catch:{ JSONException -> 0x0047 }
            long r3 = r2.toMillis(r8)     // Catch:{ JSONException -> 0x0047 }
            goto L_0x001f
        L_0x0028:
            java.lang.String r2 = "ads"
            org.json.JSONArray r10 = r0.getJSONArray(r2)     // Catch:{ JSONException -> 0x0047 }
            int r2 = r10.length()     // Catch:{ JSONException -> 0x0047 }
            if (r2 != 0) goto L_0x004b
            if (r22 == 0) goto L_0x004a
            java.lang.String r0 = com.inmobi.media.C6067x0.TAG     // Catch:{ JSONException -> 0x0047 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r6)     // Catch:{ JSONException -> 0x0047 }
            java.lang.String r1 = "no ads"
            r2 = r22
            com.inmobi.media.g5 r2 = (com.inmobi.media.C5825g5) r2     // Catch:{ JSONException -> 0x0047 }
            r2.b(r0, r1)     // Catch:{ JSONException -> 0x0047 }
            goto L_0x004a
        L_0x0047:
            r0 = move-exception
            goto L_0x0161
        L_0x004a:
            return r7
        L_0x004b:
            com.inmobi.media.U5 r2 = a()     // Catch:{ JSONException -> 0x0047 }
            java.lang.Class<com.inmobi.media.x0> r3 = com.inmobi.media.C6067x0.class
            java.lang.Object r0 = r2.a((org.json.JSONObject) r0, (java.lang.Class<java.lang.Object>) r3)     // Catch:{ JSONException -> 0x0047 }
            r11 = r0
            com.inmobi.media.x0 r11 = (com.inmobi.media.C6067x0) r11     // Catch:{ JSONException -> 0x0047 }
            if (r22 == 0) goto L_0x006a
            java.lang.String r0 = com.inmobi.media.C6067x0.TAG     // Catch:{ JSONException -> 0x0047 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r6)     // Catch:{ JSONException -> 0x0047 }
            java.lang.String r2 = "adSet parsing success"
            r3 = r22
            com.inmobi.media.g5 r3 = (com.inmobi.media.C5825g5) r3     // Catch:{ JSONException -> 0x0047 }
            r3.a(r0, r2)     // Catch:{ JSONException -> 0x0047 }
        L_0x006a:
            if (r11 == 0) goto L_0x0173
            java.lang.String r0 = r11.c()     // Catch:{ JSONException -> 0x0047 }
            int r0 = r0.length()     // Catch:{ JSONException -> 0x0047 }
            if (r0 <= 0) goto L_0x0173
            r2 = r18
            r11.placementId = r2     // Catch:{ JSONException -> 0x0047 }
            r11.requestId = r1     // Catch:{ JSONException -> 0x0047 }
            r12 = r20
            r11.adType = r12     // Catch:{ JSONException -> 0x0047 }
            int r13 = r10.length()     // Catch:{ JSONException -> 0x0047 }
            r14 = 0
            r15 = r14
        L_0x0089:
            if (r15 >= r13) goto L_0x0154
            org.json.JSONObject r0 = r10.getJSONObject(r15)     // Catch:{ JSONException -> 0x0047 }
            java.util.LinkedList r1 = r11.f()     // Catch:{ JSONException -> 0x0047 }
            java.util.Iterator r1 = r1.iterator()     // Catch:{ JSONException -> 0x0047 }
            r2 = r14
        L_0x0098:
            boolean r3 = r1.hasNext()     // Catch:{ JSONException -> 0x0047 }
            if (r3 == 0) goto L_0x0119
            java.lang.Object r3 = r1.next()     // Catch:{ JSONException -> 0x0047 }
            int r4 = r2 + 1
            if (r2 < 0) goto L_0x0115
            r16 = r3
            com.inmobi.media.h r16 = (com.inmobi.media.C5834h) r16     // Catch:{ JSONException -> 0x0047 }
            java.lang.String r3 = "impressionId"
            java.lang.String r3 = r0.optString(r3)     // Catch:{ JSONException -> 0x0047 }
            java.lang.String r5 = r16.s()     // Catch:{ JSONException -> 0x0047 }
            boolean r3 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r3, r5)     // Catch:{ JSONException -> 0x0047 }
            if (r3 == 0) goto L_0x0113
            if (r22 == 0) goto L_0x00de
            java.lang.String r0 = com.inmobi.media.C6067x0.TAG     // Catch:{ Exception -> 0x00dc }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r6)     // Catch:{ Exception -> 0x00dc }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x00dc }
            r1.<init>()     // Catch:{ Exception -> 0x00dc }
            java.lang.String r3 = "inflating ad at index - "
            r1.append(r3)     // Catch:{ Exception -> 0x00dc }
            r1.append(r2)     // Catch:{ Exception -> 0x00dc }
            java.lang.String r1 = r1.toString()     // Catch:{ Exception -> 0x00dc }
            r2 = r22
            com.inmobi.media.g5 r2 = (com.inmobi.media.C5825g5) r2     // Catch:{ Exception -> 0x00dc }
            r2.a(r0, r1)     // Catch:{ Exception -> 0x00dc }
            goto L_0x00de
        L_0x00dc:
            r0 = move-exception
            goto L_0x00f2
        L_0x00de:
            org.json.JSONObject r1 = r10.getJSONObject(r15)     // Catch:{ Exception -> 0x00dc }
            java.lang.String r0 = "getJSONObject(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r0)     // Catch:{ Exception -> 0x00dc }
            r0 = r16
            r2 = r20
            r3 = r8
            r5 = r22
            com.inmobi.media.J.a(r0, r1, r2, r3, r5)     // Catch:{ Exception -> 0x00dc }
            goto L_0x0119
        L_0x00f2:
            if (r22 == 0) goto L_0x0104
            java.lang.String r1 = com.inmobi.media.C6067x0.TAG     // Catch:{ JSONException -> 0x0047 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r6)     // Catch:{ JSONException -> 0x0047 }
            java.lang.String r2 = "Error inflating ad"
            r3 = r22
            com.inmobi.media.g5 r3 = (com.inmobi.media.C5825g5) r3     // Catch:{ JSONException -> 0x0047 }
            r3.a(r1, r2, r0)     // Catch:{ JSONException -> 0x0047 }
        L_0x0104:
            com.inmobi.media.w5 r1 = com.inmobi.media.C6058w5.a     // Catch:{ JSONException -> 0x0047 }
            com.inmobi.media.d2 r1 = new com.inmobi.media.d2     // Catch:{ JSONException -> 0x0047 }
            r1.<init>(r0)     // Catch:{ JSONException -> 0x0047 }
            com.inmobi.media.g6 r0 = com.inmobi.media.C6058w5.d     // Catch:{ JSONException -> 0x0047 }
            r0.a((com.inmobi.media.C5777d2) r1)     // Catch:{ JSONException -> 0x0047 }
            r0 = r16
            goto L_0x011a
        L_0x0113:
            r2 = r4
            goto L_0x0098
        L_0x0115:
            oOOO0O0O.oO0oO0.OooOO0O.o00oO0O()     // Catch:{ JSONException -> 0x0047 }
            throw r7     // Catch:{ JSONException -> 0x0047 }
        L_0x0119:
            r0 = r7
        L_0x011a:
            if (r0 == 0) goto L_0x0150
            if (r22 == 0) goto L_0x0145
            java.lang.String r1 = com.inmobi.media.C6067x0.TAG     // Catch:{ JSONException -> 0x0047 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r6)     // Catch:{ JSONException -> 0x0047 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ JSONException -> 0x0047 }
            r2.<init>()     // Catch:{ JSONException -> 0x0047 }
            java.lang.String r3 = "removing invalid ad  at index - "
            r2.append(r3)     // Catch:{ JSONException -> 0x0047 }
            java.util.LinkedList r3 = r11.f()     // Catch:{ JSONException -> 0x0047 }
            int r3 = oOOO0O0O.oO0oO0.OooOO0.o0000oo(r0, r3)     // Catch:{ JSONException -> 0x0047 }
            r2.append(r3)     // Catch:{ JSONException -> 0x0047 }
            java.lang.String r2 = r2.toString()     // Catch:{ JSONException -> 0x0047 }
            r3 = r22
            com.inmobi.media.g5 r3 = (com.inmobi.media.C5825g5) r3     // Catch:{ JSONException -> 0x0047 }
            r3.b(r1, r2)     // Catch:{ JSONException -> 0x0047 }
        L_0x0145:
            java.util.LinkedList r1 = r11.f()     // Catch:{ JSONException -> 0x0047 }
            java.util.Collection r1 = oOOO0O0O.oO0oOO0O.C8259OooOO0O.OyIbF7L6XB(r1)     // Catch:{ JSONException -> 0x0047 }
            r1.remove(r0)     // Catch:{ JSONException -> 0x0047 }
        L_0x0150:
            int r15 = r15 + 1
            goto L_0x0089
        L_0x0154:
            java.util.LinkedList r0 = r11.f()     // Catch:{ JSONException -> 0x0047 }
            boolean r0 = r0.isEmpty()     // Catch:{ JSONException -> 0x0047 }
            if (r0 == 0) goto L_0x015f
            goto L_0x0173
        L_0x015f:
            r7 = r11
            goto L_0x0173
        L_0x0161:
            if (r22 == 0) goto L_0x0173
            java.lang.String r1 = com.inmobi.media.C6067x0.TAG
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r6)
            r2 = r22
            com.inmobi.media.g5 r2 = (com.inmobi.media.C5825g5) r2
            java.lang.String r3 = "Exception while inflating AdSet"
            r2.a(r1, r3, r0)
        L_0x0173:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C6053w0.a(org.json.JSONObject, long, java.lang.String, java.lang.String, com.inmobi.media.f5):com.inmobi.media.x0");
    }
}
