package oOOO0O0O.oO0oooOo;

import java.util.Arrays;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oOOO00oO.OooO00o;

/* renamed from: oOOO0O0O.oO0oooOo.OoooO0O  reason: case insensitive filesystem */
public class C8857OoooO0O extends C8825OooOOO0 implements C8830OooOOoo {
    public static final C8876Wja3o2vx62 o0000OO = new C8876Wja3o2vx62(C8857OoooO0O.class, 8);
    public final byte[] o0000OO0;

    public C8857OoooO0O(String str) {
        this.o0000OO0 = OooO00o.eyd3OXAZgV(str);
    }

    public static C8857OoooO0O OooOO0O(Object obj) {
        if (obj == null || (obj instanceof C8857OoooO0O)) {
            return (C8857OoooO0O) obj;
        }
        if (obj instanceof C8877cWbN6pumKk) {
            C8825OooOOO0 BsUTWEAMAI = ((C8877cWbN6pumKk) obj).BsUTWEAMAI();
            if (BsUTWEAMAI instanceof C8857OoooO0O) {
                return (C8857OoooO0O) BsUTWEAMAI;
            }
        }
        if (obj instanceof byte[]) {
            try {
                return (C8857OoooO0O) o0000OO.OooO0Oo((byte[]) obj);
            } catch (Exception e) {
                throw new IllegalArgumentException("encoding error in getInstance: " + e.toString());
            }
        } else {
            throw new IllegalArgumentException("illegal object in getInstance: ".concat(obj.getClass().getName()));
        }
    }

    public final boolean OooO00o(C8825OooOOO0 oooOOO0) {
        if (!(oooOOO0 instanceof C8857OoooO0O)) {
            return false;
        }
        return Arrays.equals(this.o0000OO0, ((C8857OoooO0O) oooOOO0).o0000OO0);
    }

    public final void OooO0O0(C8823OooOO0o oooOO0o, boolean z) {
        oooOO0o.OooO00o(this.o0000OO0, 22, z);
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

    public String toString() {
        return OooO00o.HISPj7KHQ7(this.o0000OO0);
    }

    public C8857OoooO0O(byte[] bArr) {
        this.o0000OO0 = bArr;
    }
}
