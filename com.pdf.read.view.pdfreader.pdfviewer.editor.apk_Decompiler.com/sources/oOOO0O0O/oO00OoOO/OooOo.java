package oOOO0O0O.oO00OOOo;

import com.ironsource.d9;
import java.util.Map;

public final class OooOo implements Map.Entry {
    public final Object o0000OO;
    public final Object o0000OO0;

    public OooOo(Object obj, Object obj2) {
        this.o0000OO0 = obj;
        this.o0000OO = obj2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            return this.o0000OO0.equals(entry.getKey()) && this.o0000OO.equals(entry.getValue());
        }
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
        throw new UnsupportedOperationException();
    }

    public final String toString() {
        return this.o0000OO0 + d9.i.f4696b + this.o0000OO;
    }
}
