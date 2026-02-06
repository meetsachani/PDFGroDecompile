package oOOO0O0O.oO0OOOo0;

import com.vungle.ads.BaseAd;
import com.vungle.ads.VungleError;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0OOOo0.OooO0oo  reason: case insensitive filesystem */
public interface C7818OooO0oo {
    void onAdClicked(@NotNull BaseAd baseAd);

    void onAdEnd(@NotNull BaseAd baseAd);

    void onAdFailedToLoad(@NotNull BaseAd baseAd, @NotNull VungleError vungleError);

    void onAdFailedToPlay(@NotNull BaseAd baseAd, @NotNull VungleError vungleError);

    void onAdImpression(@NotNull BaseAd baseAd);

    void onAdLeftApplication(@NotNull BaseAd baseAd);

    void onAdLoaded(@NotNull BaseAd baseAd);

    void onAdStart(@NotNull BaseAd baseAd);
}
