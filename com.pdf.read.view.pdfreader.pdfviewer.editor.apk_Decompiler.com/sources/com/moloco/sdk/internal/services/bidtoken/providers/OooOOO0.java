package com.moloco.sdk.internal.services.bidtoken.providers;

import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.services.bidtoken.C6905OooO0oO;
import com.moloco.sdk.internal.services.bidtoken.C6906OooO0oo;
import com.moloco.sdk.publisher.privacy.MolocoPrivacy;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class OooOOO0 implements OooO00o {
    public final C6906OooO0oo HISPj7KHQ7;
    public MolocoPrivacy.PrivacySettings Wja3o2vx62 = MolocoPrivacy.INSTANCE.getPrivacySettings();

    public OooOOO0(C6905OooO0oO oooO0oO) {
        this.HISPj7KHQ7 = oooO0oO;
    }

    public final void a() {
        ((C6905OooO0oO) this.HISPj7KHQ7).getClass();
        this.Wja3o2vx62 = MolocoPrivacy.INSTANCE.getPrivacySettings();
    }

    public final boolean b() {
        MolocoPrivacy.PrivacySettings privacySettings = this.Wja3o2vx62;
        ((C6905OooO0oO) this.HISPj7KHQ7).getClass();
        boolean z = !C8255OooO0o0.OooO0o(privacySettings, MolocoPrivacy.INSTANCE.getPrivacySettings());
        MolocoLogger.debugBuildLog$default(MolocoLogger.INSTANCE, "PrivacyStateSignalProvider", z ? "[CBT] privacy updated" : "[CBT] privacy didn't change", false, 4, (Object) null);
        return z;
    }

    public final String c() {
        return "PrivacyStateSignalProvider";
    }
}
