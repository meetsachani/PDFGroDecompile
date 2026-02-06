package oOOO0O0O.oO0OOOo0;

import com.ironsource.jn;
import com.vungle.ads.internal.privacy.PrivacyConsent;
import oOOO0O0O.oO00oOO0.C7519Wja3o2vx62;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO0OOOo0.OooooOo  reason: case insensitive filesystem */
public final class C7857OooooOo {
    @NotNull
    public static final C7857OooooOo INSTANCE = new C7857OooooOo();

    private C7857OooooOo() {
    }

    @NotNull
    public static final String getCCPAStatus() {
        return C7519Wja3o2vx62.INSTANCE.getCcpaStatus();
    }

    @NotNull
    public static final String getCOPPAStatus() {
        return C7519Wja3o2vx62.INSTANCE.getCoppaStatus().name();
    }

    @NotNull
    public static final String getGDPRMessageVersion() {
        return C7519Wja3o2vx62.INSTANCE.getConsentMessageVersion();
    }

    @NotNull
    public static final String getGDPRSource() {
        return C7519Wja3o2vx62.INSTANCE.getConsentSource();
    }

    @NotNull
    public static final String getGDPRStatus() {
        return C7519Wja3o2vx62.INSTANCE.getConsentStatus();
    }

    public static final long getGDPRTimestamp() {
        return C7519Wja3o2vx62.INSTANCE.getConsentTimestamp();
    }

    public static final void setCCPAStatus(boolean z) {
        C7519Wja3o2vx62.INSTANCE.updateCcpaConsent(z ? PrivacyConsent.OPT_IN : PrivacyConsent.OPT_OUT);
    }

    public static final void setCOPPAStatus(boolean z) {
        C7519Wja3o2vx62.INSTANCE.updateCoppaConsent(z);
    }

    public static final void setGDPRStatus(boolean z, @Nullable String str) {
        C7519Wja3o2vx62.INSTANCE.updateGdprConsent(z ? PrivacyConsent.OPT_IN.getValue() : PrivacyConsent.OPT_OUT.getValue(), jn.f4861b, str);
    }
}
