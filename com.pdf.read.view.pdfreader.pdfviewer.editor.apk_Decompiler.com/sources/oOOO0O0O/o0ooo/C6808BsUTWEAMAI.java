package oOOO0O0O.o0ooo;

/* renamed from: oOOO0O0O.o0ooo.BsUTWEAMAI  reason: case insensitive filesystem */
public abstract class C6808BsUTWEAMAI {
    private static final int N1 = 3;
    private static final int N2 = 3;
    private static final int N3 = 40;
    private static final int N4 = 10;

    public static int HISPj7KHQ7(C6812Wja3o2vx62 wja3o2vx62, boolean z) {
        int DxDJysLV5r = z ? wja3o2vx62.DxDJysLV5r() : wja3o2vx62.BsUTWEAMAI();
        int BsUTWEAMAI = z ? wja3o2vx62.BsUTWEAMAI() : wja3o2vx62.DxDJysLV5r();
        byte[][] eyd3OXAZgV = wja3o2vx62.eyd3OXAZgV();
        int i = 0;
        for (int i2 = 0; i2 < DxDJysLV5r; i2++) {
            byte b2 = -1;
            int i3 = 0;
            for (int i4 = 0; i4 < BsUTWEAMAI; i4++) {
                byte b3 = z ? eyd3OXAZgV[i2][i4] : eyd3OXAZgV[i4][i2];
                if (b3 == b2) {
                    i3++;
                } else {
                    if (i3 >= 5) {
                        i += i3 - 2;
                    }
                    i3 = 1;
                    b2 = b3;
                }
            }
            if (i3 >= 5) {
                i = (i3 - 2) + i;
            }
        }
        return i;
    }
}
