package oOOO0O0O.oOO0oOO0;

import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;

/* renamed from: oOOO0O0O.oOO0oOO0.cWbN6pumKk  reason: case insensitive filesystem */
public final class C9118cWbN6pumKk extends C9112BsUTWEAMAI {
    private final byte[] f;
    private final byte[] ginv;
    private final byte[] hash;
    private final byte[] pk;
    private final byte[] rho;

    public C9118cWbN6pumKk(C9115R7N8DF4OVS r7n8df4ovs, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        super(true, r7n8df4ovs);
        this.f = C3607eyd3OXAZgV.OooO0o(bArr);
        this.ginv = C3607eyd3OXAZgV.OooO0o(bArr2);
        this.pk = C3607eyd3OXAZgV.OooO0o(bArr3);
        this.rho = C3607eyd3OXAZgV.OooO0o(bArr4);
        this.hash = C3607eyd3OXAZgV.OooO0o(bArr5);
    }

    public final byte[] BsUTWEAMAI() {
        return C3607eyd3OXAZgV.OooO0o(this.pk);
    }

    public final byte[] DxDJysLV5r() {
        return C3607eyd3OXAZgV.OooO0o(this.hash);
    }

    public final byte[] R7N8DF4OVS() {
        return C3607eyd3OXAZgV.OooO0o(this.rho);
    }

    public final byte[] Wja3o2vx62() {
        return C3607eyd3OXAZgV.OooO0o(this.f);
    }

    public final byte[] eyd3OXAZgV() {
        return C3607eyd3OXAZgV.OooO0o(this.ginv);
    }

    public final byte[] getEncoded() {
        byte[] bArr = new byte[HISPj7KHQ7().Wja3o2vx62()];
        byte[] bArr2 = this.f;
        System.arraycopy(bArr2, 0, bArr, 0, bArr2.length);
        byte[] bArr3 = this.ginv;
        System.arraycopy(bArr3, 0, bArr, this.f.length, bArr3.length);
        byte[] bArr4 = this.pk;
        System.arraycopy(bArr4, 0, bArr, this.f.length + this.ginv.length, bArr4.length);
        byte[] bArr5 = this.rho;
        System.arraycopy(bArr5, 0, bArr, this.f.length + this.ginv.length + this.pk.length, bArr5.length);
        byte[] bArr6 = this.hash;
        System.arraycopy(bArr6, 0, bArr, this.f.length + this.ginv.length + this.pk.length + this.rho.length, bArr6.length);
        return bArr;
    }
}
