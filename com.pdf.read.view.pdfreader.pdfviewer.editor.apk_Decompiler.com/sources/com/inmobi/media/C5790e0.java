package com.inmobi.media;

import android.app.Activity;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.inmobi.adquality.models.AdQualityResult;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.commons.core.configs.Config;
import com.mbridge.msdk.foundation.entity.b;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.HISPj7KHQ7;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.o0oo0OOO.Oooo0;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.json.JSONObject;

/* renamed from: com.inmobi.media.e0  reason: case insensitive filesystem */
public final class C5790e0 implements J2 {
    public static ScheduledExecutorService a;

    /* renamed from: b  reason: collision with root package name */
    public static ExecutorService f4485b;
    public static final C8218SJowARcXwM c = HISPj7KHQ7.Wja3o2vx62(C5775d0.a);
    public static C5760c0 d;
    public static AdConfig e;

    static {
        C5790e0 e0Var = new C5790e0();
        LinkedHashMap linkedHashMap = K2.a;
        Config a2 = I2.a(b.JSON_KEY_ADS, Kb.b(), e0Var);
        C8255OooO0o0.OooOO0O(a2, "null cannot be cast to non-null type com.inmobi.commons.core.configs.AdConfig");
        e = (AdConfig) a2;
    }

    public static void a(long j, C5774d dVar) {
        C8255OooO0o0.OooOOO0(dVar, "execute");
        ScheduledExecutorService scheduledExecutorService = a;
        if (scheduledExecutorService == null || scheduledExecutorService.isShutdown()) {
            ScheduledExecutorService newScheduledThreadPool = Executors.newScheduledThreadPool(5, new C5960p5("AdQualityComponent-aqHandler"));
            C8255OooO0o0.OooOO0o(newScheduledThreadPool, "newScheduledThreadPool(...)");
            a = newScheduledThreadPool;
        }
        ScheduledExecutorService scheduledExecutorService2 = a;
        if (scheduledExecutorService2 != null) {
            scheduledExecutorService2.schedule(new Oooo0(dVar, 1), j, TimeUnit.MILLISECONDS);
        } else {
            C8255OooO0o0.Ooooo00("aqHandlerExecutor");
            throw null;
        }
    }

    public static final void b(Function0 function0) {
        C8255OooO0o0.OooOOO0(function0, "$tmp0");
        function0.invoke();
    }

