package com.inmobi.media;

import android.app.Activity;
import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.Window;
import com.inmobi.adquality.models.AdQualityControl;
import com.inmobi.adquality.models.AdQualityResult;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import oOOO0O0O.o0oo0OOO.C6558Oooo0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.json.JSONObject;

/* renamed from: com.inmobi.media.n0  reason: case insensitive filesystem */
public final class C5925n0 {
    public final AdConfig.AdQualityConfig a;

    /* renamed from: b  reason: collision with root package name */
    public final C5810f5 f4538b;
    public final AtomicBoolean c = new AtomicBoolean(false);
    public final AtomicBoolean d = new AtomicBoolean(false);
    public final AtomicBoolean e = new AtomicBoolean(false);
    public final CopyOnWriteArrayList f = new CopyOnWriteArrayList();
    public AdQualityControl g;
    public qd h = qd.UNKNOWN;
    public AdQualityResult i;
    public String j = "";
    public JSONObject k = new JSONObject();
    public final AtomicBoolean l = new AtomicBoolean(false);

    public C5925n0(AdConfig.AdQualityConfig adQualityConfig, C5810f5 f5Var) {
        C8255OooO0o0.OooOOO0(adQualityConfig, "adQualityConfig");
        this.a = adQualityConfig;
        this.f4538b = f5Var;
    }

    public final boolean a() {
        if (this.c.get()) {
            a("ad quality session is already in progress. skipping...");
            return false;
        } else if (!this.a.getEnabled()) {
            a("config kill switch - false. ad quality will skip");
            return false;
        } else if (this.g == null) {
            a("setup not done. skipping");
            return false;
        } else {
            qd qdVar = this.h;
            if (qdVar != qd.UNKNOWN && qdVar != qd.HIDDEN) {
                return true;
            }
            a("ad view is not visible. skipping");
            return false;
        }
    }

    public final void a(AdQualityResult adQualityResult, boolean z) {
        if (adQualityResult.getBeaconUrl().length() == 0) {
            a("beacon is empty");
            return;
        }
        C6077xa xaVar = new C6077xa(adQualityResult);
        C5835h0 h0Var = new C5835h0(this, z);
        C5850i0 i0Var = C5850i0.a;
        C8255OooO0o0.OooOOO0(i0Var, "shouldProcess");
        ScheduledExecutorService scheduledExecutorService = C5790e0.a;
        C5790e0.a(0, new C5774d(i0Var, xaVar, h0Var));
    }

    public final void a(Ya ya, long j2, boolean z, La la) {
        a("isCapture started - " + this.l.get() + ", isReporting - " + z);
        if (!this.l.get() || z) {
            ya.post(new C6558Oooo0oO(this, ya, j2, z, la, 1));
        } else {
            a((Exception) null, "Screenshot process already in progress... skipping...");
        }
    }

    public static final void a(C5925n0 n0Var, View view, long j2, boolean z, La la) {
        C8255OooO0o0.OooOOO0(n0Var, "this$0");
        C8255OooO0o0.OooOOO0(view, "$adView");
        Log.i("AdQualityManager", "starting capture - draw");
        Gb gb = new Gb(view, n0Var.a);
        if (!z) {
            n0Var.f.add(gb);
        }
        C5895l0 l0Var = new C5895l0(n0Var, gb, z, la);
        C5910m0 m0Var = new C5910m0(n0Var);
        ScheduledExecutorService scheduledExecutorService = C5790e0.a;
        C5790e0.a(j2, new C5774d(m0Var, gb, l0Var));
        n0Var.l.set(!z);
    }

    public final void a(Activity activity, long j2, boolean z, La la) {
        a("isCapture started - " + this.l.get() + ", isReporting - " + z);
        if (!this.l.get() || z) {
            activity.getWindow().getDecorView().post(new C6558Oooo0oO(this, activity, j2, z, la, 0));
        } else {
            a((Exception) null, "Screenshot process already in progress... skipping...");
        }
    }

    public static final void a(C5925n0 n0Var, Activity activity, long j2, boolean z, La la) {
        C8255OooO0o0.OooOOO0(n0Var, "this$0");
        C8255OooO0o0.OooOOO0(activity, "$activity");
        n0Var.a("activity is visible");
        Window window = activity.getWindow();
        C8255OooO0o0.OooOO0o(window, "getWindow(...)");
        S9 s9 = new S9(window, n0Var.a);
        if (!z) {
            n0Var.f.add(s9);
        }
        C5895l0 l0Var = new C5895l0(n0Var, s9, z, la);
        C5910m0 m0Var = new C5910m0(n0Var);
        ScheduledExecutorService scheduledExecutorService = C5790e0.a;
        C5790e0.a(j2, new C5774d(m0Var, s9, l0Var));
        n0Var.l.set(!z);
    }

