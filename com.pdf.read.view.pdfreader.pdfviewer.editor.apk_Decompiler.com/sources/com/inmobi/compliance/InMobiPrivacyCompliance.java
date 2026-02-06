package com.inmobi.compliance;

import com.inmobi.media.B2;
import com.ironsource.mediationsdk.metadata.a;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class InMobiPrivacyCompliance {
    @NotNull
    public static final InMobiPrivacyCompliance INSTANCE = new InMobiPrivacyCompliance();

    public static final void setDoNotSell(boolean z) {
        B2.a.put(a.a, z ? "1" : "0");
    }

    public static final void setUSPrivacyString(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "privacyString");
        B2.a.put("us_privacy", str);
    }
}