    public static void a(C5759c cVar) {
        C8255OooO0o0.OooOOO0(cVar, "execute");
        ExecutorService executorService = f4485b;
        if (executorService == null || executorService.isShutdown()) {
            ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new C5960p5("AdQualityComponent-aqBeacon"));
            C8255OooO0o0.OooOO0o(newSingleThreadExecutor, "newSingleThreadExecutor(...)");
            f4485b = newSingleThreadExecutor;
        }
        ExecutorService executorService2 = f4485b;
        if (executorService2 != null) {
            executorService2.submit(new Oooo0(cVar, 0));
        } else {
            C8255OooO0o0.Ooooo00("aqBeaconExecutor");
            throw null;
        }
    }

    public static final void a(Function0 function0) {
        C8255OooO0o0.OooOOO0(function0, "$tmp0");
        function0.invoke();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:31:?, code lost:
        return;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:18:0x0053 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(com.inmobi.commons.core.configs.Config r3) {
        /*
            r2 = this;
            java.lang.String r0 = "config"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r3, r0)
            boolean r0 = r3 instanceof com.inmobi.commons.core.configs.AdConfig
            if (r0 == 0) goto L_0x0066
            com.inmobi.commons.core.configs.AdConfig r3 = (com.inmobi.commons.core.configs.AdConfig) r3
            e = r3
            com.inmobi.media.c0 r0 = d
            if (r0 == 0) goto L_0x0066
            r0.a = r3
            java.util.concurrent.atomic.AtomicBoolean r1 = r0.f4468b
            boolean r1 = r1.get()
            if (r1 != 0) goto L_0x0029
            com.inmobi.commons.core.configs.AdConfig$AdQualityConfig r3 = r3.getAdQuality()
            boolean r3 = r3.getEnabled()
            if (r3 == 0) goto L_0x0066
            r0.a()
            goto L_0x0066
        L_0x0029:
            java.util.concurrent.atomic.AtomicBoolean r1 = r0.f4468b
            boolean r1 = r1.get()
            if (r1 == 0) goto L_0x0066
            com.inmobi.commons.core.configs.AdConfig$AdQualityConfig r3 = r3.getAdQuality()
            boolean r3 = r3.getEnabled()
            if (r3 != 0) goto L_0x0066
            java.lang.String r3 = "AdQualityBeaconExecutor"
            java.lang.String r1 = "kill switch encountered. shut down."
            android.util.Log.i(r3, r1)
            java.util.concurrent.atomic.AtomicBoolean r3 = r0.f4468b
            r0 = 0
            r3.set(r0)
            java.util.concurrent.ExecutorService r3 = f4485b
            if (r3 == 0) goto L_0x0066
            r3.shutdown()
            r3.shutdownNow()     // Catch:{ InterruptedException -> 0x0053 }
            goto L_0x0066
        L_0x0053:
            r3.shutdownNow()     // Catch:{ Exception -> 0x0057 }
            goto L_0x005f
        L_0x0057:
            r3 = move-exception
            java.lang.String r0 = "AdQualityComponent"
            java.lang.String r1 = "shutdown fail"
            android.util.Log.e(r0, r1, r3)
        L_0x005f:
            java.lang.Thread r3 = java.lang.Thread.currentThread()
            r3.interrupt()
        L_0x0066:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C5790e0.a(com.inmobi.commons.core.configs.Config):void");
    }

    public static void a(Activity activity, Ya ya, String str, boolean z, JSONObject jSONObject, La la) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        C8255OooO0o0.OooOOO0(ya, "renderView");
        C8255OooO0o0.OooOOO0(str, "url");
        C8255OooO0o0.OooOOO0(jSONObject, "extras");
        C8255OooO0o0.OooOOO0(la, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        C5925n0 adQualityManager = ya.getAdQualityManager();
        adQualityManager.getClass();
        if (jSONObject.length() <= 0 || str.length() <= 0) {
            la.a.b("window.mraidview.broadcastEvent('AdReportFailed')");
            adQualityManager.a((Exception) null, "Incorrect parameters for reporting. url - " + str + " , extras - " + jSONObject);
        } else {
            adQualityManager.j = str;
            adQualityManager.k = jSONObject;
            adQualityManager.a("report ad starting");
            if (z) {
                adQualityManager.a("report ad capture");
                adQualityManager.a(activity, 0, true, la);
            } else {
                adQualityManager.a("report ad report");
                adQualityManager.a(new AdQualityResult("", (String) null, str, jSONObject.toString()), false);
            }
        }
        C5760c0 c0Var = d;
        if (c0Var != null) {
            c0Var.d.put(str, new WeakReference(la));
            String creativeID = ya.getCreativeID();
            if (creativeID.length() > 0) {
                C8218SJowARcXwM sJowARcXwM = c;
                if (((CopyOnWriteArrayList) sJowARcXwM.getValue()).size() < e.getAdReport().getCridls()) {
                    ((CopyOnWriteArrayList) sJowARcXwM.getValue()).add(creativeID);
                    return;
                }
                return;
            }
            return;
        }
        C8255OooO0o0.Ooooo00("executor");
        throw null;
    }

    public static void a(Ya ya, Ya ya2, String str, boolean z, JSONObject jSONObject, La la) {
        C8255OooO0o0.OooOOO0(ya, "adView");
        C8255OooO0o0.OooOOO0(ya2, "renderView");
        C8255OooO0o0.OooOOO0(str, "url");
        C8255OooO0o0.OooOOO0(jSONObject, "extras");
        C8255OooO0o0.OooOOO0(la, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        C5925n0 adQualityManager = ya2.getAdQualityManager();
        adQualityManager.getClass();
        if (jSONObject.length() <= 0 || str.length() <= 0) {
            la.a.b("window.mraidview.broadcastEvent('AdReportFailed')");
            adQualityManager.a((Exception) null, "Incorrect parameters for reporting. url - " + str + " , extras - " + jSONObject);
        } else {
            adQualityManager.j = str;
            adQualityManager.k = jSONObject;
            if (z) {
                adQualityManager.a(ya, 0, true, la);
            } else {
                adQualityManager.a(new AdQualityResult("", (String) null, str, jSONObject.toString()), false);
            }
        }
        C5760c0 c0Var = d;
        if (c0Var != null) {
            c0Var.d.put(str, new WeakReference(la));
            String creativeID = ya2.getCreativeID();
            if (creativeID.length() > 0) {
                C8218SJowARcXwM sJowARcXwM = c;
                if (((CopyOnWriteArrayList) sJowARcXwM.getValue()).size() < e.getAdReport().getCridls()) {
                    ((CopyOnWriteArrayList) sJowARcXwM.getValue()).add(creativeID);
                    return;
                }
                return;
            }
            return;
        }
        C8255OooO0o0.Ooooo00("executor");
        throw null;
    }
}
