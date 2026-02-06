package oOOO0O0O.oOO0o0o0;

import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;

public final class R7N8DF4OVS extends DxDJysLV5r {
    private final byte[] privateKey;

    public R7N8DF4OVS(BsUTWEAMAI bsUTWEAMAI, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        super(true, bsUTWEAMAI);
        byte[] bArr6 = new byte[(bArr.length + bArr2.length + bArr3.length + bArr4.length + bArr5.length)];
        this.privateKey = bArr6;
        System.arraycopy(bArr, 0, bArr6, 0, bArr.length);
        int length = bArr.length;
        System.arraycopy(bArr2, 0, bArr6, length, bArr2.length);
        int length2 = length + bArr2.length;
        System.arraycopy(bArr3, 0, bArr6, length2, bArr3.length);
        int length3 = length2 + bArr3.length;
        System.arraycopy(bArr4, 0, bArr6, length3, bArr4.length);
        System.arraycopy(bArr5, 0, bArr6, length3 + bArr4.length, bArr5.length);
    }

    public final byte[] BsUTWEAMAI() {
        return C3607eyd3OXAZgV.OooOOo(40, (HISPj7KHQ7().eyd3OXAZgV() * 2) + 40, this.privateKey);
    }

    public final byte[] DxDJysLV5r() {
        return C3607eyd3OXAZgV.OooOOo(0, 32, this.privateKey);
    }

    public final byte[] R7N8DF4OVS() {
        byte[] bArr = this.privateKey;
        return C3607eyd3OXAZgV.OooOOo(bArr.length - 32, bArr.length, bArr);
    }

    public final byte[] Wja3o2vx62() {
        return C3607eyd3OXAZgV.OooOOo((HISPj7KHQ7().eyd3OXAZgV() * 2) + 40, this.privateKey.length - 32, this.privateKey);
    }

    public final byte[] cWbN6pumKk() {
        eyd3OXAZgV HISPj7KHQ7 = HISPj7KHQ7().HISPj7KHQ7();
        byte[] bArr = new byte[HISPj7KHQ7.Wja3o2vx62()];
        HISPj7KHQ7.HISPj7KHQ7(this.privateKey);
        return bArr;
    }

    public final byte[] eyd3OXAZgV() {
        return C3607eyd3OXAZgV.OooOOo(32, 40, this.privateKey);
    }

    public final byte[] getEncoded() {
        return C3607eyd3OXAZgV.OooO0o(this.privateKey);
    }
}
