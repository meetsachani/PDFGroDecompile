package oOOO0O0O.oO0OOOo0;

import com.vungle.ads.BaseAd;
import com.vungle.ads.VungleBannerView;
import com.vungle.ads.VungleError;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0OOOo0.OoooOoO  reason: case insensitive filesystem */
public final class C7851OoooOoO implements OooO00o {
    final /* synthetic */ VungleBannerView this$0;

    public C7851OoooOoO(VungleBannerView vungleBannerView) {
        this.this$0 = vungleBannerView;
    }

    public void onAdClicked(@NotNull BaseAd baseAd) {
        C8255OooO0o0.OooOOO0(baseAd, "baseAd");
        OooO00o adListener = this.this$0.getAdListener();
        if (adListener != null) {
            adListener.onAdClicked(baseAd);
        }
    }

    public void onAdEnd(@NotNull BaseAd baseAd) {
        C8255OooO0o0.OooOOO0(baseAd, "baseAd");
        OooO00o adListener = this.this$0.getAdListener();
        if (adListener != null) {
            adListener.onAdEnd(baseAd);
        }
    }

    public void onAdFailedToLoad(@NotNull BaseAd baseAd, @NotNull VungleError vungleError) {
        C8255OooO0o0.OooOOO0(baseAd, "baseAd");
        C8255OooO0o0.OooOOO0(vungleError, "adError");
        OooO00o adListener = this.this$0.getAdListener();
        if (adListener != null) {
            adListener.onAdFailedToLoad(baseAd, vungleError);
        }
    }

    public void onAdFailedToPlay(@NotNull BaseAd baseAd, @NotNull VungleError vungleError) {
        C8255OooO0o0.OooOOO0(baseAd, "baseAd");
        C8255OooO0o0.OooOOO0(vungleError, "adError");
        OooO00o adListener = this.this$0.getAdListener();
        if (adListener != null) {
            adListener.onAdFailedToPlay(baseAd, vungleError);
        }
    }

    public void onAdImpression(@NotNull BaseAd baseAd) {
        C8255OooO0o0.OooOOO0(baseAd, "baseAd");
        OooO00o adListener = this.this$0.getAdListener();
        if (adListener != null) {
            adListener.onAdImpression(baseAd);
        }
    }

    public void onAdLeftApplication(@NotNull BaseAd baseAd) {
        C8255OooO0o0.OooOOO0(baseAd, "baseAd");
        OooO00o adListener = this.this$0.getAdListener();
        if (adListener != null) {
            adListener.onAdLeftApplication(baseAd);
        }
    }

    public void onAdLoaded(@NotNull BaseAd baseAd) {
        C8255OooO0o0.OooOOO0(baseAd, "baseAd");
        this.this$0.onBannerAdLoaded(baseAd);
    }

    public void onAdStart(@NotNull BaseAd baseAd) {
        C8255OooO0o0.OooOOO0(baseAd, "baseAd");
        OooO00o adListener = this.this$0.getAdListener();
        if (adListener != null) {
            adListener.onAdStart(baseAd);
        }
    }
}
