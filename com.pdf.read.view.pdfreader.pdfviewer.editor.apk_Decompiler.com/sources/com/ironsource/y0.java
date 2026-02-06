package com.ironsource;

import com.ironsource.d9;
import com.ironsource.mediationsdk.logger.IronLog;
import java.util.Map;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;

public final class y0 implements x0 {
    @NotNull
    private final xo a;

    public static final class a {
        @NotNull
        public static final a a = new a();

        /* renamed from: b  reason: collision with root package name */
        public static final int f5351b = 1000;

        private a() {
        }
    }

    public y0(@NotNull xo xoVar) {
        C8255OooO0o0.OooOOO0(xoVar, "networkLoadApi");
        this.a = xoVar;
    }

    @NotNull
    public String a() {
        return this.a.a();
    }

    public void a(@NotNull zj zjVar, @NotNull Map<String, String> map) {
        C8255OooO0o0.OooOOO0(zjVar, d9.h.p0);
        C8255OooO0o0.OooOOO0(map, "loadParams");
        try {
            this.a.a(zjVar, new zo((i5) null, false, 3, (C8263OyIbF7L6XB) null));
        } catch (Exception e) {
            q9.d().a((Throwable) e);
            IronLog ironLog = IronLog.ADAPTER_API;
            ironLog.verbose("load ad with identifier: " + zjVar.e() + " failed. error: " + e.getMessage());
            String OooO0Oo = C3038OoooO.OooO0Oo(e, new StringBuilder("1000: loadAd failed: "));
            kp b2 = zjVar.b();
            if (b2 instanceof bd) {
                kp b3 = zjVar.b();
                C8255OooO0o0.OooOO0O(b3, "null cannot be cast to non-null type com.unity3d.ironsourceads.internal.FullScreenAdInstanceListenerWrapper");
                ((bd) b3).onInterstitialLoadFailed(OooO0Oo);
            } else if (b2 instanceof mp) {
                kp b4 = zjVar.b();
                C8255OooO0o0.OooOO0O(b4, "null cannot be cast to non-null type com.unity3d.ironsourceads.internal.OnBannerListenerWrapper");
                ((mp) b4).onBannerLoadFail(OooO0Oo);
            }
        }
    }
}
