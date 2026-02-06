package com.inmobi.media;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import com.facebook.appevents.Wja3o2vx62;
import com.inmobi.commons.core.configs.Config;
import com.inmobi.commons.core.configs.CrashConfig;
import com.inmobi.commons.core.configs.TelemetryConfig;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.lang.ref.PhantomReference;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Pair;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;

public final class Ea implements J2 {
    public static final B6 a = B6.ERROR;

    /* renamed from: b  reason: collision with root package name */
    public static G6 f4348b;
    public static final AtomicBoolean c = new AtomicBoolean(false);
    public static TelemetryConfig d;
    public static CrashConfig e;
    public static final ReentrantLock f = new ReentrantLock();
    public static final Da g = Da.a;
    public static final ReferenceQueue h = new ReferenceQueue();
    public static final ConcurrentHashMap i = new ConcurrentHashMap();
    public static final AtomicBoolean j = new AtomicBoolean(false);

    static {
        Ea ea = new Ea();
        LinkedHashMap linkedHashMap = K2.a;
        Config a2 = I2.a("telemetry", Kb.b(), ea);
        C8255OooO0o0.OooOO0O(a2, "null cannot be cast to non-null type com.inmobi.commons.core.configs.TelemetryConfig");
        d = (TelemetryConfig) a2;
        Config a3 = I2.a("crashReporting", Kb.b(), ea);
        C8255OooO0o0.OooOO0O(a3, "null cannot be cast to non-null type com.inmobi.commons.core.configs.CrashConfig");
        e = (CrashConfig) a3;
    }

    public static C5825g5 a(String str, String str2, boolean z) {
        C8255OooO0o0.OooOOO0(str, "logType");
        C8255OooO0o0.OooOOO0(str2, "placementType");
        Context d2 = Kb.d();
        if (d2 == null) {
            return null;
        }
        try {
            b();
            TelemetryConfig.LoggingConfig loggingConfig = d.getLoggingConfig();
            double b2 = b(str, str2, loggingConfig);
            B6 a2 = a(str, str2, loggingConfig);
            boolean z2 = !loggingConfig.getEnabled();
            long expiry = loggingConfig.getExpiry() * ((long) 1000);
            int maxNoOfEntries = loggingConfig.getMaxNoOfEntries();
            C8255OooO0o0.OooOOO0(a2, "logLevel");
            return new C5825g5(d2, b2, a2, z2, z, maxNoOfEntries, expiry, false);
        } catch (Exception e2) {
            C6058w5 w5Var = C6058w5.a;
            C6058w5.d.a(C5765c5.a(e2, NotificationCompat.CATEGORY_EVENT));
            return null;
        }
    }

    public static void b() {
        if (f4348b == null) {
            ReentrantLock reentrantLock = f;
            if (reentrantLock.tryLock()) {
                try {
                    if (f4348b == null && c.get()) {
                        Context d2 = Kb.d();
                        if (d2 != null) {
                            TelemetryConfig.LoggingConfig loggingConfig = d.getLoggingConfig();
                            f4348b = new G6(d2, loggingConfig.getLoggingUrl(), loggingConfig.getRetryInterval() * ((long) 1000), loggingConfig.getExpiry(), loggingConfig.getMaxRetries(), loggingConfig.getMaxNoOfEntries());
                        }
                        G6 g6 = f4348b;
                        if (g6 != null) {
                            C5870j5.a(g6);
                        }
                    }
                    reentrantLock.unlock();
                } catch (Throwable th) {
                    f.unlock();
                    throw th;
                }
            }
        }
    }

    public static final void c() {
        WeakReference weakReference;
        C5810f5 f5Var;
        while (c.get()) {
            Reference remove = h.remove();
            ConcurrentHashMap concurrentHashMap = i;
            if (OooOO0.o00000(concurrentHashMap.keySet(), remove)) {
                Pair pair = (Pair) concurrentHashMap.get(remove);
                if (!(pair == null || (weakReference = (WeakReference) pair.getSecond()) == null || (f5Var = (C5810f5) weakReference.get()) == null)) {
                    ((C5825g5) f5Var).a("ReferenceTracker", C2371HISPj7KHQ7.OooO0oO(new StringBuilder(" reference "), (String) pair.getFirst(), " reference is GCed."));
                }
                C8259OooOO0O.OooO0O0(concurrentHashMap).remove(remove);
            }
            for (Map.Entry entry : concurrentHashMap.entrySet()) {
                if (((WeakReference) ((Pair) entry.getValue()).getSecond()).get() == null) {
                    i.remove(entry.getKey());
                }
            }
        }
    }

