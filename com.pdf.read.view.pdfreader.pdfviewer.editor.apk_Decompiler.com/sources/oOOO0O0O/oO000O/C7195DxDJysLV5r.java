package oOOO0O0O.oO000O;

import com.google.android.play.core.install.InstallState;
import oOOO0O0O.o0Ooo0O.C5327HISPj7KHQ7;
import oOOO0O0O.o0OoooO0.C5476Wja3o2vx62;

/* renamed from: oOOO0O0O.oO000O.DxDJysLV5r  reason: case insensitive filesystem */
public final class C7195DxDJysLV5r {
    private static final int NO_UPDATE = 0;
    private C5327HISPj7KHQ7 appUpdateInfo;
    private InstallState installState;

    public final boolean BsUTWEAMAI() {
        C5327HISPj7KHQ7 hISPj7KHQ7 = this.appUpdateInfo;
        return hISPj7KHQ7 != null && hISPj7KHQ7.eyd3OXAZgV() == 2;
    }

    public final boolean DxDJysLV5r() {
        InstallState installState2 = this.installState;
        return installState2 != null && installState2.HISPj7KHQ7() == 11;
    }

    public final int HISPj7KHQ7() {
        C5327HISPj7KHQ7 hISPj7KHQ7 = this.appUpdateInfo;
        if (hISPj7KHQ7 != null) {
            return hISPj7KHQ7.HISPj7KHQ7();
        }
        return 0;
    }

    public final void R7N8DF4OVS(C5327HISPj7KHQ7 hISPj7KHQ7) {
        this.appUpdateInfo = hISPj7KHQ7;
    }

    public final int Wja3o2vx62() {
        InstallState installState2 = this.installState;
        if (installState2 != null) {
            return installState2.HISPj7KHQ7();
        }
        return 0;
    }

    public final void cWbN6pumKk(C5476Wja3o2vx62 wja3o2vx62) {
        this.installState = wja3o2vx62;
    }

    public final boolean eyd3OXAZgV() {
        InstallState installState2 = this.installState;
        return installState2 != null && installState2.HISPj7KHQ7() == 6;
    }
}
