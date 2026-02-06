package oOOO0O0O.oOOOoO;

import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.ooooOOo0.C10032HISPj7KHQ7;

/* renamed from: oOOO0O0O.oOOOoO.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C9551HISPj7KHQ7 extends C10032HISPj7KHQ7 {
    private byte[] privateKey;
    private int securityCategory;

    public C9551HISPj7KHQ7(int i, byte[] bArr) {
        super(true);
        int i2;
        int length = bArr.length;
        if (i == 5) {
            i2 = 5224;
        } else if (i == 6) {
            i2 = 12392;
        } else {
            throw new IllegalArgumentException(C2371HISPj7KHQ7.cWbN6pumKk(i, "unknown security category: "));
        }
        if (length == i2) {
            this.securityCategory = i;
            this.privateKey = C3607eyd3OXAZgV.OooO0o(bArr);
            return;
        }
        throw new IllegalArgumentException("invalid key size for security category");
    }

    public final byte[] HISPj7KHQ7() {
        return C3607eyd3OXAZgV.OooO0o(this.privateKey);
    }

    public final int Wja3o2vx62() {
        return this.securityCategory;
    }
}
