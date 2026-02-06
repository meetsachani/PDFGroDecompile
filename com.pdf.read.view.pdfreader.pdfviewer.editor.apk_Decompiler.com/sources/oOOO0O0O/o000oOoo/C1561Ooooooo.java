package oOOO0O0O.o000Oooo;

import android.view.WindowInsetsAnimation;
import android.view.animation.Interpolator;

/* renamed from: oOOO0O0O.o000Oooo.Ooooooo  reason: case insensitive filesystem */
public final class C1561Ooooooo extends o0OoOo0 {
    private final WindowInsetsAnimation mWrapped;

    public C1561Ooooooo(WindowInsetsAnimation windowInsetsAnimation) {
        super(0, (Interpolator) null, 0);
        this.mWrapped = windowInsetsAnimation;
    }

    public final void DxDJysLV5r(float f) {
        this.mWrapped.setFraction(f);
    }

    public final long HISPj7KHQ7() {
        return this.mWrapped.getDurationMillis();
    }

    public final float Wja3o2vx62() {
        return this.mWrapped.getInterpolatedFraction();
    }

    public final int eyd3OXAZgV() {
        return this.mWrapped.getTypeMask();
    }
}
