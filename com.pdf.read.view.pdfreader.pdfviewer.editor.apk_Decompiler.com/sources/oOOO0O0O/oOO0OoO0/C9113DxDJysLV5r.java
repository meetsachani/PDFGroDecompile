package oOOO0O0O.oOO0oOO0;

import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;

/* renamed from: oOOO0O0O.oOO0oOO0.DxDJysLV5r  reason: case insensitive filesystem */
public final class C9113DxDJysLV5r extends C9114HISPj7KHQ7 {
    private final byte[] roundEncA;
    private final byte[] seed;

    public C9113DxDJysLV5r(C9117Wja3o2vx62 wja3o2vx62, byte[] bArr) {
        super(false, wja3o2vx62);
        byte[] OooOOo = C3607eyd3OXAZgV.OooOOo(0, 32, bArr);
        this.seed = OooOOo;
        this.roundEncA = C3607eyd3OXAZgV.OooOOo(OooOOo.length, bArr.length, bArr);
    }

    public final byte[] getEncoded() {
        byte[] bArr = new byte[HISPj7KHQ7().eyd3OXAZgV()];
        byte[] bArr2 = this.seed;
        System.arraycopy(bArr2, 0, bArr, 0, bArr2.length);
        byte[] bArr3 = this.roundEncA;
        System.arraycopy(bArr3, 0, bArr, this.seed.length, bArr3.length);
        return bArr;
    }
}
