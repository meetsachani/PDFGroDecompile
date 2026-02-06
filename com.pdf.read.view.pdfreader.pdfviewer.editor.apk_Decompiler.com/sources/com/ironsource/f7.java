package com.ironsource;

import com.ironsource.dw;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.sdk.utils.SDKUtils;
import com.unity3d.ironsourceads.AdSize;
import com.unity3d.ironsourceads.banner.BannerAdLoaderListener;
import com.unity3d.ironsourceads.banner.BannerAdRequest;
import java.util.concurrent.Executor;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;

public final class f7 implements gn {
    @NotNull
    private final BannerAdRequest a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final BannerAdLoaderListener f4751b;
    @NotNull
    private final c3 c;
    @NotNull
    private final n3 d;

    public f7(@NotNull BannerAdRequest bannerAdRequest, @NotNull BannerAdLoaderListener bannerAdLoaderListener, @NotNull c3 c3Var, @NotNull n3 n3Var) {
        C8255OooO0o0.OooOOO0(bannerAdRequest, "adRequest");
        C8255OooO0o0.OooOOO0(bannerAdLoaderListener, "publisherListener");
        C8255OooO0o0.OooOOO0(c3Var, "adapterConfigProvider");
        C8255OooO0o0.OooOOO0(n3Var, "analyticsFactory");
        this.a = bannerAdRequest;
        this.f4751b = bannerAdLoaderListener;
        this.c = c3Var;
        this.d = n3Var;
    }

    @NotNull
    public dn a() throws Exception {
        IronSourceError ironSourceError;
        String instanceId = this.a.getInstanceId();
        String sDKVersion = SDKUtils.getSDKVersion();
        IronSource.AD_UNIT ad_unit = IronSource.AD_UNIT.BANNER;
        C8255OooO0o0.OooOO0o(sDKVersion, "getSDKVersion()");
        o3 a2 = this.d.a(new i3(sDKVersion, instanceId, ad_unit, false, false, false, 56, (C8263OyIbF7L6XB) null));
        try {
            en b2 = new fn(this.a.getAdm(), this.a.getProviderName$mediationsdk_release(), this.c, mo.e.a().c().get()).a();
            new d7(b2, this.a.getSize()).a();
            yo yoVar = new yo();
            k5 k5Var = new k5(this.a.getAdm(), this.a.getProviderName$mediationsdk_release());
            BannerAdRequest bannerAdRequest = this.a;
            AdSize size = bannerAdRequest.getSize();
            C8255OooO0o0.OooOO0(b2);
            pg pgVar = pg.a;
            return new c7(bannerAdRequest, size, k5Var, b2, yoVar, a2, new e7(pgVar, this.f4751b), new e6(a2, pgVar.c()), (dw.c) null, (Executor) null, 768, (C8263OyIbF7L6XB) null);
        } catch (Exception e) {
            q9.d().a((Throwable) e);
            if (e instanceof rs) {
                ironSourceError = ((rs) e).a();
            } else {
                wb wbVar = wb.a;
                String message = e.getMessage();
                if (message == null) {
                    message = "Unknown error";
                }
                ironSourceError = wbVar.a(message);
            }
            return new vb(ironSourceError, new e7(pg.a, this.f4751b), a2);
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f7(BannerAdRequest bannerAdRequest, BannerAdLoaderListener bannerAdLoaderListener, c3 c3Var, n3 n3Var, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(bannerAdRequest, bannerAdLoaderListener, c3Var, (i & 8) != 0 ? new m3(IronSource.AD_UNIT.BANNER) : n3Var);
    }
}
