package oOOO0O0O.ooooO0O0;

import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;

public final class DxDJysLV5r extends C10024Wja3o2vx62 {
    private byte[] h0;
    private byte[] h1;
    private byte[] sigma;

    public DxDJysLV5r(C10025eyd3OXAZgV eyd3oxazgv, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        super(true, eyd3oxazgv);
        this.h0 = C3607eyd3OXAZgV.OooO0o(bArr);
        this.h1 = C3607eyd3OXAZgV.OooO0o(bArr2);
        this.sigma = C3607eyd3OXAZgV.OooO0o(bArr3);
    }

    public final byte[] getEncoded() {
        return C3607eyd3OXAZgV.OooOOO0(C3607eyd3OXAZgV.OooOOO0(this.h0, this.h1), this.sigma);
    }
}
