package com.inmobi.media;

import com.iab.omid.library.inmobi.adsession.AdEvents;
import com.iab.omid.library.inmobi.adsession.AdSession;
import com.iab.omid.library.inmobi.adsession.media.MediaEvents;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.y  reason: case insensitive filesystem */
public final class C6080y {
    public final AdEvents a;

    /* renamed from: b  reason: collision with root package name */
    public final MediaEvents f4592b;

    public C6080y(AdSession adSession, String str) {
        C8255OooO0o0.OooOOO0(adSession, "adSession");
        if (C8255OooO0o0.OooO0o(str, "native_video_ad")) {
            this.f4592b = MediaEvents.createMediaEvents(adSession);
            this.a = AdEvents.createAdEvents(adSession);
            return;
        }
        this.a = AdEvents.createAdEvents(adSession);
    }
}
