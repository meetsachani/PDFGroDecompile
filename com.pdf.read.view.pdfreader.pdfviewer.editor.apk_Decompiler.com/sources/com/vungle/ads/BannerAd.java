package com.vungle.ads;

import android.content.Context;
import com.ironsource.d9;
import com.vungle.ads.internal.AdInternal;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import oOOO0O0O.oO00oO0.C7449OooOo0;
import oOOO0O0O.oO00oO0.o0000O00;
import oOOO0O0O.oO00oO0o.C7509DxDJysLV5r;
import oOOO0O0O.oO0OO00O.C7754OooO0oo;
import oOOO0O0O.oO0OO00O.C7756OooOOOo;
import oOOO0O0O.oO0OO00O.OooO;
import oOOO0O0O.oO0OOO0O.cWbN6pumKk;
import oOOO0O0O.oO0OOOo0.C7843OoooO;
import oOOO0O0O.oO0OOOo0.C7848OoooOOO;
import oOOO0O0O.oO0OOOo0.SJowARcXwM;
import oOOO0O0O.oO0OOOo0.eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class BannerAd extends BaseAd {
    @NotNull
    private final C7509DxDJysLV5r adPlayCallback;
    @NotNull
    private final C7848OoooOOO adSize;
    /* access modifiers changed from: private */
    @Nullable
    public BannerView bannerView;

    private BannerAd(Context context, String str, C7848OoooOOO ooooOOO, eyd3OXAZgV eyd3oxazgv) {
        super(context, str, eyd3oxazgv);
        this.adSize = ooooOOO;
        AdInternal adInternal$vungle_ads_release = getAdInternal$vungle_ads_release();
        C8255OooO0o0.OooOO0O(adInternal$vungle_ads_release, "null cannot be cast to non-null type com.vungle.ads.internal.BannerAdInternal");
        this.adPlayCallback = ((cWbN6pumKk) adInternal$vungle_ads_release).wrapCallback$vungle_ads_release(new BannerAd$adPlayCallback$1(this));
    }

    public final void finishAd() {
        C7756OooOOOo.INSTANCE.runOnUiThread(new BannerAd$finishAd$1(this));
    }

    @NotNull
    public final C7848OoooOOO getAdViewSize() {
        AdInternal adInternal$vungle_ads_release = getAdInternal$vungle_ads_release();
        C8255OooO0o0.OooOO0O(adInternal$vungle_ads_release, "null cannot be cast to non-null type com.vungle.ads.internal.BannerAdInternal");
        C7848OoooOOO updatedAdSize$vungle_ads_release = ((cWbN6pumKk) adInternal$vungle_ads_release).getUpdatedAdSize$vungle_ads_release();
        return updatedAdSize$vungle_ads_release == null ? this.adSize : updatedAdSize$vungle_ads_release;
    }

    @Nullable
    public final BannerView getBannerView() {
        o0000O00 placement;
        SJowARcXwM sJowARcXwM = SJowARcXwM.INSTANCE;
        SJowARcXwM.logMetric$vungle_ads_release$default(sJowARcXwM, new C7843OoooO(Sdk$SDKMetric.SDKMetricType.PLAY_AD_API), getLogEntry$vungle_ads_release(), (String) null, 4, (Object) null);
        BannerView bannerView2 = this.bannerView;
        if (bannerView2 != null) {
            return bannerView2;
        }
        getAdInternal$vungle_ads_release().getShowToValidationMetric$vungle_ads_release().markStart();
        VungleError canPlayAd = getAdInternal$vungle_ads_release().canPlayAd(true);
        if (canPlayAd != null) {
            if (getAdInternal$vungle_ads_release().isErrorTerminal$vungle_ads_release(canPlayAd.getCode())) {
                getAdInternal$vungle_ads_release().setAdState(AdInternal.AdState.ERROR);
            }
            C7756OooOOOo.INSTANCE.runOnUiThread(new BannerAd$getBannerView$1(this, canPlayAd));
            return null;
        }
        C7449OooOo0 advertisement = getAdInternal$vungle_ads_release().getAdvertisement();
        if (advertisement == null || (placement = getAdInternal$vungle_ads_release().getPlacement()) == null) {
            return null;
        }
        getAdInternal$vungle_ads_release().cancelDownload$vungle_ads_release();
        try {
            this.bannerView = new BannerView(getContext(), placement, advertisement, getAdViewSize(), getAdConfig(), this.adPlayCallback, getAdInternal$vungle_ads_release().getBidPayload());
            getResponseToShowMetric$vungle_ads_release().markEnd();
            SJowARcXwM.logMetric$vungle_ads_release$default(sJowARcXwM, getResponseToShowMetric$vungle_ads_release(), getLogEntry$vungle_ads_release(), (String) null, 4, (Object) null);
            getAdInternal$vungle_ads_release().getShowToValidationMetric$vungle_ads_release().markEnd();
            SJowARcXwM.logMetric$vungle_ads_release$default(sJowARcXwM, getAdInternal$vungle_ads_release().getShowToValidationMetric$vungle_ads_release(), getLogEntry$vungle_ads_release(), (String) null, 4, (Object) null);
            getAdInternal$vungle_ads_release().getValidationToPresentMetric$vungle_ads_release().markStart();
            return this.bannerView;
        } catch (InstantiationException e) {
            C7754OooO0oo oooO0oo = OooO.Companion;
            oooO0oo.e("BannerAd", "Can not create banner view: " + e.getMessage(), e);
            getResponseToShowMetric$vungle_ads_release().markEnd();
            SJowARcXwM.logMetric$vungle_ads_release$default(SJowARcXwM.INSTANCE, getResponseToShowMetric$vungle_ads_release(), getLogEntry$vungle_ads_release(), (String) null, 4, (Object) null);
            return null;
        } catch (Throwable th) {
            getResponseToShowMetric$vungle_ads_release().markEnd();
            SJowARcXwM.logMetric$vungle_ads_release$default(SJowARcXwM.INSTANCE, getResponseToShowMetric$vungle_ads_release(), getLogEntry$vungle_ads_release(), (String) null, 4, (Object) null);
            throw th;
        }
    }

    @NotNull
    public cWbN6pumKk constructAdInternal$vungle_ads_release(@NotNull Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        return new cWbN6pumKk(context, this.adSize);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public BannerAd(@NotNull Context context, @NotNull String str, @NotNull C7848OoooOOO ooooOOO) {
        this(context, str, ooooOOO, new eyd3OXAZgV());
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(str, d9.j);
        C8255OooO0o0.OooOOO0(ooooOOO, d9.h.O);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public BannerAd(@org.jetbrains.annotations.NotNull android.content.Context r2, @org.jetbrains.annotations.NotNull java.lang.String r3, @org.jetbrains.annotations.NotNull com.vungle.ads.BannerAdSize r4) {
        /*
            r1 = this;
            java.lang.String r0 = "context"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r2, r0)
            java.lang.String r0 = "placementId"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r3, r0)
            java.lang.String r0 = "adSize"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r4, r0)
            oOOO0O0O.oO0OOOo0.o000oOoO r0 = oOOO0O0O.oO0OOOo0.C7848OoooOOO.Companion
            int[] r0 = oOOO0O0O.oO0OOOo0.OyIbF7L6XB.$EnumSwitchMapping$0
            int r4 = r4.ordinal()
            r4 = r0[r4]
            r0 = 1
            if (r4 == r0) goto L_0x0034
            r0 = 2
            if (r4 == r0) goto L_0x0031
            r0 = 3
            if (r4 == r0) goto L_0x002e
            r0 = 4
            if (r4 != r0) goto L_0x0028
            oOOO0O0O.oO0OOOo0.OoooOOO r4 = oOOO0O0O.oO0OOOo0.C7848OoooOOO.MREC
            goto L_0x0036
        L_0x0028:
            kotlin.NoWhenBranchMatchedException r2 = new kotlin.NoWhenBranchMatchedException
            r2.<init>()
            throw r2
        L_0x002e:
            oOOO0O0O.oO0OOOo0.OoooOOO r4 = oOOO0O0O.oO0OOOo0.C7848OoooOOO.BANNER_LEADERBOARD
            goto L_0x0036
        L_0x0031:
            oOOO0O0O.oO0OOOo0.OoooOOO r4 = oOOO0O0O.oO0OOOo0.C7848OoooOOO.BANNER_SHORT
            goto L_0x0036
        L_0x0034:
            oOOO0O0O.oO0OOOo0.OoooOOO r4 = oOOO0O0O.oO0OOOo0.C7848OoooOOO.BANNER
        L_0x0036:
            oOOO0O0O.oO0OOOo0.eyd3OXAZgV r0 = new oOOO0O0O.oO0OOOo0.eyd3OXAZgV
            r0.<init>()
            r1.<init>(r2, r3, r4, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vungle.ads.BannerAd.<init>(android.content.Context, java.lang.String, com.vungle.ads.BannerAdSize):void");
    }
}
