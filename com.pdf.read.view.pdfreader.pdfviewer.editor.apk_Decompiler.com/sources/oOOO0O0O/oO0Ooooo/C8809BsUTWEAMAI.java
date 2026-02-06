package oOOO0O0O.oO0oooOo;

import java.io.IOException;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.oO0oooOo.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C8809BsUTWEAMAI extends C8825OooOOO0 {
    private static final byte FALSE_VALUE = 0;
    private static final byte TRUE_VALUE = -1;
    public static final C8809BsUTWEAMAI o0000OO = new C8809BsUTWEAMAI((byte) 0);
    public static final C8876Wja3o2vx62 o0000OO0 = new C8876Wja3o2vx62(C8809BsUTWEAMAI.class, 2);
    public static final C8809BsUTWEAMAI o0000OOO = new C8809BsUTWEAMAI((byte) -1);
    private final byte value;

    public C8809BsUTWEAMAI(byte b2) {
        this.value = b2;
    }

    public static C8809BsUTWEAMAI OooOO0O(byte[] bArr) {
        if (bArr.length == 1) {
            byte b2 = bArr[0];
            return b2 != -1 ? b2 != 0 ? new C8809BsUTWEAMAI(b2) : o0000OO : o0000OOO;
        }
        throw new IllegalArgumentException("BOOLEAN value should have 1 byte in it");
    }

    public static C8809BsUTWEAMAI OooOO0o(C8877cWbN6pumKk cwbn6pumkk) {
        if (cwbn6pumkk == null || (cwbn6pumkk instanceof C8809BsUTWEAMAI)) {
            return (C8809BsUTWEAMAI) cwbn6pumkk;
        }
        if (cwbn6pumkk instanceof byte[]) {
            try {
                return (C8809BsUTWEAMAI) o0000OO0.OooO0Oo((byte[]) cwbn6pumkk);
            } catch (IOException e) {
                throw new IllegalArgumentException(C2371HISPj7KHQ7.SJowARcXwM(e, new StringBuilder("failed to construct boolean from byte[]: ")));
            }
        } else {
            throw new IllegalArgumentException("illegal object in getInstance: ".concat(cwbn6pumkk.getClass().getName()));
        }
    }

    public final C8825OooOOO0 OooO() {
        return OooOOO0() ? o0000OOO : o0000OO;
    }

    public final boolean OooO00o(C8825OooOOO0 oooOOO0) {
        return (oooOOO0 instanceof C8809BsUTWEAMAI) && OooOOO0() == ((C8809BsUTWEAMAI) oooOOO0).OooOOO0();
    }

    public final void OooO0O0(C8823OooOO0o oooOO0o, boolean z) {
        byte b2 = this.value;
        oooOO0o.OooO0Oo(1, z);
        oooOO0o.SJowARcXwM(1);
        oooOO0o.R7N8DF4OVS(b2);
    }

    public final boolean OooO0OO() {
        return false;
    }

    public final int OooO0o0(boolean z) {
        return C8823OooOO0o.DxDJysLV5r(1, z);
    }

    public final boolean OooOOO0() {
        return this.value != 0;
    }

    public final int hashCode() {
        return OooOOO0() ? 1 : 0;
    }

    public final String toString() {
        return OooOOO0() ? "TRUE" : "FALSE";
    }
}
