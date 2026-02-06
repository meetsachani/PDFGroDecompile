package com.inmobi.media;

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.o000Oooo.C1573o0ooOoO;
import oOOO0O0O.o0oo0OOO.C6530OooOO0o;
import oOOO0O0O.o0oo0OOO.C6573cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.a1  reason: case insensitive filesystem */
public final class C5731a1 extends C6098z3 {

    /* renamed from: b  reason: collision with root package name */
    public final Context f4456b;
    public final long c;
    public final int d;
    public final ActivityManager e;
    public final C5796e6 f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C5731a1(Context context, A3 a3, long j, int i) {
        super(a3);
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(a3, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f4456b = context;
        this.c = j;
        this.d = i;
        Object systemService = context.getSystemService("activity");
        C8255OooO0o0.OooOO0O(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
        this.e = (ActivityManager) systemService;
        ConcurrentHashMap concurrentHashMap = C5796e6.f4488b;
        this.f = C5781d6.a(context, "appClose");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:25:?, code lost:
        r10.close();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void a(com.inmobi.media.C5731a1 r16, android.app.ApplicationExitInfo r17) {
        /*
            r0 = r16
            java.lang.String r1 = "this$0"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r0, r1)
            com.inmobi.media.A3 r1 = r0.a
            com.inmobi.media.b1 r2 = new com.inmobi.media.b1
            int r3 = r17.getReason()
            java.lang.String r4 = r17.getDescription()
            java.io.InputStream r5 = r17.getTraceInputStream()
            int r0 = r0.d
            java.lang.String r6 = "\"main\""
            java.lang.String r7 = "ZygoteInit.java"
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            if (r5 == 0) goto L_0x0082
            java.io.BufferedReader r10 = new java.io.BufferedReader     // Catch:{ IOException -> 0x0075 }
            java.io.InputStreamReader r11 = new java.io.InputStreamReader     // Catch:{ IOException -> 0x0075 }
            r11.<init>(r5)     // Catch:{ IOException -> 0x0075 }
            r10.<init>(r11)     // Catch:{ IOException -> 0x0075 }
            r5 = 0
            r11 = r0
            r12 = r5
        L_0x0036:
            java.lang.String r13 = r10.readLine()     // Catch:{ all -> 0x004b }
            if (r13 == 0) goto L_0x0071
            java.lang.String r14 = "\n"
            if (r0 <= 0) goto L_0x004d
            if (r12 != 0) goto L_0x004d
            r9.append(r13)     // Catch:{ all -> 0x004b }
            r9.append(r14)     // Catch:{ all -> 0x004b }
            int r0 = r0 + -1
            goto L_0x004d
        L_0x004b:
            r0 = move-exception
            goto L_0x0077
        L_0x004d:
            boolean r15 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o0ooOOo(r13, r6, r5)     // Catch:{ all -> 0x004b }
            r16 = r0
            r0 = 1
            if (r15 != r0) goto L_0x005a
            r9.setLength(r5)     // Catch:{ all -> 0x004b }
            r12 = r0
        L_0x005a:
            if (r12 == 0) goto L_0x0064
            int r11 = r11 + -1
            r8.append(r13)     // Catch:{ all -> 0x004b }
            r8.append(r14)     // Catch:{ all -> 0x004b }
        L_0x0064:
            boolean r13 = oOOO0O0O.oO0oOo00.OooOO0.o0Oo0oo(r13, r7, r5)     // Catch:{ all -> 0x004b }
            if (r13 != r0) goto L_0x006b
            goto L_0x0071
        L_0x006b:
            if (r11 > 0) goto L_0x006e
            goto L_0x0071
        L_0x006e:
            r0 = r16
            goto L_0x0036
        L_0x0071:
            r10.close()     // Catch:{ IOException -> 0x0075 }
            goto L_0x0082
        L_0x0075:
            r0 = move-exception
            goto L_0x007b
        L_0x0077:
            r10.close()     // Catch:{ IOException -> 0x0075 }
            throw r0     // Catch:{ IOException -> 0x0075 }
        L_0x007b:
            java.lang.String r5 = "CommonExt"
            java.lang.String r6 = "Error reading from input stream"
            android.util.Log.e(r5, r6, r0)
        L_0x0082:
            int r0 = r8.length()
            java.lang.String r5 = "toString(...)"
            if (r0 != 0) goto L_0x0092
            java.lang.String r0 = r9.toString()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r5)
            goto L_0x0099
        L_0x0092:
            java.lang.String r0 = r8.toString()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r5)
        L_0x0099:
            r2.<init>(r4, r3, r0)
            r1.a(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C5731a1.a(com.inmobi.media.a1, android.app.ApplicationExitInfo):void");
    }

    public final void b() {
    }

    public final void a() {
        Xc.a.execute(new C6573cWbN6pumKk(this, 4));
    }

    public static final void a(C5731a1 a1Var) {
        C8255OooO0o0.OooOOO0(a1Var, "this$0");
        List<Object> OooOOo = a1Var.e.getHistoricalProcessExitReasons(a1Var.f4456b.getPackageName(), 0, 10);
        C8255OooO0o0.OooOO0o(OooOOo, "getHistoricalProcessExitReasons(...)");
        C5796e6 e6Var = a1Var.f;
        e6Var.getClass();
        long j = e6Var.a.getLong("exitReasonTimestamp", 0);
        long j2 = j;
        for (Object BsUTWEAMAI : OooOOo) {
            ApplicationExitInfo BsUTWEAMAI2 = C1573o0ooOoO.BsUTWEAMAI(BsUTWEAMAI);
            if (BsUTWEAMAI2.getTimestamp() > j) {
                long j3 = a1Var.c;
                Xc.a.schedule(new C6530OooOO0o(7, (Object) a1Var, (Object) BsUTWEAMAI2), j3, TimeUnit.MILLISECONDS);
                if (BsUTWEAMAI2.getTimestamp() > j2) {
                    j2 = BsUTWEAMAI2.getTimestamp();
                }
            }
        }
        C5796e6.a(a1Var.f, "exitReasonTimestamp", j2, false, 4, (Object) null);
    }
}
