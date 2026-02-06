package oOOO0O0O.o000Oooo;

import android.os.Build;
import android.view.WindowInsetsAnimation;
import android.view.animation.Interpolator;
import oOOO0O0O.Oooo0O0.C0614eyd3OXAZgV;

/* renamed from: oOOO0O0O.o000Oooo.ooOO  reason: case insensitive filesystem */
public final class C1574ooOO {
    private static final boolean DEBUG = false;
    private static final String TAG = "WindowInsetsAnimCompat";
    private o0OoOo0 mImpl;

    public C1574ooOO(int i, Interpolator interpolator, long j) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.mImpl = new C1561Ooooooo(C0614eyd3OXAZgV.OyIbF7L6XB(i, interpolator, j));
        } else {
            this.mImpl = new o0OoOo0(i, interpolator, j);
        }
    }

    public static C1574ooOO BsUTWEAMAI(WindowInsetsAnimation windowInsetsAnimation) {
        C1574ooOO oooo = new C1574ooOO(0, (Interpolator) null, 0);
        if (Build.VERSION.SDK_INT >= 30) {
            oooo.mImpl = new C1561Ooooooo(windowInsetsAnimation);
        }
        return oooo;
    }

    public final void DxDJysLV5r(float f) {
        this.mImpl.DxDJysLV5r(f);
    }

    public final long HISPj7KHQ7() {
        return this.mImpl.HISPj7KHQ7();
    }

    public final float Wja3o2vx62() {
        return this.mImpl.Wja3o2vx62();
    }

    public final int eyd3OXAZgV() {
        return this.mImpl.eyd3OXAZgV();
    }
}
