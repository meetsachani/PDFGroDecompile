package oOOO0O0O.oOO0oo00;

import oOOO0O0O.oO0oooOo.C8812OooO;
import oOOO0O0O.oOO00Ooo.C8940OooO0O0;

/* renamed from: oOOO0O0O.oOO0oo00.OooO0Oo  reason: case insensitive filesystem */
public final class C9161OooO0Oo {
    private final int digestSize;
    private final int len;
    private final int len1;
    private final int len2;
    private final C9171OooOOOO oid;
    private final C8812OooO treeDigest;
    private final int winternitzParameter;

    public C9161OooO0Oo(C8812OooO oooO) {
        if (oooO != null) {
            this.treeDigest = oooO;
            C8940OooO0O0 HISPj7KHQ7 = C9183eyd3OXAZgV.HISPj7KHQ7(oooO);
            String eyd3OXAZgV = HISPj7KHQ7.eyd3OXAZgV();
            int DxDJysLV5r = eyd3OXAZgV.equals("SHAKE128") ? 32 : eyd3OXAZgV.equals("SHAKE256") ? 64 : HISPj7KHQ7.DxDJysLV5r();
            this.digestSize = DxDJysLV5r;
            int i = 16;
            this.winternitzParameter = 16;
            double d = (double) (DxDJysLV5r * 8);
            int i2 = 0;
            int i3 = 16;
            int i4 = 0;
            while (true) {
                i3 >>= 1;
                if (i3 == 0) {
                    break;
                }
                i4++;
            }
            int ceil = (int) Math.ceil(d / ((double) i4));
            this.len1 = ceil;
            int i5 = 15 * ceil;
            int i6 = 0;
            while (true) {
                i5 >>= 1;
                if (i5 == 0) {
                    break;
                }
                i6++;
            }
            while (true) {
                i >>= 1;
                if (i == 0) {
                    break;
                }
                i2++;
            }
            int floor = ((int) Math.floor((double) (i6 / i2))) + 1;
            this.len2 = floor;
            int i7 = ceil + floor;
            this.len = i7;
            C9160OooO0OO eyd3OXAZgV2 = C9160OooO0OO.eyd3OXAZgV(DxDJysLV5r, i7, HISPj7KHQ7.eyd3OXAZgV());
            this.oid = eyd3OXAZgV2;
            if (eyd3OXAZgV2 == null) {
                throw new IllegalArgumentException("cannot find OID for digest algorithm: " + HISPj7KHQ7.eyd3OXAZgV());
            }
            return;
        }
        throw new NullPointerException("treeDigest == null");
    }

    public final int DxDJysLV5r() {
        return this.winternitzParameter;
    }

    public final int HISPj7KHQ7() {
        return this.len;
    }

    public final C8812OooO Wja3o2vx62() {
        return this.treeDigest;
    }

    public final int eyd3OXAZgV() {
        return this.digestSize;
    }
}
