package oOOO0O0O.o0ooOOoo;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import oOOO0O0O.Oooo000.Wja3o2vx62;

/* renamed from: oOOO0O0O.o0ooOOoo.DxDJysLV5r  reason: case insensitive filesystem */
public final class C5651DxDJysLV5r implements OnBackAnimationCallback {
    public final /* synthetic */ C5658Wja3o2vx62 HISPj7KHQ7;
    public final /* synthetic */ C5650BsUTWEAMAI Wja3o2vx62;

    public C5651DxDJysLV5r(C5650BsUTWEAMAI bsUTWEAMAI, C5658Wja3o2vx62 wja3o2vx62) {
        this.Wja3o2vx62 = bsUTWEAMAI;
        this.HISPj7KHQ7 = wja3o2vx62;
    }

    public final void onBackCancelled() {
        if (this.Wja3o2vx62.Wja3o2vx62()) {
            this.HISPj7KHQ7.Wja3o2vx62();
        }
    }

    public final void onBackInvoked() {
        this.HISPj7KHQ7.DxDJysLV5r();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        if (this.Wja3o2vx62.Wja3o2vx62()) {
            this.HISPj7KHQ7.HISPj7KHQ7(new Wja3o2vx62(backEvent));
        }
    }

    public final void onBackStarted(BackEvent backEvent) {
        if (this.Wja3o2vx62.Wja3o2vx62()) {
            this.HISPj7KHQ7.eyd3OXAZgV(new Wja3o2vx62(backEvent));
        }
    }
}
