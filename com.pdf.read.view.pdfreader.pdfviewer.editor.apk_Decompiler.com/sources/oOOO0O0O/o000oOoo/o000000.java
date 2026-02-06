package oOOO0O0O.o000Oooo;

import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import oOOO0O0O.OoooOo0.C0787OooOOo;

public class o000000 extends C1568o000000o {
    public final WindowInsetsController HISPj7KHQ7;
    public final C1535Oooo00O Wja3o2vx62;
    public final Window eyd3OXAZgV;
    private final C0787OooOOo mListeners;

    public o000000(WindowInsetsController windowInsetsController, C1535Oooo00O oooo00O) {
        this.mListeners = new C0787OooOOo(0);
        this.HISPj7KHQ7 = windowInsetsController;
        this.Wja3o2vx62 = oooo00O;
    }

    public void BsUTWEAMAI() {
        Window window = this.eyd3OXAZgV;
        if (window != null) {
            window.getDecorView().setTag(356039078, 2);
            SJowARcXwM(2048);
            cWbN6pumKk(4096);
            return;
        }
        this.HISPj7KHQ7.setSystemBarsBehavior(2);
    }

    public final void DxDJysLV5r(boolean z) {
        Window window = this.eyd3OXAZgV;
        if (z) {
            if (window != null) {
                cWbN6pumKk(8192);
            }
            this.HISPj7KHQ7.setSystemBarsAppearance(8, 8);
            return;
        }
        if (window != null) {
            SJowARcXwM(8192);
        }
        this.HISPj7KHQ7.setSystemBarsAppearance(0, 8);
    }

    public final void HISPj7KHQ7(int i) {
        if ((i & 8) != 0) {
            this.Wja3o2vx62.HISPj7KHQ7();
        }
        this.HISPj7KHQ7.hide(i & -9);
    }

    public final void R7N8DF4OVS() {
        this.Wja3o2vx62.Wja3o2vx62();
        this.HISPj7KHQ7.show(0);
    }

    public final void SJowARcXwM(int i) {
        View decorView = this.eyd3OXAZgV.getDecorView();
        decorView.setSystemUiVisibility((~i) & decorView.getSystemUiVisibility());
    }

    public boolean Wja3o2vx62() {
        this.HISPj7KHQ7.setSystemBarsAppearance(0, 0);
        return (this.HISPj7KHQ7.getSystemBarsAppearance() & 8) != 0;
    }

    public final void cWbN6pumKk(int i) {
        View decorView = this.eyd3OXAZgV.getDecorView();
        decorView.setSystemUiVisibility(i | decorView.getSystemUiVisibility());
    }

    public final void eyd3OXAZgV(boolean z) {
        Window window = this.eyd3OXAZgV;
        if (z) {
            if (window != null) {
                cWbN6pumKk(16);
            }
            this.HISPj7KHQ7.setSystemBarsAppearance(16, 16);
            return;
        }
        if (window != null) {
            SJowARcXwM(16);
        }
        this.HISPj7KHQ7.setSystemBarsAppearance(0, 16);
    }

    public o000000(Window window, C1535Oooo00O oooo00O) {
        this(window.getInsetsController(), oooo00O);
        this.eyd3OXAZgV = window;
    }
}
