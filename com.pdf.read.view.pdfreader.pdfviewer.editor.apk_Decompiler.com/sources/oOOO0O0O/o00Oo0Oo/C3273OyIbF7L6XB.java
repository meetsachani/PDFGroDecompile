package oOOO0O0O.o00oo0Oo;

import java.util.List;
import oOOO0O0O.o00oo0.C3217BsUTWEAMAI;
import oOOO0O0O.o00oo0.C3229OooOO0;

/* renamed from: oOOO0O0O.o00oo0Oo.OyIbF7L6XB  reason: case insensitive filesystem */
public final class C3273OyIbF7L6XB implements C3272OooO0Oo {
    private final C3276Wja3o2vx62 animatableXDimension;
    private final C3276Wja3o2vx62 animatableYDimension;

    public C3273OyIbF7L6XB(C3276Wja3o2vx62 wja3o2vx62, C3276Wja3o2vx62 wja3o2vx622) {
        this.animatableXDimension = wja3o2vx62;
        this.animatableYDimension = wja3o2vx622;
    }

    public final boolean BsUTWEAMAI() {
        return this.animatableXDimension.BsUTWEAMAI() && this.animatableYDimension.BsUTWEAMAI();
    }

    public final List DxDJysLV5r() {
        throw new UnsupportedOperationException("Cannot call getKeyframes on AnimatableSplitDimensionPathValue.");
    }

    public final C3217BsUTWEAMAI eyd3OXAZgV() {
        return new C3229OooOO0(this.animatableXDimension.eyd3OXAZgV(), this.animatableYDimension.eyd3OXAZgV());
    }
}
