package com.apm.insight.runtime;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import com.apm.insight.CrashType;
import com.apm.insight.ICrashCallback;
import com.apm.insight.IOOMCallback;
import com.apm.insight.b.f;
import com.apm.insight.b.h;
import com.apm.insight.b.i;
import com.apm.insight.e;
import com.apm.insight.g.a;
import com.apm.insight.g.c;
import com.apm.insight.g.d;
import com.apm.insight.i.b;
import com.apm.insight.k.g;
import com.apm.insight.k.h;
import com.apm.insight.k.j;
import com.apm.insight.nativecrash.NativeImpl;
import java.io.File;
import java.util.Map;

public final class l {
    private static boolean a = false;

    /* renamed from: b  reason: collision with root package name */
    private static boolean f3242b = false;
    private static boolean c = false;
    private static boolean d = false;
    private static boolean e = false;
    private static c f = new c();
    /* access modifiers changed from: private */
    public static volatile boolean g = false;
    private static boolean h = false;

    public static c a() {
        return f;
    }

    public static boolean b() {
        return f3242b;
    }

    public static boolean c() {
        return c;
    }

    public static boolean d() {
        return d;
    }

    public static boolean e() {
        return a;
    }

    public static void f() {
        if (a && !f3242b) {
            Context g2 = e.g();
            a a2 = a.a();
            a2.a((c) new b(g2));
            a2.b((c) new d(g2));
        }
    }

    public static void g() {
        if (a) {
            f.a(e.g()).c();
            c = true;
        }
    }

    public static boolean h() {
        if (a && !d) {
            boolean a2 = NativeImpl.a(e.g());
            d = a2;
            if (!a2) {
                e = true;
            }
        }
        return d;
    }

    public static boolean i() {
        return com.apm.insight.b.c.c();
    }

    public static void j() {
        if (a) {
            f.a(e.g()).d();
            c = false;
        }
    }

    public static void k() {
        NativeImpl.c();
    }

    public static boolean l() {
        return a.b() || NativeImpl.e();
    }

    public static boolean m() {
        return a.c() || NativeImpl.e();
    }

    public static boolean n() {
        return a.b();
    }

    public static boolean o() {
        return h;
    }

    public static void p() {
        h = true;
    }

