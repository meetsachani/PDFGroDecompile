package oOOO0O0O.o000Oooo;

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;

public final class o00000 {
    private final C1568o000000o mImpl;

    public o00000(WindowInsetsController windowInsetsController) {
        if (Build.VERSION.SDK_INT >= 35) {
            this.mImpl = new o000000(windowInsetsController, new C1535Oooo00O(windowInsetsController));
        } else {
            this.mImpl = new o000000(windowInsetsController, new C1535Oooo00O(windowInsetsController));
        }
    }

    public final void BsUTWEAMAI() {
        this.mImpl.BsUTWEAMAI();
    }

    public final void DxDJysLV5r(boolean z) {
        this.mImpl.DxDJysLV5r(z);
    }

    public final void HISPj7KHQ7(int i) {
        this.mImpl.HISPj7KHQ7(i);
    }

    public final void R7N8DF4OVS() {
        this.mImpl.R7N8DF4OVS();
    }

    public final boolean Wja3o2vx62() {
        return this.mImpl.Wja3o2vx62();
    }

    public final void eyd3OXAZgV(boolean z) {
        this.mImpl.eyd3OXAZgV(z);
    }

    public o00000(View view, Window window) {
        C1535Oooo00O oooo00O = new C1535Oooo00O(view);
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            this.mImpl = new o000000(window, oooo00O);
        } else if (i >= 30) {
            this.mImpl = new o000000(window, oooo00O);
        } else {
            this.mImpl = new o0O0O00(window, oooo00O);
        }
    }
}
