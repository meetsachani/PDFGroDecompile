package oOOO0O0O.o0Oo0OoO;

import android.view.Surface;
import oOOO0O0O.o0Oo0Oo.C4632OooOOOo;

/* renamed from: oOOO0O0O.o0Oo0OoO.OooO0Oo  reason: case insensitive filesystem */
public abstract class C4687OooO0Oo {
    public static void HISPj7KHQ7(Surface surface, float f) {
        try {
            surface.setFrameRate(f, f == 0.0f ? 0 : 1);
        } catch (IllegalStateException e) {
            C4632OooOOOo.DxDJysLV5r("VideoFrameReleaseHelper", "Failed to call Surface.setFrameRate", e);
        }
    }
}
