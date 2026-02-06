package oOOO0O0O.oOO0oOO0;

import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;

/* renamed from: oOOO0O0O.oOO0oOO0.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C9119eyd3OXAZgV extends C9114HISPj7KHQ7 {
    private final byte[] enca;
    private final byte[] hash;
    private final byte[] pk;
    private final byte[] rho;

    public C9119eyd3OXAZgV(C9117Wja3o2vx62 wja3o2vx62, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        super(true, wja3o2vx62);
        this.enca = C3607eyd3OXAZgV.OooO0o(bArr);
        this.pk = C3607eyd3OXAZgV.OooO0o(bArr2);
        this.rho = C3607eyd3OXAZgV.OooO0o(bArr3);
        this.hash = C3607eyd3OXAZgV.OooO0o(bArr4);
    }

    public final byte[] BsUTWEAMAI() {
        return C3607eyd3OXAZgV.OooO0o(this.rho);
    }

    public final byte[] DxDJysLV5r() {
        return C3607eyd3OXAZgV.OooO0o(this.pk);
    }

    public final byte[] Wja3o2vx62() {
        return C3607eyd3OXAZgV.OooO0o(this.enca);
    }

    public final byte[] eyd3OXAZgV() {
        return C3607eyd3OXAZgV.OooO0o(this.hash);
    }

    public final byte[] getEncoded() {
        byte[] bArr = new byte[HISPj7KHQ7().Wja3o2vx62()];
        byte[] bArr2 = this.enca;
        System.arraycopy(bArr2, 0, bArr, 0, bArr2.length);
        byte[] bArr3 = this.pk;
        System.arraycopy(bArr3, 0, bArr, this.enca.length, bArr3.length);
        byte[] bArr4 = this.rho;
        System.arraycopy(bArr4, 0, bArr, this.enca.length + this.pk.length, bArr4.length);
        byte[] bArr5 = this.hash;
        System.arraycopy(bArr5, 0, bArr, this.enca.length + this.pk.length + this.rho.length, bArr5.length);
        return bArr;
    }
}
