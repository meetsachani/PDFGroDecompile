package com.unity3d.ironsourceads.banner;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.ironsource.dn;
import com.ironsource.f7;
import com.ironsource.gn;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mo;
import com.ironsource.n3;
import com.ironsource.pg;
import java.util.concurrent.Executor;
import oOOO0O0O.oO00o0o.C7425HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;

public final class BannerAdLoader {
    @NotNull
    public static final BannerAdLoader INSTANCE = new BannerAdLoader();
    @NotNull
    private static final Executor a = pg.a.c();

    private BannerAdLoader() {
    }

    /* access modifiers changed from: private */
    public static final void a(dn dnVar) {
        C8255OooO0o0.OooOOO0(dnVar, "$loadTask");
        dnVar.start();
    }

    public static final void loadAd(@NotNull BannerAdRequest bannerAdRequest, @NotNull BannerAdLoaderListener bannerAdLoaderListener) {
        C8255OooO0o0.OooOOO0(bannerAdRequest, "adRequest");
        C8255OooO0o0.OooOOO0(bannerAdLoaderListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        IronLog ironLog = IronLog.API;
        ironLog.info("instanceId: " + bannerAdRequest.getInstanceId());
        INSTANCE.internalLoadAd$mediationsdk_release(a, new f7(bannerAdRequest, bannerAdLoaderListener, mo.e.a(IronSource.AD_UNIT.BANNER), (n3) null, 8, (C8263OyIbF7L6XB) null));
    }

    public final void internalLoadAd$mediationsdk_release(@NotNull Executor executor, @NotNull gn gnVar) {
        C8255OooO0o0.OooOOO0(executor, "executor");
        C8255OooO0o0.OooOOO0(gnVar, "loadTaskProvider");
        executor.execute(new C7425HISPj7KHQ7(gnVar.a(), 2));
    }
}
