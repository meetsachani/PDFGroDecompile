package com.inmobi.media;

import androidx.core.app.NotificationCompat;
import com.iab.omid.library.inmobi.adsession.Partner;
import com.inmobi.commons.core.configs.AdConfig;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;

public final class H9 extends G9 {

    /* renamed from: b  reason: collision with root package name */
    public Partner f4358b = Partner.createPartner("Inmobi", "a".concat(C8337OooOOo0.o00oO0o("10.8.3", ".", "", false)));

    public final void a(AdConfig adConfig) {
        AdConfig.OmidConfig omidConfig;
        if (adConfig != null) {
            try {
                AdConfig.ViewabilityConfig viewability = adConfig.getViewability();
                if (viewability != null) {
                    omidConfig = viewability.getOmidConfig();
                    if (omidConfig == null) {
                    }
                    this.f4358b = Partner.createPartner(omidConfig.getPartnerKey(), "a".concat(C8337OooOOo0.o00oO0o("10.8.3", ".", "", false)));
                    B9.a(omidConfig);
                }
            } catch (Exception e) {
                C6058w5 w5Var = C6058w5.a;
                C6058w5.d.a(C5765c5.a(e, NotificationCompat.CATEGORY_EVENT));
                return;
            }
        }
        omidConfig = new AdConfig.OmidConfig();
        this.f4358b = Partner.createPartner(omidConfig.getPartnerKey(), "a".concat(C8337OooOOo0.o00oO0o("10.8.3", ".", "", false)));
        B9.a(omidConfig);
    }
}
