package oOOO0O0O.oO00oO0o;

import com.vungle.ads.VungleError;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO00oO0o.DxDJysLV5r  reason: case insensitive filesystem */
public class C7509DxDJysLV5r implements C7513eyd3OXAZgV {
    @NotNull
    private final C7513eyd3OXAZgV adPlayCallback;

    public C7509DxDJysLV5r(@NotNull C7513eyd3OXAZgV eyd3oxazgv) {
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "adPlayCallback");
        this.adPlayCallback = eyd3oxazgv;
    }

    public void onAdClick(@Nullable String str) {
        this.adPlayCallback.onAdClick(str);
    }

    public void onAdEnd(@Nullable String str) {
        this.adPlayCallback.onAdEnd(str);
    }

    public void onAdImpression(@Nullable String str) {
        this.adPlayCallback.onAdImpression(str);
    }

    public void onAdLeftApplication(@Nullable String str) {
        this.adPlayCallback.onAdLeftApplication(str);
    }

    public void onAdRewarded(@Nullable String str) {
        this.adPlayCallback.onAdRewarded(str);
    }

    public void onAdStart(@Nullable String str) {
        this.adPlayCallback.onAdStart(str);
    }

    public void onFailure(@NotNull VungleError vungleError) {
        C8255OooO0o0.OooOOO0(vungleError, "error");
        this.adPlayCallback.onFailure(vungleError);
    }
}
