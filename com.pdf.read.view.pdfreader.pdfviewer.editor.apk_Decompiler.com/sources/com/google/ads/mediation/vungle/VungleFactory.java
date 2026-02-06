package com.google.ads.mediation.vungle;

import android.content.Context;
import com.ironsource.d9;
import com.vungle.ads.NativeAd;
import com.vungle.ads.VungleBannerView;
import oOOO0O0O.oO0OOOo0.C7820OooOOOo;
import oOOO0O0O.oO0OOOo0.C7829OooOoOO;
import oOOO0O0O.oO0OOOo0.C7848OoooOOO;
import oOOO0O0O.oO0OOOo0.eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class VungleFactory {
    @NotNull
    public final eyd3OXAZgV createAdConfig() {
        return new eyd3OXAZgV();
    }

    @NotNull
    public final VungleBannerView createBannerAd(@NotNull Context context, @NotNull String str, @NotNull C7848OoooOOO ooooOOO) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(str, d9.j);
        C8255OooO0o0.OooOOO0(ooooOOO, d9.h.O);
        return new VungleBannerView(context, str, ooooOOO);
    }

    @NotNull
    public final C7820OooOOOo createInterstitialAd(@NotNull Context context, @NotNull String str, @NotNull eyd3OXAZgV eyd3oxazgv) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(str, d9.j);
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "adConfig");
        return new C7820OooOOOo(context, str, eyd3oxazgv);
    }

    @NotNull
    public final NativeAd createNativeAd(@NotNull Context context, @NotNull String str) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(str, d9.j);
        return new NativeAd(context, str);
    }

    @NotNull
    public final C7829OooOoOO createRewardedAd(@NotNull Context context, @NotNull String str, @NotNull eyd3OXAZgV eyd3oxazgv) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(str, d9.j);
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "adConfig");
        return new C7829OooOoOO(context, str, eyd3oxazgv);
    }
}
