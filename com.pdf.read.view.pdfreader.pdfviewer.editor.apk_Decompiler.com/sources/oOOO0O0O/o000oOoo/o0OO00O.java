package oOOO0O0O.o000Oooo;

import android.view.WindowInsets;

public abstract class o0OO00O {
    public static int HISPj7KHQ7(int i) {
        int HISPj7KHQ7;
        int i2 = 0;
        for (int i3 = 1; i3 <= 256; i3 <<= 1) {
            if ((i & i3) != 0) {
                if (i3 == 1) {
                    HISPj7KHQ7 = WindowInsets.Type.statusBars();
                } else if (i3 == 2) {
                    HISPj7KHQ7 = WindowInsets.Type.navigationBars();
                } else if (i3 == 4) {
                    HISPj7KHQ7 = WindowInsets.Type.captionBar();
                } else if (i3 == 8) {
                    HISPj7KHQ7 = WindowInsets.Type.ime();
                } else if (i3 == 16) {
                    HISPj7KHQ7 = WindowInsets.Type.systemGestures();
                } else if (i3 == 32) {
                    HISPj7KHQ7 = WindowInsets.Type.mandatorySystemGestures();
                } else if (i3 == 64) {
                    HISPj7KHQ7 = WindowInsets.Type.tappableElement();
                } else if (i3 == 128) {
                    HISPj7KHQ7 = WindowInsets.Type.displayCutout();
                }
                i2 |= HISPj7KHQ7;
            }
        }
        return i2;
    }
}
