package com.apm.insight.g;

import android.os.Looper;
import android.os.SystemClock;
import com.apm.insight.CrashType;
import com.apm.insight.ICrashCallback;
import com.apm.insight.ICrashFilter;
import com.apm.insight.IOOMCallback;
import com.apm.insight.b;
import com.apm.insight.c;
import com.apm.insight.e;
import com.apm.insight.k.d;
import com.apm.insight.k.h;
import com.apm.insight.l.f;
import com.apm.insight.l.j;
import com.apm.insight.runtime.l;
import com.apm.insight.runtime.m;
import java.io.File;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;

public final class a implements Thread.UncaughtExceptionHandler {
    private static a a = null;
    private static volatile boolean i = false;
    private static volatile ThreadLocal<Boolean> j = new ThreadLocal<>();
    private static volatile long l = 10000;
    private static ArrayList<b> m = new ArrayList<>();

    /* renamed from: b  reason: collision with root package name */
    private Thread.UncaughtExceptionHandler f3185b;
    private c c;
    private c d;
    private volatile int e = 0;
    private volatile int f = 0;
    private ConcurrentHashMap<String, Object> g = new ConcurrentHashMap<>();
    private ConcurrentHashMap<String, Object> h = new ConcurrentHashMap<>();
    private JSONArray k;

    private a() {
        Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        if (defaultUncaughtExceptionHandler != this) {
            this.f3185b = defaultUncaughtExceptionHandler;
            Thread.setDefaultUncaughtExceptionHandler(this);
        }
    }

    public static a a() {
        if (a == null) {
            a = new a();
        }
        return a;
    }

    private void c(Thread thread, Throwable th) {
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f3185b;
        if (uncaughtExceptionHandler != null && uncaughtExceptionHandler != this) {
            uncaughtExceptionHandler.uncaughtException(thread, th);
        }
    }

