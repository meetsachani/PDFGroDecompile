package oOOO0O0O.oO0oooOo;

import java.util.Arrays;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;

/* renamed from: oOOO0O0O.oO0oooOo.OooO0oo  reason: case insensitive filesystem */
public final class C8820OooO0oo {
    private final byte[] contents;
    private final int key;

    public C8820OooO0oo(byte[] bArr) {
        this.key = C3607eyd3OXAZgV.OooOoO(bArr);
        this.contents = bArr;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C8820OooO0oo) {
            return Arrays.equals(this.contents, ((C8820OooO0oo) obj).contents);
        }
        return false;
    }

    public final int hashCode() {
        return this.key;
    }
}
