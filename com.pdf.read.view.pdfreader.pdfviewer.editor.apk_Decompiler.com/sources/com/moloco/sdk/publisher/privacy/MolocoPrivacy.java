package com.moloco.sdk.publisher.privacy;

import com.moloco.sdk.internal.MolocoLogger;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class MolocoPrivacy {
    public static final int $stable = 8;
    @NotNull
    public static final MolocoPrivacy INSTANCE = new MolocoPrivacy();
    @NotNull
    private static PrivacySettings privacySettings = new PrivacySettings((Boolean) null, (Boolean) null, (Boolean) null, 7, (C8263OyIbF7L6XB) null);

    public static final class PrivacySettings {
        public static final int $stable = 8;
        @Nullable
        private String TCFConsent;
        @Nullable
        private final Boolean isAgeRestrictedUser;
        @Nullable
        private final Boolean isDoNotSell;
        @Nullable
        private final Boolean isUserConsent;

        public PrivacySettings() {
            this((Boolean) null, (Boolean) null, (Boolean) null, 7, (C8263OyIbF7L6XB) null);
        }

        private final String get_usPrivacy() {
            Boolean bool = this.isDoNotSell;
            return MolocoPrivacyKt.getUSPrivacyConsentString(bool == null ? "1---" : bool.equals(Boolean.TRUE) ? "1-Y-" : "1-N-");
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PrivacySettings)) {
                return false;
            }
            PrivacySettings privacySettings = (PrivacySettings) obj;
            return C8255OooO0o0.OooO0o(this.isUserConsent, privacySettings.isUserConsent) && C8255OooO0o0.OooO0o(this.isAgeRestrictedUser, privacySettings.isAgeRestrictedUser) && C8255OooO0o0.OooO0o(this.isDoNotSell, privacySettings.isDoNotSell) && C8255OooO0o0.OooO0o(this.TCFConsent, privacySettings.TCFConsent);
        }

        @Nullable
        public final String getTCFConsent() {
            return this.TCFConsent;
        }

        @NotNull
        public final String getUsPrivacy() {
            return get_usPrivacy();
        }

        public int hashCode() {
            Boolean bool = this.isUserConsent;
            int i = 0;
            int hashCode = (bool != null ? bool.hashCode() : 0) * 31;
            Boolean bool2 = this.isAgeRestrictedUser;
            int hashCode2 = (hashCode + (bool2 != null ? bool2.hashCode() : 0)) * 31;
            Boolean bool3 = this.isDoNotSell;
            int hashCode3 = (hashCode2 + (bool3 != null ? bool3.hashCode() : 0)) * 31;
            String str = this.TCFConsent;
            if (str != null) {
                i = str.hashCode();
            }
            return hashCode3 + i;
        }

        @Nullable
        public final Boolean isAgeRestrictedUser() {
            return this.isAgeRestrictedUser;
        }

        @Nullable
        public final Boolean isDoNotSell() {
            return this.isDoNotSell;
        }

        @Nullable
        public final Boolean isUserConsent() {
            return this.isUserConsent;
        }

        public PrivacySettings(@Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Boolean bool3) {
            this.isUserConsent = bool;
            this.isAgeRestrictedUser = bool2;
            this.isDoNotSell = bool3;
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ PrivacySettings(Boolean bool, Boolean bool2, Boolean bool3, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
            this((i & 1) != 0 ? null : bool, (i & 2) != 0 ? null : bool2, (i & 4) != 0 ? null : bool3);
        }

        public PrivacySettings(@Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Boolean bool3, @Nullable String str) {
            this(bool, bool2, bool3);
            this.TCFConsent = str;
        }
    }

    private MolocoPrivacy() {
    }

    public static final void setPrivacy(@NotNull PrivacySettings privacySettings2) {
        C8255OooO0o0.OooOOO0(privacySettings2, "privacySettings");
        privacySettings = privacySettings2;
    }

    @NotNull
    public final PrivacySettings getPrivacySettings() {
        PrivacySettings privacySettings2 = privacySettings;
        Boolean access$gdprApplies = MolocoPrivacyKt.gdprApplies();
        PrivacySettings privacySettings3 = new PrivacySettings(access$gdprApplies == null ? privacySettings2.isUserConsent() : access$gdprApplies, privacySettings2.isAgeRestrictedUser(), privacySettings2.isDoNotSell(), MolocoPrivacyKt.getTCFConsent());
        if (access$gdprApplies != null) {
            MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
            MolocoLogger.info$default(molocoLogger, "MolocoPrivacy", "PrivacySettings (isUserConsent/gdpr): " + access$gdprApplies + ", (isAgeRestrictedUser/coppa): " + privacySettings3.isAgeRestrictedUser() + ", (isDoNotSell/ccpa): " + privacySettings3.isDoNotSell(), (Throwable) null, false, 12, (Object) null);
        } else {
            MolocoLogger molocoLogger2 = MolocoLogger.INSTANCE;
            MolocoLogger.info$default(molocoLogger2, "MolocoPrivacy", "PrivacySettings (isUserConsent/gdpr): " + privacySettings3.isUserConsent() + ", (isAgeRestrictedUser/coppa): " + privacySettings3.isAgeRestrictedUser() + ", (isDoNotSell/ccpa): " + privacySettings3.isDoNotSell(), (Throwable) null, false, 12, (Object) null);
        }
        MolocoLogger molocoLogger3 = MolocoLogger.INSTANCE;
        MolocoLogger.info$default(molocoLogger3, "MolocoPrivacy", "PrivacySettings (TCF): " + privacySettings3.getTCFConsent(), (Throwable) null, false, 12, (Object) null);
        return privacySettings3;
    }
}
