package oOOO0O0O.o000Oooo;

import android.view.View;
import android.view.Window;

public abstract class o0O0O00 extends C1568o000000o {
    public final Window HISPj7KHQ7;
    private final C1535Oooo00O mSoftwareKeyboardControllerCompat;

    public o0O0O00(Window window, C1535Oooo00O oooo00O) {
        this.HISPj7KHQ7 = window;
        this.mSoftwareKeyboardControllerCompat = oooo00O;
    }

    public final void BsUTWEAMAI() {
        this.HISPj7KHQ7.getDecorView().setTag(356039078, 2);
        SJowARcXwM(2048);
        cWbN6pumKk(4096);
    }

    public final void HISPj7KHQ7(int i) {
        for (int i2 = 1; i2 <= 256; i2 <<= 1) {
            if ((i & i2) != 0) {
                if (i2 == 1) {
                    cWbN6pumKk(4);
                } else if (i2 == 2) {
                    cWbN6pumKk(2);
                } else if (i2 == 8) {
                    this.mSoftwareKeyboardControllerCompat.HISPj7KHQ7();
                }
            }
        }
    }

    public final void R7N8DF4OVS() {
        for (int i = 1; i <= 256; i <<= 1) {
            if ((8 & i) != 0) {
                if (i == 1) {
                    SJowARcXwM(4);
                    this.HISPj7KHQ7.clearFlags(1024);
                } else if (i == 2) {
                    SJowARcXwM(2);
                } else if (i == 8) {
                    this.mSoftwareKeyboardControllerCompat.Wja3o2vx62();
                }
            }
        }
    }

    public final void SJowARcXwM(int i) {
        View decorView = this.HISPj7KHQ7.getDecorView();
        decorView.setSystemUiVisibility((~i) & decorView.getSystemUiVisibility());
    }

    public final void cWbN6pumKk(int i) {
        View decorView = this.HISPj7KHQ7.getDecorView();
        decorView.setSystemUiVisibility(i | decorView.getSystemUiVisibility());
    }
}
