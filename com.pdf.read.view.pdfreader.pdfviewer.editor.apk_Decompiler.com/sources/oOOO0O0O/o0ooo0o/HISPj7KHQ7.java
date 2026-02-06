package oOOO0O0O.o0OOO0o;

import com.ironsource.dc;
import java.util.Map;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0o.C8271HISPj7KHQ7;

public class HISPj7KHQ7 implements Map.Entry, C8271HISPj7KHQ7 {
    private final Object key;
    private final Object value;

    public HISPj7KHQ7(Object obj, Object obj2) {
        this.key = obj;
        this.value = obj2;
    }

    public final boolean equals(Object obj) {
        Map.Entry entry = obj instanceof Map.Entry ? (Map.Entry) obj : null;
        return entry != null && C8255OooO0o0.OooO0o(entry.getKey(), this.key) && C8255OooO0o0.OooO0o(entry.getValue(), getValue());
    }

    public final Object getKey() {
        return this.key;
    }

    public Object getValue() {
        return this.value;
    }

    public final int hashCode() {
        Object obj = this.key;
        int i = 0;
        int hashCode = obj != null ? obj.hashCode() : 0;
        Object value2 = getValue();
        if (value2 != null) {
            i = value2.hashCode();
        }
        return hashCode ^ i;
    }

    public Object setValue(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.key);
        sb.append(dc.T);
        sb.append(getValue());
        return sb.toString();
    }
}
