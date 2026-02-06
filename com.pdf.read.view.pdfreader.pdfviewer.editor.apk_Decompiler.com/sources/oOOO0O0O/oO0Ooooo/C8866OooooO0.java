package oOOO0O0O.oO0oooOo;

import java.util.Arrays;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oOOO00oO.OooO00o;
import oOOO0O0O.oOOO00oo.C9196BsUTWEAMAI;

/* renamed from: oOOO0O0O.oO0oooOo.OooooO0  reason: case insensitive filesystem */
public final class C8866OooooO0 extends C8825OooOOO0 implements C8830OooOOoo {
    public final byte[] o0000OO0;

    static {
        new C8876Wja3o2vx62(C8866OooooO0.class, 21);
    }

    public C8866OooooO0(byte[] bArr) {
        this.o0000OO0 = bArr;
    }

    public final boolean OooO00o(C8825OooOOO0 oooOOO0) {
        if (!(oooOOO0 instanceof C8866OooooO0)) {
            return false;
        }
        return Arrays.equals(this.o0000OO0, ((C8866OooooO0) oooOOO0).o0000OO0);
    }

    public final void OooO0O0(C8823OooOO0o oooOO0o, boolean z) {
        oooOO0o.OooO00o(this.o0000OO0, 12, z);
    }

    public final boolean OooO0OO() {
        return false;
    }

    public final int OooO0o0(boolean z) {
        return C8823OooOO0o.DxDJysLV5r(this.o0000OO0.length, z);
    }

    public final String R7N8DF4OVS() {
        int i = OooO00o.HISPj7KHQ7;
        byte[] bArr = this.o0000OO0;
        char[] cArr = new char[bArr.length];
        int Wja3o2vx62 = C9196BsUTWEAMAI.Wja3o2vx62(bArr, cArr);
        if (Wja3o2vx62 >= 0) {
            return new String(cArr, 0, Wja3o2vx62);
        }
        throw new IllegalArgumentException("Invalid UTF-8 input");
    }

    public final int hashCode() {
        return C3607eyd3OXAZgV.OooOoO(this.o0000OO0);
    }

    public final String toString() {
        return R7N8DF4OVS();
    }
}