    private void d() {
        synchronized (this) {
            this.f--;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        while (this.f != 0 && SystemClock.uptimeMillis() - uptimeMillis < l) {
            SystemClock.sleep(50);
        }
    }

    private static void e() {
        File a2 = j.a(e.g());
        File a3 = j.a();
        if (!f.b(a2) || !f.b(a3)) {
            long uptimeMillis = SystemClock.uptimeMillis();
            while (!h.a() && SystemClock.uptimeMillis() - uptimeMillis < l) {
                try {
                    SystemClock.sleep(500);
                } catch (Throwable unused) {
                }
            }
        }
    }

    private static int f() {
        int i2 = 0;
        int i3 = 0;
        while (i2 < m.size()) {
            try {
                try {
                    i3 |= m.get(i2).a();
                } catch (Throwable th) {
                    c.a();
                    com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
                }
                i2++;
            } catch (Throwable unused) {
            }
        }
        return i3;
    }

    private static Throwable g() {
        int i2 = 0;
        while (i2 < m.size()) {
            try {
                m.get(i2);
                i2++;
            } catch (Throwable unused) {
            }
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            return null;
        }
        try {
            Looper.loop();
            return null;
        } catch (Throwable th) {
            return th;
        }
    }

    public final void b(c cVar) {
        this.d = cVar;
    }

    public final void uncaughtException(Thread thread, Throwable th) {
        do {
            th = a(thread, th);
        } while (th != null);
    }

    private static boolean b(Thread thread, Throwable th) {
        ICrashFilter b2 = e.b().b();
        if (b2 != null) {
            try {
                if (b2.onJavaCrashFilter(th, thread)) {
                    return true;
                }
                return false;
            } catch (Throwable unused) {
            }
        }
        return true;
    }

    public static void c(final String str) {
        if (str != null) {
            try {
                m.a().a((Runnable) new Runnable() {
                    public final void run() {
                        try {
                            com.apm.insight.entity.a aVar = new com.apm.insight.entity.a();
                            aVar.a("data", (Object) str);
                            aVar.a("userdefine", (Object) 1);
                            com.apm.insight.entity.a a2 = com.apm.insight.runtime.a.f.a().a(CrashType.CUSTOM_JAVA, aVar);
                            if (a2 != null) {
                                d.a().c(a2.c());
                            }
                        } catch (Throwable unused) {
                        }
                    }
                });
            } catch (Throwable unused) {
            }
        }
    }

    public static boolean c() {
        Boolean bool = j.get();
        return bool != null && bool.booleanValue();
    }

    public final void a(c cVar) {
        this.c = cVar;
    }

    public final boolean b(String str) {
        return this.g.containsKey(str);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:42:0x00a8, code lost:
        if (com.apm.insight.e.i().isCrashIgnored(r10) != false) goto L_0x00ae;
     */
    /* JADX WARNING: Removed duplicated region for block: B:111:0x01cc A[Catch:{ all -> 0x01d0, all -> 0x0216 }] */
    /* JADX WARNING: Removed duplicated region for block: B:114:0x01d4 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:122:0x01e8  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x006e A[SYNTHETIC, Splitter:B:30:0x006e] */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0079 A[SYNTHETIC, Splitter:B:34:0x0079] */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x009e  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x00b9 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x00bd A[SYNTHETIC, Splitter:B:50:0x00bd] */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x00ca A[Catch:{ all -> 0x00c0 }] */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x0101  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x0104  */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x018b A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:94:0x01a4  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private java.lang.Throwable a(java.lang.Thread r21, java.lang.Throwable r22) {
        /*
            r20 = this;
            r7 = r20
            r15 = r21
            r14 = r22
            int r0 = r7.e
            r1 = 3
            r16 = 0
            if (r0 < r1) goto L_0x000e
            return r16
        L_0x000e:
            int r0 = r7.e
            r13 = 1
            int r0 = r0 + r13
            r7.e = r0
            int r0 = r7.f
            int r0 = r0 + r13
            r7.f = r0
            boolean r0 = i
            if (r0 == 0) goto L_0x0024
            java.lang.ThreadLocal<java.lang.Boolean> r0 = j
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r0.set(r1)
        L_0x0024:
            i = r13
            long r11 = java.lang.System.currentTimeMillis()
            long r0 = com.apm.insight.runtime.a.b.c()
            r2 = -1
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 0
            if (r0 == 0) goto L_0x0047
            long r2 = com.apm.insight.runtime.a.b.c()
            long r2 = r11 - r2
            com.apm.insight.runtime.ConfigManager r0 = com.apm.insight.e.i()
            long r4 = r0.getLaunchCrashInterval()
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 > 0) goto L_0x0054
        L_0x0047:
            boolean r0 = com.apm.insight.e.n()
            if (r0 == 0) goto L_0x0057
            int r0 = com.apm.insight.e.q()
            if (r0 == 0) goto L_0x0054
            goto L_0x0057
        L_0x0054:
            r17 = r1
            goto L_0x0059
        L_0x0057:
            r17 = r13
        L_0x0059:
            boolean r0 = com.apm.insight.l.m.c((java.lang.Throwable) r22)     // Catch:{ all -> 0x006a }
            if (r0 == 0) goto L_0x0067
            boolean r2 = com.apm.insight.l.m.d(r22)     // Catch:{ all -> 0x006b }
            if (r2 == 0) goto L_0x0067
            r2 = r13
            goto L_0x0068
        L_0x0067:
            r2 = r1
        L_0x0068:
            r9 = r2
            goto L_0x006c
        L_0x006a:
            r0 = r1
        L_0x006b:
            r9 = r1
        L_0x006c:
            if (r17 == 0) goto L_0x0079
            com.apm.insight.CrashType r2 = com.apm.insight.CrashType.LAUNCH     // Catch:{ all -> 0x0071 }
            goto L_0x007b
        L_0x0071:
            r0 = move-exception
            r19 = r1
            r2 = r9
            r5 = r11
            r4 = r13
            goto L_0x01c6
        L_0x0079:
            com.apm.insight.CrashType r2 = com.apm.insight.CrashType.JAVA     // Catch:{ all -> 0x01c0 }
        L_0x007b:
            java.lang.String r2 = com.apm.insight.e.a(r11, r2, r0, r1)     // Catch:{ all -> 0x01c0 }
            java.io.File r3 = new java.io.File     // Catch:{ all -> 0x01c0 }
            android.content.Context r4 = com.apm.insight.e.g()     // Catch:{ all -> 0x01c0 }
            java.io.File r4 = com.apm.insight.l.j.a((android.content.Context) r4)     // Catch:{ all -> 0x01c0 }
            r3.<init>(r4, r2)     // Catch:{ all -> 0x01c0 }
            java.io.File r4 = new java.io.File     // Catch:{ all -> 0x01c0 }
            java.lang.String r5 = "logEventStack"
            r4.<init>(r3, r5)     // Catch:{ all -> 0x01c0 }
            java.lang.String r10 = r7.a((java.io.File) r4, (java.lang.Throwable) r14, (java.lang.Thread) r15, (boolean) r9)     // Catch:{ all -> 0x01c0 }
            int r4 = f()     // Catch:{ all -> 0x01c0 }
            r4 = r4 & r13
            if (r4 != 0) goto L_0x00ae
            if (r10 == 0) goto L_0x00ab
            com.apm.insight.runtime.ConfigManager r4 = com.apm.insight.e.i()     // Catch:{ all -> 0x0071 }
            boolean r4 = r4.isCrashIgnored(r10)     // Catch:{ all -> 0x0071 }
            if (r4 == 0) goto L_0x00ab
            goto L_0x00ae
        L_0x00ab:
            r18 = r1
            goto L_0x00b0
        L_0x00ae:
            r18 = r13
        L_0x00b0:
            org.json.JSONArray r4 = com.apm.insight.entity.b.a((java.lang.Throwable) r14, (java.lang.Thread) r15, (java.io.File) r3)     // Catch:{ all -> 0x01b8 }
            r7.k = r4     // Catch:{ all -> 0x01b8 }
            if (r4 != 0) goto L_0x00b9
            goto L_0x00bb
        L_0x00b9:
            if (r18 == 0) goto L_0x00e8
        L_0x00bb:
            if (r17 == 0) goto L_0x00ca
            com.apm.insight.CrashType r2 = com.apm.insight.CrashType.LAUNCH     // Catch:{ all -> 0x00c0 }
            goto L_0x00cc
        L_0x00c0:
            r0 = move-exception
            r19 = r1
        L_0x00c3:
            r2 = r9
            r5 = r11
            r4 = r13
        L_0x00c6:
            r1 = r18
            goto L_0x01c6
        L_0x00ca:
            com.apm.insight.CrashType r2 = com.apm.insight.CrashType.JAVA     // Catch:{ all -> 0x00c0 }
        L_0x00cc:
            java.lang.String r0 = com.apm.insight.e.a(r11, r2, r0, r13)     // Catch:{ all -> 0x00c0 }
            java.io.File r2 = new java.io.File     // Catch:{ all -> 0x00c0 }
            android.content.Context r4 = com.apm.insight.e.g()     // Catch:{ all -> 0x00c0 }
            java.io.File r4 = com.apm.insight.l.j.a((android.content.Context) r4)     // Catch:{ all -> 0x00c0 }
            r2.<init>(r4, r0)     // Catch:{ all -> 0x00c0 }
            r3.renameTo(r2)     // Catch:{ all -> 0x00c0 }
            java.io.File r3 = new java.io.File     // Catch:{ all -> 0x00c0 }
            java.lang.String r4 = "logEventStack"
            r3.<init>(r2, r4)     // Catch:{ all -> 0x00c0 }
            goto L_0x00e9
        L_0x00e8:
            r0 = r2
        L_0x00e9:
            com.apm.insight.a.d()     // Catch:{ all -> 0x01b8 }
            com.apm.insight.k.b r2 = com.apm.insight.k.b.a()     // Catch:{ all -> 0x01b8 }
            r2.b()     // Catch:{ all -> 0x01b8 }
            java.lang.String r2 = "exception_modules"
            java.lang.String r3 = "oom_callback"
            java.lang.String[] r2 = new java.lang.String[]{r2, r3}     // Catch:{ all -> 0x01b8 }
            int r2 = com.apm.insight.runtime.a.a((java.lang.String[]) r2)     // Catch:{ all -> 0x01b8 }
            if (r2 != r13) goto L_0x0104
            r19 = r13
            goto L_0x0106
        L_0x0104:
            r19 = r1
        L_0x0106:
            if (r9 == 0) goto L_0x0119
            if (r19 == 0) goto L_0x0119
            r1 = r20
            r2 = r21
            r3 = r22
            r4 = r17
            r5 = r11
            r1.a((java.lang.Thread) r2, (java.lang.Throwable) r3, (boolean) r4, (long) r5)     // Catch:{ all -> 0x0117 }
            goto L_0x0119
        L_0x0117:
            r0 = move-exception
            goto L_0x00c3
        L_0x0119:
            java.lang.String r1 = "[uncaughtException] isLaunchCrash="
            java.lang.String r2 = java.lang.String.valueOf(r17)     // Catch:{ all -> 0x0117 }
            java.lang.String r1 = r1.concat(r2)     // Catch:{ all -> 0x0117 }
            com.apm.insight.a.a((java.lang.Object) r1)     // Catch:{ all -> 0x0117 }
            com.apm.insight.a.a.a()     // Catch:{ all -> 0x0117 }
            boolean r1 = b(r21, r22)     // Catch:{ all -> 0x0117 }
            if (r1 == 0) goto L_0x015e
            com.apm.insight.g.c r8 = r7.c     // Catch:{ all -> 0x0117 }
            if (r8 == 0) goto L_0x015e
            if (r17 == 0) goto L_0x015e
            r2 = r9
            r3 = r10
            r9 = r11
            r5 = r11
            r11 = r21
            r12 = r22
            r4 = r13
            r13 = r0
            r14 = r3
            r15 = r18
            r8.a(r9, r11, r12, r13, r14, r15)     // Catch:{ all -> 0x015b }
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ all -> 0x015b }
            java.lang.String r1 = "[uncaughtException] mLaunchCrashDisposer "
            r0.<init>(r1)     // Catch:{ all -> 0x015b }
            java.lang.String r1 = r22.toString()     // Catch:{ all -> 0x015b }
            r0.append(r1)     // Catch:{ all -> 0x015b }
            java.lang.String r0 = r0.toString()     // Catch:{ all -> 0x015b }
            com.apm.insight.a.a((java.lang.Object) r0)     // Catch:{ all -> 0x015b }
            goto L_0x0189
        L_0x015b:
            r0 = move-exception
            goto L_0x00c6
        L_0x015e:
            r2 = r9
            r3 = r10
            r5 = r11
            r4 = r13
            if (r1 == 0) goto L_0x0189
            com.apm.insight.g.c r8 = r7.d     // Catch:{ all -> 0x015b }
            if (r8 == 0) goto L_0x0189
            r9 = r5
            r11 = r21
            r12 = r22
            r13 = r0
            r14 = r3
            r15 = r18
            r8.a(r9, r11, r12, r13, r14, r15)     // Catch:{ all -> 0x015b }
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ all -> 0x015b }
            java.lang.String r1 = "[uncaughtException] mLaunchCrashDisposer "
            r0.<init>(r1)     // Catch:{ all -> 0x015b }
            java.lang.String r1 = r22.toString()     // Catch:{ all -> 0x015b }
            r0.append(r1)     // Catch:{ all -> 0x015b }
            java.lang.String r0 = r0.toString()     // Catch:{ all -> 0x015b }
            com.apm.insight.a.a((java.lang.Object) r0)     // Catch:{ all -> 0x015b }
        L_0x0189:
            if (r18 != 0) goto L_0x01a4
            if (r2 == 0) goto L_0x019a
            if (r19 != 0) goto L_0x019a
            r1 = r20
            r2 = r21
            r3 = r22
            r4 = r17
            r1.a((java.lang.Thread) r2, (java.lang.Throwable) r3, (boolean) r4, (long) r5)     // Catch:{ all -> 0x01e7 }
        L_0x019a:
            e()     // Catch:{ all -> 0x01e7 }
        L_0x019d:
            r20.d()     // Catch:{ all -> 0x01e7 }
            r20.c(r21, r22)     // Catch:{ all -> 0x01e7 }
            goto L_0x01e7
        L_0x01a4:
            monitor-enter(r20)
            int r0 = r7.f     // Catch:{ all -> 0x01b5 }
            int r0 = r0 - r4
            r7.f = r0     // Catch:{ all -> 0x01b5 }
            int r0 = r7.e     // Catch:{ all -> 0x01b5 }
            int r0 = r0 - r4
            r7.e = r0     // Catch:{ all -> 0x01b5 }
            monitor-exit(r20)     // Catch:{ all -> 0x01b5 }
            java.lang.Throwable r0 = g()
            return r0
        L_0x01b5:
            r0 = move-exception
            monitor-exit(r20)     // Catch:{ all -> 0x01b5 }
            throw r0
        L_0x01b8:
            r0 = move-exception
            r2 = r9
            r5 = r11
            r4 = r13
            r19 = r1
            goto L_0x00c6
        L_0x01c0:
            r0 = move-exception
            r2 = r9
            r5 = r11
            r4 = r13
            r19 = r1
        L_0x01c6:
            boolean r3 = com.apm.insight.l.m.c((java.lang.Throwable) r0)     // Catch:{ all -> 0x01d0 }
            if (r3 != 0) goto L_0x01d2
            com.apm.insight.a.a((java.lang.Throwable) r0)     // Catch:{ all -> 0x01d0 }
            goto L_0x01d2
        L_0x01d0:
            r0 = move-exception
            goto L_0x01fc
        L_0x01d2:
            if (r1 != 0) goto L_0x01e8
            if (r2 == 0) goto L_0x01e3
            if (r19 != 0) goto L_0x01e3
            r1 = r20
            r2 = r21
            r3 = r22
            r4 = r17
            r1.a((java.lang.Thread) r2, (java.lang.Throwable) r3, (boolean) r4, (long) r5)     // Catch:{ all -> 0x01e7 }
        L_0x01e3:
            e()     // Catch:{ all -> 0x01e7 }
            goto L_0x019d
        L_0x01e7:
            return r16
        L_0x01e8:
            monitor-enter(r20)
            int r0 = r7.f     // Catch:{ all -> 0x01f9 }
            int r0 = r0 - r4
            r7.f = r0     // Catch:{ all -> 0x01f9 }
            int r0 = r7.e     // Catch:{ all -> 0x01f9 }
            int r0 = r0 - r4
            r7.e = r0     // Catch:{ all -> 0x01f9 }
            monitor-exit(r20)     // Catch:{ all -> 0x01f9 }
            java.lang.Throwable r0 = g()
            return r0
        L_0x01f9:
            r0 = move-exception
            monitor-exit(r20)     // Catch:{ all -> 0x01f9 }
            throw r0
        L_0x01fc:
            if (r1 != 0) goto L_0x0217
            if (r2 == 0) goto L_0x020d
            if (r19 != 0) goto L_0x020d
            r1 = r20
            r2 = r21
            r3 = r22
            r4 = r17
            r1.a((java.lang.Thread) r2, (java.lang.Throwable) r3, (boolean) r4, (long) r5)     // Catch:{ all -> 0x0216 }
        L_0x020d:
            e()     // Catch:{ all -> 0x0216 }
            r20.d()     // Catch:{ all -> 0x0216 }
            r20.c(r21, r22)     // Catch:{ all -> 0x0216 }
        L_0x0216:
            throw r0
        L_0x0217:
            monitor-enter(r20)
            int r0 = r7.f     // Catch:{ all -> 0x0228 }
            int r0 = r0 - r4
            r7.f = r0     // Catch:{ all -> 0x0228 }
            int r0 = r7.e     // Catch:{ all -> 0x0228 }
            int r0 = r0 - r4
            r7.e = r0     // Catch:{ all -> 0x0228 }
            monitor-exit(r20)     // Catch:{ all -> 0x0228 }
            java.lang.Throwable r0 = g()
            return r0
        L_0x0228:
            r0 = move-exception
            monitor-exit(r20)     // Catch:{ all -> 0x0228 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.g.a.a(java.lang.Thread, java.lang.Throwable):java.lang.Throwable");
    }

    public static boolean b() {
        return i;
    }

    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:27:0x00ec */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00fb A[Catch:{ all -> 0x0101, all -> 0x011c }] */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0103 A[Catch:{ all -> 0x0101, all -> 0x011c }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private java.lang.String a(java.io.File r4, java.lang.Throwable r5, java.lang.Thread r6, boolean r7) {
        /*
            r3 = this;
            java.lang.String r0 = r4.getAbsolutePath()
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Object> r1 = r3.h
            java.lang.String r2 = r4.getName()
            r1.put(r2, r4)
            java.io.File r1 = r4.getParentFile()     // Catch:{ all -> 0x001a }
            r1.mkdirs()     // Catch:{ all -> 0x001a }
            r4.createNewFile()     // Catch:{ all -> 0x001a }
            com.apm.insight.nativecrash.NativeImpl.c(r0)     // Catch:{ all -> 0x001a }
        L_0x001a:
            java.lang.String r1 = "\n"
            r2 = 0
            if (r7 == 0) goto L_0x0076
            int r4 = com.apm.insight.nativecrash.NativeImpl.h(r0)
            if (r4 <= 0) goto L_0x0153
            com.apm.insight.e.g()     // Catch:{ all -> 0x0066 }
            java.lang.String r7 = com.apm.insight.l.a.b()     // Catch:{ all -> 0x0066 }
            com.apm.insight.nativecrash.NativeImpl.a(r4, r7)     // Catch:{ all -> 0x0066 }
            com.apm.insight.nativecrash.NativeImpl.a(r4, r1)     // Catch:{ all -> 0x0066 }
            java.lang.String r7 = r5.getMessage()     // Catch:{ all -> 0x0066 }
            com.apm.insight.nativecrash.NativeImpl.a(r4, r7)     // Catch:{ all -> 0x0066 }
            com.apm.insight.nativecrash.NativeImpl.a(r4, r1)     // Catch:{ all -> 0x0066 }
            java.lang.Class r7 = r5.getClass()     // Catch:{ all -> 0x0066 }
            java.lang.String r7 = r7.getName()     // Catch:{ all -> 0x0066 }
            com.apm.insight.nativecrash.NativeImpl.a(r4, r7)     // Catch:{ all -> 0x0066 }
            java.lang.String r7 = r5.getMessage()     // Catch:{ all -> 0x0066 }
            if (r7 == 0) goto L_0x0059
            java.lang.String r7 = ": "
            com.apm.insight.nativecrash.NativeImpl.a(r4, r7)     // Catch:{ all -> 0x0066 }
            java.lang.String r7 = r5.getMessage()     // Catch:{ all -> 0x0066 }
            com.apm.insight.nativecrash.NativeImpl.a(r4, r7)     // Catch:{ all -> 0x0066 }
        L_0x0059:
            com.apm.insight.nativecrash.NativeImpl.a(r4, r1)     // Catch:{ all -> 0x0066 }
            java.lang.String r6 = r6.getName()     // Catch:{ all -> 0x0066 }
            com.apm.insight.nativecrash.NativeImpl.a(r4, r6)     // Catch:{ all -> 0x0066 }
            com.apm.insight.nativecrash.NativeImpl.a(r4, r1)     // Catch:{ all -> 0x0066 }
        L_0x0066:
            java.lang.String r6 = "stack:"
            com.apm.insight.nativecrash.NativeImpl.a(r4, r6)     // Catch:{ all -> 0x006e }
            com.apm.insight.nativecrash.NativeImpl.a(r4, r1)     // Catch:{ all -> 0x006e }
        L_0x006e:
            com.apm.insight.l.m.a((java.lang.Throwable) r5, (int) r4)
            com.apm.insight.nativecrash.NativeImpl.b((int) r4)
            goto L_0x0153
        L_0x0076:
            java.io.FileOutputStream r7 = new java.io.FileOutputStream     // Catch:{ all -> 0x0153 }
            r0 = 1
            r7.<init>(r4, r0)     // Catch:{ all -> 0x0153 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x00e3 }
            r4.<init>()     // Catch:{ all -> 0x00e3 }
            com.apm.insight.e.g()     // Catch:{ all -> 0x00e3 }
            java.lang.String r0 = com.apm.insight.l.a.b()     // Catch:{ all -> 0x00e3 }
            r4.append(r0)     // Catch:{ all -> 0x00e3 }
            r4.append(r1)     // Catch:{ all -> 0x00e3 }
            java.lang.String r4 = r4.toString()     // Catch:{ all -> 0x00e3 }
            byte[] r4 = r4.getBytes()     // Catch:{ all -> 0x00e3 }
            r7.write(r4)     // Catch:{ all -> 0x00e3 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x00e3 }
            r4.<init>()     // Catch:{ all -> 0x00e3 }
            java.lang.String r0 = r5.getMessage()     // Catch:{ all -> 0x00e3 }
            r4.append(r0)     // Catch:{ all -> 0x00e3 }
            r4.append(r1)     // Catch:{ all -> 0x00e3 }
            java.lang.String r4 = r4.toString()     // Catch:{ all -> 0x00e3 }
            byte[] r4 = r4.getBytes()     // Catch:{ all -> 0x00e3 }
            r7.write(r4)     // Catch:{ all -> 0x00e3 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x00e3 }
            r4.<init>()     // Catch:{ all -> 0x00e3 }
            r4.append(r5)     // Catch:{ all -> 0x00e3 }
            r4.append(r1)     // Catch:{ all -> 0x00e3 }
            java.lang.String r4 = r4.toString()     // Catch:{ all -> 0x00e3 }
            byte[] r4 = r4.getBytes()     // Catch:{ all -> 0x00e3 }
            r7.write(r4)     // Catch:{ all -> 0x00e3 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x00e3 }
            r4.<init>()     // Catch:{ all -> 0x00e3 }
            java.lang.String r6 = r6.getName()     // Catch:{ all -> 0x00e3 }
            r4.append(r6)     // Catch:{ all -> 0x00e3 }
            r4.append(r1)     // Catch:{ all -> 0x00e3 }
            java.lang.String r4 = r4.toString()     // Catch:{ all -> 0x00e3 }
            byte[] r4 = r4.getBytes()     // Catch:{ all -> 0x00e3 }
            r7.write(r4)     // Catch:{ all -> 0x00e3 }
        L_0x00e3:
            java.lang.String r4 = "stack:\n"
            byte[] r4 = r4.getBytes()     // Catch:{ all -> 0x00ec }
            r7.write(r4)     // Catch:{ all -> 0x00ec }
        L_0x00ec:
            java.io.PrintStream r4 = new java.io.PrintStream     // Catch:{ all -> 0x0101 }
            r4.<init>(r7)     // Catch:{ all -> 0x0101 }
            android.os.Looper r6 = android.os.Looper.getMainLooper()     // Catch:{ all -> 0x0101 }
            android.os.Looper r0 = android.os.Looper.myLooper()     // Catch:{ all -> 0x0101 }
            if (r6 != r0) goto L_0x0103
            com.apm.insight.g.a$1 r6 = new com.apm.insight.g.a$1     // Catch:{ all -> 0x0101 }
            r6.<init>()     // Catch:{ all -> 0x0101 }
            goto L_0x0108
        L_0x0101:
            r4 = move-exception
            goto L_0x0113
        L_0x0103:
            com.apm.insight.l.e$a r6 = new com.apm.insight.l.e$a     // Catch:{ all -> 0x0101 }
            r6.<init>()     // Catch:{ all -> 0x0101 }
        L_0x0108:
            java.lang.String r2 = com.apm.insight.l.m.a(r5, r4, r6)     // Catch:{ all -> 0x0101 }
            com.apm.insight.a.a((java.io.Closeable) r7)     // Catch:{ all -> 0x0101 }
        L_0x010f:
            com.apm.insight.a.a((java.io.Closeable) r7)
            goto L_0x0153
        L_0x0113:
            java.io.PrintStream r6 = new java.io.PrintStream     // Catch:{ all -> 0x011c }
            r6.<init>(r7)     // Catch:{ all -> 0x011c }
            r5.printStackTrace(r6)     // Catch:{ all -> 0x011c }
            goto L_0x010f
        L_0x011c:
            r5 = move-exception
            java.lang.String r6 = "err:\n"
            byte[] r6 = r6.getBytes()     // Catch:{ all -> 0x010f }
            r7.write(r6)     // Catch:{ all -> 0x010f }
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ all -> 0x010f }
            r6.<init>()     // Catch:{ all -> 0x010f }
            r6.append(r4)     // Catch:{ all -> 0x010f }
            r6.append(r1)     // Catch:{ all -> 0x010f }
            java.lang.String r4 = r6.toString()     // Catch:{ all -> 0x010f }
            byte[] r4 = r4.getBytes()     // Catch:{ all -> 0x010f }
            r7.write(r4)     // Catch:{ all -> 0x010f }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x010f }
            r4.<init>()     // Catch:{ all -> 0x010f }
            r4.append(r5)     // Catch:{ all -> 0x010f }
            r4.append(r1)     // Catch:{ all -> 0x010f }
            java.lang.String r4 = r4.toString()     // Catch:{ all -> 0x010f }
            byte[] r4 = r4.getBytes()     // Catch:{ all -> 0x010f }
            r7.write(r4)     // Catch:{ all -> 0x010f }
            goto L_0x010f
        L_0x0153:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.g.a.a(java.io.File, java.lang.Throwable, java.lang.Thread, boolean):java.lang.String");
    }

    public final void a(Thread thread, Throwable th, boolean z, com.apm.insight.entity.a aVar) {
        List<ICrashCallback> list;
        CrashType crashType;
        if (z) {
            list = l.a().b();
            crashType = CrashType.LAUNCH;
        } else {
            list = l.a().c();
            crashType = CrashType.JAVA;
        }
        for (ICrashCallback next : list) {
            long uptimeMillis = SystemClock.uptimeMillis();
            try {
                if (next instanceof b) {
                    ((b) next).a(crashType, com.apm.insight.l.m.a(th), thread, this.k);
                } else {
                    next.onCrash(crashType, com.apm.insight.l.m.a(th), thread);
                }
                aVar.b("callback_cost_" + next.getClass().getName(), String.valueOf(SystemClock.uptimeMillis() - uptimeMillis));
            } catch (Throwable th2) {
                com.apm.insight.a.b(th2);
                aVar.b("callback_err_".concat(next.getClass().getName()), String.valueOf(SystemClock.uptimeMillis() - uptimeMillis));
            }
        }
    }

    private void a(Thread thread, Throwable th, boolean z, long j2) {
        List<IOOMCallback> a2 = l.a().a();
        CrashType crashType = z ? CrashType.LAUNCH : CrashType.JAVA;
        for (IOOMCallback next : a2) {
            try {
                if (next instanceof b) {
                    ((b) next).a(crashType, th, thread, j2, this.k);
                } else {
                    next.onCrash(crashType, th, thread, j2);
                }
            } catch (Throwable th2) {
                com.apm.insight.a.b(th2);
            }
        }
    }

    public final void a(String str) {
        this.g.put(str, new Object());
    }

    public static void a(final Throwable th) {
        if (th != null) {
            try {
                m.a().a((Runnable) new Runnable() {
                    public final void run() {
                        try {
                            com.apm.insight.entity.a a2 = com.apm.insight.entity.a.a(System.currentTimeMillis(), e.g(), th);
                            a2.a("userdefine", (Object) 1);
                            com.apm.insight.entity.a a3 = com.apm.insight.runtime.a.f.a().a(CrashType.CUSTOM_JAVA, a2);
                            if (a3 != null) {
                                d.a().c(a3.c());
                            }
                        } catch (Throwable unused) {
                        }
                    }
                });
            } catch (Throwable unused) {
            }
        }
    }

    public static void a(long j2) {
        l = j2;
    }
}
