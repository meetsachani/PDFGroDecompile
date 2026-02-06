package com.google.ads.mediation.moloco;

import com.moloco.sdk.publisher.privacy.MolocoPrivacy;
import org.jetbrains.annotations.NotNull;

public final class MolocoAdapterUtils {
    @NotNull
    public static final MolocoAdapterUtils INSTANCE = new MolocoAdapterUtils();

    private MolocoAdapterUtils() {
    }

    @NotNull
    public static final String getAdapterVersion() {
        return BuildConfig.ADAPTER_VERSION;
    }

    public static /* synthetic */ void getAdapterVersion$annotations() {
    }

    public static final void setMolocoIsAgeRestricted(boolean z) {
        MolocoPrivacy molocoPrivacy = MolocoPrivacy.INSTANCE;
        MolocoPrivacy.setPrivacy(new MolocoPrivacy.PrivacySettings(molocoPrivacy.getPrivacySettings().isUserConsent(), Boolean.valueOf(z), molocoPrivacy.getPrivacySettings().isDoNotSell()));
    }
}
