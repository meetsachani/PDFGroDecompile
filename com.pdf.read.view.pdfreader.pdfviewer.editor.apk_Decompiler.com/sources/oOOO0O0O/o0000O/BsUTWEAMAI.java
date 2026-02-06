package oOOO0O0O.o0000O;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class BsUTWEAMAI {
    private final Float[] elements;
    private final int length;

    public BsUTWEAMAI(int i) {
        this.length = i;
        Float[] fArr = new Float[i];
        for (int i2 = 0; i2 < i; i2++) {
            fArr[i2] = Float.valueOf(0.0f);
        }
        this.elements = fArr;
    }

    public final float HISPj7KHQ7(int i) {
        return this.elements[i].floatValue();
    }

    public final void Wja3o2vx62(float f, int i) {
        this.elements[i] = Float.valueOf(f);
    }

    public final float eyd3OXAZgV(BsUTWEAMAI bsUTWEAMAI) {
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "a");
        int i = this.length;
        float f = 0.0f;
        for (int i2 = 0; i2 < i; i2++) {
            f += bsUTWEAMAI.HISPj7KHQ7(i2) * HISPj7KHQ7(i2);
        }
        return f;
    }
}
