package oOOO0O0O.o0o00oo0;

import com.ironsource.d9;
import java.util.Map;

public final class o0000OO implements Map.Entry, Comparable {
    private final Comparable<Object> key;
    final /* synthetic */ C6171o0000Oo0 this$0;
    private Object value;

    public o0000OO(C6171o0000Oo0 o0000oo0, Map.Entry<Comparable<Object>, Object> entry) {
        this(o0000oo0, entry.getKey(), entry.getValue());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        if (!equals(this.key, entry.getKey()) || !equals(this.value, entry.getValue())) {
            return false;
        }
        return true;
    }

    public Object getValue() {
        return this.value;
    }

    public int hashCode() {
        Comparable<Object> comparable = this.key;
        int i = 0;
        int hashCode = comparable == null ? 0 : comparable.hashCode();
        Object obj = this.value;
        if (obj != null) {
            i = obj.hashCode();
        }
        return hashCode ^ i;
    }

    public Object setValue(Object obj) {
        this.this$0.checkMutable();
        Object obj2 = this.value;
        this.value = obj;
        return obj2;
    }

    public String toString() {
        return this.key + d9.i.f4696b + this.value;
    }

    public o0000OO(C6171o0000Oo0 o0000oo0, Comparable<Object> comparable, Object obj) {
        this.this$0 = o0000oo0;
        this.key = comparable;
        this.value = obj;
    }

    public int compareTo(o0000OO o0000oo) {
        return getKey().compareTo(o0000oo.getKey());
    }

    public Comparable<Object> getKey() {
        return this.key;
    }

    private boolean equals(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }
}