    public static B6 a(String str, String str2, TelemetryConfig.LoggingConfig loggingConfig) {
        switch (str.hashCode()) {
            case -1396342996:
                if (str.equals("banner")) {
                    if (C8255OooO0o0.OooO0o(str2, "AB")) {
                        return C6.a(loggingConfig.getBanner().getAb().getLogLevel());
                    }
                    return C6.a(loggingConfig.getBanner().getNonAb().getLogLevel());
                }
                break;
            case -1052618729:
                if (str.equals("native")) {
                    if (C8255OooO0o0.OooO0o(str2, "AB")) {
                        return C6.a(loggingConfig.getNative().getAb().getLogLevel());
                    }
                    return C6.a(loggingConfig.getNative().getNonAb().getLogLevel());
                }
                break;
            case -171121434:
                if (str.equals("intNative")) {
                    if (C8255OooO0o0.OooO0o(str2, "AB")) {
                        return C6.a(loggingConfig.getInt_native().getAb().getLogLevel());
                    }
                    return C6.a(loggingConfig.getInt_native().getNonAb().getLogLevel());
                }
                break;
            case 93166550:
                if (str.equals(MimeTypes.BASE_TYPE_AUDIO)) {
                    return C6.a(loggingConfig.getAudio().getNonAb().getLogLevel());
                }
                break;
            case 1957200954:
                if (str.equals("intHtml")) {
                    if (C8255OooO0o0.OooO0o(str2, "AB")) {
                        return C6.a(loggingConfig.getInt_html().getAb().getLogLevel());
                    }
                    return C6.a(loggingConfig.getInt_html().getNonAb().getLogLevel());
                }
                break;
            case 1966366787:
                if (str.equals("getToken")) {
                    return C6.a(loggingConfig.getGetToken().getLogLevel());
                }
                break;
        }
        return a;
    }

    public static double b(String str, String str2, TelemetryConfig.LoggingConfig loggingConfig) {
        switch (str.hashCode()) {
            case -1396342996:
                if (!str.equals("banner")) {
                    return 0.01d;
                }
                if (C8255OooO0o0.OooO0o(str2, "AB")) {
                    return loggingConfig.getBanner().getAb().getSamplePercent();
                }
                return loggingConfig.getBanner().getNonAb().getSamplePercent();
            case -1052618729:
                if (!str.equals("native")) {
                    return 0.01d;
                }
                if (C8255OooO0o0.OooO0o(str2, "AB")) {
                    return loggingConfig.getNative().getAb().getSamplePercent();
                }
                return loggingConfig.getNative().getNonAb().getSamplePercent();
            case -171121434:
                if (!str.equals("intNative")) {
                    return 0.01d;
                }
                if (C8255OooO0o0.OooO0o(str2, "AB")) {
                    return loggingConfig.getInt_native().getAb().getSamplePercent();
                }
                return loggingConfig.getInt_native().getNonAb().getSamplePercent();
            case 93166550:
                if (!str.equals(MimeTypes.BASE_TYPE_AUDIO)) {
                    return 0.01d;
                }
                return loggingConfig.getAudio().getNonAb().getSamplePercent();
            case 1957200954:
                if (!str.equals("intHtml")) {
                    return 0.01d;
                }
                if (C8255OooO0o0.OooO0o(str2, "AB")) {
                    return loggingConfig.getInt_html().getAb().getSamplePercent();
                }
                return loggingConfig.getInt_html().getNonAb().getSamplePercent();
            case 1966366787:
                if (!str.equals("getToken")) {
                    return 0.01d;
                }
                return loggingConfig.getGetToken().getSamplePercent();
            default:
                return 0.01d;
        }
    }

    public static void a(Object obj, C5810f5 f5Var) {
        C8255OooO0o0.OooOOO0(obj, "obj");
        try {
            if (d.getLoggingConfig().getEnabled()) {
                if (f5Var != null) {
                    ((C5825g5) f5Var).a("RemoteLoggerComponent", "starting to track reference of " + obj);
                }
                if (f5Var != null) {
                    i.put(new PhantomReference(obj, h), new Pair(obj.toString(), new WeakReference(f5Var)));
                    if (!j.getAndSet(true)) {
                        try {
                            M6.f4384b.submit(new Wja3o2vx62(26));
                        } catch (Exception unused) {
                        }
                    }
                }
            }
        } catch (Exception e2) {
            C6058w5 w5Var = C6058w5.a;
            C6058w5.d.a(C5765c5.a(e2, NotificationCompat.CATEGORY_EVENT));
        }
    }

    public final void a(Config config) {
        C8255OooO0o0.OooOOO0(config, "config");
        if (config instanceof TelemetryConfig) {
            d = (TelemetryConfig) config;
            G6 g6 = f4348b;
            if (g6 != null) {
                g6.g.set(true);
            }
            f4348b = null;
            Xc.a.execute(new Wja3o2vx62(27));
        } else if (config instanceof CrashConfig) {
            e = (CrashConfig) config;
        }
    }

    public static final void a() {
        b();
    }
}
