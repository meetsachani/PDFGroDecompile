package com.unity3d.ironsourceads.banner;

import android.content.Context;
import android.widget.FrameLayout;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.p6;
import com.ironsource.q6;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class BannerAdView extends FrameLayout implements q6 {
    private p6 a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private BannerAdViewListener f6888b;

    private BannerAdView(Context context) {
        super(context);
    }

    @NotNull
    public final BannerAdInfo getAdInfo() {
        p6 p6Var = this.a;
        if (p6Var != null) {
            return p6Var.c();
        }
        C8255OooO0o0.Ooooo00("bannerAdViewInternal");
        throw null;
    }

    @Nullable
    public final BannerAdViewListener getListener() {
        return this.f6888b;
    }

    public void onBannerAdClicked() {
        IronLog ironLog = IronLog.CALLBACK;
        ironLog.info("BannerAdViewListener onBannerAdClicked adInfo: " + getAdInfo());
        BannerAdViewListener bannerAdViewListener = this.f6888b;
        if (bannerAdViewListener != null) {
            bannerAdViewListener.onBannerAdClicked(this);
        }
    }

    public void onBannerAdShown() {
        IronLog ironLog = IronLog.CALLBACK;
        ironLog.info("BannerAdViewListener onBannerAdShown adInfo: " + getAdInfo());
        BannerAdViewListener bannerAdViewListener = this.f6888b;
        if (bannerAdViewListener != null) {
            bannerAdViewListener.onBannerAdShown(this);
        }
    }

    public final void setListener(@Nullable BannerAdViewListener bannerAdViewListener) {
        this.f6888b = bannerAdViewListener;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public BannerAdView(@org.jetbrains.annotations.NotNull com.ironsource.p6 r3) {
        /*
            r2 = this;
            java.lang.String r0 = "bannerAdViewInternal"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r3, r0)
            com.ironsource.dh r0 = r3.d()
            android.content.Context r0 = r0.getContext()
            java.lang.String r1 = "bannerAdViewInternal.container.context"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r1)
            r2.<init>((android.content.Context) r0)
            r2.a = r3
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            r0.<init>(r2)
            r3.a((java.lang.ref.WeakReference<com.ironsource.q6>) r0)
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            r0.<init>(r2)
            r3.b((java.lang.ref.WeakReference<android.widget.FrameLayout>) r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ironsourceads.banner.BannerAdView.<init>(com.ironsource.p6):void");
    }
}
