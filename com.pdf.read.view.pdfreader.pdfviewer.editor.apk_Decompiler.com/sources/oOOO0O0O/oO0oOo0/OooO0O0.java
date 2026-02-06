package oOOO0O0O.oo0oOO0;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.view.Display;

public abstract class OooO0O0 {
    public static boolean HISPj7KHQ7(Context context) {
        DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
        Display display = displayManager != null ? displayManager.getDisplay(0) : null;
        if (display == null || !display.isHdr()) {
            return false;
        }
        for (int i : display.getHdrCapabilities().getSupportedHdrTypes()) {
            if (i == 1) {
                return true;
            }
        }
        return false;
    }
}
