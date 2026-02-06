package oOOO0O0O.ooooOOo0;

import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oOO0Oo0o.C9050DxDJysLV5r;

/* renamed from: oOOO0O0O.ooooOOo0.OooOO0  reason: case insensitive filesystem */
public final class C10042OooOO0 extends C10032HISPj7KHQ7 {
    private C10043OooOO0O cachedPublicKey;
    private final byte[] data;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C10042OooOO0(byte[] bArr) {
        super(true);
        if (bArr.length == 57) {
            byte[] bArr2 = new byte[57];
            this.data = bArr2;
            System.arraycopy(bArr, 0, bArr2, 0, 57);
            return;
        }
        throw new IllegalArgumentException("'buf' must have length 57");
    }

    public final C10043OooOO0O HISPj7KHQ7() {
        C10043OooOO0O oooOO0O;
        synchronized (this.data) {
            try {
                if (this.cachedPublicKey == null) {
                    byte[] bArr = new byte[57];
                    C9050DxDJysLV5r.HISPj7KHQ7(this.data, bArr);
                    this.cachedPublicKey = new C10043OooOO0O(bArr, 0);
                }
                oooOO0O = this.cachedPublicKey;
            } catch (Throwable th) {
                throw th;
            }
        }
        return oooOO0O;
    }

    public final byte[] getEncoded() {
        return C3607eyd3OXAZgV.OooO0o(this.data);
    }
}
