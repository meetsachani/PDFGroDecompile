package com.apm.insight.k;

import com.apm.insight.e;
import com.apm.insight.entity.b;
import com.apm.insight.l.k;
import com.apm.insight.runtime.m;
import com.mbridge.msdk.interstitial.view.MBInterstitialActivity;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;

public final class a {
    /* access modifiers changed from: private */
    public static Runnable a = new Runnable() {
        public final void run() {
            if (k.b(e.g())) {
                a.i();
            }
            if (a.f3195b <= 0) {
                return;
            }
            if (com.apm.insight.l.a.b(e.g())) {
                m.a().a(a.a, (long) MBInterstitialActivity.WEB_LOAD_TIME);
            } else {
                m.a().a(a.a, (long) ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS);
            }
        }
    };
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public static int f3195b = 0;

    public static void a() {
        f3195b = 40;
        m.a().a(a);
    }

    public static void b() {
        if (!j.b()) {
            j.c();
        }
        if (k.b(e.g()) && j.g()) {
            i();
        }
    }

    public static boolean c() {
        return false;
    }

    public static void d() {
    }

    private static byte[] h() {
        try {
            return e.a(e.i().getConfigUrl(), b.a().toString().getBytes());
        } catch (Throwable th) {
            com.apm.insight.a.a(th);
            return null;
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x0072, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static synchronized void i() {
        /*
            java.lang.Class<com.apm.insight.k.a> r0 = com.apm.insight.k.a.class
            monitor-enter(r0)
            int r1 = f3195b     // Catch:{ all -> 0x000c }
            r2 = 1
            if (r1 <= 0) goto L_0x000e
            int r1 = r1 - r2
            f3195b = r1     // Catch:{ all -> 0x000c }
            goto L_0x000e
        L_0x000c:
            r1 = move-exception
            goto L_0x0073
        L_0x000e:
            java.lang.String r1 = "try fetchApmConfig"
            com.apm.insight.a.a((java.lang.Object) r1)     // Catch:{ all -> 0x000c }
            android.content.Context r1 = com.apm.insight.e.g()     // Catch:{ all -> 0x000c }
            boolean r1 = com.apm.insight.l.a.b(r1)     // Catch:{ all -> 0x000c }
            r3 = 0
            if (r1 == 0) goto L_0x0066
            r1 = 0
            byte[] r4 = h()     // Catch:{ all -> 0x0036 }
            if (r4 == 0) goto L_0x0048
            org.json.JSONObject r5 = new org.json.JSONObject     // Catch:{ all -> 0x0036 }
            java.lang.String r6 = new java.lang.String     // Catch:{ all -> 0x0036 }
            r6.<init>(r4)     // Catch:{ all -> 0x0036 }
            r5.<init>(r6)     // Catch:{ all -> 0x0036 }
            java.lang.String r4 = "data"
            org.json.JSONArray r1 = r5.optJSONArray(r4)     // Catch:{ all -> 0x0036 }
            goto L_0x0048
        L_0x0036:
            r4 = move-exception
            com.apm.insight.runtime.ConfigManager r5 = com.apm.insight.e.i()     // Catch:{ all -> 0x000c }
            boolean r5 = r5.isDebugMode()     // Catch:{ all -> 0x000c }
            if (r5 == 0) goto L_0x0048
            java.lang.String r5 = "npth"
            java.lang.String r6 = "npth NPTH Catch Error"
            android.util.Log.e(r5, r6, r4)     // Catch:{ all -> 0x000c }
        L_0x0048:
            java.lang.String r4 = "after fetchApmConfig net "
            java.lang.String r5 = java.lang.String.valueOf(r1)     // Catch:{ all -> 0x000c }
            java.lang.String r4 = r4.concat(r5)     // Catch:{ all -> 0x000c }
            com.apm.insight.a.a((java.lang.Object) r4)     // Catch:{ all -> 0x000c }
            if (r1 == 0) goto L_0x005e
            com.apm.insight.runtime.a.a((org.json.JSONArray) r1, (boolean) r2)     // Catch:{ all -> 0x000c }
            f3195b = r3     // Catch:{ all -> 0x000c }
            monitor-exit(r0)
            return
        L_0x005e:
            int r1 = f3195b     // Catch:{ all -> 0x000c }
            int r1 = r1 + -10
            f3195b = r1     // Catch:{ all -> 0x000c }
            monitor-exit(r0)
            return
        L_0x0066:
            com.apm.insight.k.j.c()     // Catch:{ all -> 0x000c }
            boolean r1 = com.apm.insight.k.j.a()     // Catch:{ all -> 0x000c }
            if (r1 == 0) goto L_0x0071
            f3195b = r3     // Catch:{ all -> 0x000c }
        L_0x0071:
            monitor-exit(r0)
            return
        L_0x0073:
            monitor-exit(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.k.a.i():void");
    }
}
