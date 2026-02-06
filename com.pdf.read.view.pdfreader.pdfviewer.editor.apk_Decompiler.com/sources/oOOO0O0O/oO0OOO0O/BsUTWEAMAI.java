package oOOO0O0O.oO0OOO0O;

import android.content.Context;
import com.ironsource.d9;
import com.vungle.ads.BaseAd;
import com.vungle.ads.internal.AdInternal;
import com.vungle.ads.internal.BannerAdImpl$adPlayCallback$1;
import oOOO0O0O.oO00oO0o.C7509DxDJysLV5r;
import oOOO0O0O.oO0OOOo0.C7848OoooOOO;
import oOOO0O0O.oO0OOOo0.eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class BsUTWEAMAI extends BaseAd {
    @NotNull
    private final C7509DxDJysLV5r adPlayCallback;
    @NotNull
    private final C7848OoooOOO adSize;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public BsUTWEAMAI(@NotNull Context context, @NotNull String str, @NotNull C7848OoooOOO ooooOOO, @NotNull eyd3OXAZgV eyd3oxazgv) {
        super(context, str, eyd3oxazgv);
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(str, d9.j);
        C8255OooO0o0.OooOOO0(ooooOOO, d9.h.O);
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "adConfig");
        this.adSize = ooooOOO;
        AdInternal adInternal$vungle_ads_release = getAdInternal$vungle_ads_release();
        C8255OooO0o0.OooOO0O(adInternal$vungle_ads_release, "null cannot be cast to non-null type com.vungle.ads.internal.BannerAdInternal");
        this.adPlayCallback = ((cWbN6pumKk) adInternal$vungle_ads_release).wrapCallback$vungle_ads_release(new BannerAdImpl$adPlayCallback$1(this));
    }

    @NotNull
    public final C7509DxDJysLV5r getAdPlayCallback$vungle_ads_release() {
        return this.adPlayCallback;
    }

    @NotNull
    public final C7848OoooOOO getAdViewSize() {
        AdInternal adInternal$vungle_ads_release = getAdInternal$vungle_ads_release();
        C8255OooO0o0.OooOO0O(adInternal$vungle_ads_release, "null cannot be cast to non-null type com.vungle.ads.internal.BannerAdInternal");
        C7848OoooOOO updatedAdSize$vungle_ads_release = ((cWbN6pumKk) adInternal$vungle_ads_release).getUpdatedAdSize$vungle_ads_release();
        return updatedAdSize$vungle_ads_release == null ? this.adSize : updatedAdSize$vungle_ads_release;
    }

    @NotNull
    public cWbN6pumKk constructAdInternal$vungle_ads_release(@NotNull Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        return new cWbN6pumKk(context, this.adSize);
    }
}
