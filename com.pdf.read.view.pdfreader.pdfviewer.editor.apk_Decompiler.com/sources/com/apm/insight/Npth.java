package com.apm.insight;

import android.app.Application;
import android.content.Context;
import com.apm.insight.b.h;
import com.apm.insight.b.i;
import com.apm.insight.g.a;
import com.apm.insight.runtime.ConfigManager;
import com.apm.insight.runtime.l;
import java.util.Map;

public final class Npth {
    private static boolean sInit;

    public static void addAttachLongUserData(AttachUserData attachUserData, CrashType crashType) {
        if (attachUserData != null) {
            e.b().b(attachUserData, crashType);
        }
    }

    public static void addAttachUserData(AttachUserData attachUserData, CrashType crashType) {
        if (attachUserData != null) {
            e.b().a(attachUserData, crashType);
        }
    }

    public static void addTags(Map<? extends String, ? extends String> map) {
        if (map != null && !map.isEmpty()) {
            e.b().a(map);
        }
    }

    public static void checkInnerNpth(boolean z) {
        l.c(z);
    }

    public static void dumpHprof(String str) {
        l.c(str);
    }

    public static void enableALogCollector$422740a0$2ccf6887(String str, i.a aVar, i.a aVar2) {
        l.a(str, aVar, aVar2);
    }

    public static void enableActivityDump(boolean z) {
        e.e(z);
    }

    public static void enableAnrInfo(boolean z) {
        l.b(z);
    }

    public static void enableLoopMonitor(boolean z) {
        l.a(z);
    }

    public static void enableMessageDump(boolean z) {
        e.f(z);
    }

    public static void enableNativeDump(boolean z) {
        l.d(z);
    }

    public static void enableThreadsBoost() {
        e.l();
    }

    public static ConfigManager getConfigManager() {
        return e.i();
    }

    public static boolean hasCrash() {
        return l.l();
    }

    public static boolean hasCrashWhenJavaCrash() {
        return l.m();
    }

    public static boolean hasCrashWhenNativeCrash() {
        return l.n();
    }

    public static synchronized void init(Context context, ICommonParams iCommonParams) {
        synchronized (Npth.class) {
            init(context, iCommonParams, true, false, false);
        }
    }

    public static synchronized void initMiniApp(Context context, ICommonParams iCommonParams) {
        synchronized (Npth.class) {
            e.o();
            init(context, iCommonParams, true, false, true, true);
        }
    }

    public static boolean isANREnable() {
        return l.c();
    }

    public static boolean isInit() {
        return sInit;
    }

    public static boolean isJavaCrashEnable() {
        return l.b();
    }

    public static boolean isNativeCrashEnable() {
        return l.d();
    }

    public static boolean isRunning() {
        return l.i();
    }

    public static boolean isStopUpload() {
        return l.o();
    }

    public static void openANRMonitor() {
        l.g();
    }

    public static void openJavaCrashMonitor() {
        l.f();
    }

    public static boolean openNativeCrashMonitor() {
        return l.h();
    }

    public static void registerCrashCallback(ICrashCallback iCrashCallback, CrashType crashType) {
        l.a(iCrashCallback, crashType);
    }

    public static void registerOOMCallback(IOOMCallback iOOMCallback) {
        l.a(iOOMCallback);
    }

    public static void registerSdk(int i, String str) {
        e.a(i, str);
    }

    public static void removeAttachLongUserData(AttachUserData attachUserData, CrashType crashType) {
        if (attachUserData != null) {
            e.b().b(crashType, attachUserData);
        }
    }

    public static void removeAttachUserData(AttachUserData attachUserData, CrashType crashType) {
        if (attachUserData != null) {
            e.b().a(crashType, attachUserData);
        }
    }

    public static void reportDartError(String str) {
        l.a(str);
    }

    public static void reportDartError$1703a8c9(String str, Map<? extends String, ? extends String> map, Map<String, String> map2, h.a aVar) {
        l.a(str, map, map2, aVar);
    }

    public static void reportDartError$721849be(String str, Map<? extends String, ? extends String> map, Map<String, String> map2, Map<String, String> map3, h.a aVar) {
        l.a(str, map, map2, map3, aVar);
    }

    @Deprecated
    public static void reportError(Throwable th) {
        l.a(th);
    }

    public static void setAlogFlushAddr(long j) {
        l.k();
    }

    public static void setAlogFlushV2Addr(long j) {
        l.a(j);
    }

    public static void setAlogLogDirAddr(long j) {
        l.b(j);
    }

    public static void setAlogWriteAddr(long j) {
    }

    public static void setAnrInfoFileObserver$28c38359(String str, h.a aVar) {
        l.a(str, aVar);
    }

    public static void setApplication(Application application) {
        e.a(application);
    }

    @Deprecated
    public static void setAttachUserData(AttachUserData attachUserData, CrashType crashType) {
        if (attachUserData != null) {
            e.b().a(attachUserData, crashType);
        }
    }

    public static void setBusiness(String str) {
        if (str != null) {
            e.a(str);
        }
    }

    public static void setCrashFilter(ICrashFilter iCrashFilter) {
        e.b().a(iCrashFilter);
    }

    public static void setCrashWaitTime(long j) {
        a.a(j);
    }

    public static void setCurProcessName(String str) {
        com.apm.insight.l.a.a(str);
    }

    public static void setEncryptImpl$22f2d42e(i.a aVar) {
        l.a(aVar);
    }

    public static void setLogcatImpl$4df9fca2(h.a aVar) {
        l.a(aVar);
    }

    public static void setRequestIntercept$5f954c60(h.a aVar) {
        l.b(aVar);
    }

