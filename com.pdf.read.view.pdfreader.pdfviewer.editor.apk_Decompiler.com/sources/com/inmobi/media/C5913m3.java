package com.inmobi.media;

import android.net.Network;
import android.os.SystemClock;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.commons.core.configs.Config;
import com.inmobi.commons.core.configs.CrashConfig;
import com.mbridge.msdk.foundation.entity.b;
import java.net.InetAddress;
import java.util.LinkedHashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.o0oo0OOO.C6573cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.m3  reason: case insensitive filesystem */
public final class C5913m3 implements J2 {
    public static AdConfig.CustomNetworkValidation a;

    /* renamed from: b  reason: collision with root package name */
    public static volatile Network f4531b;
    public static volatile boolean c = true;
    public static long d;
    public static long e;
    public static final AtomicBoolean f = new AtomicBoolean(false);

    static {
        C5913m3 m3Var = new C5913m3();
        LinkedHashMap linkedHashMap = K2.a;
        Config a2 = I2.a(b.JSON_KEY_ADS, Kb.b(), m3Var);
        C8255OooO0o0.OooOO0O(a2, "null cannot be cast to non-null type com.inmobi.commons.core.configs.AdConfig");
        a = ((AdConfig) a2).getCustomNwValidation();
    }

    public static void a(Network network) {
        long j;
        long j2 = e;
        if (j2 != 0) {
            ScheduledExecutorService scheduledExecutorService = Xc.a;
            long elapsedRealtime = SystemClock.elapsedRealtime() - j2;
            AdConfig.CustomNetworkValidation customNetworkValidation = a;
            if (elapsedRealtime < (customNetworkValidation != null ? customNetworkValidation.getRefreshDebounceTime() : 1000)) {
                return;
            }
        }
        e = SystemClock.elapsedRealtime();
        if (C8255OooO0o0.OooO0o(f4531b, network)) {
            long j3 = d;
            ScheduledExecutorService scheduledExecutorService2 = Xc.a;
            long elapsedRealtime2 = SystemClock.elapsedRealtime() - j3;
            if (c) {
                AdConfig.CustomNetworkValidation customNetworkValidation2 = a;
                j = customNetworkValidation2 != null ? customNetworkValidation2.getValidatedExpiry() : 120000;
            } else {
                AdConfig.CustomNetworkValidation customNetworkValidation3 = a;
                j = customNetworkValidation3 != null ? customNetworkValidation3.getNonValidatedExpiry() : CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL;
            }
            if (elapsedRealtime2 <= j) {
                return;
            }
        }
        if (f.compareAndSet(false, true)) {
            ((ScheduledThreadPoolExecutor) C5914m4.c.getValue()).execute(new C6573cWbN6pumKk(network, 11));
        }
    }

    public static final void b(Network network) {
        boolean z;
        String urlDomain;
        C8255OooO0o0.OooOOO0(network, "$network");
        try {
            AdConfig.CustomNetworkValidation customNetworkValidation = a;
            if (!(customNetworkValidation == null || (urlDomain = customNetworkValidation.getUrlDomain()) == null)) {
                z = !C8255OooO0o0.OooO0o(InetAddress.getByName(urlDomain).toString(), "");
                c = z;
                f4531b = network;
                d = SystemClock.elapsedRealtime();
                f.set(false);
            }
        } catch (Exception unused) {
        }
        z = false;
        try {
            c = z;
            f4531b = network;
            d = SystemClock.elapsedRealtime();
        } catch (Exception e2) {
            C6058w5 w5Var = C6058w5.a;
            C6058w5.d.a(new C5777d2(e2));
        } catch (Throwable th) {
            f.set(false);
            throw th;
        }
        f.set(false);
    }

    public final void a(Config config) {
        C8255OooO0o0.OooOOO0(config, "config");
        if (config instanceof AdConfig) {
            a = ((AdConfig) config).getCustomNwValidation();
        }
    }
}
