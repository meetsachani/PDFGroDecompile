package com.inmobi.ads;

import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.media.F1;
import com.inmobi.media.I6;
import com.inmobi.media.M1;
import com.inmobi.media.P1;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class e implements PreloadManager {
    public final M1 a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ InMobiBanner f4323b;

    public e(InMobiBanner inMobiBanner) {
        this.f4323b = inMobiBanner;
        this.a = new M1(inMobiBanner);
    }

    public final void load() {
        try {
            P1 mAdManager$media_release = this.f4323b.getMAdManager$media_release();
            if (mAdManager$media_release != null) {
                mAdManager$media_release.G();
            }
        } catch (IllegalStateException e) {
            String access$getTAG$cp = InMobiBanner.access$getTAG$cp();
            C8255OooO0o0.OooOO0o(access$getTAG$cp, "access$getTAG$cp(...)");
            I6.a((byte) 1, access$getTAG$cp, e.getMessage());
            F1 mPubListener$media_release = this.f4323b.getMPubListener$media_release();
            if (mPubListener$media_release != null) {
                mPubListener$media_release.a((Object) this.f4323b, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
            }
        }
    }

    public final void preload() {
        this.f4323b.setEnableAutoRefresh(false);
        this.f4323b.a(this.a, "Preload", false);
    }
}
