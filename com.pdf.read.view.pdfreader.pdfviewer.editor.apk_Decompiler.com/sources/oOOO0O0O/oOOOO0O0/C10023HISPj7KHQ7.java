package oOOO0O0O.ooooO0O0;

import oOOO0O0O.oOOO00o0.HISPj7KHQ7;
import oOOO0O0O.oOOO00o0.Wja3o2vx62;

/* renamed from: oOOO0O0O.ooooO0O0.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C10023HISPj7KHQ7 {
    private int L_BYTE;
    private int R_BYTE;
    private HISPj7KHQ7 field;
    private int hw;
    private int l = 256;
    private int nbIter = 5;
    private int r;
    private final Wja3o2vx62 reductionPoly;
    private int t;
    private int tau = 3;
    private int w;

    public C10023HISPj7KHQ7(int i, int i2, int i3) {
        this.r = i;
        this.w = i2;
        this.t = i3;
        this.hw = i2 / 2;
        this.L_BYTE = 32;
        this.R_BYTE = (i + 7) / 8;
        HISPj7KHQ7 hISPj7KHQ7 = new HISPj7KHQ7();
        this.field = hISPj7KHQ7;
        this.reductionPoly = new Wja3o2vx62(hISPj7KHQ7, i).HISPj7KHQ7();
    }
}
