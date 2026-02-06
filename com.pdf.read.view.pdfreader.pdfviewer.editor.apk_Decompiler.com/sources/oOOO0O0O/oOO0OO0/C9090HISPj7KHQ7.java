package oOOO0O0O.oOO0oO0;

import oOOO0O0O.oOOO00o0.HISPj7KHQ7;
import oOOO0O0O.oOOO00o0.Wja3o2vx62;

/* renamed from: oOOO0O0O.oOO0oO0.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C9090HISPj7KHQ7 {
    private byte G_FCT_DOMAIN = 3;
    private byte H_FCT_DOMAIN = 4;
    private int K_BYTE;
    private int K_BYTE_64;
    private byte K_FCT_DOMAIN = 5;
    private int N1N2_BYTE;
    private int N1N2_BYTE_64;
    private int N1_BYTE;
    private int N1_BYTE_64;
    private int N_BYTE;
    private int N_BYTE_64;
    private int SEED_SIZE = 40;
    private int SHA512_BYTES = 64;
    private int delta;
    private int fft;
    private HISPj7KHQ7 field;
    private int g;
    private int[] generatorPoly;
    private int k;
    private int mulParam;
    private int n;
    private int n1;
    private int n1n2;
    private int n2;
    private Wja3o2vx62 reductionPoly;
    private int rejectionThreshold;
    private int w;
    private int we;
    private int wr;

    public C9090HISPj7KHQ7(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int[] iArr) {
        this.n = i;
        this.k = i4;
        this.delta = i6;
        this.w = i7;
        this.wr = i8;
        this.we = i9;
        this.n1 = i2;
        this.n2 = i3;
        int i12 = i2 * i3;
        this.n1n2 = i12;
        this.generatorPoly = iArr;
        this.g = i5;
        this.rejectionThreshold = i10;
        this.fft = i11;
        this.mulParam = (int) Math.ceil((double) (i3 / 128));
        this.N_BYTE = (i + 7) / 8;
        this.K_BYTE = i4;
        this.N_BYTE_64 = (i + 63) / 64;
        this.K_BYTE_64 = (i4 + 7) / 8;
        int i13 = (i2 + 7) / 8;
        this.N1_BYTE_64 = i13;
        this.N1N2_BYTE_64 = (i12 + 63) / 64;
        this.N1N2_BYTE = (i12 + 7) / 8;
        this.N1_BYTE = i13;
        HISPj7KHQ7 hISPj7KHQ7 = new HISPj7KHQ7();
        this.field = hISPj7KHQ7;
        this.reductionPoly = new Wja3o2vx62(hISPj7KHQ7, i).HISPj7KHQ7();
    }
}
