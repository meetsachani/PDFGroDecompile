package com.ironsource;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.text.TextUtils;
import android.util.Log;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.logger.IronLog;
import java.lang.Thread;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

public class q9 {
    private static final String k = "1.0.6";
    public static String l = "";
    /* access modifiers changed from: private */
    public final vf a;

    /* renamed from: b  reason: collision with root package name */
    private String f5079b;
    /* access modifiers changed from: private */
    public String c;
    private String d;
    /* access modifiers changed from: private */
    public String e;
    private ContextProvider f;
    public Thread.UncaughtExceptionHandler g;
    public String h;
    private String i;
    private boolean j;

    public class a implements b {
        public a() {
        }

        public void a() {
            Map<Thread, StackTraceElement[]> allStackTraces = Thread.getAllStackTraces();
            StringBuilder sb = new StringBuilder(128);
            for (Thread next : allStackTraces.keySet()) {
                StackTraceElement[] stackTrace = next.getStackTrace();
                if (stackTrace != null && stackTrace.length > 0) {
                    sb.append("*** Thread Name ");
                    sb.append(next.getName());
                    sb.append(" Thread ID ");
                    sb.append(next.getId());
                    sb.append(" (");
                    sb.append(next.getState().toString());
                    sb.append(") ***\n");
                    for (StackTraceElement stackTraceElement : stackTrace) {
                        sb.append(stackTraceElement.toString());
                        sb.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                        sb.append(next.getState().toString());
                        sb.append("\n");
                    }
                }
            }
            q9.l = sb.toString();
        }

        public void b() {
        }
    }

    public class b implements Runnable {
        final /* synthetic */ Context a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f5080b;

        public b(Context context, String str) {
            this.a = context;
            this.f5080b = str;
        }

        public void run() {
            try {
                String p = q9.this.a.p(this.a);
                if (!TextUtils.isEmpty(p)) {
                    String unused = q9.this.c = p;
                }
                String a2 = q9.this.a.a(this.a);
                if (!TextUtils.isEmpty(a2)) {
                    String unused2 = q9.this.e = a2;
                }
                SharedPreferences.Editor edit = this.a.getSharedPreferences("CRep", 0).edit();
                edit.putString("String1", q9.this.c);
                edit.putString("sId", this.f5080b);
                edit.apply();
            } catch (Exception e) {
                IronLog.INTERNAL.error(e.toString());
            }
        }
    }

    public class c extends r9 {
        public c(JSONObject jSONObject) {
            super(jSONObject);
        }
    }

    public static class d {
        static volatile q9 a = new q9((a) null);

        private d() {
        }
    }

    private q9() {
        this.j = false;
        this.a = on.U().f();
        this.f = ContextProvider.getInstance();
        Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        this.g = defaultUncaughtExceptionHandler;
        this.i = MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR;
        this.h = "https://o-crash.mediation.unity3d.com/reporter";
        Thread.setDefaultUncaughtExceptionHandler(new o9(defaultUncaughtExceptionHandler));
    }

    public static List<mc> c() {
        return null;
    }

    public static q9 d() {
        return d.a;
    }

    public Context a() {
        return this.f.getApplicationContext();
    }

    public String b() {
        return k;
    }

    public String e() {
        return this.i;
    }

    public /* synthetic */ q9(a aVar) {
        this();
    }

