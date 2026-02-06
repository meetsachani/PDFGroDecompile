package com.inmobi.media;

import android.view.ViewTreeObserver;
import com.inmobi.ads.InMobiBanner;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.a5  reason: case insensitive filesystem */
public final class C5735a5 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ InMobiBanner a;

    public C5735a5(InMobiBanner inMobiBanner) {
        this.a = inMobiBanner;
    }

    public final void onGlobalLayout() {
        C5810f5 p;
        try {
            InMobiBanner inMobiBanner = this.a;
            inMobiBanner.i = C6083y2.b(((float) inMobiBanner.getMeasuredWidth()) / N3.b());
            InMobiBanner inMobiBanner2 = this.a;
            inMobiBanner2.j = C6083y2.b(((float) inMobiBanner2.getMeasuredHeight()) / N3.b());
            if (this.a.b()) {
                this.a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            }
        } catch (Exception e) {
            P1 mAdManager$media_release = this.a.getMAdManager$media_release();
            if (mAdManager$media_release != null && (p = mAdManager$media_release.p()) != null) {
                String access$getTAG$cp = InMobiBanner.access$getTAG$cp();
                C8255OooO0o0.OooOO0o(access$getTAG$cp, "access$getTAG$cp(...)");
                ((C5825g5) p).a(access$getTAG$cp, "InMobiBanner$1.onGlobalLayout() handler threw unexpected error: ", e);
            }
        }
    }
}
