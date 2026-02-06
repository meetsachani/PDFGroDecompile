package oOOO0O0O.oO0OOOo0;

import com.vungle.ads.BaseAd;
import com.vungle.ads.VungleError;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0OOOo0.OooOoo0  reason: case insensitive filesystem */
public interface C7831OooOoo0 extends OooOOO {
    /* synthetic */ void onAdClicked(@NotNull BaseAd baseAd);

    /* synthetic */ void onAdEnd(@NotNull BaseAd baseAd);

    /* synthetic */ void onAdFailedToLoad(@NotNull BaseAd baseAd, @NotNull VungleError vungleError);

    /* synthetic */ void onAdFailedToPlay(@NotNull BaseAd baseAd, @NotNull VungleError vungleError);

    /* synthetic */ void onAdImpression(@NotNull BaseAd baseAd);

    /* synthetic */ void onAdLeftApplication(@NotNull BaseAd baseAd);

    /* synthetic */ void onAdLoaded(@NotNull BaseAd baseAd);

    void onAdRewarded(@NotNull BaseAd baseAd);

    /* synthetic */ void onAdStart(@NotNull BaseAd baseAd);
}