    private String a(Context context) {
        ConnectivityManager connectivityManager;
        if (context == null || (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) == null) {
            return "none";
        }
        try {
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
            if (networkCapabilities == null) {
                return "none";
            }
            if (networkCapabilities.hasTransport(1)) {
                return z8.f5374b;
            }
            return networkCapabilities.hasTransport(0) ? z8.g : "none";
        } catch (Exception e2) {
            IronLog.INTERNAL.error(e2.toString());
            return "none";
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:34:0x017f  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x0188  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void a(android.content.Context r17, java.util.HashSet<java.lang.String> r18) {
        /*
            r16 = this;
            r1 = r16
            r2 = r17
            android.content.Context r0 = r16.a()
            java.lang.String r3 = r1.a((android.content.Context) r0)
            java.lang.String r0 = "none"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L_0x019a
            java.lang.String r0 = "CRep"
            r4 = 0
            android.content.SharedPreferences r0 = r2.getSharedPreferences(r0, r4)
            java.lang.String r4 = r1.c
            java.lang.String r5 = "String1"
            java.lang.String r4 = r0.getString(r5, r4)
            java.lang.String r5 = r1.d
            java.lang.String r6 = "sId"
            java.lang.String r5 = r0.getString(r6, r5)
            java.util.List r0 = com.ironsource.ha.b()
            com.ironsource.mediationsdk.logger.IronLog r7 = com.ironsource.mediationsdk.logger.IronLog.INTERNAL
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "reportList size "
            r8.<init>(r9)
            int r9 = r0.size()
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            r7.verbose(r8)
            java.util.Iterator r7 = r0.iterator()
        L_0x004a:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L_0x0197
            java.lang.Object r0 = r7.next()
            com.ironsource.mc r0 = (com.ironsource.mc) r0
            org.json.JSONObject r8 = new org.json.JSONObject
            r8.<init>()
            java.lang.String r9 = r0.b()
            java.lang.String r10 = r0.e()
            java.lang.String r0 = r0.d()
            java.lang.String r11 = r17.getPackageName()
            org.json.JSONObject r12 = new org.json.JSONObject
            r12.<init>()
            com.ironsource.vf r13 = r1.a     // Catch:{ Exception -> 0x0179 }
            android.app.ActivityManager$MemoryInfo r13 = r13.z(r2)     // Catch:{ Exception -> 0x0179 }
            if (r13 == 0) goto L_0x0099
            java.lang.String r14 = "availRam"
            com.ironsource.vf r15 = r1.a     // Catch:{ Exception -> 0x0179 }
            java.lang.Long r15 = r15.c((android.app.ActivityManager.MemoryInfo) r13)     // Catch:{ Exception -> 0x0179 }
            r12.put(r14, r15)     // Catch:{ Exception -> 0x0179 }
            java.lang.String r14 = "lowM"
            com.ironsource.vf r15 = r1.a     // Catch:{ Exception -> 0x0179 }
            java.lang.Boolean r15 = r15.b((android.app.ActivityManager.MemoryInfo) r13)     // Catch:{ Exception -> 0x0179 }
            r12.put(r14, r15)     // Catch:{ Exception -> 0x0179 }
            java.lang.String r14 = "mThreshold"
            com.ironsource.vf r15 = r1.a     // Catch:{ Exception -> 0x0179 }
            java.lang.Long r13 = r15.a((android.app.ActivityManager.MemoryInfo) r13)     // Catch:{ Exception -> 0x0179 }
            r12.put(r14, r13)     // Catch:{ Exception -> 0x0179 }
        L_0x0099:
            com.ironsource.vf r13 = r1.a     // Catch:{ Exception -> 0x0179 }
            java.lang.String r13 = r13.i()     // Catch:{ Exception -> 0x0179 }
            if (r13 == 0) goto L_0x00a6
            java.lang.String r14 = "osArch"
            r12.put(r14, r13)     // Catch:{ Exception -> 0x0179 }
        L_0x00a6:
            java.lang.String r13 = "crashDate"
            r12.put(r13, r9)     // Catch:{ Exception -> 0x0179 }
            java.lang.String r9 = "stacktraceCrash"
            r12.put(r9, r10)     // Catch:{ Exception -> 0x0179 }
            java.lang.String r9 = "crashType"
            r12.put(r9, r0)     // Catch:{ Exception -> 0x0179 }
            java.lang.String r0 = "CrashReporterVersion"
            java.lang.String r9 = "1.0.6"
            r12.put(r0, r9)     // Catch:{ Exception -> 0x0179 }
            java.lang.String r0 = "SDKVersion"
            java.lang.String r9 = "8.10.0"
            r12.put(r0, r9)     // Catch:{ Exception -> 0x0179 }
            java.lang.String r0 = "deviceLanguage"
            com.ironsource.vf r9 = r1.a     // Catch:{ Exception -> 0x0179 }
            java.lang.String r9 = r9.b((android.content.Context) r2)     // Catch:{ Exception -> 0x0179 }
            r12.put(r0, r9)     // Catch:{ Exception -> 0x0179 }
            java.lang.String r0 = "appVersion"
            java.lang.String r9 = com.ironsource.b4.b(r2, r11)     // Catch:{ Exception -> 0x0179 }
            r12.put(r0, r9)     // Catch:{ Exception -> 0x0179 }
            java.lang.String r0 = "deviceOSVersion"
            com.ironsource.vf r9 = r1.a     // Catch:{ Exception -> 0x0179 }
            java.lang.String r9 = r9.p()     // Catch:{ Exception -> 0x0179 }
            r12.put(r0, r9)     // Catch:{ Exception -> 0x0179 }
            java.lang.String r0 = "network"
            r12.put(r0, r3)     // Catch:{ Exception -> 0x0179 }
            java.lang.String r0 = "deviceApiLevel"
            com.ironsource.vf r9 = r1.a     // Catch:{ Exception -> 0x0179 }
            int r9 = r9.l()     // Catch:{ Exception -> 0x0179 }
            r12.put(r0, r9)     // Catch:{ Exception -> 0x0179 }
            java.lang.String r0 = "deviceModel"
            com.ironsource.vf r9 = r1.a     // Catch:{ Exception -> 0x0179 }
            java.lang.String r9 = r9.e()     // Catch:{ Exception -> 0x0179 }
            r12.put(r0, r9)     // Catch:{ Exception -> 0x0179 }
            java.lang.String r0 = "totalRam"
            com.ironsource.vf r9 = r1.a     // Catch:{ Exception -> 0x0179 }
            long r9 = r9.h(r2)     // Catch:{ Exception -> 0x0179 }
            r12.put(r0, r9)     // Catch:{ Exception -> 0x0179 }
            java.lang.String r0 = "deviceOS"
            com.ironsource.vf r9 = r1.a     // Catch:{ Exception -> 0x0179 }
            java.lang.String r9 = r9.m()     // Catch:{ Exception -> 0x0179 }
            r12.put(r0, r9)     // Catch:{ Exception -> 0x0179 }
            java.lang.String r0 = "advertisingId"
            r12.put(r0, r4)     // Catch:{ Exception -> 0x0179 }
            java.lang.String r0 = "deviceOEM"
            com.ironsource.vf r9 = r1.a     // Catch:{ Exception -> 0x0179 }
            java.lang.String r9 = r9.g()     // Catch:{ Exception -> 0x0179 }
            r12.put(r0, r9)     // Catch:{ Exception -> 0x0179 }
            java.lang.String r0 = "systemProperties"
            java.util.Properties r9 = java.lang.System.getProperties()     // Catch:{ Exception -> 0x0179 }
            r12.put(r0, r9)     // Catch:{ Exception -> 0x0179 }
            java.lang.String r0 = "bundleId"
            r12.put(r0, r11)     // Catch:{ Exception -> 0x0179 }
            r12.put(r6, r5)     // Catch:{ Exception -> 0x0179 }
            java.lang.String r0 = r1.e     // Catch:{ Exception -> 0x0179 }
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch:{ Exception -> 0x0179 }
            if (r0 != 0) goto L_0x0147
            java.lang.String r0 = r1.e     // Catch:{ Exception -> 0x0179 }
            boolean r0 = java.lang.Boolean.parseBoolean(r0)     // Catch:{ Exception -> 0x0179 }
            java.lang.String r9 = "isLimitAdTrackingEnabled"
            r12.put(r9, r0)     // Catch:{ Exception -> 0x0179 }
        L_0x0147:
            if (r18 == 0) goto L_0x0178
            boolean r0 = r18.isEmpty()     // Catch:{ Exception -> 0x0179 }
            if (r0 != 0) goto L_0x0178
            java.util.Iterator r9 = r18.iterator()     // Catch:{ Exception -> 0x0179 }
        L_0x0153:
            boolean r0 = r9.hasNext()     // Catch:{ Exception -> 0x0179 }
            if (r0 == 0) goto L_0x0179
            java.lang.Object r0 = r9.next()     // Catch:{ Exception -> 0x0179 }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ Exception -> 0x0179 }
            boolean r10 = r12.has(r0)     // Catch:{ Exception -> 0x016d }
            if (r10 == 0) goto L_0x0153
            java.lang.Object r10 = r12.opt(r0)     // Catch:{ Exception -> 0x016d }
            r8.put(r0, r10)     // Catch:{ Exception -> 0x016d }
            goto L_0x0153
        L_0x016d:
            r0 = move-exception
            com.ironsource.mediationsdk.logger.IronLog r10 = com.ironsource.mediationsdk.logger.IronLog.INTERNAL     // Catch:{ Exception -> 0x0179 }
            java.lang.String r0 = r0.toString()     // Catch:{ Exception -> 0x0179 }
            r10.error(r0)     // Catch:{ Exception -> 0x0179 }
            goto L_0x0153
        L_0x0178:
            r8 = r12
        L_0x0179:
            int r0 = r8.length()
            if (r0 != 0) goto L_0x0188
            java.lang.String r0 = "ISCrashReport"
            java.lang.String r8 = " Is Empty"
            android.util.Log.d(r0, r8)
            goto L_0x004a
        L_0x0188:
            java.lang.Thread r0 = new java.lang.Thread
            com.ironsource.q9$c r9 = new com.ironsource.q9$c
            r9.<init>(r8)
            r0.<init>(r9)
            r0.start()
            goto L_0x004a
        L_0x0197:
            com.ironsource.ha.a()
        L_0x019a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.q9.a(android.content.Context, java.util.HashSet):void");
    }

    public void a(Throwable th) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("isInitialized=" + this.j);
        if (this.j && th != null) {
            String b2 = new p9(th).b();
            new mc(b2, "" + System.currentTimeMillis(), "Caught_IS_Crash").a();
        }
    }

    public void a(HashSet<String> hashSet, String str, String str2, boolean z, String str3, int i2, boolean z2) {
        Context applicationContext = this.f.getApplicationContext();
        if (applicationContext != null) {
            Log.d("automation_log", "init ISCrashReporter");
            if (!TextUtils.isEmpty(str2)) {
                this.i = str2;
            }
            if (!TextUtils.isEmpty(str)) {
                this.h = str;
            }
            this.d = str3;
            if (z) {
                new a(i2).a(z2).b(true).a((b) new a()).start();
            }
            a(applicationContext, hashSet);
            new Thread(new b(applicationContext, str3)).start();
        }
        this.j = true;
        IronLog.INTERNAL.verbose("initialized");
    }
}
