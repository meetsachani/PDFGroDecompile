package oOOO0O0O.oo0oOO0;

import android.view.Surface;
import oOOO0O0O.o00O00O.OooO;

public abstract class OooOO0O {
    public static void HISPj7KHQ7(Surface surface, float f) {
        try {
            surface.setFrameRate(f, f == 0.0f ? 0 : 1);
        } catch (IllegalStateException e) {
            OooO.DxDJysLV5r("VideoFrameReleaseHelper", "Failed to call Surface.setFrameRate", e);
        }
    }
}
