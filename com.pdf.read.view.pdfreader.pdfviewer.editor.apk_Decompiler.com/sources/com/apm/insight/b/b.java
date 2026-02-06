package com.apm.insight.b;

import android.content.Context;
import android.os.SystemClock;
import com.apm.insight.CrashType;
import com.apm.insight.ICrashCallback;
import com.apm.insight.c;
import com.apm.insight.e;
import com.apm.insight.l.a;
import com.apm.insight.l.f;
import com.apm.insight.nativecrash.NativeImpl;
import com.apm.insight.runtime.j;
import com.apm.insight.runtime.l;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class b {
    private static volatile boolean z = true;
    private int A = 0;
    private List<Pattern> B = null;
    private Pattern C = null;
    private File D = null;
    private c a;

    /* renamed from: b  reason: collision with root package name */
    private final Context f3154b;
    private volatile boolean c;
    private long d = -1;
    private File e = null;
    /* access modifiers changed from: private */
    public boolean f = true;
    private JSONObject g;
    private JSONObject h;
    private String i = "unknown";
    private String j = "unknown";
    private String k = "unknown";
    private String l = "npth_inner_default";
    private JSONArray m;
    private JSONObject n;
    private int o = 0;
    private long p = -1;
    private JSONArray q;
    private JSONArray r;
    private JSONObject s;
    private boolean t;
    private final Object u = new Object();
    private volatile boolean v;
    private long w = -1;
    private long x = 0;
    private final Runnable y = new Runnable() {
        public final void run() {
            try {
                b.this.g();
            } catch (Throwable th) {
                c.a();
                j.a(th, "NPTH_CATCH");
            }
        }
    };

    public b(Context context) {
        this.f3154b = context;
    }

    private static boolean h() {
        boolean z2 = !a.a();
        if (!z2 || com.apm.insight.runtime.a.b.d().e() > 2000) {
            return z2;
        }
        return false;
    }

    private File i() {
        if (this.D == null) {
            File filesDir = this.f3154b.getFilesDir();
            this.D = new File(filesDir, "has_anr_signal_" + a.b().replaceAll(":", "_"));
        }
        return this.D;
    }

    public final void b() {
        if (this.c) {
            this.c = false;
            c cVar = this.a;
            if (cVar != null) {
                cVar.b();
            }
            this.a = null;
        }
    }

    public final void c() {
        c cVar = this.a;
        if (cVar != null) {
            cVar.a();
        }
    }

    public final void d() {
        synchronized (this.u) {
        }
        this.y.run();
    }

    public final void e() {
        if (NativeImpl.h()) {
            try {
                f.a(i(), String.valueOf(this.A + 1), false);
            } catch (Throwable th) {
                c.a();
                j.a(th, "NPTH_CATCH");
            }
        }
        this.w = SystemClock.uptimeMillis();
        this.v = true;
    }

    public final void f() {
        File i2 = i();
        try {
            int intValue = Integer.decode(f.a(i2.getAbsolutePath(), "\n")).intValue();
            this.A = intValue;
            if (intValue >= 2) {
                NativeImpl.a(false);
            } else {
                NativeImpl.a(true);
            }
        } catch (IOException unused) {
            NativeImpl.a(true);
        } catch (Throwable unused2) {
            f.a(i2);
        }
    }

    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:134:0x03e0 */
    /* JADX WARNING: Removed duplicated region for block: B:111:0x0350 A[Catch:{ all -> 0x03b7, all -> 0x0238 }] */
    /* JADX WARNING: Removed duplicated region for block: B:112:0x0353 A[Catch:{ all -> 0x03b7, all -> 0x0238 }] */
    /* JADX WARNING: Removed duplicated region for block: B:115:0x0376 A[Catch:{ all -> 0x03b7, all -> 0x0238 }] */
    /* JADX WARNING: Removed duplicated region for block: B:116:0x0379 A[Catch:{ all -> 0x03b7, all -> 0x0238 }] */
    /* JADX WARNING: Removed duplicated region for block: B:119:0x03aa A[Catch:{ all -> 0x03b7, all -> 0x0238 }] */
    /* JADX WARNING: Removed duplicated region for block: B:133:0x03d9 A[Catch:{ all -> 0x03e0 }] */
    /* JADX WARNING: Removed duplicated region for block: B:137:0x0407 A[Catch:{ all -> 0x0412 }] */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x0196 A[Catch:{ all -> 0x01a6 }] */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x01cc A[Catch:{ all -> 0x01a6 }] */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x01dd A[Catch:{ all -> 0x01a6 }] */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x01df A[Catch:{ all -> 0x01a6 }] */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x022d A[SYNTHETIC, Splitter:B:79:0x022d] */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x023b A[Catch:{ all -> 0x03b7, all -> 0x0238 }] */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x0267 A[Catch:{ all -> 0x03b7, all -> 0x0238 }] */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x026a A[Catch:{ all -> 0x03b7, all -> 0x0238 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean g() {
        /*
            r22 = this;
            r1 = r22
            com.apm.insight.runtime.i r0 = com.apm.insight.runtime.i.a()
            boolean r0 = r0.b()
            long r2 = android.os.SystemClock.uptimeMillis()
            r1.a((long) r2)
            android.content.Context r4 = r1.f3154b
            java.lang.String r4 = com.apm.insight.b.d.a((android.content.Context) r4)
            long r5 = java.lang.System.currentTimeMillis()
            java.lang.String r7 = "normal"
            android.text.TextUtils.isEmpty(r4)
            java.lang.String r8 = "unknown"
            java.lang.String r9 = "unknown"
            java.lang.String r10 = "unknown"
            boolean r11 = android.text.TextUtils.isEmpty(r4)
            r12 = 20000(0x4e20, double:9.8813E-320)
            r15 = 0
            r14 = 0
            if (r11 != 0) goto L_0x009b
            java.lang.Object r11 = r1.u
            monitor-enter(r11)
            monitor-exit(r11)     // Catch:{ all -> 0x0098 }
            org.json.JSONObject r5 = r1.g
            if (r5 == 0) goto L_0x0047
            long r5 = java.lang.System.currentTimeMillis()
            long r8 = r1.d
            long r5 = r5 - r8
            int r5 = (r5 > r12 ? 1 : (r5 == r12 ? 0 : -1))
            if (r5 > 0) goto L_0x0047
            java.lang.String r5 = "trace_last"
            r7 = r5
            goto L_0x0052
        L_0x0047:
            boolean r5 = r1.v
            if (r5 == 0) goto L_0x004f
            r1.v = r15
            java.lang.String r7 = "trace_after"
        L_0x004f:
            r1.b((long) r2)
        L_0x0052:
            org.json.JSONObject r5 = r1.g
            java.lang.String r8 = r1.i
            java.lang.String r9 = r1.j
            java.lang.String r10 = r1.k
            org.json.JSONArray r6 = r1.m
            org.json.JSONArray r11 = r1.r
            org.json.JSONArray r12 = r1.q
            org.json.JSONObject r13 = r1.s
            org.json.JSONObject r15 = r1.h
            r18 = r5
            boolean r5 = r1.t
            r20 = r5
            r19 = r6
            long r5 = r1.p
            r1.g = r14
            r1.m = r14
            r1.q = r14
            r1.h = r14
            r1.r = r14
            java.lang.String r14 = "unknown"
            r1.i = r14
            java.lang.String r14 = "unknown"
            r1.j = r14
            java.lang.String r14 = "unknown"
            r1.k = r14
            r14 = 0
            r1.o = r14
            r14 = r12
            r12 = r10
            r10 = r8
            r8 = r19
            r19 = r15
            r15 = r13
            r13 = r11
            r11 = r9
            r9 = r7
            r6 = r5
            r5 = r18
            r18 = 1
            goto L_0x00ab
        L_0x0098:
            r0 = move-exception
            monitor-exit(r11)     // Catch:{ all -> 0x0098 }
            throw r0
        L_0x009b:
            r11 = r9
            r12 = r10
            r13 = 0
            r14 = 0
            r15 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r9 = r7
            r10 = r8
            r8 = 0
            r6 = r5
            r5 = 0
        L_0x00ab:
            boolean r21 = android.text.TextUtils.isEmpty(r4)
            if (r21 == 0) goto L_0x0101
            org.json.JSONObject r0 = r1.g
            if (r0 == 0) goto L_0x00df
            long r2 = java.lang.System.currentTimeMillis()
            long r4 = r1.d
            long r2 = r2 - r4
            r4 = 20000(0x4e20, double:9.8813E-320)
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 <= 0) goto L_0x00df
            r0 = 0
            r1.g = r0
            r1.m = r0
            r1.q = r0
            r1.h = r0
            r1.r = r0
            java.lang.String r2 = "unknown"
            r1.i = r2
            java.lang.String r2 = "unknown"
            r1.j = r2
            java.lang.String r2 = "unknown"
            r1.k = r2
            r2 = 0
            r1.o = r2
            r1.e = r0
            return r2
        L_0x00df:
            org.json.JSONObject r0 = r1.g
            if (r0 == 0) goto L_0x00ff
            long r2 = java.lang.System.currentTimeMillis()
            long r4 = r1.d
            long r2 = r2 - r4
            r4 = 2000(0x7d0, double:9.88E-321)
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 <= 0) goto L_0x00ff
            boolean r0 = com.apm.insight.nativecrash.NativeImpl.h()
            if (r0 == 0) goto L_0x00fd
            java.io.File r0 = r22.i()
            com.apm.insight.l.f.a((java.io.File) r0)
        L_0x00fd:
            r0 = 0
            return r0
        L_0x00ff:
            r0 = 0
            return r0
        L_0x0101:
            if (r5 != 0) goto L_0x013c
            if (r14 != 0) goto L_0x0130
            com.apm.insight.b.g r16 = com.apm.insight.b.f.b()     // Catch:{ all -> 0x012d }
            org.json.JSONArray r13 = r16.b()     // Catch:{ all -> 0x012d }
            org.json.JSONArray r14 = com.apm.insight.b.j.a((long) r2)     // Catch:{ all -> 0x012d }
            r16 = r5
            com.apm.insight.b.g r5 = com.apm.insight.b.f.b()     // Catch:{ all -> 0x0139 }
            com.apm.insight.b.g$e r2 = r5.a((long) r2)     // Catch:{ all -> 0x0139 }
            org.json.JSONObject r19 = r2.a()     // Catch:{ all -> 0x0139 }
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch:{ all -> 0x0139 }
            r2.<init>()     // Catch:{ all -> 0x0139 }
            android.content.Context r3 = r1.f3154b     // Catch:{ all -> 0x012b }
            com.apm.insight.l.a.a(r3, r2)     // Catch:{ all -> 0x012b }
            r15 = r2
            goto L_0x0132
        L_0x012b:
            r15 = r2
            goto L_0x0139
        L_0x012d:
            r16 = r5
            goto L_0x0139
        L_0x0130:
            r16 = r5
        L_0x0132:
            org.json.JSONObject r5 = com.apm.insight.b.d.a()     // Catch:{ all -> 0x0139 }
        L_0x0136:
            r2 = r19
            goto L_0x013f
        L_0x0139:
            r5 = r16
            goto L_0x0136
        L_0x013c:
            r16 = r5
            goto L_0x0136
        L_0x013f:
            if (r5 == 0) goto L_0x0436
            int r3 = r5.length()
            if (r3 <= 0) goto L_0x0436
            java.lang.String r3 = "pid"
            r16 = r0
            int r0 = android.os.Process.myPid()     // Catch:{ all -> 0x01a6 }
            r5.put(r3, r0)     // Catch:{ all -> 0x01a6 }
            java.lang.String r0 = "package"
            android.content.Context r3 = r1.f3154b     // Catch:{ all -> 0x01a6 }
            java.lang.String r3 = r3.getPackageName()     // Catch:{ all -> 0x01a6 }
            r5.put(r0, r3)     // Catch:{ all -> 0x01a6 }
            java.lang.String r0 = "is_remote_process"
            r3 = 0
            r5.put(r0, r3)     // Catch:{ all -> 0x01a6 }
            java.lang.String r0 = "is_new_stack"
            r3 = 10
            r5.put(r0, r3)     // Catch:{ all -> 0x01a6 }
            com.apm.insight.entity.a r0 = new com.apm.insight.entity.a     // Catch:{ all -> 0x01a6 }
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch:{ all -> 0x01a6 }
            r3.<init>()     // Catch:{ all -> 0x01a6 }
            r0.<init>(r3)     // Catch:{ all -> 0x01a6 }
            java.lang.String r3 = "data"
            r17 = r12
            java.lang.String r12 = r5.toString()     // Catch:{ all -> 0x01a6 }
            r0.a((java.lang.String) r3, (java.lang.Object) r12)     // Catch:{ all -> 0x01a6 }
            java.lang.String r3 = "is_anr"
            r19 = r5
            r12 = 1
            java.lang.Integer r5 = java.lang.Integer.valueOf(r12)     // Catch:{ all -> 0x01a6 }
            r0.a((java.lang.String) r3, (java.lang.Object) r5)     // Catch:{ all -> 0x01a6 }
            java.lang.String r3 = "anrType"
            r0.a((java.lang.String) r3, (java.lang.Object) r9)     // Catch:{ all -> 0x01a6 }
            boolean r3 = com.apm.insight.e.x()     // Catch:{ all -> 0x01a6 }
            if (r3 == 0) goto L_0x01a9
            java.lang.String r3 = "history_message"
            r0.a((java.lang.String) r3, (java.lang.Object) r13)     // Catch:{ all -> 0x01a6 }
            java.lang.String r3 = "current_message"
            r0.a((java.lang.String) r3, (java.lang.Object) r2)     // Catch:{ all -> 0x01a6 }
            java.lang.String r2 = "pending_messages"
            r0.a((java.lang.String) r2, (java.lang.Object) r14)     // Catch:{ all -> 0x01a6 }
            goto L_0x01a9
        L_0x01a6:
            r0 = move-exception
            goto L_0x042e
        L_0x01a9:
            java.lang.String r2 = "anr_time"
            long r12 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x01a6 }
            java.lang.Long r3 = java.lang.Long.valueOf(r12)     // Catch:{ all -> 0x01a6 }
            r0.a((java.lang.String) r2, (java.lang.Object) r3)     // Catch:{ all -> 0x01a6 }
            java.lang.String r2 = "crash_time"
            java.lang.Long r3 = java.lang.Long.valueOf(r6)     // Catch:{ all -> 0x01a6 }
            r0.a((java.lang.String) r2, (java.lang.Object) r3)     // Catch:{ all -> 0x01a6 }
            com.apm.insight.c.a.b()     // Catch:{ all -> 0x01a6 }
            r0.c((org.json.JSONObject) r15)     // Catch:{ all -> 0x01a6 }
            java.lang.String r2 = "anr_info"
            r0.a((java.lang.String) r2, (java.lang.Object) r4)     // Catch:{ all -> 0x01a6 }
            if (r8 == 0) goto L_0x01d1
            java.lang.String r2 = "dump_trace"
            r0.a((java.lang.String) r2, (java.lang.Object) r8)     // Catch:{ all -> 0x01a6 }
        L_0x01d1:
            java.lang.String r2 = "all_thread_stacks"
            org.json.JSONObject r3 = r1.n     // Catch:{ all -> 0x01a6 }
            if (r3 == 0) goto L_0x01dd
            int r3 = r3.length()     // Catch:{ all -> 0x01a6 }
            if (r3 != 0) goto L_0x01df
        L_0x01dd:
            r3 = 0
            goto L_0x01e2
        L_0x01df:
            org.json.JSONObject r3 = r1.n     // Catch:{ all -> 0x01a6 }
            goto L_0x01e6
        L_0x01e2:
            org.json.JSONObject r3 = com.apm.insight.l.m.b((java.lang.String) r3)     // Catch:{ all -> 0x01a6 }
        L_0x01e6:
            r0.a((java.lang.String) r2, (java.lang.Object) r3)     // Catch:{ all -> 0x01a6 }
            com.apm.insight.runtime.a.f r2 = com.apm.insight.runtime.a.f.a()     // Catch:{ all -> 0x01a6 }
            com.apm.insight.CrashType r3 = com.apm.insight.CrashType.ANR     // Catch:{ all -> 0x01a6 }
            com.apm.insight.entity.a r2 = r2.a((com.apm.insight.CrashType) r3, (com.apm.insight.entity.a) r0)     // Catch:{ all -> 0x01a6 }
            java.lang.String r0 = "is_background"
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r20)     // Catch:{ all -> 0x01a6 }
            r2.a((java.lang.String) r0, (java.lang.Object) r5)     // Catch:{ all -> 0x01a6 }
            java.lang.String r0 = "logcat"
            java.lang.String r5 = com.apm.insight.e.f()     // Catch:{ all -> 0x01a6 }
            org.json.JSONArray r5 = com.apm.insight.runtime.h.a((java.lang.String) r5)     // Catch:{ all -> 0x01a6 }
            r2.a((java.lang.String) r0, (java.lang.Object) r5)     // Catch:{ all -> 0x01a6 }
            java.lang.String r0 = "has_dump"
            java.lang.String r5 = "true"
            r2.a((java.lang.String) r0, (java.lang.Object) r5)     // Catch:{ all -> 0x01a6 }
            java.lang.String r0 = "crash_uuid"
            r5 = 0
            java.lang.String r3 = com.apm.insight.e.a(r6, r3, r5, r5)     // Catch:{ all -> 0x01a6 }
            r2.a((java.lang.String) r0, (java.lang.Object) r3)     // Catch:{ all -> 0x01a6 }
            org.json.JSONObject r0 = r2.c()     // Catch:{ all -> 0x01a6 }
            java.lang.String r3 = "filters"
            org.json.JSONObject r0 = r0.optJSONObject(r3)     // Catch:{ all -> 0x01a6 }
            org.json.JSONObject r3 = r2.c()     // Catch:{ all -> 0x01a6 }
            com.apm.insight.entity.d.b(r3)     // Catch:{ all -> 0x01a6 }
            if (r0 != 0) goto L_0x023b
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch:{ all -> 0x03c2 }
            r3.<init>()     // Catch:{ all -> 0x03c2 }
            java.lang.String r0 = "filters"
            r2.a((java.lang.String) r0, (java.lang.Object) r3)     // Catch:{ all -> 0x0238 }
            goto L_0x023c
        L_0x0238:
            r0 = r3
            goto L_0x03c2
        L_0x023b:
            r3 = r0
        L_0x023c:
            java.lang.String r0 = "anrType"
            r3.put(r0, r9)     // Catch:{ all -> 0x0238 }
            java.lang.String r0 = "max_utm_thread"
            r3.put(r0, r10)     // Catch:{ all -> 0x0238 }
            java.lang.String r0 = "max_stm_thread"
            r3.put(r0, r11)     // Catch:{ all -> 0x0238 }
            java.lang.String r0 = "max_utm_stm_thread"
            r10 = r17
            r3.put(r0, r10)     // Catch:{ all -> 0x0238 }
            java.lang.String r0 = "max_utm_thread_version"
            java.lang.String r5 = r1.l     // Catch:{ all -> 0x0238 }
            r3.put(r0, r5)     // Catch:{ all -> 0x0238 }
            java.lang.String r0 = "crash_length"
            long r8 = com.apm.insight.e.j()     // Catch:{ all -> 0x0238 }
            long r8 = r6 - r8
            r10 = 30000(0x7530, double:1.4822E-319)
            int r5 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r5 >= 0) goto L_0x026a
            java.lang.String r5 = "0 - 30s"
            goto L_0x02a8
        L_0x026a:
            r10 = 60000(0xea60, double:2.9644E-319)
            int r5 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r5 >= 0) goto L_0x0274
            java.lang.String r5 = "30s - 1min"
            goto L_0x02a8
        L_0x0274:
            r10 = 120000(0x1d4c0, double:5.9288E-319)
            int r5 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r5 >= 0) goto L_0x027e
            java.lang.String r5 = "1min - 2min"
            goto L_0x02a8
        L_0x027e:
            r10 = 300000(0x493e0, double:1.482197E-318)
            int r5 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r5 >= 0) goto L_0x0288
            java.lang.String r5 = "2min - 5min"
            goto L_0x02a8
        L_0x0288:
            r10 = 600000(0x927c0, double:2.964394E-318)
            int r5 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r5 >= 0) goto L_0x0292
            java.lang.String r5 = "5min - 10min"
            goto L_0x02a8
        L_0x0292:
            r10 = 1800000(0x1b7740, double:8.89318E-318)
            int r5 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r5 >= 0) goto L_0x029c
            java.lang.String r5 = "10min - 30min"
            goto L_0x02a8
        L_0x029c:
            r10 = 3600000(0x36ee80, double:1.7786363E-317)
            int r5 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r5 >= 0) goto L_0x02a6
            java.lang.String r5 = "30min - 1h"
            goto L_0x02a8
        L_0x02a6:
            java.lang.String r5 = "1h - "
        L_0x02a8:
            r3.put(r0, r5)     // Catch:{ all -> 0x0238 }
            java.lang.String r0 = "disable_looper_monitor"
            boolean r5 = com.apm.insight.runtime.a.c()     // Catch:{ all -> 0x0238 }
            java.lang.String r5 = java.lang.String.valueOf(r5)     // Catch:{ all -> 0x0238 }
            r3.put(r0, r5)     // Catch:{ all -> 0x0238 }
            java.lang.String r0 = "npth_force_apm_crash"
            boolean r5 = com.apm.insight.c.a.b()     // Catch:{ all -> 0x0238 }
            java.lang.String r5 = java.lang.String.valueOf(r5)     // Catch:{ all -> 0x0238 }
            r3.put(r0, r5)     // Catch:{ all -> 0x0238 }
            java.lang.String r0 = "sdk_version"
            java.lang.String r5 = "2008-20250701130429"
            r3.put(r0, r5)     // Catch:{ all -> 0x0238 }
            java.lang.String r0 = "has_logcat"
            boolean r5 = r2.a()     // Catch:{ all -> 0x0238 }
            java.lang.String r5 = java.lang.String.valueOf(r5)     // Catch:{ all -> 0x0238 }
            r3.put(r0, r5)     // Catch:{ all -> 0x0238 }
            java.lang.String r0 = "memory_leak"
            java.lang.String r5 = com.apm.insight.e.f()     // Catch:{ all -> 0x0238 }
            boolean r5 = com.apm.insight.entity.a.a((java.lang.String) r5)     // Catch:{ all -> 0x0238 }
            java.lang.String r5 = java.lang.String.valueOf(r5)     // Catch:{ all -> 0x0238 }
            r3.put(r0, r5)     // Catch:{ all -> 0x0238 }
            java.lang.String r0 = "fd_leak"
            java.lang.String r5 = com.apm.insight.e.f()     // Catch:{ all -> 0x0238 }
            boolean r5 = com.apm.insight.entity.a.b((java.lang.String) r5)     // Catch:{ all -> 0x0238 }
            java.lang.String r5 = java.lang.String.valueOf(r5)     // Catch:{ all -> 0x0238 }
            r3.put(r0, r5)     // Catch:{ all -> 0x0238 }
            java.lang.String r0 = "threads_leak"
            java.lang.String r5 = com.apm.insight.e.f()     // Catch:{ all -> 0x0238 }
            boolean r5 = com.apm.insight.entity.a.c((java.lang.String) r5)     // Catch:{ all -> 0x0238 }
            java.lang.String r5 = java.lang.String.valueOf(r5)     // Catch:{ all -> 0x0238 }
            r3.put(r0, r5)     // Catch:{ all -> 0x0238 }
            java.lang.String r0 = "is_64_devices"
            boolean r5 = com.apm.insight.entity.Header.a()     // Catch:{ all -> 0x0238 }
            java.lang.String r5 = java.lang.String.valueOf(r5)     // Catch:{ all -> 0x0238 }
            r3.put(r0, r5)     // Catch:{ all -> 0x0238 }
            java.lang.String r0 = "is_64_runtime"
            boolean r5 = com.apm.insight.nativecrash.NativeImpl.f()     // Catch:{ all -> 0x0238 }
            java.lang.String r5 = java.lang.String.valueOf(r5)     // Catch:{ all -> 0x0238 }
            r3.put(r0, r5)     // Catch:{ all -> 0x0238 }
            java.lang.String r0 = "is_x86_devices"
            boolean r5 = com.apm.insight.entity.Header.b()     // Catch:{ all -> 0x0238 }
            java.lang.String r5 = java.lang.String.valueOf(r5)     // Catch:{ all -> 0x0238 }
            r3.put(r0, r5)     // Catch:{ all -> 0x0238 }
            java.lang.String r0 = "has_meminfo_file"
            java.lang.String r5 = com.apm.insight.e.f()     // Catch:{ all -> 0x0238 }
            java.io.File r5 = com.apm.insight.l.j.d((java.lang.String) r5)     // Catch:{ all -> 0x0238 }
            boolean r5 = r5.exists()     // Catch:{ all -> 0x0238 }
            java.lang.String r5 = java.lang.String.valueOf(r5)     // Catch:{ all -> 0x0238 }
            r3.put(r0, r5)     // Catch:{ all -> 0x0238 }
            java.lang.String r0 = "is_root"
            boolean r5 = com.apm.insight.nativecrash.a.k()     // Catch:{ all -> 0x0238 }
            if (r5 == 0) goto L_0x0353
            java.lang.String r5 = "true"
            goto L_0x0355
        L_0x0353:
            java.lang.String r5 = "false"
        L_0x0355:
            r3.put(r0, r5)     // Catch:{ all -> 0x0238 }
            java.lang.String r0 = "anr_normal_trace"
            boolean r5 = r1.v     // Catch:{ all -> 0x0238 }
            r8 = 1
            r5 = r5 ^ r8
            java.lang.String r5 = java.lang.String.valueOf(r5)     // Catch:{ all -> 0x0238 }
            r3.put(r0, r5)     // Catch:{ all -> 0x0238 }
            java.lang.String r0 = "anr_no_run"
            java.lang.String r5 = java.lang.String.valueOf(r16)     // Catch:{ all -> 0x0238 }
            r3.put(r0, r5)     // Catch:{ all -> 0x0238 }
            java.lang.String r0 = "crash_after_crash"
            boolean r5 = com.apm.insight.Npth.hasCrash()     // Catch:{ all -> 0x0238 }
            if (r5 == 0) goto L_0x0379
            java.lang.String r5 = "true"
            goto L_0x037b
        L_0x0379:
            java.lang.String r5 = "false"
        L_0x037b:
            r3.put(r0, r5)     // Catch:{ all -> 0x0238 }
            java.lang.String r0 = "from_file"
            boolean r5 = com.apm.insight.b.d.b()     // Catch:{ all -> 0x0238 }
            java.lang.String r5 = java.lang.String.valueOf(r5)     // Catch:{ all -> 0x0238 }
            r3.put(r0, r5)     // Catch:{ all -> 0x0238 }
            java.lang.String r0 = "has_dump"
            java.lang.String r5 = "true"
            r3.put(r0, r5)     // Catch:{ all -> 0x0238 }
            java.lang.String r0 = "from_kill"
            java.lang.String r5 = "false"
            r3.put(r0, r5)     // Catch:{ all -> 0x0238 }
            java.lang.String r0 = "last_resume_activity"
            com.apm.insight.runtime.a.b r5 = com.apm.insight.runtime.a.b.d()     // Catch:{ all -> 0x0238 }
            java.lang.String r5 = r5.h()     // Catch:{ all -> 0x0238 }
            r3.put(r0, r5)     // Catch:{ all -> 0x0238 }
            int r0 = r1.o     // Catch:{ all -> 0x0238 }
            if (r0 <= 0) goto L_0x03b3
            java.lang.String r5 = "may_have_stack_overflow"
            java.lang.String r0 = java.lang.String.valueOf(r0)     // Catch:{ all -> 0x0238 }
            r3.put(r5, r0)     // Catch:{ all -> 0x0238 }
        L_0x03b3:
            r1.a((java.lang.String) r4, (org.json.JSONObject) r3)     // Catch:{ all -> 0x03b7 }
            goto L_0x03c3
        L_0x03b7:
            r0 = move-exception
            r4 = r0
            com.apm.insight.c.a()     // Catch:{ all -> 0x0238 }
            java.lang.String r0 = "NPTH_CATCH"
            com.apm.insight.runtime.j.a(r4, r0)     // Catch:{ all -> 0x0238 }
            goto L_0x03c3
        L_0x03c2:
            r3 = r0
        L_0x03c3:
            com.apm.insight.a.a.a()     // Catch:{ all -> 0x01a6 }
            com.apm.insight.CrashType r0 = com.apm.insight.CrashType.LAUNCH     // Catch:{ all -> 0x01a6 }
            com.apm.insight.e.e()     // Catch:{ all -> 0x01a6 }
            java.io.File r0 = com.apm.insight.a.e()     // Catch:{ all -> 0x03e0 }
            long r4 = r0.length()     // Catch:{ all -> 0x03e0 }
            r8 = 1024(0x400, double:5.06E-321)
            int r0 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
            if (r0 <= 0) goto L_0x03e0
            java.lang.String r0 = "has_system_traces"
            java.lang.String r4 = "true"
            r2.a((java.lang.String) r0, (java.lang.String) r4)     // Catch:{ all -> 0x03e0 }
        L_0x03e0:
            java.lang.String r0 = com.apm.insight.e.f()     // Catch:{ all -> 0x0412 }
            java.io.File r0 = com.apm.insight.l.j.e((java.lang.String) r0)     // Catch:{ all -> 0x0412 }
            java.lang.String r4 = com.apm.insight.e.f()     // Catch:{ all -> 0x0412 }
            java.io.File r4 = com.apm.insight.l.j.f((java.lang.String) r4)     // Catch:{ all -> 0x0412 }
            org.json.JSONArray r0 = com.apm.insight.nativecrash.b.a(r0, r4)     // Catch:{ all -> 0x0412 }
            java.lang.String r4 = "leak_threads_count"
            int r5 = r0.length()     // Catch:{ all -> 0x0412 }
            java.lang.String r5 = java.lang.String.valueOf(r5)     // Catch:{ all -> 0x0412 }
            r3.put(r4, r5)     // Catch:{ all -> 0x0412 }
            int r3 = r0.length()     // Catch:{ all -> 0x0412 }
            if (r3 <= 0) goto L_0x0412
            java.lang.String r3 = com.apm.insight.e.f()     // Catch:{ all -> 0x0412 }
            java.io.File r3 = com.apm.insight.l.j.g((java.lang.String) r3)     // Catch:{ all -> 0x0412 }
            com.apm.insight.l.f.a((java.io.File) r3, (org.json.JSONArray) r0)     // Catch:{ all -> 0x0412 }
        L_0x0412:
            java.lang.String r0 = "mainStackFromTrace"
            r5 = r19
            java.lang.String r0 = r5.optString(r0)     // Catch:{ all -> 0x01a6 }
            org.json.JSONArray r3 = com.apm.insight.entity.b.a((java.lang.String) r0)     // Catch:{ all -> 0x01a6 }
            org.json.JSONObject r2 = r2.c()     // Catch:{ all -> 0x01a6 }
            com.apm.insight.b.b$2 r4 = new com.apm.insight.b.b$2     // Catch:{ all -> 0x01a6 }
            r4.<init>(r6)     // Catch:{ all -> 0x01a6 }
            com.apm.insight.entity.b.a((org.json.JSONObject) r2, (org.json.JSONArray) r3, (com.apm.insight.entity.b.a) r4)     // Catch:{ all -> 0x01a6 }
            b(r0, r3)     // Catch:{ all -> 0x01a6 }
            goto L_0x0436
        L_0x042e:
            com.apm.insight.c.a()
            java.lang.String r2 = "NPTH_CATCH"
            com.apm.insight.runtime.j.a(r0, r2)
        L_0x0436:
            return r18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.b.b.g():boolean");
    }

    public final void a() {
        if (!this.c) {
            this.a = new c(this);
            this.d = e.j();
            this.c = true;
        }
    }

    private JSONObject c(JSONArray jSONArray) {
        JSONObject jSONObject = new JSONObject();
        JSONArray b2 = com.apm.insight.a.b(jSONArray);
        if (b2.length() != jSONArray.length()) {
            this.o++;
        }
        try {
            jSONObject.put("thread_number", 1);
            StringBuilder sb = new StringBuilder();
            for (int i2 = 0; i2 < b2.length(); i2++) {
                sb.append(b2.getString(i2));
                sb.append(10);
            }
            jSONObject.put("mainStackFromTrace", sb.toString());
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    private boolean a(long j2) {
        if (this.v) {
            this.v = false;
            b(j2);
        }
        return false;
    }

    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0059 */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x00da A[Catch:{ IOException -> 0x00d6, all -> 0x00cc, all -> 0x00d4 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void b(long r11) {
        /*
            r10 = this;
            long r0 = r10.x
            long r2 = r10.w
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            java.lang.String r1 = "anr_trace"
            java.lang.String r2 = "\n"
            java.lang.String r3 = ".txt"
            r4 = 95
            r5 = 58
            r6 = 0
            java.lang.String r7 = "NPTH_CATCH"
            if (r0 == 0) goto L_0x00ec
            long r8 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x0059 }
            r10.p = r8     // Catch:{ all -> 0x0059 }
            boolean r0 = com.apm.insight.e.x()     // Catch:{ all -> 0x0059 }
            if (r0 == 0) goto L_0x003f
            com.apm.insight.b.g r0 = com.apm.insight.b.f.b()     // Catch:{ all -> 0x0059 }
            org.json.JSONArray r0 = r0.b()     // Catch:{ all -> 0x0059 }
            r10.r = r0     // Catch:{ all -> 0x0059 }
            org.json.JSONArray r0 = com.apm.insight.b.j.a((long) r11)     // Catch:{ all -> 0x0059 }
            r10.q = r0     // Catch:{ all -> 0x0059 }
            com.apm.insight.b.g r0 = com.apm.insight.b.f.b()     // Catch:{ all -> 0x0059 }
            com.apm.insight.b.g$e r11 = r0.a((long) r11)     // Catch:{ all -> 0x0059 }
            org.json.JSONObject r11 = r11.a()     // Catch:{ all -> 0x0059 }
            r10.h = r11     // Catch:{ all -> 0x0059 }
        L_0x003f:
            org.json.JSONObject r11 = new org.json.JSONObject     // Catch:{ all -> 0x0059 }
            r11.<init>()     // Catch:{ all -> 0x0059 }
            r10.s = r11     // Catch:{ all -> 0x0059 }
            android.content.Context r12 = r10.f3154b     // Catch:{ all -> 0x0059 }
            com.apm.insight.l.a.a(r12, r11)     // Catch:{ all -> 0x0059 }
            boolean r11 = h()     // Catch:{ all -> 0x0059 }
            r10.t = r11     // Catch:{ all -> 0x0059 }
            boolean r11 = com.apm.insight.Npth.hasCrash()     // Catch:{ all -> 0x0059 }
            r11 = r11 ^ 1
            r10.f = r11     // Catch:{ all -> 0x0059 }
        L_0x0059:
            long r11 = r10.p     // Catch:{ all -> 0x00d4 }
            r10.d = r11     // Catch:{ all -> 0x00d4 }
            java.lang.String r11 = com.apm.insight.l.j.b()     // Catch:{ all -> 0x00d4 }
            java.io.File r12 = new java.io.File     // Catch:{ all -> 0x00d4 }
            java.io.File r0 = new java.io.File     // Catch:{ all -> 0x00d4 }
            android.content.Context r8 = r10.f3154b     // Catch:{ all -> 0x00d4 }
            java.io.File r8 = com.apm.insight.l.j.f((android.content.Context) r8)     // Catch:{ all -> 0x00d4 }
            r0.<init>(r8, r11)     // Catch:{ all -> 0x00d4 }
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ all -> 0x00d4 }
            java.lang.String r9 = "trace_"
            r8.<init>(r9)     // Catch:{ all -> 0x00d4 }
            java.lang.String r9 = com.apm.insight.l.a.b()     // Catch:{ all -> 0x00d4 }
            java.lang.String r4 = r9.replace(r5, r4)     // Catch:{ all -> 0x00d4 }
            r8.append(r4)     // Catch:{ all -> 0x00d4 }
            r8.append(r3)     // Catch:{ all -> 0x00d4 }
            java.lang.String r3 = r8.toString()     // Catch:{ all -> 0x00d4 }
            r12.<init>(r0, r3)     // Catch:{ all -> 0x00d4 }
            java.io.File r0 = r12.getParentFile()     // Catch:{ all -> 0x00d4 }
            r0.mkdirs()     // Catch:{ all -> 0x00d4 }
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ all -> 0x00d4 }
            r0.<init>()     // Catch:{ all -> 0x00d4 }
            java.text.DateFormat r3 = com.apm.insight.l.b.a()     // Catch:{ all -> 0x00d4 }
            java.util.Date r4 = new java.util.Date     // Catch:{ all -> 0x00d4 }
            long r8 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x00d4 }
            r4.<init>(r8)     // Catch:{ all -> 0x00d4 }
            java.lang.String r3 = r3.format(r4)     // Catch:{ all -> 0x00d4 }
            r0.append(r3)     // Catch:{ all -> 0x00d4 }
            r0.append(r2)     // Catch:{ all -> 0x00d4 }
            java.lang.String r0 = r0.toString()     // Catch:{ all -> 0x00d4 }
            com.apm.insight.l.f.a((java.io.File) r12, (java.lang.String) r0, (boolean) r6)     // Catch:{ all -> 0x00d4 }
            com.apm.insight.runtime.n.a((java.lang.String) r1, (java.lang.String) r11)     // Catch:{ all -> 0x00d4 }
            java.lang.String r11 = r12.getAbsolutePath()     // Catch:{ all -> 0x00d4 }
            com.apm.insight.nativecrash.NativeImpl.i(r11)     // Catch:{ all -> 0x00d4 }
            java.lang.String r11 = r12.getAbsolutePath()     // Catch:{ IOException -> 0x00d6, all -> 0x00cc }
            org.json.JSONArray r11 = com.apm.insight.l.f.a((java.lang.String) r11)     // Catch:{ IOException -> 0x00d6, all -> 0x00cc }
            r10.m = r11     // Catch:{ IOException -> 0x00d6, all -> 0x00cc }
            r10.a((org.json.JSONArray) r11)     // Catch:{ IOException -> 0x00d6, all -> 0x00cc }
            goto L_0x00d6
        L_0x00cc:
            r11 = move-exception
            com.apm.insight.c.a()     // Catch:{ all -> 0x00d4 }
            com.apm.insight.runtime.j.a(r11, r7)     // Catch:{ all -> 0x00d4 }
            goto L_0x00d6
        L_0x00d4:
            r11 = move-exception
            goto L_0x00e1
        L_0x00d6:
            org.json.JSONObject r11 = r10.g     // Catch:{ all -> 0x00d4 }
            if (r11 != 0) goto L_0x00e7
            org.json.JSONObject r11 = com.apm.insight.b.d.a()     // Catch:{ all -> 0x00d4 }
            r10.g = r11     // Catch:{ all -> 0x00d4 }
            goto L_0x00e7
        L_0x00e1:
            com.apm.insight.c.a()
            com.apm.insight.runtime.j.a(r11, r7)
        L_0x00e7:
            com.apm.insight.a.d()
            goto L_0x017a
        L_0x00ec:
            long r11 = r10.p     // Catch:{ all -> 0x0167 }
            r10.d = r11     // Catch:{ all -> 0x0167 }
            java.lang.String r11 = com.apm.insight.l.j.b()     // Catch:{ all -> 0x0167 }
            java.io.File r12 = new java.io.File     // Catch:{ all -> 0x0167 }
            java.io.File r0 = new java.io.File     // Catch:{ all -> 0x0167 }
            android.content.Context r8 = r10.f3154b     // Catch:{ all -> 0x0167 }
            java.io.File r8 = com.apm.insight.l.j.f((android.content.Context) r8)     // Catch:{ all -> 0x0167 }
            r0.<init>(r8, r11)     // Catch:{ all -> 0x0167 }
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ all -> 0x0167 }
            java.lang.String r9 = "trace"
            r8.<init>(r9)     // Catch:{ all -> 0x0167 }
            java.lang.String r9 = com.apm.insight.l.a.b()     // Catch:{ all -> 0x0167 }
            java.lang.String r4 = r9.replace(r5, r4)     // Catch:{ all -> 0x0167 }
            r8.append(r4)     // Catch:{ all -> 0x0167 }
            r8.append(r3)     // Catch:{ all -> 0x0167 }
            java.lang.String r3 = r8.toString()     // Catch:{ all -> 0x0167 }
            r12.<init>(r0, r3)     // Catch:{ all -> 0x0167 }
            java.io.File r0 = r12.getParentFile()     // Catch:{ all -> 0x0167 }
            r0.mkdirs()     // Catch:{ all -> 0x0167 }
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ all -> 0x0167 }
            r0.<init>()     // Catch:{ all -> 0x0167 }
            java.text.DateFormat r3 = com.apm.insight.l.b.a()     // Catch:{ all -> 0x0167 }
            java.util.Date r4 = new java.util.Date     // Catch:{ all -> 0x0167 }
            long r8 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x0167 }
            r4.<init>(r8)     // Catch:{ all -> 0x0167 }
            java.lang.String r3 = r3.format(r4)     // Catch:{ all -> 0x0167 }
            r0.append(r3)     // Catch:{ all -> 0x0167 }
            r0.append(r2)     // Catch:{ all -> 0x0167 }
            java.lang.String r0 = r0.toString()     // Catch:{ all -> 0x0167 }
            com.apm.insight.l.f.a((java.io.File) r12, (java.lang.String) r0, (boolean) r6)     // Catch:{ all -> 0x0167 }
            com.apm.insight.runtime.n.a((java.lang.String) r1, (java.lang.String) r11)     // Catch:{ all -> 0x0167 }
            java.lang.String r11 = r12.getAbsolutePath()     // Catch:{ all -> 0x0167 }
            com.apm.insight.nativecrash.NativeImpl.i(r11)     // Catch:{ all -> 0x0167 }
            java.lang.String r11 = r12.getAbsolutePath()     // Catch:{ IOException -> 0x0169, all -> 0x015f }
            org.json.JSONArray r11 = com.apm.insight.l.f.a((java.lang.String) r11)     // Catch:{ IOException -> 0x0169, all -> 0x015f }
            r10.m = r11     // Catch:{ IOException -> 0x0169, all -> 0x015f }
            r10.a((org.json.JSONArray) r11)     // Catch:{ IOException -> 0x0169, all -> 0x015f }
            goto L_0x0169
        L_0x015f:
            r11 = move-exception
            com.apm.insight.c.a()     // Catch:{ all -> 0x0167 }
            com.apm.insight.runtime.j.a(r11, r7)     // Catch:{ all -> 0x0167 }
            goto L_0x0169
        L_0x0167:
            r11 = move-exception
            goto L_0x0174
        L_0x0169:
            org.json.JSONObject r11 = r10.g     // Catch:{ all -> 0x0167 }
            if (r11 != 0) goto L_0x017a
            org.json.JSONObject r11 = com.apm.insight.b.d.a()     // Catch:{ all -> 0x0167 }
            r10.g = r11     // Catch:{ all -> 0x0167 }
            goto L_0x017a
        L_0x0174:
            com.apm.insight.c.a()
            com.apm.insight.runtime.j.a(r11, r7)
        L_0x017a:
            long r11 = r10.w
            r10.x = r11
            r0 = -1
            r10.w = r0
            int r11 = (r11 > r0 ? 1 : (r11 == r0 ? 0 : -1))
            if (r11 != 0) goto L_0x018b
            r11 = 1
            long r0 = r0 - r11
            r10.x = r0
        L_0x018b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.b.b.b(long):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:32:0x0098  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x00bd  */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x0121  */
    /* JADX WARNING: Removed duplicated region for block: B:85:0x0150  */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x016d  */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x0175  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void a(org.json.JSONArray r17) {
        /*
            r16 = this;
            r1 = r16
            r2 = r17
            if (r2 != 0) goto L_0x0007
            return
        L_0x0007:
            r3 = 0
            r1.g = r3
            r1.n = r3
            r4 = 0
            r1.o = r4
            org.json.JSONArray r5 = new org.json.JSONArray
            r5.<init>()
            org.json.JSONArray r6 = new org.json.JSONArray
            r6.<init>()
            org.json.JSONArray r0 = new org.json.JSONArray
            r0.<init>()
            java.lang.String r7 = "unknown"
            r1.i = r7
            r1.j = r7
            r1.k = r7
            r7 = 3
            int[] r7 = new int[r7]
            r7[r4] = r4
            r8 = 1
            r7[r8] = r4
            r9 = 2
            r7[r9] = r4
            r10 = r0
            r0 = r3
            r11 = r4
            r12 = r11
        L_0x0035:
            int r13 = r17.length()
            if (r11 >= r13) goto L_0x01af
            java.lang.String r13 = r2.optString(r11)
            boolean r14 = android.text.TextUtils.isEmpty(r13)
            java.lang.String r15 = "NPTH_CATCH"
            r3 = 40
            java.lang.String r9 = "main"
            if (r14 == 0) goto L_0x00c7
            int r13 = r10.length()
            if (r13 <= 0) goto L_0x00b7
            boolean r13 = android.text.TextUtils.isEmpty(r0)
            if (r13 != 0) goto L_0x00b7
            org.json.JSONObject r13 = r1.g
            if (r13 != 0) goto L_0x0068
            boolean r13 = r9.equals(r0)
            if (r13 == 0) goto L_0x0068
            org.json.JSONObject r13 = r1.c(r10)
            r1.g = r13
            goto L_0x006f
        L_0x0068:
            org.json.JSONObject r13 = r1.a((java.lang.String) r0, (org.json.JSONArray) r10)
            r5.put(r13)
        L_0x006f:
            boolean r9 = r9.equals(r0)     // Catch:{ all -> 0x0081 }
            if (r9 != 0) goto L_0x0081
            int r3 = r0.indexOf(r3)     // Catch:{ all -> 0x0081 }
            java.lang.String r3 = r0.substring(r4, r3)     // Catch:{ all -> 0x0081 }
            java.lang.String r0 = r3.trim()     // Catch:{ all -> 0x0081 }
        L_0x0081:
            r3 = r0
            boolean r0 = r1.a((java.lang.String) r3)
            if (r0 != 0) goto L_0x00b7
            int[] r0 = r1.b((org.json.JSONArray) r10)     // Catch:{ IllegalArgumentException -> 0x008d, all -> 0x0095 }
            goto L_0x0096
        L_0x008d:
            r0 = move-exception
            r9 = r0
            com.apm.insight.c.a()
            com.apm.insight.runtime.j.a(r9, r15)
        L_0x0095:
            r0 = 0
        L_0x0096:
            if (r0 == 0) goto L_0x00b7
            r9 = r0[r4]
            r13 = r7[r4]
            if (r9 <= r13) goto L_0x00a2
            r7[r4] = r9
            r1.i = r3
        L_0x00a2:
            r9 = r0[r8]
            r13 = r7[r8]
            if (r9 <= r13) goto L_0x00ac
            r7[r8] = r9
            r1.j = r3
        L_0x00ac:
            r9 = 2
            r0 = r0[r9]
            r13 = r7[r9]
            if (r0 <= r13) goto L_0x00b7
            r7[r9] = r0
            r1.k = r3
        L_0x00b7:
            int r0 = r10.length()
            if (r0 <= 0) goto L_0x00c3
            org.json.JSONArray r0 = new org.json.JSONArray
            r0.<init>()
            r10 = r0
        L_0x00c3:
            r0 = 0
        L_0x00c4:
            r9 = 2
            goto L_0x01aa
        L_0x00c7:
            if (r12 == 0) goto L_0x018d
            if (r12 == r8) goto L_0x00cc
            goto L_0x00c4
        L_0x00cc:
            java.lang.String r14 = " prio="
            boolean r14 = r13.contains(r14)
            if (r14 == 0) goto L_0x017e
            int r14 = r10.length()
            if (r14 <= 0) goto L_0x0140
            boolean r14 = android.text.TextUtils.isEmpty(r0)
            if (r14 != 0) goto L_0x0140
            org.json.JSONObject r14 = r1.g
            if (r14 != 0) goto L_0x00f1
            boolean r14 = r9.equals(r0)
            if (r14 == 0) goto L_0x00f1
            org.json.JSONObject r14 = r1.c(r10)
            r1.g = r14
            goto L_0x00f8
        L_0x00f1:
            org.json.JSONObject r14 = r1.a((java.lang.String) r0, (org.json.JSONArray) r10)
            r5.put(r14)
        L_0x00f8:
            boolean r14 = r9.equals(r0)     // Catch:{ all -> 0x010a }
            if (r14 != 0) goto L_0x010a
            int r3 = r0.indexOf(r3)     // Catch:{ all -> 0x010a }
            java.lang.String r3 = r0.substring(r4, r3)     // Catch:{ all -> 0x010a }
            java.lang.String r0 = r3.trim()     // Catch:{ all -> 0x010a }
        L_0x010a:
            r3 = r0
            boolean r0 = r1.a((java.lang.String) r3)
            if (r0 != 0) goto L_0x0140
            int[] r0 = r1.b((org.json.JSONArray) r10)     // Catch:{ IllegalArgumentException -> 0x0116, all -> 0x011e }
            goto L_0x011f
        L_0x0116:
            r0 = move-exception
            r14 = r0
            com.apm.insight.c.a()
            com.apm.insight.runtime.j.a(r14, r15)
        L_0x011e:
            r0 = 0
        L_0x011f:
            if (r0 == 0) goto L_0x0140
            r14 = r0[r4]
            r15 = r7[r4]
            if (r14 <= r15) goto L_0x012b
            r7[r4] = r14
            r1.i = r3
        L_0x012b:
            r14 = r0[r8]
            r15 = r7[r8]
            if (r14 <= r15) goto L_0x0135
            r7[r8] = r14
            r1.j = r3
        L_0x0135:
            r14 = 2
            r0 = r0[r14]
            r15 = r7[r14]
            if (r0 <= r15) goto L_0x0140
            r7[r14] = r0
            r1.k = r3
        L_0x0140:
            r0 = 34
            int r3 = r13.indexOf(r0, r8)
            java.lang.String r3 = r13.substring(r8, r3)
            boolean r9 = r9.equals(r3)
            if (r9 != 0) goto L_0x016d
            java.lang.String r9 = "  ("
            java.lang.StringBuilder r3 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOO0o(r3, r9)
            r9 = 2
            int r0 = r13.indexOf(r0, r9)
            int r0 = r0 + r8
            java.lang.String r0 = r13.substring(r0)
            r3.append(r0)
            java.lang.String r0 = " )"
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            goto L_0x016f
        L_0x016d:
            r9 = 2
            r0 = r3
        L_0x016f:
            int r3 = r10.length()
            if (r3 <= 0) goto L_0x017a
            org.json.JSONArray r10 = new org.json.JSONArray
            r10.<init>()
        L_0x017a:
            r10.put(r13)
            goto L_0x01aa
        L_0x017e:
            r9 = 2
            boolean r3 = android.text.TextUtils.isEmpty(r0)
            if (r3 == 0) goto L_0x0189
            r6.put(r13)
            goto L_0x01aa
        L_0x0189:
            r10.put(r13)
            goto L_0x01aa
        L_0x018d:
            r9 = 2
            java.lang.String r3 = "DALVIK THREADS"
            boolean r3 = r13.startsWith(r3)
            if (r3 != 0) goto L_0x01a6
            java.lang.String r3 = "suspend"
            boolean r3 = r13.startsWith(r3)
            if (r3 != 0) goto L_0x01a6
            java.lang.String r3 = "\""
            boolean r3 = r13.startsWith(r3)
            if (r3 == 0) goto L_0x01a7
        L_0x01a6:
            r12 = r8
        L_0x01a7:
            r6.put(r13)
        L_0x01aa:
            int r11 = r11 + 1
            r3 = 0
            goto L_0x0035
        L_0x01af:
            int r0 = r5.length()
            if (r0 <= 0) goto L_0x01d3
            r1.m = r6
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch:{ JSONException -> 0x01cf }
            r0.<init>()     // Catch:{ JSONException -> 0x01cf }
            r1.n = r0     // Catch:{ JSONException -> 0x01cf }
            java.lang.String r2 = "thread_all_count"
            int r3 = r5.length()     // Catch:{ JSONException -> 0x01cf }
            r0.put(r2, r3)     // Catch:{ JSONException -> 0x01cf }
            org.json.JSONObject r0 = r1.n     // Catch:{ JSONException -> 0x01cf }
            java.lang.String r2 = "thread_stacks"
            r0.put(r2, r5)     // Catch:{ JSONException -> 0x01cf }
            return
        L_0x01cf:
            r0 = move-exception
            r0.printStackTrace()
        L_0x01d3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.b.b.a(org.json.JSONArray):void");
    }

    private int[] b(JSONArray jSONArray) throws IllegalArgumentException {
        int i2 = 0;
        while (i2 < jSONArray.length()) {
            String optString = jSONArray.optString(i2);
            int indexOf = (optString == null || optString.isEmpty()) ? -1 : optString.indexOf("utm=");
            if (indexOf > 0) {
                if (this.C == null) {
                    this.C = Pattern.compile("[^0-9]+");
                }
                String[] split = this.C.split(optString.substring(indexOf));
                if (split == null || split.length < 2) {
                    return null;
                }
                try {
                    int intValue = Integer.decode(split[1]).intValue();
                    int intValue2 = Integer.decode(split[2]).intValue();
                    return new int[]{intValue, intValue2, intValue + intValue2};
                } catch (Throwable unused) {
                    throw new IllegalArgumentException("Err stack line: ".concat(optString));
                }
            } else {
                i2++;
            }
        }
        return null;
    }

    private static String b(float f2) {
        return a(f2 / 100.0f);
    }

    private static void b(String str, JSONArray jSONArray) {
        for (ICrashCallback next : l.a().e()) {
            try {
                if (next instanceof com.apm.insight.b) {
                    ((com.apm.insight.b) next).a(CrashType.ANR, str, (Thread) null, jSONArray);
                } else {
                    next.onCrash(CrashType.ANR, str, (Thread) null);
                }
            } catch (Throwable th) {
                c.a();
                j.a(th, "NPTH_CATCH");
            }
        }
    }

    private boolean a(String str) {
        if (this.B == null) {
            JSONArray b2 = com.apm.insight.runtime.a.b();
            if (b2 != null) {
                this.B = new LinkedList();
                this.l = b2.optString(0);
                for (int i2 = 1; i2 < b2.length(); i2++) {
                    try {
                        this.B.add(Pattern.compile(b2.optString(i2)));
                    } catch (Throwable unused) {
                    }
                }
            }
            if (this.B == null) {
                LinkedList linkedList = new LinkedList();
                this.B = linkedList;
                linkedList.add(Pattern.compile("^main$"));
                this.B.add(Pattern.compile("^default_npth_thread$"));
                this.B.add(Pattern.compile("^RenderThread$"));
                this.B.add(Pattern.compile("^Jit thread pool worker thread.*$"));
            }
        }
        for (Pattern matcher : this.B) {
            if (matcher.matcher(str).matches()) {
                return true;
            }
        }
        return false;
    }

    private JSONObject a(String str, JSONArray jSONArray) {
        JSONObject jSONObject = new JSONObject();
        JSONArray b2 = com.apm.insight.a.b(jSONArray);
        if (b2.length() != jSONArray.length()) {
            this.o++;
        }
        try {
            jSONObject.put("thread_name", str);
            jSONObject.put("thread_stack", b2);
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r22v1, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r22v2, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r22v3, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r22v4, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r22v5, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r22v6, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r22v7, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r22v8, resolved type: boolean} */
    /* JADX WARNING: Code restructure failed: missing block: B:114:0x01fa, code lost:
        if (r3 != 5) goto L_0x0254;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:103:0x01e7  */
    /* JADX WARNING: Removed duplicated region for block: B:127:0x0230  */
    /* JADX WARNING: Removed duplicated region for block: B:130:0x023d  */
    /* JADX WARNING: Removed duplicated region for block: B:133:0x0248  */
    /* JADX WARNING: Removed duplicated region for block: B:136:0x0252  */
    /* JADX WARNING: Removed duplicated region for block: B:139:0x0259  */
    /* JADX WARNING: Removed duplicated region for block: B:158:0x02a9  */
    /* JADX WARNING: Removed duplicated region for block: B:160:0x02b0 A[LOOP:3: B:101:0x01e4->B:160:0x02b0, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:189:0x0356  */
    /* JADX WARNING: Removed duplicated region for block: B:192:0x0365  */
    /* JADX WARNING: Removed duplicated region for block: B:200:0x038d  */
    /* JADX WARNING: Removed duplicated region for block: B:229:0x03cc A[EDGE_INSN: B:229:0x03cc->B:210:0x03cc ?: BREAK  , SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:231:0x03e2 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:235:0x02b8 A[EDGE_INSN: B:235:0x02b8->B:161:0x02b8 ?: BREAK  , SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void a(java.lang.String r29, org.json.JSONObject r30) throws org.json.JSONException {
        /*
            r28 = this;
            r0 = r28
            r1 = r30
            android.os.SystemClock.uptimeMillis()
            java.lang.String r2 = "\n"
            r3 = r29
            java.lang.String[] r2 = r3.split(r2)
            r3 = 3
            float[] r4 = new float[r3]
            r5 = 0
            r6 = -1082130432(0xffffffffbf800000, float:-1.0)
            java.lang.Float r7 = java.lang.Float.valueOf(r6)
            r4[r5] = r6
            r8 = 1
            r4[r8] = r6
            r9 = 2
            r4[r9] = r6
            java.util.HashMap r6 = new java.util.HashMap
            r6.<init>()
            java.util.HashMap r10 = new java.util.HashMap
            r10.<init>()
            java.util.HashMap r11 = new java.util.HashMap
            r11.<init>()
            java.util.HashMap r12 = new java.util.HashMap
            r12.<init>()
            java.util.HashMap r13 = new java.util.HashMap
            r13.<init>()
            int r14 = r2.length
            java.lang.String r15 = "unknown"
            r3 = r5
            r18 = r3
            r16 = r15
            r17 = r16
        L_0x0044:
            java.lang.String r9 = "total"
            if (r5 >= r14) goto L_0x03f6
            r8 = r2[r5]
            boolean r20 = android.text.TextUtils.isEmpty(r8)
            if (r20 != 0) goto L_0x03d1
            r20 = r2
            java.lang.String r2 = ""
            r21 = r14
            if (r3 == 0) goto L_0x03a3
            r14 = 1
            if (r3 == r14) goto L_0x02cc
            r14 = 2
            if (r3 == r14) goto L_0x02c2
            r14 = 3
            if (r3 == r14) goto L_0x006e
            r22 = r3
            r24 = r12
            r25 = r13
            r3 = r14
            r23 = r15
            r15 = r16
            goto L_0x03c6
        L_0x006e:
            java.lang.String r14 = "\\s"
            java.lang.String[] r14 = r8.split(r14)
            r22 = r3
            int r3 = r14.length
            r23 = r15
            r15 = 2
            if (r3 < r15) goto L_0x02bd
            java.lang.String r3 = "CPU"
            r15 = 0
            r1 = r14[r15]
            boolean r1 = r3.equalsIgnoreCase(r1)
            if (r1 == 0) goto L_0x00cb
            java.lang.String r1 = "usage"
            r3 = 1
            r15 = r14[r3]
            boolean r1 = r1.equalsIgnoreCase(r15)
            if (r1 == 0) goto L_0x00cb
            java.lang.String r1 = "ago"
            boolean r1 = r8.contains(r1)
            if (r1 == 0) goto L_0x009c
            r18 = 1
        L_0x009c:
            boolean r1 = r6.isEmpty()
            if (r1 == 0) goto L_0x00c5
            boolean r1 = r10.isEmpty()
            if (r1 == 0) goto L_0x00c5
            boolean r1 = r11.isEmpty()
            if (r1 == 0) goto L_0x00c5
            boolean r1 = r13.isEmpty()
            if (r1 == 0) goto L_0x00c5
            boolean r1 = r12.isEmpty()
            if (r1 != 0) goto L_0x00bb
            goto L_0x00c5
        L_0x00bb:
            r24 = r12
            r25 = r13
            r0 = r22
        L_0x00c1:
            r1 = 4
            r3 = 3
            goto L_0x03c9
        L_0x00c5:
            r24 = r12
            r25 = r13
            r0 = 4
            goto L_0x00c1
        L_0x00cb:
            boolean r1 = r6.isEmpty()
            if (r1 != 0) goto L_0x00ea
            boolean r1 = r10.isEmpty()
            if (r1 != 0) goto L_0x00ea
            boolean r1 = r11.isEmpty()
            if (r1 != 0) goto L_0x00ea
            boolean r1 = r13.isEmpty()
            if (r1 != 0) goto L_0x00ea
            boolean r1 = r12.isEmpty()
            if (r1 != 0) goto L_0x00ea
            goto L_0x00c5
        L_0x00ea:
            boolean r1 = r6.isEmpty()
            if (r1 == 0) goto L_0x00ff
            r1 = 1
            r15 = r14[r1]
            java.lang.String r1 = "TOTAL:"
            boolean r1 = r15.equalsIgnoreCase(r1)
            if (r1 == 0) goto L_0x00ff
            r8 = r2
            r0 = r6
            goto L_0x0183
        L_0x00ff:
            android.content.Context r1 = r0.f3154b
            java.lang.String r1 = r1.getPackageName()
            boolean r1 = r8.contains(r1)
            if (r1 == 0) goto L_0x014e
            r8 = r2
            r1 = 0
        L_0x010d:
            int r15 = r14.length
            if (r1 >= r15) goto L_0x014c
            r15 = r14[r1]
            android.content.Context r3 = r0.f3154b
            java.lang.String r3 = r3.getPackageName()
            boolean r3 = r15.contains(r3)
            if (r3 == 0) goto L_0x0147
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r8 = r14[r1]
            r15 = 47
            int r15 = r8.indexOf(r15)
            r19 = 1
            int r15 = r15 + 1
            r24 = r14[r1]
            int r24 = r24.length()
            int r0 = r24 + -1
            java.lang.String r0 = r8.substring(r15, r0)
            r3.append(r0)
            r0 = 95
            r3.append(r0)
            java.lang.String r8 = r3.toString()
        L_0x0147:
            int r1 = r1 + 1
            r0 = r28
            goto L_0x010d
        L_0x014c:
            r0 = r11
            goto L_0x0183
        L_0x014e:
            boolean r0 = r10.isEmpty()
            if (r0 == 0) goto L_0x015f
            java.lang.String r0 = "system_server:"
            boolean r0 = r8.contains(r0)
            if (r0 == 0) goto L_0x015f
            r8 = r2
            r0 = r10
            goto L_0x0183
        L_0x015f:
            boolean r0 = r13.isEmpty()
            if (r0 == 0) goto L_0x0170
            java.lang.String r0 = "kswapd"
            boolean r0 = r8.contains(r0)
            if (r0 == 0) goto L_0x0170
            r8 = r2
            r0 = r13
            goto L_0x0183
        L_0x0170:
            boolean r0 = r12.isEmpty()
            if (r0 == 0) goto L_0x0181
            java.lang.String r0 = "dex2oat"
            boolean r0 = r8.contains(r0)
            if (r0 == 0) goto L_0x0181
            r8 = r2
            r0 = r12
            goto L_0x0183
        L_0x0181:
            r8 = r2
            r0 = 0
        L_0x0183:
            if (r0 == 0) goto L_0x02bd
            r1 = 0
        L_0x0186:
            r3 = r14[r1]
            java.lang.String r15 = "%"
            boolean r3 = r3.contains(r15)
            if (r3 != 0) goto L_0x0195
            int r1 = r1 + 1
            int r3 = r14.length
            if (r1 < r3) goto L_0x0186
        L_0x0195:
            r3 = r14[r1]     // Catch:{ all -> 0x01cc }
            java.lang.String r3 = r3.replace(r15, r2)     // Catch:{ all -> 0x01cc }
            java.lang.Float r3 = java.lang.Float.valueOf(r3)     // Catch:{ all -> 0x01cc }
            float r3 = r3.floatValue()     // Catch:{ all -> 0x01cc }
            r24 = r12
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch:{ all -> 0x01c9 }
            r12.<init>()     // Catch:{ all -> 0x01c9 }
            r12.append(r8)     // Catch:{ all -> 0x01c9 }
            r12.append(r9)     // Catch:{ all -> 0x01c9 }
            java.lang.String r12 = r12.toString()     // Catch:{ all -> 0x01c9 }
            if (r0 != r6) goto L_0x01b9
            r25 = r13
            goto L_0x01c1
        L_0x01b9:
            r25 = r13
            int r13 = com.apm.insight.l.d.d()     // Catch:{ all -> 0x01cf }
            float r13 = (float) r13     // Catch:{ all -> 0x01cf }
            float r3 = r3 / r13
        L_0x01c1:
            java.lang.Float r3 = java.lang.Float.valueOf(r3)     // Catch:{ all -> 0x01cf }
            r0.put(r12, r3)     // Catch:{ all -> 0x01cf }
            goto L_0x01e1
        L_0x01c9:
            r25 = r13
            goto L_0x01cf
        L_0x01cc:
            r24 = r12
            goto L_0x01c9
        L_0x01cf:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r8)
            r3.append(r9)
            java.lang.String r3 = r3.toString()
            r0.put(r3, r7)
        L_0x01e1:
            int r1 = r1 + 3
            r3 = 0
        L_0x01e4:
            int r12 = r14.length
            if (r1 >= r12) goto L_0x02b8
            java.lang.String r12 = "softirq"
            if (r3 == 0) goto L_0x020a
            r13 = 1
            if (r3 == r13) goto L_0x0207
            r13 = 2
            if (r3 == r13) goto L_0x0204
            r13 = 3
            if (r3 == r13) goto L_0x0201
            r13 = 4
            if (r3 == r13) goto L_0x01fe
            r13 = 5
            r27 = r3
            if (r3 == r13) goto L_0x024a
            goto L_0x0254
        L_0x01fe:
            r27 = r3
            goto L_0x0240
        L_0x0201:
            r27 = r3
            goto L_0x0233
        L_0x0204:
            r27 = r3
            goto L_0x0226
        L_0x0207:
            r27 = r3
            goto L_0x0219
        L_0x020a:
            r13 = r14[r1]
            r27 = r3
            java.lang.String r3 = "user"
            boolean r13 = r3.equalsIgnoreCase(r13)
            if (r13 == 0) goto L_0x0219
            r12 = r3
            r3 = 1
            goto L_0x0257
        L_0x0219:
            r3 = r14[r1]
            java.lang.String r13 = "kernel"
            boolean r3 = r13.equalsIgnoreCase(r3)
            if (r3 == 0) goto L_0x0226
            r12 = r13
            r3 = 2
            goto L_0x0257
        L_0x0226:
            r3 = r14[r1]
            java.lang.String r13 = "iowait"
            boolean r3 = r13.equalsIgnoreCase(r3)
            if (r3 == 0) goto L_0x0233
            r12 = r13
            r3 = 3
            goto L_0x0257
        L_0x0233:
            r3 = r14[r1]
            java.lang.String r13 = "irq"
            boolean r3 = r13.equalsIgnoreCase(r3)
            if (r3 == 0) goto L_0x0240
            r12 = r13
            r3 = 4
            goto L_0x0257
        L_0x0240:
            r3 = r14[r1]
            boolean r3 = r12.equalsIgnoreCase(r3)
            if (r3 == 0) goto L_0x024a
            r3 = 5
            goto L_0x0257
        L_0x024a:
            r3 = r14[r1]
            boolean r3 = r12.equalsIgnoreCase(r3)
            if (r3 == 0) goto L_0x0254
            r3 = 6
            goto L_0x0257
        L_0x0254:
            r3 = r27
            r12 = 0
        L_0x0257:
            if (r12 == 0) goto L_0x02a9
            int r13 = r1 + -1
            r13 = r14[r13]     // Catch:{ all -> 0x0293 }
            java.lang.String r13 = r13.replace(r15, r2)     // Catch:{ all -> 0x0293 }
            java.lang.Float r13 = java.lang.Float.valueOf(r13)     // Catch:{ all -> 0x0293 }
            float r13 = r13.floatValue()     // Catch:{ all -> 0x0293 }
            r26 = r14
            java.lang.StringBuilder r14 = new java.lang.StringBuilder     // Catch:{ all -> 0x0290 }
            r14.<init>()     // Catch:{ all -> 0x0290 }
            r14.append(r8)     // Catch:{ all -> 0x0290 }
            r14.append(r12)     // Catch:{ all -> 0x0290 }
            java.lang.String r14 = r14.toString()     // Catch:{ all -> 0x0290 }
            if (r0 != r6) goto L_0x027f
            r27 = r15
            goto L_0x0287
        L_0x027f:
            r27 = r15
            int r15 = com.apm.insight.l.d.d()     // Catch:{ all -> 0x0296 }
            float r15 = (float) r15     // Catch:{ all -> 0x0296 }
            float r13 = r13 / r15
        L_0x0287:
            java.lang.Float r13 = java.lang.Float.valueOf(r13)     // Catch:{ all -> 0x0296 }
            r0.put(r14, r13)     // Catch:{ all -> 0x0296 }
        L_0x028e:
            r12 = 6
            goto L_0x02ae
        L_0x0290:
            r27 = r15
            goto L_0x0296
        L_0x0293:
            r26 = r14
            goto L_0x0290
        L_0x0296:
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            r13.append(r8)
            r13.append(r12)
            java.lang.String r12 = r13.toString()
            r0.put(r12, r7)
            goto L_0x028e
        L_0x02a9:
            r26 = r14
            r27 = r15
            goto L_0x028e
        L_0x02ae:
            if (r3 >= r12) goto L_0x02b8
            int r1 = r1 + 3
            r14 = r26
            r15 = r27
            goto L_0x01e4
        L_0x02b8:
            r15 = r16
            r3 = 3
            goto L_0x03c6
        L_0x02bd:
            r24 = r12
            r25 = r13
            goto L_0x02b8
        L_0x02c2:
            r22 = r3
            r24 = r12
            r25 = r13
            r23 = r15
            goto L_0x0359
        L_0x02cc:
            r22 = r3
            r24 = r12
            r25 = r13
            r23 = r15
            java.lang.String r8 = r8.trim()
            java.lang.String r0 = r8.toLowerCase()
            java.lang.String r1 = "shortmsg"
            boolean r1 = r0.startsWith(r1)
            r3 = 58
            if (r1 == 0) goto L_0x02ef
            int r1 = r8.indexOf(r3)
            r8.substring(r1)
            r14 = 0
            goto L_0x02ff
        L_0x02ef:
            java.lang.String r1 = "reason:"
            boolean r1 = r0.startsWith(r1)
            if (r1 == 0) goto L_0x0391
            int r1 = r8.indexOf(r3)
            r8.substring(r1)
            r14 = 1
        L_0x02ff:
            java.lang.String r1 = "input dispatch"
            boolean r1 = r0.contains(r1)
            if (r1 == 0) goto L_0x030c
            java.lang.String r0 = "Input dispatching timed out"
        L_0x0309:
            r17 = r0
            goto L_0x0354
        L_0x030c:
            java.lang.String r1 = "broadcast of intent"
            boolean r1 = r0.contains(r1)
            if (r1 == 0) goto L_0x0317
            java.lang.String r0 = "Broadcast of Intent"
            goto L_0x0309
        L_0x0317:
            java.lang.String r1 = "executing service"
            boolean r3 = r0.contains(r1)
            if (r3 == 0) goto L_0x0341
            java.lang.String r0 = "null"
            r15 = r16
            boolean r0 = r0.equalsIgnoreCase(r15)
            if (r0 == 0) goto L_0x033c
            java.lang.String r0 = "service "
            int r0 = r8.indexOf(r0)
            int r0 = r0 + 8
            java.lang.String r0 = r8.substring(r0)
            java.lang.String r16 = r0.trim()
            r17 = r1
            goto L_0x0354
        L_0x033c:
            r17 = r1
        L_0x033e:
            r16 = r15
            goto L_0x0354
        L_0x0341:
            r15 = r16
            java.lang.String r1 = "service.startforeground"
            boolean r0 = r0.contains(r1)
            if (r0 == 0) goto L_0x0350
            java.lang.String r0 = "not call Service.startForeground"
            r17 = r0
            goto L_0x033e
        L_0x0350:
            r16 = r15
            r17 = r23
        L_0x0354:
            if (r14 == 0) goto L_0x0359
            r0 = 2
            goto L_0x00c1
        L_0x0359:
            java.lang.String r0 = r8.trim()
            java.lang.String r1 = "Load:"
            boolean r3 = r0.startsWith(r1)
            if (r3 == 0) goto L_0x038d
            java.lang.String r0 = r0.replace(r1, r2)
            java.lang.String r0 = r0.trim()
            java.lang.String r1 = "/"
            java.lang.String[] r0 = r0.split(r1)
            int r1 = r0.length
            r3 = 3
            if (r3 != r1) goto L_0x038a
            r1 = 0
        L_0x0378:
            int r2 = r0.length
            if (r1 >= r2) goto L_0x038a
            r2 = r0[r1]
            java.lang.Float r2 = java.lang.Float.valueOf(r2)
            float r2 = r2.floatValue()
            r4[r1] = r2
            int r1 = r1 + 1
            goto L_0x0378
        L_0x038a:
            r0 = r3
        L_0x038b:
            r1 = 4
            goto L_0x03c9
        L_0x038d:
            r3 = 3
        L_0x038e:
            r0 = r22
            goto L_0x038b
        L_0x0391:
            r15 = r16
            r3 = 3
            java.lang.String r1 = "appfreeze"
            boolean r0 = r0.contains(r1)
            if (r0 == 0) goto L_0x03c6
            java.lang.String r17 = "AppFreeze"
            r0 = 10
            r16 = r15
            goto L_0x038b
        L_0x03a3:
            r22 = r3
            r24 = r12
            r25 = r13
            r23 = r15
            r15 = r16
            r3 = 3
            java.lang.String r0 = r8.trim()
            java.lang.String r1 = "tag:"
            boolean r1 = r0.startsWith(r1)
            if (r1 == 0) goto L_0x03c6
            java.lang.String r1 = "tag:"
            java.lang.String r0 = r0.replace(r1, r2)
            java.lang.String r16 = r0.trim()
            r0 = 1
            goto L_0x038b
        L_0x03c6:
            r16 = r15
            goto L_0x038e
        L_0x03c9:
            if (r0 >= r1) goto L_0x03cc
            goto L_0x03e2
        L_0x03cc:
            r15 = r16
            r0 = r17
            goto L_0x03fb
        L_0x03d1:
            r20 = r2
            r22 = r3
            r24 = r12
            r25 = r13
            r21 = r14
            r23 = r15
            r15 = r16
            r3 = 3
            r0 = r22
        L_0x03e2:
            int r5 = r5 + 1
            r1 = r30
            r3 = r0
            r2 = r20
            r14 = r21
            r15 = r23
            r12 = r24
            r13 = r25
            r8 = 1
            r0 = r28
            goto L_0x0044
        L_0x03f6:
            r24 = r12
            r25 = r13
            goto L_0x03cc
        L_0x03fb:
            java.lang.String r1 = "anr_tag"
            r2 = r30
            r2.put(r1, r15)
            java.lang.String r1 = "anr_has_ago"
            java.lang.String r3 = java.lang.String.valueOf(r18)
            r2.put(r1, r3)
            java.lang.String r1 = "anr_reason"
            r2.put(r1, r0)
            java.lang.String r0 = "app"
            a(r11, r2, r0)
            a(r6, r2, r9)
            boolean r0 = r10.isEmpty()
            java.lang.String r1 = "not found"
            if (r0 == 0) goto L_0x0426
            java.lang.String r0 = "npth_anr_systemserver_total"
            r2.put(r0, r1)
            goto L_0x0437
        L_0x0426:
            java.lang.Float r0 = com.apm.insight.l.c.AnonymousClass1.a(r10)
            float r0 = r0.floatValue()
            java.lang.String r0 = b((float) r0)
            java.lang.String r3 = "npth_anr_systemserver_total"
            r2.put(r3, r0)
        L_0x0437:
            boolean r0 = r25.isEmpty()
            if (r0 == 0) goto L_0x0443
            java.lang.String r0 = "npth_anr_kswapd_total"
            r2.put(r0, r1)
            goto L_0x0454
        L_0x0443:
            java.lang.Float r0 = com.apm.insight.l.c.AnonymousClass1.a(r25)
            float r0 = r0.floatValue()
            java.lang.String r0 = b((float) r0)
            java.lang.String r3 = "npth_anr_kswapd_total"
            r2.put(r3, r0)
        L_0x0454:
            boolean r0 = r24.isEmpty()
            if (r0 == 0) goto L_0x0460
            java.lang.String r0 = "npth_anr_dex2oat_total"
            r2.put(r0, r1)
            return
        L_0x0460:
            java.lang.Float r0 = com.apm.insight.l.c.AnonymousClass1.a(r24)
            float r0 = r0.floatValue()
            java.lang.String r0 = b((float) r0)
            java.lang.String r1 = "npth_anr_dex2oat_total"
            r2.put(r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.b.b.a(java.lang.String, org.json.JSONObject):void");
    }

    private static void a(HashMap<String, Float> hashMap, JSONObject jSONObject, String str) throws JSONException {
        String concat = "npth_anr_".concat(String.valueOf(str));
        if (hashMap.isEmpty()) {
            jSONObject.put(concat + "_total", "not found");
            return;
        }
        float f2 = 0.0f;
        float f3 = 0.0f;
        float f4 = 0.0f;
        float f5 = 0.0f;
        float f6 = 0.0f;
        for (Map.Entry next : hashMap.entrySet()) {
            String str2 = (String) next.getKey();
            if (str2.endsWith("user")) {
                f2 += ((Float) next.getValue()).floatValue();
            } else if (str2.endsWith("kernel")) {
                f3 += ((Float) next.getValue()).floatValue();
            } else if (str2.endsWith("iowait")) {
                f4 += ((Float) next.getValue()).floatValue();
            } else if (str2.endsWith("irq")) {
                f5 += ((Float) next.getValue()).floatValue();
            } else if (str2.endsWith("softirq")) {
                f6 = ((Float) next.getValue()).floatValue() + f6;
            }
        }
        float f7 = f2 + f3 + f4 + f5 + f6;
        jSONObject.put(C2371HISPj7KHQ7.OyIbF7L6XB(concat, "_total"), b(f7));
        jSONObject.put(concat + "_kernel_user_ratio", a(f3, f7));
        jSONObject.put(concat + "_iowait_user_ratio", a(f4, f7));
    }

    private static String a(float f2, float f3) {
        if (f3 > 0.0f) {
            return a(f2 / f3);
        }
        return f2 > 0.0f ? "100%" : "0%";
    }

    private static String a(float f2) {
        if (f2 <= 0.0f) {
            return "0%";
        }
        if (f2 <= 0.1f) {
            return "0% - 10%";
        }
        if (f2 <= 0.3f) {
            return "10% - 30%";
        }
        if (f2 <= 0.6f) {
            return "30% - 60%";
        }
        if (f2 <= 0.9f) {
            return "60% - 90%";
        }
        return "90% - 100%";
    }
}
