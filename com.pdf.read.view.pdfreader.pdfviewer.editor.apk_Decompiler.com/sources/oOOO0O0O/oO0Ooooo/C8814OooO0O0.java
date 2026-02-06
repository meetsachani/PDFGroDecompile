package oOOO0O0O.oO0oooOo;

import java.util.Arrays;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oOOO00oO.OooO00o;

/* renamed from: oOOO0O0O.oO0oooOo.OooO0O0  reason: case insensitive filesystem */
public abstract class C8814OooO0O0 extends C8825OooOOO0 implements C8830OooOOoo {
    public final byte[] o0000OO0;

    static {
        new C8876Wja3o2vx62(C8814OooO0O0.class, 7);
    }

    public C8814OooO0O0(byte[] bArr) {
        if (bArr != null) {
            this.o0000OO0 = bArr;
            return;
        }
        throw new NullPointerException("'contents' cannot be null");
    }

    public final boolean OooO00o(C8825OooOOO0 oooOOO0) {
        if (!(oooOOO0 instanceof C8814OooO0O0)) {
            return false;
        }
        return Arrays.equals(this.o0000OO0, ((C8814OooO0O0) oooOOO0).o0000OO0);
    }

    public final void OooO0O0(C8823OooOO0o oooOO0o, boolean z) {
        oooOO0o.OooO00o(this.o0000OO0, 25, z);
    }

    public final boolean OooO0OO() {
        return false;
    }

    public final int OooO0o0(boolean z) {
        return C8823OooOO0o.DxDJysLV5r(this.o0000OO0.length, z);
    }

    public final String R7N8DF4OVS() {
        return OooO00o.HISPj7KHQ7(this.o0000OO0);
    }

    public final int hashCode() {
        return C3607eyd3OXAZgV.OooOoO(this.o0000OO0);
    }
}
