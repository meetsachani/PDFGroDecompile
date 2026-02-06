package com.apm.insight.k;

import android.content.Context;
import com.apm.insight.e;
import com.apm.insight.l.a;
import com.apm.insight.runtime.m;

public final class h implements Runnable {
    private Context a;

    private h(Context context) {
        this.a = context;
    }

    public static boolean a() {
        return b.a().c() || !a.b(e.g());
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(9:0|1|2|3|(1:5)(1:8)|9|(1:22)|11|12) */
    /* JADX WARNING: Code restructure failed: missing block: B:14:?, code lost:
        com.apm.insight.a.b(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x005a, code lost:
        com.apm.insight.runtime.o.a().a(com.apm.insight.e.a().b(), com.apm.insight.entity.b.b());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0075, code lost:
        if (com.apm.insight.runtime.m.a().a() == null) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0079, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x007a, code lost:
        com.apm.insight.runtime.o.a().a(com.apm.insight.e.a().b(), com.apm.insight.entity.b.b());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0095, code lost:
        if (com.apm.insight.runtime.m.a().a() != null) goto L_0x0097;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0097, code lost:
        com.apm.insight.j.d.a(com.apm.insight.runtime.m.a().a(), r4.a).a();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x00a8, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0023, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:2:0x000d */
    /* JADX WARNING: Removed duplicated region for block: B:22:? A[ORIG_RETURN, RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:5:0x0015 A[Catch:{ all -> 0x0023, all -> 0x0079 }] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0025 A[Catch:{ all -> 0x0023, all -> 0x0079 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void run() {
        /*
            r4 = this;
            android.content.Context r0 = r4.a     // Catch:{ all -> 0x000d }
            com.apm.insight.b.f r0 = com.apm.insight.b.f.a(r0)     // Catch:{ all -> 0x000d }
            com.apm.insight.b.b r0 = r0.a()     // Catch:{ all -> 0x000d }
            r0.f()     // Catch:{ all -> 0x000d }
        L_0x000d:
            android.content.Context r0 = r4.a     // Catch:{ all -> 0x0023 }
            boolean r0 = com.apm.insight.l.a.b(r0)     // Catch:{ all -> 0x0023 }
            if (r0 == 0) goto L_0x0025
            com.apm.insight.k.b r0 = com.apm.insight.k.b.a()     // Catch:{ all -> 0x0023 }
            android.content.Context r1 = r4.a     // Catch:{ all -> 0x0023 }
            boolean r1 = com.apm.insight.l.k.b(r1)     // Catch:{ all -> 0x0023 }
            r0.a((boolean) r1)     // Catch:{ all -> 0x0023 }
            goto L_0x0028
        L_0x0023:
            r0 = move-exception
            goto L_0x0057
        L_0x0025:
            com.apm.insight.nativecrash.NativeImpl.j()     // Catch:{ all -> 0x0023 }
        L_0x0028:
            com.apm.insight.runtime.o r0 = com.apm.insight.runtime.o.a()
            com.apm.insight.nativecrash.b r1 = com.apm.insight.e.a()
            java.util.Map r1 = r1.b()
            org.json.JSONArray r2 = com.apm.insight.entity.b.b()
            r0.a(r1, r2)
            com.apm.insight.runtime.p r0 = com.apm.insight.runtime.m.a()
            android.os.Handler r0 = r0.a()
            if (r0 == 0) goto L_0x0078
        L_0x0045:
            com.apm.insight.runtime.p r0 = com.apm.insight.runtime.m.a()
            android.os.Handler r0 = r0.a()
            android.content.Context r1 = r4.a
            com.apm.insight.j.d r0 = com.apm.insight.j.d.a(r0, r1)
            r0.a()
            return
        L_0x0057:
            com.apm.insight.a.b((java.lang.Throwable) r0)     // Catch:{ all -> 0x0079 }
            com.apm.insight.runtime.o r0 = com.apm.insight.runtime.o.a()
            com.apm.insight.nativecrash.b r1 = com.apm.insight.e.a()
            java.util.Map r1 = r1.b()
            org.json.JSONArray r2 = com.apm.insight.entity.b.b()
            r0.a(r1, r2)
            com.apm.insight.runtime.p r0 = com.apm.insight.runtime.m.a()
            android.os.Handler r0 = r0.a()
            if (r0 == 0) goto L_0x0078
            goto L_0x0045
        L_0x0078:
            return
        L_0x0079:
            r0 = move-exception
            com.apm.insight.runtime.o r1 = com.apm.insight.runtime.o.a()
            com.apm.insight.nativecrash.b r2 = com.apm.insight.e.a()
            java.util.Map r2 = r2.b()
            org.json.JSONArray r3 = com.apm.insight.entity.b.b()
            r1.a(r2, r3)
            com.apm.insight.runtime.p r1 = com.apm.insight.runtime.m.a()
            android.os.Handler r1 = r1.a()
            if (r1 == 0) goto L_0x00a8
            com.apm.insight.runtime.p r1 = com.apm.insight.runtime.m.a()
            android.os.Handler r1 = r1.a()
            android.content.Context r2 = r4.a
            com.apm.insight.j.d r1 = com.apm.insight.j.d.a(r1, r2)
            r1.a()
        L_0x00a8:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.k.h.run():void");
    }

    public static void a(Context context) {
        m.a().a((Runnable) new h(context), 0);
    }
}
