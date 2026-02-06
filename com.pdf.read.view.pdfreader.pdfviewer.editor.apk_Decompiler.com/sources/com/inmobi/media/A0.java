package com.inmobi.media;

import android.os.SystemClock;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.entity.b;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.json.JSONException;
import org.json.JSONObject;

public final class A0 {
    public final Q0 a;

    /* renamed from: b  reason: collision with root package name */
    public final Q0 f4328b;
    public final Y c;
    public final String d = "A0";
    public long e;
    public C5810f5 f;
    public final C6095z0 g = new C6095z0(this);
    public final C6081y0 h = new C6081y0(this);

    public A0(Q0 q0, Q0 q02, Y y) {
        C8255OooO0o0.OooOOO0(q0, "mAdStoreListener");
        C8255OooO0o0.OooOOO0(q02, "mTelemetryListener");
        C8255OooO0o0.OooOOO0(y, "mAdPlacement");
        this.a = q0;
        this.f4328b = q02;
        this.c = y;
    }

    public final C6067x0 a(S s, Integer num) {
        U u;
        C8255OooO0o0.OooOOO0(s, "networkRequest");
        if (num != null) {
            if (SystemClock.elapsedRealtime() - this.e < ((long) (num.intValue() * 1000))) {
                throw new K(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.EARLY_REFRESH_REQUEST), 2009);
            }
        }
        Map map = s.D;
        if (map == null) {
            map = new HashMap();
        }
        s.D = map;
        this.e = SystemClock.elapsedRealtime();
        try {
            C5919m9 b2 = s.b();
            u = new U(b2);
            try {
                b2.b();
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
            u = null;
        }
        C5859i9 i9Var = u != null ? u.a.c : null;
        if (u == null) {
            a((Map) HISPj7KHQ7.OyIbF7L6XB(new Pair(IronSourceConstants.EVENTS_ERROR_CODE, (short) 2108)));
            throw new K(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), 0);
        } else if (i9Var == null) {
            this.a.g0();
            try {
                return a(new JSONObject(u.a.a()));
            } catch (JSONException e2) {
                a((Map) HISPj7KHQ7.OyIbF7L6XB(new Pair(IronSourceConstants.EVENTS_ERROR_CODE, (short) 2113)));
                C5810f5 f5Var = this.f;
                if (f5Var != null) {
                    String str = this.d;
                    C8255OooO0o0.OooOO0o(str, "TAG");
                    ((C5825g5) f5Var).a(str, "Error while parsing ad response.", e2);
                }
                throw new K(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), 0);
            }
        } else {
            a((Map) HISPj7KHQ7.OyIbF7L6XB(new Pair(IronSourceConstants.EVENTS_ERROR_CODE, i9Var.a.toString())));
            InMobiAdRequestStatus inMobiAdRequestStatus = u.f4426b;
            if (inMobiAdRequestStatus == null) {
                return null;
            }
            throw new K(inMobiAdRequestStatus, 0);
        }
    }

    public static String a() {
        String b2 = Kb.b();
        if (b2 == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        LinkedHashMap linkedHashMap = K2.a;
        jSONObject.put("root", I2.a("root", b2, (J2) null).getLastUpdateTimeStamp());
        jSONObject.put(b.JSON_KEY_ADS, I2.a(b.JSON_KEY_ADS, b2, (J2) null).getLastUpdateTimeStamp());
        jSONObject.put("telemetry", I2.a("telemetry", b2, (J2) null).getLastUpdateTimeStamp());
        jSONObject.put("crashReporting", I2.a("crashReporting", b2, (J2) null).getLastUpdateTimeStamp());
        jSONObject.put("signals", I2.a("signals", b2, (J2) null).getLastUpdateTimeStamp());
        return jSONObject.toString();
    }

    /* JADX WARNING: Removed duplicated region for block: B:126:0x02b3  */
    /* JADX WARNING: Removed duplicated region for block: B:131:0x02c7 A[Catch:{ JSONException -> 0x02f0 }] */
    /* JADX WARNING: Removed duplicated region for block: B:132:0x02c8 A[Catch:{ JSONException -> 0x02f0 }] */
    /* JADX WARNING: Removed duplicated region for block: B:150:0x031d A[Catch:{ JSONException -> 0x032a }] */
    /* JADX WARNING: Removed duplicated region for block: B:155:0x033d A[Catch:{ JSONException -> 0x032a }] */
    /* JADX WARNING: Removed duplicated region for block: B:174:0x03bb A[Catch:{ JSONException -> 0x03b8 }] */
    /* JADX WARNING: Removed duplicated region for block: B:187:0x0440  */
    /* JADX WARNING: Removed duplicated region for block: B:189:0x044e  */
    /* JADX WARNING: Removed duplicated region for block: B:194:0x048e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.inmobi.media.C6067x0 a(org.json.JSONObject r25) {
        /*
            r24 = this;
            r1 = r24
            r2 = r25
            java.lang.String r3 = "logEnabled"
            java.lang.String r4 = "networkType"
            java.lang.String r5 = "adType"
            java.lang.String r6 = "requestId"
            java.lang.String r7 = "errorCode"
            java.lang.String r8 = "adSets"
            java.lang.String r9 = "TAG"
            java.lang.String r0 = "response - "
            r10 = 0
            com.inmobi.media.f5 r11 = r1.f     // Catch:{ JSONException -> 0x0030 }
            if (r11 == 0) goto L_0x0039
            java.lang.String r12 = r1.d     // Catch:{ JSONException -> 0x0030 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r12, r9)     // Catch:{ JSONException -> 0x0030 }
            java.lang.StringBuilder r13 = new java.lang.StringBuilder     // Catch:{ JSONException -> 0x0030 }
            r13.<init>(r0)     // Catch:{ JSONException -> 0x0030 }
            r13.append(r2)     // Catch:{ JSONException -> 0x0030 }
            java.lang.String r0 = r13.toString()     // Catch:{ JSONException -> 0x0030 }
            com.inmobi.media.g5 r11 = (com.inmobi.media.C5825g5) r11     // Catch:{ JSONException -> 0x0030 }
            r11.c(r12, r0)     // Catch:{ JSONException -> 0x0030 }
            goto L_0x0039
        L_0x0030:
            r0 = move-exception
            r17 = r4
            r16 = r5
        L_0x0035:
            r18 = r7
            goto L_0x02af
        L_0x0039:
            org.json.JSONArray r0 = r2.getJSONArray(r8)     // Catch:{ JSONException -> 0x0030 }
            java.lang.String r11 = "getJSONArray(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r11)     // Catch:{ JSONException -> 0x0030 }
            boolean r0 = com.inmobi.media.C6083y2.a((org.json.JSONArray) r0)     // Catch:{ JSONException -> 0x0030 }
            if (r0 == 0) goto L_0x0050
            r17 = r4
            r16 = r5
        L_0x004c:
            r18 = r7
            goto L_0x02bf
        L_0x0050:
            org.json.JSONArray r0 = r2.getJSONArray(r8)     // Catch:{ JSONException -> 0x0030 }
            org.json.JSONObject r0 = r0.getJSONObject(r10)     // Catch:{ JSONException -> 0x0030 }
            com.inmobi.media.f5 r11 = r1.f     // Catch:{ JSONException -> 0x0030 }
            java.lang.String r12 = "optString(...)"
            if (r11 == 0) goto L_0x006c
            java.lang.String r13 = "requestID"
            java.lang.String r14 = r2.optString(r6)     // Catch:{ JSONException -> 0x0030 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r14, r12)     // Catch:{ JSONException -> 0x0030 }
            com.inmobi.media.g5 r11 = (com.inmobi.media.C5825g5) r11     // Catch:{ JSONException -> 0x0030 }
            r11.e(r13, r14)     // Catch:{ JSONException -> 0x0030 }
        L_0x006c:
            com.inmobi.media.f5 r11 = r1.f     // Catch:{ JSONException -> 0x0030 }
            if (r11 == 0) goto L_0x0080
            java.lang.String r13 = "placementID"
            java.lang.String r14 = "placementId"
            java.lang.String r14 = r2.optString(r14)     // Catch:{ JSONException -> 0x0030 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r14, r12)     // Catch:{ JSONException -> 0x0030 }
            com.inmobi.media.g5 r11 = (com.inmobi.media.C5825g5) r11     // Catch:{ JSONException -> 0x0030 }
            r11.e(r13, r14)     // Catch:{ JSONException -> 0x0030 }
        L_0x0080:
            com.inmobi.media.f5 r11 = r1.f     // Catch:{ JSONException -> 0x0030 }
            if (r11 == 0) goto L_0x0093
            com.inmobi.media.Y r13 = r1.c     // Catch:{ JSONException -> 0x0030 }
            java.lang.String r13 = r13.b()     // Catch:{ JSONException -> 0x0030 }
            java.lang.String r13 = java.lang.String.valueOf(r13)     // Catch:{ JSONException -> 0x0030 }
            com.inmobi.media.g5 r11 = (com.inmobi.media.C5825g5) r11     // Catch:{ JSONException -> 0x0030 }
            r11.e(r5, r13)     // Catch:{ JSONException -> 0x0030 }
        L_0x0093:
            com.inmobi.media.f5 r11 = r1.f     // Catch:{ JSONException -> 0x0030 }
            if (r11 == 0) goto L_0x00a8
            java.lang.String r13 = "placementType"
            com.inmobi.media.Y r14 = r1.c     // Catch:{ JSONException -> 0x0030 }
            java.lang.String r14 = r14.m()     // Catch:{ JSONException -> 0x0030 }
            java.lang.String r14 = java.lang.String.valueOf(r14)     // Catch:{ JSONException -> 0x0030 }
            com.inmobi.media.g5 r11 = (com.inmobi.media.C5825g5) r11     // Catch:{ JSONException -> 0x0030 }
            r11.e(r13, r14)     // Catch:{ JSONException -> 0x0030 }
        L_0x00a8:
            com.inmobi.media.f5 r11 = r1.f     // Catch:{ JSONException -> 0x0030 }
            if (r11 == 0) goto L_0x00b9
            java.lang.String r13 = "bundleID"
            java.lang.String r14 = com.inmobi.media.C5761c1.a     // Catch:{ JSONException -> 0x0030 }
            java.lang.String r14 = java.lang.String.valueOf(r14)     // Catch:{ JSONException -> 0x0030 }
            com.inmobi.media.g5 r11 = (com.inmobi.media.C5825g5) r11     // Catch:{ JSONException -> 0x0030 }
            r11.e(r13, r14)     // Catch:{ JSONException -> 0x0030 }
        L_0x00b9:
            com.inmobi.media.f5 r11 = r1.f     // Catch:{ JSONException -> 0x0030 }
            if (r11 == 0) goto L_0x00d0
            java.lang.String r13 = "deviceOSVersion"
            com.inmobi.media.E3 r14 = com.inmobi.media.E3.a     // Catch:{ JSONException -> 0x0030 }
            kotlin.Pair r14 = r14.c()     // Catch:{ JSONException -> 0x0030 }
            java.lang.Object r14 = r14.getSecond()     // Catch:{ JSONException -> 0x0030 }
            java.lang.String r14 = (java.lang.String) r14     // Catch:{ JSONException -> 0x0030 }
            com.inmobi.media.g5 r11 = (com.inmobi.media.C5825g5) r11     // Catch:{ JSONException -> 0x0030 }
            r11.e(r13, r14)     // Catch:{ JSONException -> 0x0030 }
        L_0x00d0:
            com.inmobi.media.f5 r11 = r1.f     // Catch:{ JSONException -> 0x0030 }
            if (r11 == 0) goto L_0x00dd
            java.lang.String r13 = com.inmobi.media.E3.q()     // Catch:{ JSONException -> 0x0030 }
            com.inmobi.media.g5 r11 = (com.inmobi.media.C5825g5) r11     // Catch:{ JSONException -> 0x0030 }
            r11.e(r4, r13)     // Catch:{ JSONException -> 0x0030 }
        L_0x00dd:
            com.inmobi.media.f5 r11 = r1.f     // Catch:{ JSONException -> 0x0030 }
            if (r11 == 0) goto L_0x00ef
            java.lang.String r13 = "deviceModel"
            java.lang.String r14 = android.os.Build.MODEL     // Catch:{ JSONException -> 0x0030 }
            java.lang.String r15 = "MODEL"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r14, r15)     // Catch:{ JSONException -> 0x0030 }
            com.inmobi.media.g5 r11 = (com.inmobi.media.C5825g5) r11     // Catch:{ JSONException -> 0x0030 }
            r11.e(r13, r14)     // Catch:{ JSONException -> 0x0030 }
        L_0x00ef:
            com.inmobi.media.f5 r11 = r1.f     // Catch:{ JSONException -> 0x0030 }
            if (r11 == 0) goto L_0x0102
            java.lang.String r13 = "publisherID"
            java.lang.String r14 = com.inmobi.media.Kb.b()     // Catch:{ JSONException -> 0x0030 }
            java.lang.String r14 = java.lang.String.valueOf(r14)     // Catch:{ JSONException -> 0x0030 }
            com.inmobi.media.g5 r11 = (com.inmobi.media.C5825g5) r11     // Catch:{ JSONException -> 0x0030 }
            r11.e(r13, r14)     // Catch:{ JSONException -> 0x0030 }
        L_0x0102:
            com.inmobi.media.f5 r11 = r1.f     // Catch:{ JSONException -> 0x0030 }
            java.lang.String r13 = "isPod"
            if (r11 == 0) goto L_0x0117
            java.lang.String r14 = "sdkAdPod"
            boolean r15 = r0.optBoolean(r13)     // Catch:{ JSONException -> 0x0030 }
            java.lang.String r15 = java.lang.String.valueOf(r15)     // Catch:{ JSONException -> 0x0030 }
            com.inmobi.media.g5 r11 = (com.inmobi.media.C5825g5) r11     // Catch:{ JSONException -> 0x0030 }
            r11.e(r14, r15)     // Catch:{ JSONException -> 0x0030 }
        L_0x0117:
            com.inmobi.media.f5 r11 = r1.f     // Catch:{ JSONException -> 0x0030 }
            if (r11 == 0) goto L_0x0124
            java.lang.String r14 = "sdkVersion"
            java.lang.String r15 = "10.8.3"
            com.inmobi.media.g5 r11 = (com.inmobi.media.C5825g5) r11     // Catch:{ JSONException -> 0x0030 }
            r11.e(r14, r15)     // Catch:{ JSONException -> 0x0030 }
        L_0x0124:
            com.inmobi.media.f5 r11 = r1.f     // Catch:{ JSONException -> 0x0030 }
            if (r11 == 0) goto L_0x0137
            java.lang.String r14 = "tpName"
            java.lang.String r15 = com.inmobi.media.Lb.d()     // Catch:{ JSONException -> 0x0030 }
            java.lang.String r15 = java.lang.String.valueOf(r15)     // Catch:{ JSONException -> 0x0030 }
            com.inmobi.media.g5 r11 = (com.inmobi.media.C5825g5) r11     // Catch:{ JSONException -> 0x0030 }
            r11.e(r14, r15)     // Catch:{ JSONException -> 0x0030 }
        L_0x0137:
            com.inmobi.media.f5 r11 = r1.f     // Catch:{ JSONException -> 0x0030 }
            if (r11 == 0) goto L_0x014a
            java.lang.String r14 = "tpVersion"
            java.lang.String r15 = com.inmobi.media.Lb.f()     // Catch:{ JSONException -> 0x0030 }
            java.lang.String r15 = java.lang.String.valueOf(r15)     // Catch:{ JSONException -> 0x0030 }
            com.inmobi.media.g5 r11 = (com.inmobi.media.C5825g5) r11     // Catch:{ JSONException -> 0x0030 }
            r11.e(r14, r15)     // Catch:{ JSONException -> 0x0030 }
        L_0x014a:
            com.inmobi.media.f5 r11 = r1.f     // Catch:{ JSONException -> 0x0030 }
            if (r11 == 0) goto L_0x0157
            java.lang.String r14 = "source"
            java.lang.String r15 = "sdk_android"
            com.inmobi.media.g5 r11 = (com.inmobi.media.C5825g5) r11     // Catch:{ JSONException -> 0x0030 }
            r11.e(r14, r15)     // Catch:{ JSONException -> 0x0030 }
        L_0x0157:
            com.inmobi.media.f5 r11 = r1.f     // Catch:{ JSONException -> 0x0030 }
            if (r11 == 0) goto L_0x0166
            java.lang.String r14 = "mkVersion"
            java.lang.String r15 = com.inmobi.media.Lb.a()     // Catch:{ JSONException -> 0x0030 }
            com.inmobi.media.g5 r11 = (com.inmobi.media.C5825g5) r11     // Catch:{ JSONException -> 0x0030 }
            r11.e(r14, r15)     // Catch:{ JSONException -> 0x0030 }
        L_0x0166:
            com.inmobi.media.f5 r11 = r1.f     // Catch:{ JSONException -> 0x0030 }
            if (r11 == 0) goto L_0x0179
            java.lang.String r14 = "isServerSideLogging"
            boolean r15 = r0.optBoolean(r3, r10)     // Catch:{ JSONException -> 0x0030 }
            java.lang.String r15 = java.lang.String.valueOf(r15)     // Catch:{ JSONException -> 0x0030 }
            com.inmobi.media.g5 r11 = (com.inmobi.media.C5825g5) r11     // Catch:{ JSONException -> 0x0030 }
            r11.e(r14, r15)     // Catch:{ JSONException -> 0x0030 }
        L_0x0179:
            com.inmobi.media.f5 r11 = r1.f     // Catch:{ JSONException -> 0x0030 }
            if (r11 == 0) goto L_0x018f
            java.lang.String r14 = "transactionID"
            java.lang.String r15 = "transactionId"
            java.lang.String r10 = "Not Set"
            java.lang.String r10 = r0.optString(r15, r10)     // Catch:{ JSONException -> 0x0030 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r10, r12)     // Catch:{ JSONException -> 0x0030 }
            com.inmobi.media.g5 r11 = (com.inmobi.media.C5825g5) r11     // Catch:{ JSONException -> 0x0030 }
            r11.e(r14, r10)     // Catch:{ JSONException -> 0x0030 }
        L_0x018f:
            com.inmobi.media.f5 r10 = r1.f     // Catch:{ JSONException -> 0x0030 }
            if (r10 == 0) goto L_0x019e
            java.lang.String r11 = "webViewUserAgent"
            java.lang.String r14 = com.inmobi.media.Kb.k()     // Catch:{ JSONException -> 0x0030 }
            com.inmobi.media.g5 r10 = (com.inmobi.media.C5825g5) r10     // Catch:{ JSONException -> 0x0030 }
            r10.e(r11, r14)     // Catch:{ JSONException -> 0x0030 }
        L_0x019e:
            java.lang.String r10 = a()     // Catch:{ JSONException -> 0x0030 }
            if (r10 == 0) goto L_0x01af
            com.inmobi.media.f5 r11 = r1.f     // Catch:{ JSONException -> 0x0030 }
            if (r11 == 0) goto L_0x01af
            java.lang.String r14 = "configData"
            com.inmobi.media.g5 r11 = (com.inmobi.media.C5825g5) r11     // Catch:{ JSONException -> 0x0030 }
            r11.e(r14, r10)     // Catch:{ JSONException -> 0x0030 }
        L_0x01af:
            boolean r10 = r0.optBoolean(r13)     // Catch:{ JSONException -> 0x0030 }
            java.lang.String r11 = "no ads. cannot update vitals"
            java.lang.String r13 = "impressionID"
            java.lang.String r14 = "creativeID"
            java.lang.String r15 = "impressionId"
            r16 = r5
            java.lang.String r5 = "creativeId"
            r17 = r4
            java.lang.String r4 = "ads"
            if (r10 == 0) goto L_0x0251
            java.util.ArrayList r10 = new java.util.ArrayList     // Catch:{ JSONException -> 0x020a }
            r10.<init>()     // Catch:{ JSONException -> 0x020a }
            java.util.ArrayList r12 = new java.util.ArrayList     // Catch:{ JSONException -> 0x020a }
            r12.<init>()     // Catch:{ JSONException -> 0x020a }
            boolean r18 = r0.has(r4)     // Catch:{ JSONException -> 0x020a }
            if (r18 == 0) goto L_0x0241
            org.json.JSONArray r18 = r0.getJSONArray(r4)     // Catch:{ JSONException -> 0x020a }
            if (r18 == 0) goto L_0x0241
            boolean r18 = com.inmobi.media.C6083y2.a((org.json.JSONArray) r18)     // Catch:{ JSONException -> 0x020a }
            if (r18 == 0) goto L_0x01e2
            goto L_0x0241
        L_0x01e2:
            org.json.JSONArray r0 = r0.getJSONArray(r4)     // Catch:{ JSONException -> 0x020a }
            int r4 = r0.length()     // Catch:{ JSONException -> 0x020a }
            r11 = 0
        L_0x01eb:
            if (r11 >= r4) goto L_0x020d
            r18 = r4
            org.json.JSONObject r4 = r0.getJSONObject(r11)     // Catch:{ JSONException -> 0x020a }
            java.lang.String r4 = r4.optString(r5)     // Catch:{ JSONException -> 0x020a }
            r10.add(r11, r4)     // Catch:{ JSONException -> 0x020a }
            org.json.JSONObject r4 = r0.getJSONObject(r11)     // Catch:{ JSONException -> 0x020a }
            java.lang.String r4 = r4.optString(r15)     // Catch:{ JSONException -> 0x020a }
            r12.add(r11, r4)     // Catch:{ JSONException -> 0x020a }
            int r11 = r11 + 1
            r4 = r18
            goto L_0x01eb
        L_0x020a:
            r0 = move-exception
            goto L_0x0035
        L_0x020d:
            com.inmobi.media.f5 r0 = r1.f     // Catch:{ JSONException -> 0x020a }
            if (r0 == 0) goto L_0x0226
            java.lang.String r19 = " , "
            r23 = 62
            r20 = 0
            r21 = 0
            r22 = 0
            r18 = r10
            java.lang.String r4 = oOOO0O0O.oO0oO0.OooOO0.o0000O0O(r18, r19, r20, r21, r22, r23)     // Catch:{ JSONException -> 0x020a }
            com.inmobi.media.g5 r0 = (com.inmobi.media.C5825g5) r0     // Catch:{ JSONException -> 0x020a }
            r0.e(r14, r4)     // Catch:{ JSONException -> 0x020a }
        L_0x0226:
            com.inmobi.media.f5 r0 = r1.f     // Catch:{ JSONException -> 0x020a }
            if (r0 == 0) goto L_0x004c
            java.lang.String r19 = " , "
            r23 = 62
            r20 = 0
            r21 = 0
            r22 = 0
            r18 = r12
            java.lang.String r4 = oOOO0O0O.oO0oO0.OooOO0.o0000O0O(r18, r19, r20, r21, r22, r23)     // Catch:{ JSONException -> 0x020a }
            com.inmobi.media.g5 r0 = (com.inmobi.media.C5825g5) r0     // Catch:{ JSONException -> 0x020a }
            r0.e(r13, r4)     // Catch:{ JSONException -> 0x020a }
            goto L_0x004c
        L_0x0241:
            com.inmobi.media.f5 r0 = r1.f     // Catch:{ JSONException -> 0x020a }
            if (r0 == 0) goto L_0x004c
            java.lang.String r4 = r1.d     // Catch:{ JSONException -> 0x020a }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r4, r9)     // Catch:{ JSONException -> 0x020a }
            com.inmobi.media.g5 r0 = (com.inmobi.media.C5825g5) r0     // Catch:{ JSONException -> 0x020a }
            r0.b(r4, r11)     // Catch:{ JSONException -> 0x020a }
            goto L_0x004c
        L_0x0251:
            boolean r10 = r0.has(r4)     // Catch:{ JSONException -> 0x020a }
            if (r10 == 0) goto L_0x029e
            org.json.JSONArray r10 = r0.getJSONArray(r4)     // Catch:{ JSONException -> 0x020a }
            if (r10 == 0) goto L_0x029e
            boolean r10 = com.inmobi.media.C6083y2.a((org.json.JSONArray) r10)     // Catch:{ JSONException -> 0x020a }
            if (r10 == 0) goto L_0x0264
            goto L_0x029e
        L_0x0264:
            com.inmobi.media.f5 r10 = r1.f     // Catch:{ JSONException -> 0x020a }
            if (r10 == 0) goto L_0x0282
            org.json.JSONArray r11 = r0.getJSONArray(r4)     // Catch:{ JSONException -> 0x020a }
            r18 = r7
            r7 = 0
            org.json.JSONObject r11 = r11.getJSONObject(r7)     // Catch:{ JSONException -> 0x0280 }
            java.lang.String r5 = r11.optString(r5)     // Catch:{ JSONException -> 0x0280 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r5, r12)     // Catch:{ JSONException -> 0x0280 }
            com.inmobi.media.g5 r10 = (com.inmobi.media.C5825g5) r10     // Catch:{ JSONException -> 0x0280 }
            r10.e(r14, r5)     // Catch:{ JSONException -> 0x0280 }
            goto L_0x0284
        L_0x0280:
            r0 = move-exception
            goto L_0x02af
        L_0x0282:
            r18 = r7
        L_0x0284:
            com.inmobi.media.f5 r5 = r1.f     // Catch:{ JSONException -> 0x0280 }
            if (r5 == 0) goto L_0x02bf
            org.json.JSONArray r0 = r0.getJSONArray(r4)     // Catch:{ JSONException -> 0x0280 }
            r4 = 0
            org.json.JSONObject r0 = r0.getJSONObject(r4)     // Catch:{ JSONException -> 0x0280 }
            java.lang.String r0 = r0.optString(r15)     // Catch:{ JSONException -> 0x0280 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r12)     // Catch:{ JSONException -> 0x0280 }
            com.inmobi.media.g5 r5 = (com.inmobi.media.C5825g5) r5     // Catch:{ JSONException -> 0x0280 }
            r5.e(r13, r0)     // Catch:{ JSONException -> 0x0280 }
            goto L_0x02bf
        L_0x029e:
            r18 = r7
            com.inmobi.media.f5 r0 = r1.f     // Catch:{ JSONException -> 0x0280 }
            if (r0 == 0) goto L_0x02bf
            java.lang.String r4 = r1.d     // Catch:{ JSONException -> 0x0280 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r4, r9)     // Catch:{ JSONException -> 0x0280 }
            com.inmobi.media.g5 r0 = (com.inmobi.media.C5825g5) r0     // Catch:{ JSONException -> 0x0280 }
            r0.b(r4, r11)     // Catch:{ JSONException -> 0x0280 }
            goto L_0x02bf
        L_0x02af:
            com.inmobi.media.f5 r4 = r1.f
            if (r4 == 0) goto L_0x02bf
            java.lang.String r5 = r1.d
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r5, r9)
            com.inmobi.media.g5 r4 = (com.inmobi.media.C5825g5) r4
            java.lang.String r7 = "error while update vitals"
            r4.a(r5, r7, r0)
        L_0x02bf:
            java.lang.String r0 = "server side logger lever - "
            org.json.JSONArray r4 = r2.optJSONArray(r8)     // Catch:{ JSONException -> 0x02f0 }
            if (r4 != 0) goto L_0x02c8
            goto L_0x0316
        L_0x02c8:
            org.json.JSONArray r4 = r2.getJSONArray(r8)     // Catch:{ JSONException -> 0x02f0 }
            r5 = 0
            org.json.JSONObject r4 = r4.getJSONObject(r5)     // Catch:{ JSONException -> 0x02f0 }
            boolean r3 = r4.optBoolean(r3, r5)     // Catch:{ JSONException -> 0x02f0 }
            com.inmobi.media.f5 r4 = r1.f     // Catch:{ JSONException -> 0x02f0 }
            if (r4 == 0) goto L_0x02f2
            java.lang.String r5 = r1.d     // Catch:{ JSONException -> 0x02f0 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r5, r9)     // Catch:{ JSONException -> 0x02f0 }
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ JSONException -> 0x02f0 }
            r7.<init>(r0)     // Catch:{ JSONException -> 0x02f0 }
            r7.append(r3)     // Catch:{ JSONException -> 0x02f0 }
            java.lang.String r0 = r7.toString()     // Catch:{ JSONException -> 0x02f0 }
            com.inmobi.media.g5 r4 = (com.inmobi.media.C5825g5) r4     // Catch:{ JSONException -> 0x02f0 }
            r4.a(r5, r0)     // Catch:{ JSONException -> 0x02f0 }
            goto L_0x02f2
        L_0x02f0:
            r0 = move-exception
            goto L_0x02fc
        L_0x02f2:
            com.inmobi.media.f5 r0 = r1.f     // Catch:{ JSONException -> 0x02f0 }
            if (r0 == 0) goto L_0x0316
            com.inmobi.media.g5 r0 = (com.inmobi.media.C5825g5) r0     // Catch:{ JSONException -> 0x02f0 }
            r0.a(r3)     // Catch:{ JSONException -> 0x02f0 }
            goto L_0x0316
        L_0x02fc:
            com.inmobi.media.f5 r3 = r1.f
            if (r3 == 0) goto L_0x030c
            java.lang.String r4 = r1.d
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r4, r9)
            com.inmobi.media.g5 r3 = (com.inmobi.media.C5825g5) r3
            java.lang.String r5 = "error while setting server-side logging lever"
            r3.a(r4, r5, r0)
        L_0x030c:
            com.inmobi.media.f5 r0 = r1.f
            if (r0 == 0) goto L_0x0316
            com.inmobi.media.g5 r0 = (com.inmobi.media.C5825g5) r0
            r3 = 0
            r0.a(r3)
        L_0x0316:
            java.lang.String r0 = "Ad response received but no ad available:"
            r3 = 0
            com.inmobi.media.f5 r4 = r1.f     // Catch:{ JSONException -> 0x032a }
            if (r4 == 0) goto L_0x032f
            java.lang.String r5 = r1.d     // Catch:{ JSONException -> 0x032a }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r5, r9)     // Catch:{ JSONException -> 0x032a }
            java.lang.String r7 = "parseAdResponse called"
            com.inmobi.media.g5 r4 = (com.inmobi.media.C5825g5) r4     // Catch:{ JSONException -> 0x032a }
            r4.c(r5, r7)     // Catch:{ JSONException -> 0x032a }
            goto L_0x032f
        L_0x032a:
            r0 = move-exception
            r5 = r18
            goto L_0x043c
        L_0x032f:
            org.json.JSONArray r4 = r2.getJSONArray(r8)     // Catch:{ JSONException -> 0x032a }
            java.lang.String r14 = r2.getString(r6)     // Catch:{ JSONException -> 0x032a }
            int r5 = r4.length()     // Catch:{ JSONException -> 0x032a }
            if (r5 == 0) goto L_0x03bb
            com.inmobi.media.f5 r0 = r1.f     // Catch:{ JSONException -> 0x032a }
            if (r0 == 0) goto L_0x034d
            java.lang.String r5 = r1.d     // Catch:{ JSONException -> 0x032a }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r5, r9)     // Catch:{ JSONException -> 0x032a }
            java.lang.String r6 = "parseAdResponse responses available"
            com.inmobi.media.g5 r0 = (com.inmobi.media.C5825g5) r0     // Catch:{ JSONException -> 0x032a }
            r0.a(r5, r6)     // Catch:{ JSONException -> 0x032a }
        L_0x034d:
            com.inmobi.media.Y r0 = r1.c     // Catch:{ JSONException -> 0x032a }
            java.lang.String r0 = r0.b()     // Catch:{ JSONException -> 0x032a }
            if (r0 == 0) goto L_0x037a
            com.inmobi.media.w0 r0 = com.inmobi.media.C6067x0.Companion     // Catch:{ JSONException -> 0x032a }
            r5 = 0
            org.json.JSONObject r10 = r4.getJSONObject(r5)     // Catch:{ JSONException -> 0x032a }
            java.lang.String r4 = "getJSONObject(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r10, r4)     // Catch:{ JSONException -> 0x032a }
            com.inmobi.media.Y r4 = r1.c     // Catch:{ JSONException -> 0x032a }
            long r11 = r4.l()     // Catch:{ JSONException -> 0x032a }
            com.inmobi.media.Y r4 = r1.c     // Catch:{ JSONException -> 0x032a }
            java.lang.String r13 = r4.b()     // Catch:{ JSONException -> 0x032a }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r14)     // Catch:{ JSONException -> 0x032a }
            com.inmobi.media.f5 r15 = r1.f     // Catch:{ JSONException -> 0x032a }
            r0.getClass()     // Catch:{ JSONException -> 0x032a }
            com.inmobi.media.x0 r0 = com.inmobi.media.C6053w0.a(r10, r11, r13, r14, r15)     // Catch:{ JSONException -> 0x032a }
            goto L_0x037b
        L_0x037a:
            r0 = r3
        L_0x037b:
            if (r0 == 0) goto L_0x0382
            r3 = r0
            r5 = r18
            goto L_0x044c
        L_0x0382:
            com.inmobi.media.f5 r0 = r1.f     // Catch:{ JSONException -> 0x032a }
            if (r0 == 0) goto L_0x0392
            java.lang.String r4 = r1.d     // Catch:{ JSONException -> 0x032a }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r4, r9)     // Catch:{ JSONException -> 0x032a }
            java.lang.String r5 = "adSet is null"
            com.inmobi.media.g5 r0 = (com.inmobi.media.C5825g5) r0     // Catch:{ JSONException -> 0x032a }
            r0.b(r4, r5)     // Catch:{ JSONException -> 0x032a }
        L_0x0392:
            r0 = 2114(0x842, float:2.962E-42)
            java.lang.Short r0 = java.lang.Short.valueOf(r0)     // Catch:{ JSONException -> 0x032a }
            kotlin.Pair r4 = new kotlin.Pair     // Catch:{ JSONException -> 0x032a }
            r5 = r18
            r4.<init>(r5, r0)     // Catch:{ JSONException -> 0x03b8 }
            kotlin.Pair[] r0 = new kotlin.Pair[]{r4}     // Catch:{ JSONException -> 0x03b8 }
            java.util.LinkedHashMap r0 = kotlin.collections.HISPj7KHQ7.OyIbF7L6XB(r0)     // Catch:{ JSONException -> 0x03b8 }
            r1.a((java.util.Map) r0)     // Catch:{ JSONException -> 0x03b8 }
            com.inmobi.media.K r0 = new com.inmobi.media.K     // Catch:{ JSONException -> 0x03b8 }
            com.inmobi.ads.InMobiAdRequestStatus r4 = new com.inmobi.ads.InMobiAdRequestStatus     // Catch:{ JSONException -> 0x03b8 }
            com.inmobi.ads.InMobiAdRequestStatus$StatusCode r6 = com.inmobi.ads.InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR     // Catch:{ JSONException -> 0x03b8 }
            r4.<init>(r6)     // Catch:{ JSONException -> 0x03b8 }
            r6 = 0
            r0.<init>(r4, r6)     // Catch:{ JSONException -> 0x03b8 }
            throw r0     // Catch:{ JSONException -> 0x03b8 }
        L_0x03b8:
            r0 = move-exception
            goto L_0x043c
        L_0x03bb:
            r5 = r18
            com.inmobi.media.f5 r4 = r1.f     // Catch:{ JSONException -> 0x03b8 }
            if (r4 == 0) goto L_0x03d7
            java.lang.String r6 = r1.d     // Catch:{ JSONException -> 0x03b8 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r6, r9)     // Catch:{ JSONException -> 0x03b8 }
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ JSONException -> 0x03b8 }
            r7.<init>(r0)     // Catch:{ JSONException -> 0x03b8 }
            r7.append(r2)     // Catch:{ JSONException -> 0x03b8 }
            java.lang.String r0 = r7.toString()     // Catch:{ JSONException -> 0x03b8 }
            com.inmobi.media.g5 r4 = (com.inmobi.media.C5825g5) r4     // Catch:{ JSONException -> 0x03b8 }
            r4.b(r6, r0)     // Catch:{ JSONException -> 0x03b8 }
        L_0x03d7:
            java.lang.String r0 = "latency"
            long r6 = android.os.SystemClock.elapsedRealtime()     // Catch:{ JSONException -> 0x03b8 }
            long r10 = r1.e     // Catch:{ JSONException -> 0x03b8 }
            long r6 = r6 - r10
            java.lang.Long r4 = java.lang.Long.valueOf(r6)     // Catch:{ JSONException -> 0x03b8 }
            kotlin.Pair r6 = new kotlin.Pair     // Catch:{ JSONException -> 0x03b8 }
            r6.<init>(r0, r4)     // Catch:{ JSONException -> 0x03b8 }
            java.lang.String r0 = com.inmobi.media.E3.q()     // Catch:{ JSONException -> 0x03b8 }
            kotlin.Pair r4 = new kotlin.Pair     // Catch:{ JSONException -> 0x03b8 }
            r7 = r17
            r4.<init>(r7, r0)     // Catch:{ JSONException -> 0x03b8 }
            java.lang.String r0 = "plId"
            com.inmobi.media.Y r7 = r1.c     // Catch:{ JSONException -> 0x03b8 }
            long r7 = r7.l()     // Catch:{ JSONException -> 0x03b8 }
            java.lang.Long r7 = java.lang.Long.valueOf(r7)     // Catch:{ JSONException -> 0x03b8 }
            kotlin.Pair r8 = new kotlin.Pair     // Catch:{ JSONException -> 0x03b8 }
            r8.<init>(r0, r7)     // Catch:{ JSONException -> 0x03b8 }
            kotlin.Pair[] r0 = new kotlin.Pair[]{r6, r4, r8}     // Catch:{ JSONException -> 0x03b8 }
            java.util.LinkedHashMap r0 = kotlin.collections.HISPj7KHQ7.OyIbF7L6XB(r0)     // Catch:{ JSONException -> 0x03b8 }
            com.inmobi.media.Y r4 = r1.c     // Catch:{ JSONException -> 0x03b8 }
            java.lang.String r4 = r4.m()     // Catch:{ JSONException -> 0x03b8 }
            if (r4 == 0) goto L_0x041a
            java.lang.String r6 = "plType"
            r0.put(r6, r4)     // Catch:{ JSONException -> 0x03b8 }
        L_0x041a:
            com.inmobi.media.Y r4 = r1.c     // Catch:{ JSONException -> 0x03b8 }
            java.lang.String r4 = r4.b()     // Catch:{ JSONException -> 0x03b8 }
            if (r4 == 0) goto L_0x0427
            r6 = r16
            r0.put(r6, r4)     // Catch:{ JSONException -> 0x03b8 }
        L_0x0427:
            com.inmobi.media.Q0 r4 = r1.f4328b     // Catch:{ JSONException -> 0x03b8 }
            java.lang.String r6 = "ServerNoFill"
            r4.b((java.lang.String) r6, (java.util.Map<java.lang.String, java.lang.Object>) r0)     // Catch:{ JSONException -> 0x03b8 }
            com.inmobi.media.K r0 = new com.inmobi.media.K     // Catch:{ JSONException -> 0x03b8 }
            com.inmobi.ads.InMobiAdRequestStatus r4 = new com.inmobi.ads.InMobiAdRequestStatus     // Catch:{ JSONException -> 0x03b8 }
            com.inmobi.ads.InMobiAdRequestStatus$StatusCode r6 = com.inmobi.ads.InMobiAdRequestStatus.StatusCode.NO_FILL     // Catch:{ JSONException -> 0x03b8 }
            r4.<init>(r6)     // Catch:{ JSONException -> 0x03b8 }
            r6 = 0
            r0.<init>(r4, r6)     // Catch:{ JSONException -> 0x03b8 }
            throw r0     // Catch:{ JSONException -> 0x03b8 }
        L_0x043c:
            com.inmobi.media.f5 r4 = r1.f
            if (r4 == 0) goto L_0x044c
            java.lang.String r6 = r1.d
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r6, r9)
            com.inmobi.media.g5 r4 = (com.inmobi.media.C5825g5) r4
            java.lang.String r7 = "Error while parsing ad response."
            r4.a(r6, r7, r0)
        L_0x044c:
            if (r3 != 0) goto L_0x048e
            com.inmobi.media.f5 r0 = r1.f
            if (r0 == 0) goto L_0x046a
            java.lang.String r3 = r1.d
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r3, r9)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r6 = "Could not parse ad response:"
            r4.<init>(r6)
            r4.append(r2)
            java.lang.String r2 = r4.toString()
            com.inmobi.media.g5 r0 = (com.inmobi.media.C5825g5) r0
            r0.b(r3, r2)
        L_0x046a:
            r0 = 2115(0x843, float:2.964E-42)
            java.lang.Short r0 = java.lang.Short.valueOf(r0)
            kotlin.Pair r2 = new kotlin.Pair
            r2.<init>(r5, r0)
            kotlin.Pair[] r0 = new kotlin.Pair[]{r2}
            java.util.LinkedHashMap r0 = kotlin.collections.HISPj7KHQ7.OyIbF7L6XB(r0)
            r1.a((java.util.Map) r0)
            com.inmobi.media.K r0 = new com.inmobi.media.K
            com.inmobi.ads.InMobiAdRequestStatus r2 = new com.inmobi.ads.InMobiAdRequestStatus
            com.inmobi.ads.InMobiAdRequestStatus$StatusCode r3 = com.inmobi.ads.InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR
            r2.<init>(r3)
            r3 = 0
            r0.<init>(r2, r3)
            throw r0
        L_0x048e:
            boolean r0 = r3.m()
            if (r0 == 0) goto L_0x04ea
            com.inmobi.media.h r0 = r3.p()
            if (r0 != 0) goto L_0x04c9
            r0 = 2116(0x844, float:2.965E-42)
            java.lang.Short r0 = java.lang.Short.valueOf(r0)
            kotlin.Pair r2 = new kotlin.Pair
            r2.<init>(r5, r0)
            kotlin.Pair[] r0 = new kotlin.Pair[]{r2}
            java.util.LinkedHashMap r0 = kotlin.collections.HISPj7KHQ7.OyIbF7L6XB(r0)
            java.lang.Boolean r2 = r3.o()
            if (r2 == 0) goto L_0x04b8
            java.lang.String r3 = "isRewarded"
            r0.put(r3, r2)
        L_0x04b8:
            r1.a((java.util.Map) r0)
            com.inmobi.media.K r0 = new com.inmobi.media.K
            com.inmobi.ads.InMobiAdRequestStatus r2 = new com.inmobi.ads.InMobiAdRequestStatus
            com.inmobi.ads.InMobiAdRequestStatus$StatusCode r3 = com.inmobi.ads.InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR
            r2.<init>(r3)
            r3 = 0
            r0.<init>(r2, r3)
            throw r0
        L_0x04c9:
            java.lang.Boolean r0 = r3.o()
            r1.a((java.lang.Boolean) r0)
            com.inmobi.media.f5 r0 = r1.f
            if (r0 == 0) goto L_0x04e0
            java.lang.String r2 = r1.d
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, r9)
            com.inmobi.media.g5 r0 = (com.inmobi.media.C5825g5) r0
            java.lang.String r4 = "==== CHECKPOINT REACHED - PARSING COMPLETE ===="
            r0.a(r2, r4)
        L_0x04e0:
            com.inmobi.media.f5 r0 = r1.f
            if (r0 == 0) goto L_0x04f1
            com.inmobi.media.g5 r0 = (com.inmobi.media.C5825g5) r0
            r0.b()
            goto L_0x04f1
        L_0x04ea:
            java.lang.Boolean r0 = r3.o()
            r1.a((java.lang.Boolean) r0)
        L_0x04f1:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.A0.a(org.json.JSONObject):com.inmobi.media.x0");
    }

    public final void a(Boolean bool) {
        LinkedHashMap OyIbF7L6XB = HISPj7KHQ7.OyIbF7L6XB(new Pair("latency", Long.valueOf(SystemClock.elapsedRealtime() - this.e)), new Pair("networkType", E3.q()), new Pair("plId", Long.valueOf(this.c.l())));
        String m = this.c.m();
        if (m != null) {
            OyIbF7L6XB.put("plType", m);
        }
        if (bool != null) {
            OyIbF7L6XB.put("isRewarded", bool);
        }
        String b2 = this.c.b();
        if (b2 != null) {
            OyIbF7L6XB.put("adType", b2);
        }
        this.f4328b.b("ServerFill", (Map<String, Object>) OyIbF7L6XB);
    }

    public final void a(Map map) {
        C8255OooO0o0.OooOOO0(map, "payload");
        map.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - this.e));
        String b2 = this.c.b();
        if (b2 != null) {
            map.put("adType", b2);
        }
        map.put("networkType", E3.q());
        map.put("plId", Long.valueOf(this.c.l()));
        String m = this.c.m();
        if (m != null) {
            map.put("plType", m);
        }
        this.f4328b.b("ServerError", (Map<String, Object>) map);
    }
}
