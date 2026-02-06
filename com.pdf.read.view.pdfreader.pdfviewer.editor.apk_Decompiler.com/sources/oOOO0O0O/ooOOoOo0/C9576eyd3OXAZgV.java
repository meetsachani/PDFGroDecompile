package oOOO0O0O.oOOoOOO0;

import java.io.OutputStream;
import oOOO0O0O.oO00Ooo0.C7390Wja3o2vx62;

/* renamed from: oOOO0O0O.oOOoOOO0.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C9576eyd3OXAZgV extends C9574Wja3o2vx62 {
    public static final byte[] o0000OO = {102, 97, 108, 115, 101};
    public static final byte[] o0000OO0 = {116, 114, 117, 101};
    public static final C9576eyd3OXAZgV o0000OOO = new C9576eyd3OXAZgV(true);
    public static final C9576eyd3OXAZgV o0000OOo = new C9576eyd3OXAZgV(false);
    private final boolean value;

    public C9576eyd3OXAZgV(boolean z) {
        this.value = z;
    }

    public final Object OooO0O0(C9568OooOO0O oooOO0O) {
        ((C7390Wja3o2vx62) oooOO0O).OooOOO(this);
        return null;
    }

    public final boolean OooOOOo() {
        return this.value;
    }

    public final void OooOo0o(OutputStream outputStream) {
        if (this.value) {
            outputStream.write(o0000OO0);
        } else {
            outputStream.write(o0000OO);
        }
    }

    public final String toString() {
        return String.valueOf(this.value);
    }
}
