package oOOO0O0O.o000Oooo;

import android.view.WindowInsetsAnimation;
import oOOO0O0O.o000Oo00.eyd3OXAZgV;

/* renamed from: oOOO0O0O.o000Oooo.OooooO0  reason: case insensitive filesystem */
public final class C1555OooooO0 {
    private final eyd3OXAZgV mLowerBound;
    private final eyd3OXAZgV mUpperBound;

    public C1555OooooO0(eyd3OXAZgV eyd3oxazgv, eyd3OXAZgV eyd3oxazgv2) {
        this.mLowerBound = eyd3oxazgv;
        this.mUpperBound = eyd3oxazgv2;
    }

    public final eyd3OXAZgV HISPj7KHQ7() {
        return this.mLowerBound;
    }

    public final eyd3OXAZgV Wja3o2vx62() {
        return this.mUpperBound;
    }

    public final String toString() {
        return "Bounds{lower=" + this.mLowerBound + " upper=" + this.mUpperBound + "}";
    }

    public C1555OooooO0(WindowInsetsAnimation.Bounds bounds) {
        this.mLowerBound = eyd3OXAZgV.eyd3OXAZgV(bounds.getLowerBound());
        this.mUpperBound = eyd3OXAZgV.eyd3OXAZgV(bounds.getUpperBound());
    }
}
