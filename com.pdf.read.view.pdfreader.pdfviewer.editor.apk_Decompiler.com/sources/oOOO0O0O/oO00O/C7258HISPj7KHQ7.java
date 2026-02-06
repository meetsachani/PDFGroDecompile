package oOOO0O0O.oO00O;

import java.util.Map;
import oOOO0O0O.oO0oOO0O.C8258OooOO0;

/* renamed from: oOOO0O0O.oO00O.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C7258HISPj7KHQ7 implements Map.Entry {
    private int index;
    public final /* synthetic */ C7275eyd3OXAZgV o0000OO0;

    public C7258HISPj7KHQ7(C7275eyd3OXAZgV eyd3oxazgv, int i) {
        this.o0000OO0 = eyd3oxazgv;
        this.index = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return C8258OooOO0.OooOOOo(getKey(), entry.getKey()) && C8258OooOO0.OooOOOo(getValue(), entry.getValue());
    }

    public final Object getKey() {
        return this.o0000OO0.R7N8DF4OVS(this.index);
    }

    public final Object getValue() {
        return this.o0000OO0.cWbN6pumKk(this.index);
    }

    public final int hashCode() {
        return getKey().hashCode() ^ getValue().hashCode();
    }

    public final Object setValue(Object obj) {
        return this.o0000OO0.OyIbF7L6XB(this.index, obj);
    }
}
