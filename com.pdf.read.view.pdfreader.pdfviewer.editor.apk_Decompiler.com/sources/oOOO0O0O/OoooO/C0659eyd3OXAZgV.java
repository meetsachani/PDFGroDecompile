package oOOO0O0O.OoooO;

import com.ironsource.d9;
import java.util.Map;

/* renamed from: oOOO0O0O.OoooO.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C0659eyd3OXAZgV implements Map.Entry {
    public final Object o0000OO;
    public final Object o0000OO0;
    public C0659eyd3OXAZgV o0000OOO;
    public C0659eyd3OXAZgV o0000OOo;

    public C0659eyd3OXAZgV(Object obj, Object obj2) {
        this.o0000OO0 = obj;
        this.o0000OO = obj2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0659eyd3OXAZgV)) {
            return false;
        }
        C0659eyd3OXAZgV eyd3oxazgv = (C0659eyd3OXAZgV) obj;
        return this.o0000OO0.equals(eyd3oxazgv.o0000OO0) && this.o0000OO.equals(eyd3oxazgv.o0000OO);
    }

    public final Object getKey() {
        return this.o0000OO0;
    }

    public final Object getValue() {
        return this.o0000OO;
    }

    public final int hashCode() {
        return this.o0000OO0.hashCode() ^ this.o0000OO.hashCode();
    }

    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException("An entry modification is not supported");
    }

    public final String toString() {
        return this.o0000OO0 + d9.i.f4696b + this.o0000OO;
    }
}
