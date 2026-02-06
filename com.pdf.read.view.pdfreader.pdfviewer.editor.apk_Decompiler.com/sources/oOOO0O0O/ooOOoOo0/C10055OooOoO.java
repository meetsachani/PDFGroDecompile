package oOOO0O0O.ooooOOo0;

import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;

/* renamed from: oOOO0O0O.ooooOOo0.OooOoO  reason: case insensitive filesystem */
public final class C10055OooOoO extends C10032HISPj7KHQ7 {
    private final byte[] data;

    public C10055OooOoO(byte[] bArr, int i) {
        super(false);
        byte[] bArr2 = new byte[56];
        this.data = bArr2;
        System.arraycopy(bArr, i, bArr2, 0, 56);
    }

    public final void HISPj7KHQ7(int i, byte[] bArr) {
        System.arraycopy(this.data, 0, bArr, i, 56);
    }

    public final byte[] getEncoded() {
        return C3607eyd3OXAZgV.OooO0o(this.data);
    }
}
