package com.unity3d.ironsourceads.rewarded;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.ironsource.dn;
import com.ironsource.gn;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mo;
import com.ironsource.n3;
import com.ironsource.pg;
import com.ironsource.ur;
import java.util.concurrent.Executor;
import oOOO0O0O.oO00o0o.C7425HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;

public final class RewardedAdLoader {
    @NotNull
    public static final RewardedAdLoader INSTANCE = new RewardedAdLoader();
    @NotNull
    private static final Executor a = pg.a.c();

    private RewardedAdLoader() {
    }

    /* access modifiers changed from: private */
    public static final void a(dn dnVar) {
        C8255OooO0o0.OooOOO0(dnVar, "$loadTask");
        dnVar.start();
    }

    public static final void loadAd(@NotNull RewardedAdRequest rewardedAdRequest, @NotNull RewardedAdLoaderListener rewardedAdLoaderListener) {
        C8255OooO0o0.OooOOO0(rewardedAdRequest, "adRequest");
        C8255OooO0o0.OooOOO0(rewardedAdLoaderListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        IronLog ironLog = IronLog.API;
        ironLog.info("instanceId: " + rewardedAdRequest.getInstanceId());
        INSTANCE.internalLoadAd$mediationsdk_release(a, new ur(rewardedAdRequest, rewardedAdLoaderListener, mo.e.a(IronSource.AD_UNIT.REWARDED_VIDEO), (n3) null, 8, (C8263OyIbF7L6XB) null));
    }

    public final void internalLoadAd$mediationsdk_release(@NotNull Executor executor, @NotNull gn gnVar) {
        C8255OooO0o0.OooOOO0(executor, "executor");
        C8255OooO0o0.OooOOO0(gnVar, "loadTaskProvider");
        executor.execute(new C7425HISPj7KHQ7(gnVar.a(), 0));
    }
}
