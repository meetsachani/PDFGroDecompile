package oOOO0O0O.oO0OOO0O;

import android.content.Context;
import com.vungle.ads.internal.ui.AdActivity;
import oOOO0O0O.oO00oO0.C7449OooOo0;
import oOOO0O0O.oO00oO0.o0000O00;
import oOOO0O0O.oO00oO0o.C7513eyd3OXAZgV;
import oOOO0O0O.oO00oO0o.OooO0OO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class OooOOO0 extends C7805OooO0o0 implements OooO0OO {
    @Nullable
    private String alertBodyText;
    @Nullable
    private String alertCloseButtonText;
    @Nullable
    private String alertContinueButtonText;
    @Nullable
    private String alertTitleText;
    @Nullable
    private String userId;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public OooOOO0(@NotNull Context context) {
        super(context);
        C8255OooO0o0.OooOOO0(context, "context");
    }

    @Nullable
    public String getAlertBodyText() {
        return this.alertBodyText;
    }

    @Nullable
    public final String getAlertBodyText$vungle_ads_release() {
        return this.alertBodyText;
    }

    @Nullable
    public String getAlertCloseButtonText() {
        return this.alertCloseButtonText;
    }

    @Nullable
    public final String getAlertCloseButtonText$vungle_ads_release() {
        return this.alertCloseButtonText;
    }

    @Nullable
    public String getAlertContinueButtonText() {
        return this.alertContinueButtonText;
    }

    @Nullable
    public final String getAlertContinueButtonText$vungle_ads_release() {
        return this.alertContinueButtonText;
    }

    @Nullable
    public String getAlertTitleText() {
        return this.alertTitleText;
    }

    @Nullable
    public final String getAlertTitleText$vungle_ads_release() {
        return this.alertTitleText;
    }

    @Nullable
    public String getUserId() {
        return this.userId;
    }

    @Nullable
    public final String getUserId$vungle_ads_release() {
        return this.userId;
    }

    public boolean isValidAdTypeForPlacement(@NotNull o0000O00 o0000o00) {
        C8255OooO0o0.OooOOO0(o0000o00, "placement");
        return o0000o00.isRewardedVideo();
    }

    public void renderAd$vungle_ads_release(@Nullable C7513eyd3OXAZgV eyd3oxazgv, @NotNull C7449OooOo0 oooOo0) {
        C8255OooO0o0.OooOOO0(oooOo0, "advertisement");
        AdActivity.Companion.setPresenterDelegate$vungle_ads_release(this);
        super.renderAd$vungle_ads_release(eyd3oxazgv, oooOo0);
    }

    public final void setAlertBodyText$vungle_ads_release(@Nullable String str) {
        this.alertBodyText = str;
    }

    public final void setAlertCloseButtonText$vungle_ads_release(@Nullable String str) {
        this.alertCloseButtonText = str;
    }

    public final void setAlertContinueButtonText$vungle_ads_release(@Nullable String str) {
        this.alertContinueButtonText = str;
    }

    public final void setAlertTitleText$vungle_ads_release(@Nullable String str) {
        this.alertTitleText = str;
    }

    public final void setUserId$vungle_ads_release(@Nullable String str) {
        this.userId = str;
    }
}
