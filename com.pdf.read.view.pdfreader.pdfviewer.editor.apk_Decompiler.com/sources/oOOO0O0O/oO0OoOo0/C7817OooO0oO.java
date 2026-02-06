package oOOO0O0O.oO0OOOo0;

import com.vungle.ads.BaseAd;
import com.vungle.ads.VungleError;
import oOOO0O0O.oO00oO0.C7449OooOo0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00o0o.C9885HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0OOOo0.OooO0oO  reason: case insensitive filesystem */
public final class C7817OooO0oO implements C9885HISPj7KHQ7 {
    final /* synthetic */ String $adMarkup;
    final /* synthetic */ BaseAd this$0;

    public C7817OooO0oO(BaseAd baseAd, String str) {
        this.this$0 = baseAd;
        this.$adMarkup = str;
    }

    public void onFailure(@NotNull VungleError vungleError) {
        C8255OooO0o0.OooOOO0(vungleError, "error");
        BaseAd baseAd = this.this$0;
        baseAd.onLoadFailure$vungle_ads_release(baseAd, vungleError);
    }

    public void onSuccess(@NotNull C7449OooOo0 oooOo0) {
        C8255OooO0o0.OooOOO0(oooOo0, "advertisement");
        this.this$0.onAdLoaded$vungle_ads_release(oooOo0);
        BaseAd baseAd = this.this$0;
        baseAd.onLoadSuccess$vungle_ads_release(baseAd, this.$adMarkup);
    }
}
