package oOOO0O0O.oOO0oo00;

import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oOOO00oO.C9191DxDJysLV5r;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;

/* renamed from: oOOO0O0O.oOO0oo00.OooOOO  reason: case insensitive filesystem */
public final class C9169OooOOO extends C9157OooO implements C9191DxDJysLV5r {
    private final int oid;
    private final C9166OooOO0 params;
    private final byte[] publicSeed;
    private final byte[] root;

    public C9169OooOOO(C9170OooOOO0 oooOOO0) {
        super(false, oooOOO0.params.DxDJysLV5r());
        C9166OooOO0 HISPj7KHQ7 = oooOOO0.params;
        this.params = HISPj7KHQ7;
        if (HISPj7KHQ7 != null) {
            int BsUTWEAMAI = HISPj7KHQ7.BsUTWEAMAI();
            byte[] Wja3o2vx62 = oooOOO0.publicKey;
            if (Wja3o2vx62 == null) {
                if (HISPj7KHQ7.eyd3OXAZgV() != null) {
                    this.oid = HISPj7KHQ7.eyd3OXAZgV().HISPj7KHQ7();
                } else {
                    this.oid = 0;
                }
                byte[] eyd3OXAZgV = oooOOO0.root;
                if (eyd3OXAZgV == null) {
                    this.root = new byte[BsUTWEAMAI];
                } else if (eyd3OXAZgV.length == BsUTWEAMAI) {
                    this.root = eyd3OXAZgV;
                } else {
                    throw new IllegalArgumentException("length of root must be equal to length of digest");
                }
                byte[] DxDJysLV5r = oooOOO0.publicSeed;
                if (DxDJysLV5r == null) {
                    this.publicSeed = new byte[BsUTWEAMAI];
                } else if (DxDJysLV5r.length == BsUTWEAMAI) {
                    this.publicSeed = DxDJysLV5r;
                } else {
                    throw new IllegalArgumentException("length of publicSeed must be equal to length of digest");
                }
            } else if (Wja3o2vx62.length == BsUTWEAMAI + BsUTWEAMAI) {
                this.oid = 0;
                this.root = C9591OooOO0o.OooOO0(0, BsUTWEAMAI, Wja3o2vx62);
                this.publicSeed = C9591OooOO0o.OooOO0(BsUTWEAMAI, BsUTWEAMAI, Wja3o2vx62);
            } else {
                int i = BsUTWEAMAI + 4;
                if (Wja3o2vx62.length == i + BsUTWEAMAI) {
                    this.oid = C4651Wja3o2vx62.OooO0Oo(0, Wja3o2vx62);
                    this.root = C9591OooOO0o.OooOO0(4, BsUTWEAMAI, Wja3o2vx62);
                    this.publicSeed = C9591OooOO0o.OooOO0(i, BsUTWEAMAI, Wja3o2vx62);
                    return;
                }
                throw new IllegalArgumentException("public key has wrong size");
            }
        } else {
            throw new NullPointerException("params == null");
        }
    }

    public final byte[] BsUTWEAMAI() {
        byte[] bArr;
        int BsUTWEAMAI = this.params.BsUTWEAMAI();
        int i = this.oid;
        int i2 = 0;
        if (i != 0) {
            bArr = new byte[(BsUTWEAMAI + 4 + BsUTWEAMAI)];
            C4651Wja3o2vx62.OooOoo0(i, 0, bArr);
            i2 = 4;
        } else {
            bArr = new byte[(BsUTWEAMAI + BsUTWEAMAI)];
        }
        C9591OooOO0o.OooO0o(bArr, i2, this.root);
        C9591OooOO0o.OooO0o(bArr, i2 + BsUTWEAMAI, this.publicSeed);
        return bArr;
    }

    public final byte[] DxDJysLV5r() {
        return C9591OooOO0o.OooO0Oo(this.root);
    }

    public final C9166OooOO0 Wja3o2vx62() {
        return this.params;
    }

    public final byte[] eyd3OXAZgV() {
        return C9591OooOO0o.OooO0Oo(this.publicSeed);
    }

    public final byte[] getEncoded() {
        return BsUTWEAMAI();
    }
}
