package oOOO0O0O.oOO0oOOO;

/* renamed from: oOOO0O0O.oOO0oOOO.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C9122HISPj7KHQ7 {
    private static final int KARATSUBA_N = 64;
    private static int SCHB_N = 16;
    private final int N_RES = (256 << 1);
    private final int N_SB;
    private final int N_SB_RES;
    private final int SABER_L;
    private final int SABER_N = 256;
    private final C9124Wja3o2vx62 engine;
    private final C9125cWbN6pumKk utils;

    public C9122HISPj7KHQ7(C9124Wja3o2vx62 wja3o2vx62) {
        this.engine = wja3o2vx62;
        this.SABER_L = wja3o2vx62.Wja3o2vx62();
        int i = 256 >> 2;
        this.N_SB = i;
        this.N_SB_RES = (i * 2) - 1;
        this.utils = wja3o2vx62.DxDJysLV5r();
    }
}