    public final void a(String str, byte[] bArr, boolean z) {
        Context d2 = Kb.d();
        if (d2 != null) {
            Wb wb = new Wb(d2.getFilesDir().getAbsolutePath() + "/adQuality/screenshots", bArr);
            if (!z) {
                this.f.add(wb);
            }
            C5865j0 j0Var = new C5865j0(this, z, wb, str);
            C5880k0 k0Var = C5880k0.a;
            C8255OooO0o0.OooOOO0(k0Var, "shouldProcess");
            ScheduledExecutorService scheduledExecutorService = C5790e0.a;
            C5790e0.a(0, new C5774d(k0Var, wb, j0Var));
        }
    }

    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:25:0x0070 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(boolean r11) {
        /*
            r10 = this;
            java.lang.String r0 = "checking for trigger"
            java.lang.String r1 = "AdQualityManager"
            android.util.Log.i(r1, r0)
            com.inmobi.adquality.models.AdQualityControl r0 = r10.g
            if (r0 == 0) goto L_0x00d1
            java.lang.String r5 = r0.getBeacon()
            if (r5 == 0) goto L_0x00d1
            java.util.concurrent.CopyOnWriteArrayList r0 = r10.f
            boolean r0 = r0.isEmpty()
            r9 = 1
            if (r0 == 0) goto L_0x0049
            java.util.concurrent.atomic.AtomicBoolean r0 = r10.d
            boolean r0 = r0.get()
            if (r0 == 0) goto L_0x0049
            java.util.concurrent.atomic.AtomicBoolean r0 = r10.e
            boolean r0 = r0.get()
            if (r0 != 0) goto L_0x0049
            java.util.concurrent.atomic.AtomicBoolean r11 = r10.e
            r11.set(r9)
            java.lang.String r11 = "session end - queuing result"
            r10.a((java.lang.String) r11)
            com.inmobi.adquality.models.AdQualityResult r11 = r10.i
            if (r11 != 0) goto L_0x0045
            com.inmobi.adquality.models.AdQualityResult r11 = new com.inmobi.adquality.models.AdQualityResult
            r7 = 8
            r8 = 0
            java.lang.String r3 = "null"
            r4 = 0
            r6 = 0
            r2 = r11
            r2.<init>(r3, r4, r5, r6, r7, r8)
        L_0x0045:
            r10.a((com.inmobi.adquality.models.AdQualityResult) r11, (boolean) r9)
            return
        L_0x0049:
            java.util.concurrent.atomic.AtomicBoolean r0 = r10.d
            boolean r0 = r0.get()
            if (r0 == 0) goto L_0x0098
            if (r11 != 0) goto L_0x0098
            java.util.concurrent.atomic.AtomicBoolean r11 = r10.e
            boolean r11 = r11.get()
            if (r11 != 0) goto L_0x0098
            java.util.concurrent.atomic.AtomicBoolean r11 = r10.e
            r11.set(r9)
            java.lang.String r11 = "session stop - queuing result"
            r10.a((java.lang.String) r11)
            java.util.concurrent.ScheduledExecutorService r11 = com.inmobi.media.C5790e0.a
            if (r11 == 0) goto L_0x0083
            r11.shutdown()
            r11.shutdownNow()     // Catch:{ InterruptedException -> 0x0070 }
            goto L_0x0083
        L_0x0070:
            r11.shutdownNow()     // Catch:{ Exception -> 0x0074 }
            goto L_0x007c
        L_0x0074:
            r11 = move-exception
            java.lang.String r0 = "AdQualityComponent"
            java.lang.String r1 = "shutdown fail"
            android.util.Log.e(r0, r1, r11)
        L_0x007c:
            java.lang.Thread r11 = java.lang.Thread.currentThread()
            r11.interrupt()
        L_0x0083:
            com.inmobi.adquality.models.AdQualityResult r11 = r10.i
            if (r11 != 0) goto L_0x0094
            com.inmobi.adquality.models.AdQualityResult r11 = new com.inmobi.adquality.models.AdQualityResult
            r7 = 8
            r8 = 0
            java.lang.String r3 = "null"
            r4 = 0
            r6 = 0
            r2 = r11
            r2.<init>(r3, r4, r5, r6, r7, r8)
        L_0x0094:
            r10.a((com.inmobi.adquality.models.AdQualityResult) r11, (boolean) r9)
            return
        L_0x0098:
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r0 = "list size - "
            r11.<init>(r0)
            java.util.concurrent.CopyOnWriteArrayList r0 = r10.f
            int r0 = r0.size()
            r11.append(r0)
            java.lang.String r0 = " session end triggered - "
            r11.append(r0)
            java.util.concurrent.atomic.AtomicBoolean r0 = r10.d
            boolean r0 = r0.get()
            r11.append(r0)
            java.lang.String r0 = " queue triggered - "
            r11.append(r0)
            java.util.concurrent.atomic.AtomicBoolean r0 = r10.e
            r11.append(r0)
            java.lang.String r0 = " waiting"
            r11.append(r0)
            java.lang.String r11 = r11.toString()
            java.lang.String r0 = "message"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r11, r0)
            android.util.Log.i(r1, r11)
        L_0x00d1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C5925n0.a(boolean):void");
    }

    public final void a(String str) {
        C5810f5 f5Var = this.f4538b;
        if (f5Var != null) {
            ((C5825g5) f5Var).a("AdQualityManager", str);
        }
    }

    public final void a(Exception exc, String str) {
        Unit unit;
        if (exc != null) {
            C5810f5 f5Var = this.f4538b;
            if (f5Var != null) {
                ((C5825g5) f5Var).a("AdQualityManager", str, exc);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit != null) {
                return;
            }
        }
        C5810f5 f5Var2 = this.f4538b;
        if (f5Var2 != null) {
            ((C5825g5) f5Var2).b("AdQualityManager", C5820g0.a("Error with null exception : ", str));
            Unit unit2 = Unit.INSTANCE;
        }
    }
}
