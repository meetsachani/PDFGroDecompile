package com.mbridge.msdk.mbsignalcommon.Report;

import android.content.Context;
import android.util.Base64;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.db.f;
import com.mbridge.msdk.foundation.db.g;
import com.mbridge.msdk.foundation.db.n;
import com.mbridge.msdk.foundation.entity.m;
import com.mbridge.msdk.foundation.same.report.metrics.d;
import com.mbridge.msdk.foundation.tools.o0;
import org.json.JSONException;
import org.json.JSONObject;

public class a {
    private static final String c = "a";
    int a = 0;

    /* renamed from: b  reason: collision with root package name */
    int f5736b = 1;

    /* renamed from: com.mbridge.msdk.mbsignalcommon.Report.a$a  reason: collision with other inner class name */
    public static final class C0200a {
        /* access modifiers changed from: private */
        public static a a = new a();
    }

    public static a a() {
        return C0200a.a;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:37:0x0093, code lost:
        r5 = r1.optJSONObject(1);
     */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0099 A[Catch:{ all -> 0x0012 }] */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x009e A[Catch:{ all -> 0x0012 }] */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x00a8 A[Catch:{ all -> 0x0012 }] */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00ad A[Catch:{ all -> 0x0012 }] */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x00b7 A[Catch:{ all -> 0x0012 }] */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x00bc A[Catch:{ all -> 0x0012 }] */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x00c6 A[Catch:{ all -> 0x0012 }] */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x00cb A[Catch:{ all -> 0x0012 }] */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x00d5 A[Catch:{ all -> 0x0012 }] */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x00da A[Catch:{ all -> 0x0012 }] */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x00e4 A[Catch:{ all -> 0x0012 }] */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x00e9 A[Catch:{ all -> 0x0012 }] */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x00f3 A[Catch:{ all -> 0x0012 }] */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x00f8 A[Catch:{ all -> 0x0012 }] */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x0103 A[Catch:{ all -> 0x0012 }] */
    /* JADX WARNING: Removed duplicated region for block: B:82:0x0108 A[Catch:{ all -> 0x0012 }] */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x0113 A[Catch:{ all -> 0x0012 }] */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x011a A[Catch:{ all -> 0x0012 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(java.lang.Object r18, java.lang.String r19, org.json.JSONArray r20, int r21) {
        /*
            r17 = this;
            r13 = r17
            r14 = r18
            r0 = r19
            r1 = r20
            java.lang.String r2 = "called reporter failed, params empty"
            if (r1 != 0) goto L_0x0015
            int r0 = r13.f5736b     // Catch:{ all -> 0x0012 }
            r13.a(r0, r2, r14)     // Catch:{ all -> 0x0012 }
            return
        L_0x0012:
            r0 = move-exception
            goto L_0x0142
        L_0x0015:
            int r3 = r20.length()     // Catch:{ all -> 0x0012 }
            if (r3 != 0) goto L_0x0021
            int r0 = r13.f5736b     // Catch:{ all -> 0x0012 }
            r13.a(r0, r2, r14)     // Catch:{ all -> 0x0012 }
            return
        L_0x0021:
            java.lang.String r2 = "reportMessageR"
            boolean r2 = r2.equalsIgnoreCase(r0)     // Catch:{ all -> 0x0012 }
            r4 = 0
            r5 = 1
            java.lang.String r6 = "value"
            if (r2 == 0) goto L_0x0079
            java.lang.StringBuffer r0 = new java.lang.StringBuffer     // Catch:{ all -> 0x0012 }
            r0.<init>()     // Catch:{ all -> 0x0012 }
        L_0x0032:
            int r2 = r3 + -1
            java.lang.String r7 = "="
            java.lang.String r8 = "key"
            if (r4 >= r2) goto L_0x0059
            org.json.JSONObject r2 = r1.optJSONObject(r4)     // Catch:{ all -> 0x0012 }
            if (r2 == 0) goto L_0x0056
            java.lang.String r8 = r2.optString(r8)     // Catch:{ all -> 0x0012 }
            r0.append(r8)     // Catch:{ all -> 0x0012 }
            r0.append(r7)     // Catch:{ all -> 0x0012 }
            java.lang.Object r2 = r2.opt(r6)     // Catch:{ all -> 0x0012 }
            r0.append(r2)     // Catch:{ all -> 0x0012 }
            java.lang.String r2 = "&"
            r0.append(r2)     // Catch:{ all -> 0x0012 }
        L_0x0056:
            int r4 = r4 + 1
            goto L_0x0032
        L_0x0059:
            org.json.JSONObject r1 = r1.optJSONObject(r2)     // Catch:{ all -> 0x0012 }
            if (r1 == 0) goto L_0x0070
            java.lang.String r2 = r1.optString(r8)     // Catch:{ all -> 0x0012 }
            r0.append(r2)     // Catch:{ all -> 0x0012 }
            r0.append(r7)     // Catch:{ all -> 0x0012 }
            java.lang.Object r1 = r1.opt(r6)     // Catch:{ all -> 0x0012 }
            r0.append(r1)     // Catch:{ all -> 0x0012 }
        L_0x0070:
            java.lang.String r0 = r0.toString()     // Catch:{ all -> 0x0012 }
            r13.a(r0)     // Catch:{ all -> 0x0012 }
            goto L_0x013a
        L_0x0079:
            java.lang.String r2 = "reportMessageD"
            boolean r0 = r2.equalsIgnoreCase(r0)     // Catch:{ all -> 0x0012 }
            if (r0 == 0) goto L_0x013a
            java.lang.String r0 = ""
            if (r3 <= 0) goto L_0x0090
            org.json.JSONObject r2 = r1.optJSONObject(r4)     // Catch:{ all -> 0x0012 }
            if (r2 == 0) goto L_0x0090
            java.lang.String r2 = r2.getString(r6)     // Catch:{ all -> 0x0012 }
            goto L_0x0091
        L_0x0090:
            r2 = r0
        L_0x0091:
            if (r3 <= r5) goto L_0x009e
            org.json.JSONObject r5 = r1.optJSONObject(r5)     // Catch:{ all -> 0x0012 }
            if (r5 == 0) goto L_0x009e
            int r5 = r5.getInt(r6)     // Catch:{ all -> 0x0012 }
            goto L_0x009f
        L_0x009e:
            r5 = -1
        L_0x009f:
            r7 = 2
            if (r3 <= r7) goto L_0x00ad
            org.json.JSONObject r7 = r1.optJSONObject(r7)     // Catch:{ all -> 0x0012 }
            if (r7 == 0) goto L_0x00ad
            int r7 = r7.getInt(r6)     // Catch:{ all -> 0x0012 }
            goto L_0x00ae
        L_0x00ad:
            r7 = -1
        L_0x00ae:
            r8 = 3
            if (r3 <= r8) goto L_0x00bc
            org.json.JSONObject r8 = r1.optJSONObject(r8)     // Catch:{ all -> 0x0012 }
            if (r8 == 0) goto L_0x00bc
            int r8 = r8.getInt(r6)     // Catch:{ all -> 0x0012 }
            goto L_0x00bd
        L_0x00bc:
            r8 = -1
        L_0x00bd:
            r9 = 4
            if (r3 <= r9) goto L_0x00cb
            org.json.JSONObject r9 = r1.optJSONObject(r9)     // Catch:{ all -> 0x0012 }
            if (r9 == 0) goto L_0x00cb
            int r9 = r9.getInt(r6)     // Catch:{ all -> 0x0012 }
            goto L_0x00cc
        L_0x00cb:
            r9 = -1
        L_0x00cc:
            r10 = 5
            if (r3 <= r10) goto L_0x00da
            org.json.JSONObject r10 = r1.optJSONObject(r10)     // Catch:{ all -> 0x0012 }
            if (r10 == 0) goto L_0x00da
            java.lang.String r10 = r10.getString(r6)     // Catch:{ all -> 0x0012 }
            goto L_0x00db
        L_0x00da:
            r10 = r0
        L_0x00db:
            r11 = 6
            if (r3 <= r11) goto L_0x00e9
            org.json.JSONObject r11 = r1.optJSONObject(r11)     // Catch:{ all -> 0x0012 }
            if (r11 == 0) goto L_0x00e9
            java.lang.String r11 = r11.getString(r6)     // Catch:{ all -> 0x0012 }
            goto L_0x00ea
        L_0x00e9:
            r11 = r0
        L_0x00ea:
            r12 = 7
            if (r3 <= r12) goto L_0x00f8
            org.json.JSONObject r12 = r1.optJSONObject(r12)     // Catch:{ all -> 0x0012 }
            if (r12 == 0) goto L_0x00f8
            int r12 = r12.getInt(r6)     // Catch:{ all -> 0x0012 }
            goto L_0x00f9
        L_0x00f8:
            r12 = -1
        L_0x00f9:
            r15 = 8
            if (r3 <= r15) goto L_0x0108
            org.json.JSONObject r15 = r1.optJSONObject(r15)     // Catch:{ all -> 0x0012 }
            if (r15 == 0) goto L_0x0108
            java.lang.String r15 = r15.getString(r6)     // Catch:{ all -> 0x0012 }
            goto L_0x0109
        L_0x0108:
            r15 = r0
        L_0x0109:
            r4 = 9
            if (r3 <= r4) goto L_0x011a
            org.json.JSONObject r4 = r1.optJSONObject(r4)     // Catch:{ all -> 0x0012 }
            if (r4 == 0) goto L_0x011a
            int r4 = r4.getInt(r6)     // Catch:{ all -> 0x0012 }
            r16 = r4
            goto L_0x011c
        L_0x011a:
            r16 = -1
        L_0x011c:
            r4 = 10
            if (r3 <= r4) goto L_0x012a
            org.json.JSONObject r1 = r1.optJSONObject(r4)     // Catch:{ all -> 0x0012 }
            if (r1 == 0) goto L_0x012a
            java.lang.String r0 = r1.getString(r6)     // Catch:{ all -> 0x0012 }
        L_0x012a:
            r1 = r17
            r3 = r5
            r4 = r7
            r5 = r8
            r6 = r9
            r7 = r10
            r8 = r11
            r9 = r12
            r10 = r15
            r11 = r16
            r12 = r0
            r1.a(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)     // Catch:{ all -> 0x0012 }
        L_0x013a:
            int r0 = r13.a     // Catch:{ all -> 0x0012 }
            java.lang.String r1 = "called reporter success"
            r13.a(r0, r1, r14)     // Catch:{ all -> 0x0012 }
            goto L_0x0162
        L_0x0142:
            java.lang.String r1 = c
            java.lang.String r2 = r0.getMessage()
            com.mbridge.msdk.foundation.tools.o0.a((java.lang.String) r1, (java.lang.String) r2)
            int r1 = r13.f5736b
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "exception: "
            r2.<init>(r3)
            java.lang.String r0 = r0.getMessage()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r13.a(r1, r0, r14)
        L_0x0162:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.mbsignalcommon.Report.a.a(java.lang.Object, java.lang.String, org.json.JSONArray, int):void");
    }

    public void a(String str) {
        d.b().d(str);
    }

    public void a(String str, int i, int i2, int i3, int i4, String str2, String str3, int i5, String str4, int i6, String str5) {
        try {
            Context d = c.m().d();
            if (d != null) {
                n.a((f) g.a(d)).a(new m(str, i, i2, i3, i4, str2, str3, i5, str4, i6, str5));
            }
        } catch (Throwable th) {
            o0.a(c, th.getMessage());
        }
    }

    public void a(int i, String str, Object obj) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", i);
            jSONObject.put("message", str);
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().b(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (JSONException e) {
            o0.a(c, e.getMessage());
        } catch (Throwable th) {
            o0.a(c, th.getMessage());
        }
    }
}
