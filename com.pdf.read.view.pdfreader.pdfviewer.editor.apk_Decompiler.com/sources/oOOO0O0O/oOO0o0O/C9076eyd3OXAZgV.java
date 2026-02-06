package oOOO0O0O.oOO0o0o;

import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;

/* renamed from: oOOO0O0O.oOO0o0o.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C9076eyd3OXAZgV extends C9074HISPj7KHQ7 {
    public final byte[] o0000OO;
    public final byte[] o0000OOO;
    public final byte[] o0000OOo;
    public final byte[] o0000Oo;
    public final byte[] o0000Oo0;
    public final byte[] o0000OoO;
    private final byte[] t1;

    public C9076eyd3OXAZgV(C9075Wja3o2vx62 wja3o2vx62, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, byte[] bArr6, byte[] bArr7) {
        super(true, wja3o2vx62);
        this.o0000OO = C3607eyd3OXAZgV.OooO0o(bArr);
        this.o0000OOO = C3607eyd3OXAZgV.OooO0o(bArr2);
        this.o0000OOo = C3607eyd3OXAZgV.OooO0o(bArr3);
        this.o0000Oo0 = C3607eyd3OXAZgV.OooO0o(bArr4);
        this.o0000Oo = C3607eyd3OXAZgV.OooO0o(bArr5);
        this.o0000OoO = C3607eyd3OXAZgV.OooO0o(bArr6);
        this.t1 = C3607eyd3OXAZgV.OooO0o(bArr7);
    }

    public final byte[] Wja3o2vx62() {
        return this.t1;
    }

    public final byte[] getEncoded() {
        byte[][] bArr = {this.o0000OO, this.o0000OOO, this.o0000OOo, this.o0000Oo0, this.o0000Oo, this.o0000OoO};
        int i = 0;
        for (int i2 = 0; i2 != 6; i2++) {
            i += bArr[i2].length;
        }
        byte[] bArr2 = new byte[i];
        int i3 = 0;
        for (int i4 = 0; i4 != 6; i4++) {
            byte[] bArr3 = bArr[i4];
            System.arraycopy(bArr3, 0, bArr2, i3, bArr3.length);
            i3 += bArr[i4].length;
        }
        return bArr2;
    }
}
