package oOOO0O0O.oO0OOOo0;

import android.content.Context;
import com.ironsource.d9;
import com.vungle.ads.internal.AdInternal;
import oOOO0O0O.oO0OOO0O.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0OOOo0.OooOoOO  reason: case insensitive filesystem */
public final class C7829OooOoOO extends OooO {
    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7829OooOoOO(Context context, String str, eyd3OXAZgV eyd3oxazgv, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(context, str, (i & 4) != 0 ? new eyd3OXAZgV() : eyd3oxazgv);
    }

    private final OooOOO0 getRewardedAdInternal() {
        AdInternal adInternal$vungle_ads_release = getAdInternal$vungle_ads_release();
        C8255OooO0o0.OooOO0O(adInternal$vungle_ads_release, "null cannot be cast to non-null type com.vungle.ads.internal.RewardedAdInternal");
        return (OooOOO0) adInternal$vungle_ads_release;
    }

    public final void setAlertBodyText(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "bodyText");
        getRewardedAdInternal().setAlertBodyText$vungle_ads_release(str);
    }

    public final void setAlertCloseButtonText(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "closeButtonText");
        getRewardedAdInternal().setAlertCloseButtonText$vungle_ads_release(str);
    }

    public final void setAlertContinueButtonText(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "continueButtonText");
        getRewardedAdInternal().setAlertContinueButtonText$vungle_ads_release(str);
    }

    public final void setAlertTitleText(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "titleText");
        getRewardedAdInternal().setAlertTitleText$vungle_ads_release(str);
    }

    public final void setUserId(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "userId");
        getRewardedAdInternal().setUserId$vungle_ads_release(str);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C7829OooOoOO(@NotNull Context context, @NotNull String str, @NotNull eyd3OXAZgV eyd3oxazgv) {
        super(context, str, eyd3oxazgv);
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(str, d9.j);
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "adConfig");
    }

    @NotNull
    public OooOOO0 constructAdInternal$vungle_ads_release(@NotNull Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        return new OooOOO0(context);
    }
}
