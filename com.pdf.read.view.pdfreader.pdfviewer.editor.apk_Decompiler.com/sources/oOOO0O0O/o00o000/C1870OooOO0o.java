package oOOO0O0O.o00O000;

import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

/* renamed from: oOOO0O0O.o00O000.OooOO0o  reason: case insensitive filesystem */
public final class C1870OooOO0o {
    private OooO0OO colorInfo;
    private int height;
    private long offsetToAddUs;
    private float pixelWidthHeightRatio = 1.0f;
    private int width;

    public C1870OooOO0o(OooO0OO oooO0OO, int i, int i2) {
        this.colorInfo = oooO0OO;
        this.width = i;
        this.height = i2;
    }

    public final void HISPj7KHQ7() {
        int i = this.width;
        int i2 = this.height;
        boolean z = false;
        C8253OooO0Oo.OooO(i > 0, "width must be positive, but is: " + i);
        if (i2 > 0) {
            z = true;
        }
        C8253OooO0Oo.OooO(z, "height must be positive, but is: " + i2);
    }

    public final void Wja3o2vx62(float f) {
        this.pixelWidthHeightRatio = f;
    }
}
