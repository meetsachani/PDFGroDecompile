package com.apm.insight.k;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.apm.insight.Npth;
import com.apm.insight.d;
import com.apm.insight.entity.c;
import com.apm.insight.runtime.a;
import com.apm.insight.runtime.l;
import com.apm.insight.runtime.m;
import com.apm.insight.runtime.p;
import com.inmobi.commons.core.configs.CrashConfig;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONException;

public final class g {
    private static final ConcurrentHashMap<Object, ConcurrentLinkedQueue<c>> a = new ConcurrentHashMap<>();
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public static final HashMap<Object, HashMap<String, ConcurrentLinkedQueue<c>>> f3207b = new HashMap<>();
    private static volatile g c;
    /* access modifiers changed from: private */
    public final p d = m.a();
    private volatile boolean e = false;
    /* access modifiers changed from: private */
    public Runnable f = new Runnable() {
        public final void run() {
            if (!Npth.isStopUpload()) {
                if (!g.f3207b.isEmpty() && l.e()) {
                    g.f();
                }
                g.this.c();
                g.this.d.a(g.this.f, (long) CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL);
            }
        }
    };

    private g() {
    }

    private static void c(Object obj, c cVar) {
        ConcurrentLinkedQueue concurrentLinkedQueue;
        try {
            String string = cVar.c().getString("log_type");
            HashMap<Object, HashMap<String, ConcurrentLinkedQueue<c>>> hashMap = f3207b;
            synchronized (hashMap) {
                HashMap hashMap2 = hashMap.get(string);
                if (hashMap2 == null) {
                    hashMap2 = new HashMap();
                    hashMap.put(obj, hashMap2);
                }
                concurrentLinkedQueue = (ConcurrentLinkedQueue) hashMap2.get(string);
                if (concurrentLinkedQueue == null) {
                    concurrentLinkedQueue = new ConcurrentLinkedQueue();
                    hashMap2.put(string, concurrentLinkedQueue);
                }
            }
            concurrentLinkedQueue.add(cVar);
            if (concurrentLinkedQueue.size() > 100) {
                concurrentLinkedQueue.poll();
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        } catch (Throwable th) {
            while (true) {
            }
            throw th;
        }
    }

    /* access modifiers changed from: private */
    public static void f() {
        HashMap hashMap;
        HashMap<Object, HashMap<String, ConcurrentLinkedQueue<c>>> hashMap2 = f3207b;
        synchronized (hashMap2) {
            hashMap = new HashMap(hashMap2);
            hashMap2.clear();
        }
        if (!a.a()) {
            com.apm.insight.a.a("EventUploadQueue", (Object) "ApmConfig not inited, clear cache.");
            return;
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            for (Map.Entry entry2 : ((HashMap) entry.getValue()).entrySet()) {
                String str = (String) entry2.getKey();
                ConcurrentLinkedQueue concurrentLinkedQueue = (ConcurrentLinkedQueue) entry2.getValue();
                if (concurrentLinkedQueue == null || (a.a() && !a.b(entry.getKey()))) {
                    com.apm.insight.a.a("EventUploadQueue", (Object) "logType " + str + " not sampled");
                } else {
                    while (!concurrentLinkedQueue.isEmpty()) {
                        try {
                            c cVar = (c) concurrentLinkedQueue.poll();
                            if (cVar == null) {
                                break;
                            }
                            b(entry.getKey(), cVar);
                        } catch (Throwable unused) {
                        }
                    }
                }
            }
        }
    }

    private static void g() {
        if (l.e() && !Npth.isStopUpload()) {
            try {
                m.a().a((Runnable) new Runnable() {
                    public final void run() {
                        g.a().c();
                    }
                });
            } catch (Throwable unused) {
            }
        }
    }

    public static g a() {
        if (c == null) {
            synchronized (g.class) {
                try {
                    if (c == null) {
                        c = new g();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return c;
    }

    private static void b(Object obj, c cVar) {
        ConcurrentHashMap<Object, ConcurrentLinkedQueue<c>> concurrentHashMap;
        ConcurrentLinkedQueue concurrentLinkedQueue;
        synchronized (obj) {
            try {
                concurrentHashMap = a;
                concurrentLinkedQueue = concurrentHashMap.get(obj);
                if (concurrentLinkedQueue == null) {
                    concurrentLinkedQueue = new ConcurrentLinkedQueue();
                    concurrentHashMap.put(obj, concurrentLinkedQueue);
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        concurrentLinkedQueue.add(cVar);
        int size = concurrentHashMap.size();
        boolean z = size >= 30;
        com.apm.insight.a.b((Object) "[enqueue] size=".concat(String.valueOf(size)));
        if (z) {
            g();
        }
    }

    public static void a(c cVar) {
        a(d.a(), cVar);
    }

    public static void a(final Object obj, final c cVar) {
        String str;
        Handler a2 = m.a().a();
        if (a2 == null || a2.getLooper() != Looper.myLooper()) {
            m.a().a((Runnable) new Runnable() {
                public final void run() {
                    g.a(obj, cVar);
                }
            });
            return;
        }
        if (obj == null) {
            obj = d.a();
        }
        if (!l.e()) {
            com.apm.insight.a.a("EventUploadQueue", (Object) "enqueue before init.");
            c(obj, cVar);
            return;
        }
        if (!a.a(obj)) {
            a.b();
        }
        f();
        try {
            str = cVar.c().getString("log_type");
        } catch (JSONException e2) {
            e2.printStackTrace();
            str = null;
        }
        if (TextUtils.isEmpty(str) || !a.b(obj)) {
            com.apm.insight.a.a("EventUploadQueue", (Object) "logType " + str + " not sampled");
            return;
        }
        com.apm.insight.a.a("EventUploadQueue", (Object) "logType " + str + " enqueued");
        b(obj, cVar);
    }

    public final void b() {
        if (a.isEmpty()) {
            this.d.a(this.f, (long) CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL);
        } else {
            this.d.a(this.f);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0010, code lost:
        r0 = new java.util.LinkedList();
        r1 = a.entrySet().iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0024, code lost:
        if (r1.hasNext() == false) goto L_0x0080;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0026, code lost:
        r2 = r1.next();
        r4 = (java.util.concurrent.ConcurrentLinkedQueue) r2.getValue();
        r2 = r2.getKey();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0080, code lost:
        r7.e = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x0082, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void c() {
        /*
            r7 = this;
            com.apm.insight.runtime.p r0 = r7.d
            monitor-enter(r0)
            boolean r1 = r7.e     // Catch:{ all -> 0x0009 }
            if (r1 == 0) goto L_0x000c
            monitor-exit(r0)     // Catch:{ all -> 0x0009 }
            return
        L_0x0009:
            r1 = move-exception
            goto L_0x0083
        L_0x000c:
            r1 = 1
            r7.e = r1     // Catch:{ all -> 0x0009 }
            monitor-exit(r0)     // Catch:{ all -> 0x0009 }
            java.util.LinkedList r0 = new java.util.LinkedList
            r0.<init>()
            java.util.concurrent.ConcurrentHashMap<java.lang.Object, java.util.concurrent.ConcurrentLinkedQueue<com.apm.insight.entity.c>> r1 = a
            java.util.Set r1 = r1.entrySet()
            java.util.Iterator r1 = r1.iterator()
        L_0x001f:
            boolean r2 = r1.hasNext()
            r3 = 0
            if (r2 == 0) goto L_0x0080
            java.lang.Object r2 = r1.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r4 = r2.getValue()
            java.util.concurrent.ConcurrentLinkedQueue r4 = (java.util.concurrent.ConcurrentLinkedQueue) r4
            java.lang.Object r2 = r2.getKey()
        L_0x0036:
            boolean r5 = r4.isEmpty()
            if (r5 != 0) goto L_0x001f
            r5 = r3
        L_0x003d:
            r6 = 30
            if (r5 >= r6) goto L_0x0053
            boolean r6 = r4.isEmpty()     // Catch:{ all -> 0x0051 }
            if (r6 != 0) goto L_0x0053
            java.lang.Object r6 = r4.poll()     // Catch:{ all -> 0x0051 }
            r0.add(r6)     // Catch:{ all -> 0x0051 }
            int r5 = r5 + 1
            goto L_0x003d
        L_0x0051:
            r5 = move-exception
            goto L_0x007c
        L_0x0053:
            boolean r5 = r0.isEmpty()     // Catch:{ all -> 0x0051 }
            if (r5 == 0) goto L_0x005a
            goto L_0x001f
        L_0x005a:
            com.apm.insight.runtime.a.f r5 = com.apm.insight.runtime.a.f.a()     // Catch:{ all -> 0x0051 }
            org.json.JSONArray r6 = com.apm.insight.entity.b.a((java.lang.Object) r2)     // Catch:{ all -> 0x0051 }
            com.apm.insight.entity.a r5 = r5.a((java.util.List<com.apm.insight.entity.a>) r0, (org.json.JSONArray) r6)     // Catch:{ all -> 0x0051 }
            if (r5 == 0) goto L_0x0078
            java.lang.String r6 = "upload events"
            com.apm.insight.a.a((java.lang.Object) r6)     // Catch:{ all -> 0x0051 }
            com.apm.insight.k.d r6 = com.apm.insight.k.d.a()     // Catch:{ all -> 0x0051 }
            org.json.JSONObject r5 = r5.c()     // Catch:{ all -> 0x0051 }
            r6.b(r5)     // Catch:{ all -> 0x0051 }
        L_0x0078:
            r0.clear()     // Catch:{ all -> 0x0051 }
            goto L_0x0036
        L_0x007c:
            com.apm.insight.a.b((java.lang.Throwable) r5)
            goto L_0x0036
        L_0x0080:
            r7.e = r3
            return
        L_0x0083:
            monitor-exit(r0)     // Catch:{ all -> 0x0009 }
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.k.g.c():void");
    }
}
