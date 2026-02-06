package com.vungle.ads.internal.omsdk;

import android.util.Base64;
import android.view.View;
import com.iab.omid.library.vungle.Omid;
import com.iab.omid.library.vungle.adsession.AdEvents;
import com.iab.omid.library.vungle.adsession.AdSession;
import com.iab.omid.library.vungle.adsession.AdSessionConfiguration;
import com.iab.omid.library.vungle.adsession.AdSessionContext;
import com.iab.omid.library.vungle.adsession.CreativeType;
import com.iab.omid.library.vungle.adsession.ImpressionType;
import com.iab.omid.library.vungle.adsession.Owner;
import com.iab.omid.library.vungle.adsession.Partner;
import com.iab.omid.library.vungle.adsession.VerificationScriptResource;
import java.net.URL;
import oOOO0O0O.oO00oO0.C7492o00000oO;
import oOOO0O0O.oO0OO00O.OooO;
import oOOO0O0O.oO0OOOo0.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8256OooO0oO;
import oOOO0O0O.oO0oOo00.eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;
import oOOO0O0O.oO0ooO0.C8625OooO0OO;
import oOOO0O0O.oO0ooO0.C8626OooO0Oo;
import oOOO0O0O.oO0ooO0.C8639Wja3o2vx62;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class NativeOMTracker {
    @Nullable
    private AdEvents adEvents;
    @Nullable
    private AdSession adSession;
    @NotNull
    private final C8639Wja3o2vx62 json;

    public NativeOMTracker(@NotNull String str, @NotNull String str2) {
        C8255OooO0o0.OooOOO0(str, "omSdkData");
        C8255OooO0o0.OooOOO0(str2, "omSdkJS");
        C8625OooO0OO HISPj7KHQ7 = C8626OooO0Oo.HISPj7KHQ7(NativeOMTracker$json$1.INSTANCE);
        this.json = HISPj7KHQ7;
        try {
            AdSessionConfiguration createAdSessionConfiguration = AdSessionConfiguration.createAdSessionConfiguration(CreativeType.NATIVE_DISPLAY, ImpressionType.BEGIN_TO_RENDER, Owner.NATIVE, Owner.NONE, false);
            Partner createPartner = Partner.createPartner(OooOO0O.OMSDK_PARTNER_NAME, OooOO0O.VERSION_NAME);
            byte[] decode = Base64.decode(str, 0);
            C7492o00000oO o00000oo = decode != null ? (C7492o00000oO) HISPj7KHQ7.HISPj7KHQ7(new String(decode, eyd3OXAZgV.HISPj7KHQ7), C8368OooOo0o.OoooOoo(HISPj7KHQ7.DxDJysLV5r(), C8256OooO0oO.OooO0Oo(C7492o00000oO.class))) : null;
            VerificationScriptResource createVerificationScriptResourceWithParameters = VerificationScriptResource.createVerificationScriptResourceWithParameters(o00000oo != null ? o00000oo.getVendorKey() : null, new URL(o00000oo != null ? o00000oo.getVendorURL() : null), o00000oo != null ? o00000oo.getParams() : null);
            C8255OooO0o0.OooOO0o(createVerificationScriptResourceWithParameters, "verificationScriptResource");
            this.adSession = AdSession.createAdSession(createAdSessionConfiguration, AdSessionContext.createNativeAdSessionContext(createPartner, str2, C8368OooOo0o.Oooo0o0(createVerificationScriptResourceWithParameters), (String) null, (String) null));
        } catch (Exception e) {
            OooO.Companion.e("NativeOMTracker", "error occured when create omsdk adSession:", e);
        }
    }

    public final void impressionOccurred() {
        AdEvents adEvents2 = this.adEvents;
        if (adEvents2 != null) {
            adEvents2.impressionOccurred();
        }
    }

    public final void start(@NotNull View view) {
        AdSession adSession2;
        C8255OooO0o0.OooOOO0(view, "view");
        if (Omid.isActive() && (adSession2 = this.adSession) != null) {
            adSession2.registerAdView(view);
            adSession2.start();
            AdEvents createAdEvents = AdEvents.createAdEvents(adSession2);
            this.adEvents = createAdEvents;
            if (createAdEvents != null) {
                createAdEvents.loaded();
            }
        }
    }

    public final void stop() {
        AdSession adSession2 = this.adSession;
        if (adSession2 != null) {
            adSession2.finish();
        }
        this.adSession = null;
    }
}