    public static void stopAnr() {
        l.j();
    }

    public static void stopUpload() {
        l.p();
    }

    public static void unregisterCrashCallback(ICrashCallback iCrashCallback, CrashType crashType) {
        l.b(iCrashCallback, crashType);
    }

    public static void unregisterOOMCallback(IOOMCallback iOOMCallback, CrashType crashType) {
        l.b(iOOMCallback);
    }

    @Deprecated
    public static void reportError(String str) {
        l.b(str);
    }

    public static synchronized void init(Context context, ICommonParams iCommonParams, boolean z, boolean z2, boolean z3) {
        synchronized (Npth.class) {
            init(context, iCommonParams, z, z, z2, z3);
        }
    }

    public static synchronized void initMiniApp(Context context, ICommonParams iCommonParams, int i, String str) {
        synchronized (Npth.class) {
            e.o();
            e.b(i, str);
            init(context, iCommonParams, true, true, true, true);
        }
    }

    public static synchronized void init(Context context, ICommonParams iCommonParams, boolean z, boolean z2, boolean z3, boolean z4) {
        synchronized (Npth.class) {
            init(context, iCommonParams, z, z2, z3, z4, 0);
        }
    }

    public static synchronized void init(Context context, ICommonParams iCommonParams, boolean z, boolean z2, boolean z3, boolean z4, long j) {
        Application application;
        Context context2 = context;
        synchronized (Npth.class) {
            try {
                if (e.h() != null) {
                    application = e.h();
                } else if (context2 instanceof Application) {
                    application = (Application) context2;
                    if (application.getBaseContext() == null) {
                        throw new IllegalArgumentException("The Application passed in when init has not been attached, please pass a attachBaseContext as param and call Npth.setApplication(Application) before init.");
                    }
                } else {
                    application = (Application) context.getApplicationContext();
                    if (application == null) {
                        throw new IllegalArgumentException("Can not get the Application instance since a baseContext was passed in when init, please call Npth.setApplication(Application) before init.");
                    } else if (application.getBaseContext() != null) {
                        context2 = application.getBaseContext();
                    }
                }
                init(application, context2, iCommonParams, z, z2, z3, z4, j);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0067, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static synchronized void init(android.app.Application r0, android.content.Context r1, com.apm.insight.ICommonParams r2, boolean r3, boolean r4, boolean r5, boolean r6, long r7) {
        /*
            java.lang.Class<com.apm.insight.Npth> r3 = com.apm.insight.Npth.class
            monitor-enter(r3)
            boolean r4 = sInit     // Catch:{ all -> 0x0064 }
            if (r4 == 0) goto L_0x0009
            monitor-exit(r3)
            return
        L_0x0009:
            r4 = 1
            sInit = r4     // Catch:{ all -> 0x0064 }
            com.apm.insight.runtime.l.a((android.app.Application) r0, (android.content.Context) r1)     // Catch:{ all -> 0x0064 }
            com.apm.insight.e.a(r0, r1, r2)     // Catch:{ all -> 0x0064 }
            com.apm.insight.nativecrash.b r0 = com.apm.insight.e.a()     // Catch:{ all -> 0x0064 }
            java.util.Map r0 = r0.a()     // Catch:{ all -> 0x0064 }
            java.lang.String r2 = "update_version_code"
            java.lang.Object r2 = r0.get(r2)     // Catch:{ all -> 0x0064 }
            r4 = 0
            int r2 = com.apm.insight.l.c.AnonymousClass1.a(r2, r4)     // Catch:{ all -> 0x0064 }
            java.lang.String r4 = "aid"
            java.lang.Object r4 = r0.get(r4)     // Catch:{ all -> 0x0064 }
            r5 = 4444(0x115c, float:6.227E-42)
            int r4 = com.apm.insight.l.c.AnonymousClass1.a(r4, r5)     // Catch:{ all -> 0x0064 }
            java.lang.String r5 = "app_version"
            java.lang.Object r5 = r0.get(r5)     // Catch:{ all -> 0x0064 }
            java.lang.String r5 = java.lang.String.valueOf(r5)     // Catch:{ all -> 0x0064 }
            java.lang.String r4 = java.lang.String.valueOf(r4)     // Catch:{ all -> 0x0064 }
            long r6 = (long) r2     // Catch:{ all -> 0x0064 }
            com.apm.insight.MonitorCrash r1 = com.apm.insight.MonitorCrash.init(r1, r4, r6, r5)     // Catch:{ all -> 0x0064 }
            if (r1 == 0) goto L_0x0066
            com.apm.insight.MonitorCrash$Config r1 = r1.config()     // Catch:{ all -> 0x0064 }
            com.apm.insight.nativecrash.b r2 = com.apm.insight.e.a()     // Catch:{ all -> 0x0064 }
            java.lang.String r2 = r2.d()     // Catch:{ all -> 0x0064 }
            com.apm.insight.MonitorCrash$Config r1 = r1.setDeviceId(r2)     // Catch:{ all -> 0x0064 }
            java.lang.String r2 = "channel"
            java.lang.Object r0 = r0.get(r2)     // Catch:{ all -> 0x0064 }
            java.lang.String r0 = java.lang.String.valueOf(r0)     // Catch:{ all -> 0x0064 }
            r1.setChannel(r0)     // Catch:{ all -> 0x0064 }
            goto L_0x0066
        L_0x0064:
            r0 = move-exception
            goto L_0x0068
        L_0x0066:
            monitor-exit(r3)
            return
        L_0x0068:
            monitor-exit(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.Npth.init(android.app.Application, android.content.Context, com.apm.insight.ICommonParams, boolean, boolean, boolean, boolean, long):void");
    }
}
