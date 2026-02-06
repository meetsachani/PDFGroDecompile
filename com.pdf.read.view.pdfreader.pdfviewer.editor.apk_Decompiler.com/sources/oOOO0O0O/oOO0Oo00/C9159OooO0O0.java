package oOOO0O0O.oOO0oo00;

import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;

/* renamed from: oOOO0O0O.oOO0oo00.OooO0O0  reason: case insensitive filesystem */
public final class C9159OooO0O0 {
    private final C9179R7N8DF4OVS khf;
    private final C9161OooO0Oo params;
    private byte[] publicSeed;
    private byte[] secretKeySeed;

    public C9159OooO0O0(C9161OooO0Oo oooO0Oo) {
        if (oooO0Oo != null) {
            this.params = oooO0Oo;
            int eyd3OXAZgV = oooO0Oo.eyd3OXAZgV();
            this.khf = new C9179R7N8DF4OVS(eyd3OXAZgV, oooO0Oo.Wja3o2vx62());
            this.secretKeySeed = new byte[eyd3OXAZgV];
            this.publicSeed = new byte[eyd3OXAZgV];
            return;
        }
        throw new NullPointerException("params == null");
    }

    public final byte[] BsUTWEAMAI() {
        return C3607eyd3OXAZgV.OooO0o(this.publicSeed);
    }

    public final C9163OooO0o0 DxDJysLV5r(C9158OooO00o oooO00o) {
        byte[][] bArr = new byte[this.params.HISPj7KHQ7()][];
        int i = 0;
        while (i < this.params.HISPj7KHQ7()) {
            C9178OyIbF7L6XB oyIbF7L6XB = (C9178OyIbF7L6XB) ((C9178OyIbF7L6XB) new C9178OyIbF7L6XB().cWbN6pumKk(oooO00o.Wja3o2vx62())).SJowARcXwM(oooO00o.eyd3OXAZgV());
            oyIbF7L6XB.OooO0o0(oooO00o.cWbN6pumKk());
            oyIbF7L6XB.OooO0OO(i);
            oyIbF7L6XB.OooO0Oo(oooO00o.R7N8DF4OVS());
            C9158OooO00o oooO00o2 = new C9158OooO00o((C9178OyIbF7L6XB) oyIbF7L6XB.R7N8DF4OVS(oooO00o.HISPj7KHQ7()));
            if (i < 0 || i >= this.params.HISPj7KHQ7()) {
                throw new IllegalArgumentException("index out of bounds");
            }
            bArr[i] = HISPj7KHQ7(this.khf.eyd3OXAZgV(this.secretKeySeed, C9591OooOO0o.Oooo0o0(32, (long) i)), this.params.DxDJysLV5r() - 1, oooO00o2);
            i++;
            oooO00o = oooO00o2;
        }
        return new C9163OooO0o0(this.params, bArr);
    }

    public final byte[] HISPj7KHQ7(byte[] bArr, int i, C9158OooO00o oooO00o) {
        int eyd3OXAZgV = this.params.eyd3OXAZgV();
        if (bArr.length == eyd3OXAZgV) {
            oooO00o.DxDJysLV5r();
            if (i > this.params.DxDJysLV5r() - 1) {
                throw new IllegalArgumentException("max chain length must not be greater than w");
            } else if (i == 0) {
                return bArr;
            } else {
                byte[] HISPj7KHQ7 = HISPj7KHQ7(bArr, i - 1, oooO00o);
                C9178OyIbF7L6XB oyIbF7L6XB = (C9178OyIbF7L6XB) ((C9178OyIbF7L6XB) new C9178OyIbF7L6XB().cWbN6pumKk(oooO00o.Wja3o2vx62())).SJowARcXwM(oooO00o.eyd3OXAZgV());
                oyIbF7L6XB.OooO0o0(oooO00o.cWbN6pumKk());
                oyIbF7L6XB.OooO0OO(oooO00o.BsUTWEAMAI());
                oyIbF7L6XB.OooO0Oo(i - 1);
                C9158OooO00o oooO00o2 = new C9158OooO00o((C9178OyIbF7L6XB) oyIbF7L6XB.R7N8DF4OVS(0));
                byte[] eyd3OXAZgV2 = this.khf.eyd3OXAZgV(this.publicSeed, oooO00o2.DxDJysLV5r());
                C9178OyIbF7L6XB oyIbF7L6XB2 = (C9178OyIbF7L6XB) ((C9178OyIbF7L6XB) new C9178OyIbF7L6XB().cWbN6pumKk(oooO00o2.Wja3o2vx62())).SJowARcXwM(oooO00o2.eyd3OXAZgV());
                oyIbF7L6XB2.OooO0o0(oooO00o2.cWbN6pumKk());
                oyIbF7L6XB2.OooO0OO(oooO00o2.BsUTWEAMAI());
                oyIbF7L6XB2.OooO0Oo(oooO00o2.R7N8DF4OVS());
                byte[] eyd3OXAZgV3 = this.khf.eyd3OXAZgV(this.publicSeed, new C9158OooO00o((C9178OyIbF7L6XB) oyIbF7L6XB2.R7N8DF4OVS(1)).DxDJysLV5r());
                byte[] bArr2 = new byte[eyd3OXAZgV];
                for (int i2 = 0; i2 < eyd3OXAZgV; i2++) {
                    bArr2[i2] = (byte) (HISPj7KHQ7[i2] ^ eyd3OXAZgV3[i2]);
                }
                return this.khf.HISPj7KHQ7(eyd3OXAZgV2, bArr2);
            }
        } else {
            throw new IllegalArgumentException(OooOOO0.SJowARcXwM("startHash needs to be ", eyd3OXAZgV, "bytes"));
        }
    }

    public final byte[] R7N8DF4OVS(byte[] bArr, C9158OooO00o oooO00o) {
        C9178OyIbF7L6XB oyIbF7L6XB = (C9178OyIbF7L6XB) ((C9178OyIbF7L6XB) new C9178OyIbF7L6XB().cWbN6pumKk(oooO00o.Wja3o2vx62())).SJowARcXwM(oooO00o.eyd3OXAZgV());
        oyIbF7L6XB.OooO0o0(oooO00o.cWbN6pumKk());
        return this.khf.eyd3OXAZgV(bArr, new C9158OooO00o(oyIbF7L6XB).DxDJysLV5r());
    }

    public final C9179R7N8DF4OVS Wja3o2vx62() {
        return this.khf;
    }

    public final void cWbN6pumKk(byte[] bArr, byte[] bArr2) {
        if (bArr.length != this.params.eyd3OXAZgV()) {
            throw new IllegalArgumentException("size of secretKeySeed needs to be equal to size of digest");
        } else if (bArr2 == null) {
            throw new NullPointerException("publicSeed == null");
        } else if (bArr2.length == this.params.eyd3OXAZgV()) {
            this.secretKeySeed = bArr;
            this.publicSeed = bArr2;
        } else {
            throw new IllegalArgumentException("size of publicSeed needs to be equal to size of digest");
        }
    }

    public final C9161OooO0Oo eyd3OXAZgV() {
        return this.params;
    }
}
