package com.apm.insight.nativecrash;

import android.os.Looper;
import android.text.TextUtils;
import com.apm.insight.CrashType;
import com.apm.insight.ICrashCallback;
import com.apm.insight.b;
import com.apm.insight.c;
import com.apm.insight.l.m;
import com.apm.insight.runtime.j;
import com.apm.insight.runtime.l;
import com.ironsource.d9;
import java.util.Map;

public class NativeCrashCollector {
    public static int a() {
        return 6;
    }

    /* access modifiers changed from: private */
    public static String b(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (d9.h.Z.equalsIgnoreCase(str)) {
            return m.a(Looper.getMainLooper().getThread().getStackTrace());
        }
        ThreadGroup threadGroup = Looper.getMainLooper().getThread().getThreadGroup();
        int activeCount = threadGroup.activeCount();
        Thread[] threadArr = new Thread[((activeCount / 2) + activeCount)];
        int enumerate = threadGroup.enumerate(threadArr);
        for (int i = 0; i < enumerate; i++) {
            String name = threadArr[i].getName();
            if (!TextUtils.isEmpty(name) && (name.equals(str) || name.startsWith(str) || name.endsWith(str))) {
                return m.a(threadArr[i].getStackTrace());
            }
        }
        try {
            for (Map.Entry next : Thread.getAllStackTraces().entrySet()) {
                String name2 = ((Thread) next.getKey()).getName();
                if (!name2.equals(str) && !name2.startsWith(str)) {
                    if (name2.endsWith(str)) {
                    }
                }
                return m.a((StackTraceElement[]) next.getValue());
            }
        } catch (Throwable th) {
            c.a();
            j.a(th, "NPTH_CATCH");
        }
        return "";
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(6:6|7|8|9|10|11) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:10:0x005d */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void onNativeCrash(final java.lang.String r11) {
        /*
            java.lang.String r0 = "crash_cost"
            java.lang.String r1 = ""
            long r2 = java.lang.System.currentTimeMillis()
            java.lang.String r4 = "[onNativeCrash] enter"
            com.apm.insight.a.a((java.lang.Object) r4)
            r4 = 0
            com.apm.insight.k.b r5 = com.apm.insight.k.b.a()     // Catch:{ all -> 0x007e }
            r5.b()     // Catch:{ all -> 0x007e }
            java.io.File r5 = new java.io.File     // Catch:{ all -> 0x007e }
            java.io.File r6 = com.apm.insight.l.j.a()     // Catch:{ all -> 0x007e }
            java.lang.String r7 = com.apm.insight.e.f()     // Catch:{ all -> 0x007e }
            r5.<init>(r6, r7)     // Catch:{ all -> 0x007e }
            java.io.File r5 = com.apm.insight.l.j.e((java.io.File) r5)     // Catch:{ all -> 0x007e }
            com.apm.insight.runtime.a.f r6 = com.apm.insight.runtime.a.f.a()     // Catch:{ all -> 0x007e }
            com.apm.insight.CrashType r7 = com.apm.insight.CrashType.NATIVE     // Catch:{ all -> 0x007e }
            com.apm.insight.nativecrash.NativeCrashCollector$1 r8 = new com.apm.insight.nativecrash.NativeCrashCollector$1     // Catch:{ all -> 0x007e }
            r8.<init>(r11, r5, r2)     // Catch:{ all -> 0x007e }
            com.apm.insight.entity.a r6 = r6.a((com.apm.insight.CrashType) r7, (com.apm.insight.runtime.a.c.a) r8)     // Catch:{ all -> 0x007e }
            org.json.JSONObject r7 = r6.c()     // Catch:{ all -> 0x007e }
            if (r7 == 0) goto L_0x0080
            int r8 = r7.length()     // Catch:{ all -> 0x007e }
            if (r8 == 0) goto L_0x0080
            long r8 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x007e }
            long r2 = r8 - r2
            java.lang.String r10 = "java_end"
            r7.put(r10, r8)     // Catch:{ all -> 0x005d }
            java.lang.String r8 = java.lang.String.valueOf(r2)     // Catch:{ all -> 0x005d }
            r6.b((java.lang.String) r0, (java.lang.String) r8)     // Catch:{ all -> 0x005d }
            r8 = 1000(0x3e8, double:4.94E-321)
            long r2 = r2 / r8
            java.lang.String r2 = java.lang.String.valueOf(r2)     // Catch:{ all -> 0x005d }
            r6.a((java.lang.String) r0, (java.lang.String) r2)     // Catch:{ all -> 0x005d }
        L_0x005d:
            java.io.File r0 = new java.io.File     // Catch:{ all -> 0x007e }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x007e }
            r2.<init>()     // Catch:{ all -> 0x007e }
            java.lang.String r3 = r5.getAbsolutePath()     // Catch:{ all -> 0x007e }
            r2.append(r3)     // Catch:{ all -> 0x007e }
            java.lang.String r3 = ".tmp"
            r2.append(r3)     // Catch:{ all -> 0x007e }
            java.lang.String r2 = r2.toString()     // Catch:{ all -> 0x007e }
            r0.<init>(r2)     // Catch:{ all -> 0x007e }
            com.apm.insight.l.f.a((java.io.File) r0, (org.json.JSONObject) r7)     // Catch:{ all -> 0x007e }
            r0.renameTo(r5)     // Catch:{ all -> 0x007e }
            goto L_0x0080
        L_0x007e:
            r0 = move-exception
            goto L_0x00b3
        L_0x0080:
            com.apm.insight.runtime.c r0 = com.apm.insight.runtime.l.a()     // Catch:{ all -> 0x00af }
            java.util.List r0 = r0.d()     // Catch:{ all -> 0x00af }
            boolean r0 = r0.isEmpty()     // Catch:{ all -> 0x00af }
            if (r0 != 0) goto L_0x00ae
            java.io.File r0 = new java.io.File     // Catch:{ all -> 0x00af }
            java.io.File r2 = com.apm.insight.l.j.a()     // Catch:{ all -> 0x00af }
            java.lang.String r3 = com.apm.insight.e.f()     // Catch:{ all -> 0x00af }
            r0.<init>(r2, r3)     // Catch:{ all -> 0x00af }
            com.apm.insight.nativecrash.c r2 = new com.apm.insight.nativecrash.c     // Catch:{ all -> 0x00af }
            r2.<init>(r0)     // Catch:{ all -> 0x00af }
            r2.b(r0)     // Catch:{ all -> 0x00af }
            java.lang.String r0 = r2.c()     // Catch:{ all -> 0x00af }
            java.lang.String r2 = r2.a()     // Catch:{ all -> 0x00af }
            a(r0, r2, r11)     // Catch:{ all -> 0x00af }
        L_0x00ae:
            return
        L_0x00af:
            a(r1, r4, r11)
            return
        L_0x00b3:
            com.apm.insight.c.a()     // Catch:{ all -> 0x00ee }
            java.lang.String r2 = "NPTH_CATCH"
            com.apm.insight.runtime.j.a(r0, r2)     // Catch:{ all -> 0x00ee }
            com.apm.insight.runtime.c r0 = com.apm.insight.runtime.l.a()     // Catch:{ all -> 0x00ea }
            java.util.List r0 = r0.d()     // Catch:{ all -> 0x00ea }
            boolean r0 = r0.isEmpty()     // Catch:{ all -> 0x00ea }
            if (r0 != 0) goto L_0x00e9
            java.io.File r0 = new java.io.File     // Catch:{ all -> 0x00ea }
            java.io.File r2 = com.apm.insight.l.j.a()     // Catch:{ all -> 0x00ea }
            java.lang.String r3 = com.apm.insight.e.f()     // Catch:{ all -> 0x00ea }
            r0.<init>(r2, r3)     // Catch:{ all -> 0x00ea }
            com.apm.insight.nativecrash.c r2 = new com.apm.insight.nativecrash.c     // Catch:{ all -> 0x00ea }
            r2.<init>(r0)     // Catch:{ all -> 0x00ea }
            r2.b(r0)     // Catch:{ all -> 0x00ea }
            java.lang.String r0 = r2.c()     // Catch:{ all -> 0x00ea }
            java.lang.String r2 = r2.a()     // Catch:{ all -> 0x00ea }
            a(r0, r2, r11)     // Catch:{ all -> 0x00ea }
        L_0x00e9:
            return
        L_0x00ea:
            a(r1, r4, r11)
            return
        L_0x00ee:
            r0 = move-exception
            com.apm.insight.runtime.c r2 = com.apm.insight.runtime.l.a()     // Catch:{ all -> 0x011e }
            java.util.List r2 = r2.d()     // Catch:{ all -> 0x011e }
            boolean r2 = r2.isEmpty()     // Catch:{ all -> 0x011e }
            if (r2 != 0) goto L_0x0121
            java.io.File r2 = new java.io.File     // Catch:{ all -> 0x011e }
            java.io.File r3 = com.apm.insight.l.j.a()     // Catch:{ all -> 0x011e }
            java.lang.String r5 = com.apm.insight.e.f()     // Catch:{ all -> 0x011e }
            r2.<init>(r3, r5)     // Catch:{ all -> 0x011e }
            com.apm.insight.nativecrash.c r3 = new com.apm.insight.nativecrash.c     // Catch:{ all -> 0x011e }
            r3.<init>(r2)     // Catch:{ all -> 0x011e }
            r3.b(r2)     // Catch:{ all -> 0x011e }
            java.lang.String r2 = r3.c()     // Catch:{ all -> 0x011e }
            java.lang.String r3 = r3.a()     // Catch:{ all -> 0x011e }
            a(r2, r3, r11)     // Catch:{ all -> 0x011e }
            goto L_0x0121
        L_0x011e:
            a(r1, r4, r11)
        L_0x0121:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.nativecrash.NativeCrashCollector.onNativeCrash(java.lang.String):void");
    }

    private static void a(String str, String str2, String str3) {
        for (ICrashCallback next : l.a().d()) {
            try {
                if (next instanceof b) {
                    ((b) next).a(CrashType.NATIVE, str, str3, str2);
                } else {
                    next.onCrash(CrashType.NATIVE, str, (Thread) null);
                }
            } catch (Throwable th) {
                c.a();
                j.a(th, "NPTH_CATCH");
            }
        }
    }
}
