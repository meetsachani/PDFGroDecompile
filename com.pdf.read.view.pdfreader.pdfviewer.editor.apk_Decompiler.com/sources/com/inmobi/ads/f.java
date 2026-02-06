package com.inmobi.ads;

import android.content.Context;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.controllers.PublisherCallbacks;
import com.inmobi.media.I6;
import com.inmobi.media.R5;
import com.inmobi.media.S5;
import com.inmobi.media.Y9;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class f implements PreloadManager {
    public final R5 a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ InMobiInterstitial f4324b;

    public f(InMobiInterstitial inMobiInterstitial) {
        this.f4324b = inMobiInterstitial;
        this.a = new R5(inMobiInterstitial);
    }

    public final void load() {
        try {
            this.f4324b.getMAdManager$media_release().D();
        } catch (IllegalStateException e) {
            String access$getTAG$cp = InMobiInterstitial.access$getTAG$cp();
            C8255OooO0o0.OooOO0o(access$getTAG$cp, "access$getTAG$cp(...)");
            I6.a((byte) 1, access$getTAG$cp, e.getMessage());
            this.f4324b.getMPubListener$media_release().a((Object) this.f4324b, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
        }
    }

    public final void preload() {
        this.f4324b.f4318b = true;
        this.f4324b.d.e = "Preload";
        S5 mAdManager$media_release = this.f4324b.getMAdManager$media_release();
        Y9 access$getMPubSettings$p = this.f4324b.d;
        Context access$getMContext$p = this.f4324b.a;
        if (access$getMContext$p != null) {
            S5.a(mAdManager$media_release, access$getMPubSettings$p, access$getMContext$p, false, (String) null, 12, (Object) null);
            this.f4324b.getMAdManager$media_release().c((PublisherCallbacks) this.a);
            return;
        }
        C8255OooO0o0.Ooooo00("mContext");
        throw null;
    }
}
