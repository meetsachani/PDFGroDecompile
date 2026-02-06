package oOOO0O0O.oOO0oo00;

import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oOOO00oO.C9191DxDJysLV5r;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;

/* renamed from: oOOO0O0O.oOO0oo00.OooOo00  reason: case insensitive filesystem */
public final class C9177OooOo00 extends C9165OooO0oo implements C9191DxDJysLV5r {
    private final int oid;
    private final C9172OooOOOo params;
    private final byte[] publicSeed;
    private final byte[] root;

    public C9177OooOo00(C9175OooOOoo oooOOoo) {
        super(false, oooOOoo.params.BsUTWEAMAI());
        C9172OooOOOo HISPj7KHQ7 = oooOOoo.params;
        this.params = HISPj7KHQ7;
        if (HISPj7KHQ7 != null) {
            int cWbN6pumKk = HISPj7KHQ7.cWbN6pumKk();
            byte[] Wja3o2vx62 = oooOOoo.publicKey;
            if (Wja3o2vx62 == null) {
                if (HISPj7KHQ7.DxDJysLV5r() != null) {
                    this.oid = HISPj7KHQ7.DxDJysLV5r().HISPj7KHQ7();
                } else {
                    this.oid = 0;
                }
                byte[] eyd3OXAZgV = oooOOoo.root;
                if (eyd3OXAZgV == null) {
                    this.root = new byte[cWbN6pumKk];
                } else if (eyd3OXAZgV.length == cWbN6pumKk) {
                    this.root = eyd3OXAZgV;
                } else {
                    throw new IllegalArgumentException("length of root must be equal to length of digest");
                }
                byte[] DxDJysLV5r = oooOOoo.publicSeed;
                if (DxDJysLV5r == null) {
                    this.publicSeed = new byte[cWbN6pumKk];
                } else if (DxDJysLV5r.length == cWbN6pumKk) {
                    this.publicSeed = DxDJysLV5r;
                } else {
                    throw new IllegalArgumentException("length of publicSeed must be equal to length of digest");
                }
            } else if (Wja3o2vx62.length == cWbN6pumKk + cWbN6pumKk) {
                this.oid = 0;
                this.root = C9591OooOO0o.OooOO0(0, cWbN6pumKk, Wja3o2vx62);
                this.publicSeed = C9591OooOO0o.OooOO0(cWbN6pumKk, cWbN6pumKk, Wja3o2vx62);
            } else {
                int i = cWbN6pumKk + 4;
                if (Wja3o2vx62.length == i + cWbN6pumKk) {
                    this.oid = C4651Wja3o2vx62.OooO0Oo(0, Wja3o2vx62);
                    this.root = C9591OooOO0o.OooOO0(4, cWbN6pumKk, Wja3o2vx62);
                    this.publicSeed = C9591OooOO0o.OooOO0(i, cWbN6pumKk, Wja3o2vx62);
                    return;
                }
                throw new IllegalArgumentException("public key has wrong size");
            }
        } else {
            throw new NullPointerException("params == null");
        }
    }

    public final byte[] DxDJysLV5r() {
        return C9591OooOO0o.OooO0Oo(this.root);
    }

    public final C9172OooOOOo Wja3o2vx62() {
        return this.params;
    }

    public final byte[] eyd3OXAZgV() {
        return C9591OooOO0o.OooO0Oo(this.publicSeed);
    }

    public final byte[] getEncoded() {
        byte[] bArr;
        int cWbN6pumKk = this.params.cWbN6pumKk();
        int i = this.oid;
        int i2 = 0;
        if (i != 0) {
            bArr = new byte[(cWbN6pumKk + 4 + cWbN6pumKk)];
            C4651Wja3o2vx62.OooOoo0(i, 0, bArr);
            i2 = 4;
        } else {
            bArr = new byte[(cWbN6pumKk + cWbN6pumKk)];
        }
        C9591OooOO0o.OooO0o(bArr, i2, this.root);
        C9591OooOO0o.OooO0o(bArr, i2 + cWbN6pumKk, this.publicSeed);
        return bArr;
    }
}
