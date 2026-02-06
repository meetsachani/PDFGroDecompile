package oOOO0O0O.oO0oooOo;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oOOO00oO.OooO00o;
import oOOO0O0O.oOOO00oo.C9200eyd3OXAZgV;

/* renamed from: oOOO0O0O.oO0oooOo.OooOO0  reason: case insensitive filesystem */
public abstract class C8821OooOO0 extends C8825OooOOO0 implements C8822OooOO0O {
    public static final C8876Wja3o2vx62 o0000OO = new C8876Wja3o2vx62(C8821OooOO0.class, 14);
    public static final byte[] o0000OOO = new byte[0];
    public final byte[] o0000OO0;

    public C8821OooOO0(byte[] bArr) {
        if (bArr != null) {
            this.o0000OO0 = bArr;
            return;
        }
        throw new NullPointerException("'string' cannot be null");
    }

    public static C8821OooOO0 OooOO0O(Object obj) {
        if (obj == null || (obj instanceof C8821OooOO0)) {
            return (C8821OooOO0) obj;
        }
        if (obj instanceof C8877cWbN6pumKk) {
            C8825OooOOO0 BsUTWEAMAI = ((C8877cWbN6pumKk) obj).BsUTWEAMAI();
            if (BsUTWEAMAI instanceof C8821OooOO0) {
                return (C8821OooOO0) BsUTWEAMAI;
            }
        } else if (obj instanceof byte[]) {
            try {
                return (C8821OooOO0) o0000OO.OooO0Oo((byte[]) obj);
            } catch (IOException e) {
                throw new IllegalArgumentException(C2371HISPj7KHQ7.SJowARcXwM(e, new StringBuilder("failed to construct OCTET STRING from byte[]: ")));
            }
        }
        throw new IllegalArgumentException("illegal object in getInstance: ".concat(obj.getClass().getName()));
    }

    public static C8821OooOO0 OooOO0o(C8833OooOo00 oooOo00, boolean z) {
        return (C8821OooOO0) o0000OO.OooO0oo(oooOo00, z);
    }

    public final C8825OooOOO0 DxDJysLV5r() {
        return this;
    }

    public final InputStream HISPj7KHQ7() {
        return new ByteArrayInputStream(this.o0000OO0);
    }

    public C8825OooOOO0 OooO() {
        return new C8821OooOO0(this.o0000OO0);
    }

    public final boolean OooO00o(C8825OooOOO0 oooOOO0) {
        if (!(oooOOO0 instanceof C8821OooOO0)) {
            return false;
        }
        return Arrays.equals(this.o0000OO0, ((C8821OooOO0) oooOOO0).o0000OO0);
    }

    public C8825OooOOO0 OooOO0() {
        return new C8821OooOO0(this.o0000OO0);
    }

    public final int hashCode() {
        return C3607eyd3OXAZgV.OooOoO(this.o0000OO0);
    }

    public final String toString() {
        int i = C9200eyd3OXAZgV.HISPj7KHQ7;
        byte[] bArr = this.o0000OO0;
        return "#".concat(OooO00o.HISPj7KHQ7(C9200eyd3OXAZgV.DxDJysLV5r(0, bArr.length, bArr)));
    }
}
