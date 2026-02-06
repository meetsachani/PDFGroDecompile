package oOOO0O0O.oOO0oo00;

import oOOO0O0O.oOOoOoOO.C9591OooOO0o;

/* renamed from: oOOO0O0O.oOO0oo00.OooO0o0  reason: case insensitive filesystem */
public final class C9163OooO0o0 {
    private final byte[][] publicKey;

    public C9163OooO0o0(C9161OooO0Oo oooO0Oo, byte[][] bArr) {
        if (oooO0Oo != null) {
            int i = 0;
            int i2 = 0;
            while (i2 < bArr.length) {
                if (bArr[i2] != null) {
                    i2++;
                } else {
                    throw new NullPointerException("publicKey byte array == null");
                }
            }
            if (bArr.length == oooO0Oo.HISPj7KHQ7()) {
                while (i < bArr.length) {
                    if (bArr[i].length == oooO0Oo.eyd3OXAZgV()) {
                        i++;
                    } else {
                        throw new IllegalArgumentException("wrong publicKey format");
                    }
                }
                this.publicKey = C9591OooOO0o.OooO0o0(bArr);
                return;
            }
            throw new IllegalArgumentException("wrong publicKey size");
        }
        throw new NullPointerException("params == null");
    }

    public final byte[][] HISPj7KHQ7() {
        return C9591OooOO0o.OooO0o0(this.publicKey);
    }
}
