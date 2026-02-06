package oOOO0O0O.ooooOOo0;

import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oOO0Oo0o.C9052Wja3o2vx62;

/* renamed from: oOOO0O0O.ooooOOo0.OooO0oo  reason: case insensitive filesystem */
public final class C10041OooO0oo extends C10032HISPj7KHQ7 {
    private C10033OooO cachedPublicKey;
    private final byte[] data;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C10041OooO0oo(byte[] bArr) {
        super(true);
        if (bArr.length == 32) {
            byte[] bArr2 = new byte[32];
            this.data = bArr2;
            System.arraycopy(bArr, 0, bArr2, 0, 32);
            return;
        }
        throw new IllegalArgumentException("'buf' must have length 32");
    }

    public final C10033OooO HISPj7KHQ7() {
        C10033OooO oooO;
        synchronized (this.data) {
            try {
                if (this.cachedPublicKey == null) {
                    byte[] bArr = new byte[32];
                    C9052Wja3o2vx62.HISPj7KHQ7(this.data, bArr);
                    this.cachedPublicKey = new C10033OooO(bArr, 0);
                }
                oooO = this.cachedPublicKey;
            } catch (Throwable th) {
                throw th;
            }
        }
        return oooO;
    }

    public final byte[] getEncoded() {
        return C3607eyd3OXAZgV.OooO0o(this.data);
    }
}