    public static synchronized void a(Context context) {
        Application application;
        synchronized (l.class) {
            try {
                if (e.h() != null) {
                    application = e.h();
                } else if (context instanceof Application) {
                    application = (Application) context;
                    if (application.getBaseContext() == null) {
                        throw new IllegalArgumentException("The Application passed in when init has not been attached, please pass a attachBaseContext as param and call Npth.setApplication(Application) before init.");
                    }
                } else {
                    application = (Application) context.getApplicationContext();
                    if (application == null) {
                        throw new IllegalArgumentException("Can not get the Application instance since a baseContext was passed in when init, please call Npth.setApplication(Application) before init.");
                    } else if (application.getBaseContext() != null) {
                        context = application.getBaseContext();
                    }
                }
                a(application, context);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Deprecated
    public static void b(String str) {
        if (e.i().isReportErrorEnable()) {
            a.c(str);
        }
    }

    public static void c(String str) {
        NativeImpl.b(str);
    }

    public static void d(boolean z) {
        e.d(z);
    }

    public static /* synthetic */ void e(boolean z) {
        Context g2 = e.g();
        com.apm.insight.runtime.a.f.a();
        j.a();
        int b2 = NativeImpl.b();
        NativeImpl.d();
        if (e) {
            com.apm.insight.c.a();
            com.apm.insight.b.a.a("NativeLibraryLoad faild");
        } else if (b2 < 0) {
            com.apm.insight.c.a();
            com.apm.insight.b.a.a("createCallbackThread faild");
        }
        com.apm.insight.e.a.a().a(g2);
        com.apm.insight.c.a();
        h.a(g2);
        if (z) {
            f.a(g2).c();
            c = z;
        }
        g.a().b();
        NativeImpl.g();
        j.d();
        NativeImpl.k();
        n.a("afterNpthInitAsync", "noValue");
    }

    public static void c(boolean z) {
        e.c(z);
    }

    public static void b(h.a aVar) {
        com.apm.insight.k.e.a(aVar);
    }

    private static boolean c(Context context) {
        try {
            return new File(context.getApplicationInfo().nativeLibraryDir, "libapminsighta.so").exists();
        } catch (Throwable unused) {
            return false;
        }
    }

    public static void b(long j) {
        NativeImpl.b(j);
    }

    public static void b(boolean z) {
        e.b(z);
    }

    private static boolean b(Context context) {
        try {
            return new File(com.apm.insight.l.j.j(context), "npth").exists();
        } catch (Throwable unused) {
            return false;
        }
    }

    public static void b(ICrashCallback iCrashCallback, CrashType crashType) {
        f.b(iCrashCallback, crashType);
    }

    public static void b(IOOMCallback iOOMCallback) {
        f.b(iOOMCallback);
    }

    /* JADX WARNING: Unknown top exception splitter block from list: {B:34:0x0092=Splitter:B:34:0x0092, B:24:0x0035=Splitter:B:24:0x0035} */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static synchronized void a(android.app.Application r5, android.content.Context r6) {
        /*
            java.lang.Class<com.apm.insight.runtime.l> r0 = com.apm.insight.runtime.l.class
            monitor-enter(r0)
            long r1 = android.os.SystemClock.uptimeMillis()     // Catch:{ all -> 0x002a }
            boolean r3 = a     // Catch:{ all -> 0x002a }
            if (r3 == 0) goto L_0x000d
            monitor-exit(r0)
            return
        L_0x000d:
            r3 = 1
            a = r3     // Catch:{ all -> 0x002a }
            if (r6 == 0) goto L_0x0092
            if (r5 == 0) goto L_0x0092
            com.apm.insight.e.a((android.app.Application) r5, (android.content.Context) r6)     // Catch:{ all -> 0x002a }
            boolean r4 = com.apm.insight.e.u()     // Catch:{ all -> 0x002a }
            if (r4 == 0) goto L_0x0035
            boolean r4 = b((android.content.Context) r5)     // Catch:{ all -> 0x002a }
            if (r4 != 0) goto L_0x002c
            boolean r5 = c((android.content.Context) r5)     // Catch:{ all -> 0x002a }
            if (r5 == 0) goto L_0x0035
            goto L_0x002c
        L_0x002a:
            r5 = move-exception
            goto L_0x009a
        L_0x002c:
            java.lang.String r5 = "apminsight"
            java.lang.String r6 = "Inner npth checked."
            android.util.Log.e(r5, r6)     // Catch:{ all -> 0x002a }
            monitor-exit(r0)
            return
        L_0x0035:
            com.apm.insight.g.a r5 = com.apm.insight.g.a.a()     // Catch:{ all -> 0x002a }
            com.apm.insight.i.b r4 = new com.apm.insight.i.b     // Catch:{ all -> 0x002a }
            r4.<init>(r6)     // Catch:{ all -> 0x002a }
            r5.a((com.apm.insight.g.c) r4)     // Catch:{ all -> 0x002a }
            com.apm.insight.g.d r4 = new com.apm.insight.g.d     // Catch:{ all -> 0x002a }
            r4.<init>(r6)     // Catch:{ all -> 0x002a }
            r5.b((com.apm.insight.g.c) r4)     // Catch:{ all -> 0x002a }
            f3242b = r3     // Catch:{ all -> 0x002a }
            com.apm.insight.nativecrash.NativeImpl.a()     // Catch:{ all -> 0x002a }
            boolean r5 = com.apm.insight.nativecrash.NativeImpl.a((android.content.Context) r6)     // Catch:{ all -> 0x002a }
            d = r5     // Catch:{ all -> 0x002a }
            if (r5 != 0) goto L_0x0058
            e = r3     // Catch:{ all -> 0x002a }
        L_0x0058:
            android.os.Looper r5 = android.os.Looper.myLooper()     // Catch:{ all -> 0x002a }
            android.os.Looper r6 = android.os.Looper.getMainLooper()     // Catch:{ all -> 0x002a }
            if (r5 != r6) goto L_0x0067
            g = r3     // Catch:{ all -> 0x002a }
            com.apm.insight.nativecrash.NativeImpl.i()     // Catch:{ all -> 0x002a }
        L_0x0067:
            com.apm.insight.runtime.p r5 = com.apm.insight.runtime.m.a()     // Catch:{ all -> 0x002a }
            com.apm.insight.runtime.l$2 r6 = new com.apm.insight.runtime.l$2     // Catch:{ all -> 0x002a }
            r6.<init>()     // Catch:{ all -> 0x002a }
            r3 = 0
            r5.a((java.lang.Runnable) r6, (long) r3)     // Catch:{ all -> 0x002a }
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ all -> 0x002a }
            java.lang.String r6 = "Npth.init takes "
            r5.<init>(r6)     // Catch:{ all -> 0x002a }
            long r3 = android.os.SystemClock.uptimeMillis()     // Catch:{ all -> 0x002a }
            long r3 = r3 - r1
            r5.append(r3)     // Catch:{ all -> 0x002a }
            java.lang.String r6 = " ms."
            r5.append(r6)     // Catch:{ all -> 0x002a }
            java.lang.String r5 = r5.toString()     // Catch:{ all -> 0x002a }
            com.apm.insight.a.a((java.lang.Object) r5)     // Catch:{ all -> 0x002a }
            monitor-exit(r0)
            return
        L_0x0092:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException     // Catch:{ all -> 0x002a }
            java.lang.String r6 = "context or Application must be not null."
            r5.<init>(r6)     // Catch:{ all -> 0x002a }
            throw r5     // Catch:{ all -> 0x002a }
        L_0x009a:
            monitor-exit(r0)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.runtime.l.a(android.app.Application, android.content.Context):void");
    }

    public static void a(final String str, final h.a aVar) {
        m.a().a((Runnable) new Runnable() {
            public final void run() {
                if (com.apm.insight.l.a.b(e.g())) {
                    com.apm.insight.b.d.a(str, aVar);
                }
            }
        });
    }

    public static void a(h.a aVar) {
        h.a(aVar);
    }

    public static void a(String str) {
        if (!TextUtils.isEmpty(str)) {
            com.apm.insight.d.a.a(str);
        }
    }

    public static void a(String str, Map<? extends String, ? extends String> map, Map<String, String> map2, h.a aVar) {
        if (!TextUtils.isEmpty(str)) {
            com.apm.insight.d.a.a(str, map, map2, aVar);
        }
    }

    public static void a(String str, Map<? extends String, ? extends String> map, Map<String, String> map2, Map<String, String> map3, h.a aVar) {
        if (!TextUtils.isEmpty(str)) {
            com.apm.insight.d.a.a(str, map, map2, map3, aVar);
        }
    }

    @Deprecated
    public static void a(Throwable th) {
        if (e.i().isReportErrorEnable()) {
            a.a(th);
        }
    }

    public static void a(String str, i.a aVar, i.a aVar2) {
        if (!TextUtils.isEmpty(str) && new File(str).exists()) {
            com.apm.insight.a.a.a().a(str, aVar, aVar2);
        }
    }

    public static void a(long j) {
        NativeImpl.a(j);
    }

    public static void a(i.a aVar) {
        e.i().setEncryptImpl$22f2d42e(aVar);
    }

    public static void a(boolean z) {
        e.a(z);
    }

    public static void a(ICrashCallback iCrashCallback, CrashType crashType) {
        f.a(iCrashCallback, crashType);
    }

    public static void a(IOOMCallback iOOMCallback) {
        f.a(iOOMCallback);
    }
}
