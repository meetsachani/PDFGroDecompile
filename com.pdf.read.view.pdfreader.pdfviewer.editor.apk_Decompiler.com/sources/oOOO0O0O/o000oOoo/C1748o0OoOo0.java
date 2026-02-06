package oOOO0O0O.o000oOoo;

import com.ironsource.d9;
import java.util.Map;

/* renamed from: oOOO0O0O.o000oOoo.o0OoOo0  reason: case insensitive filesystem */
public final class C1748o0OoOo0 implements Map.Entry, Comparable {
    private final Comparable<Object> key;
    public final /* synthetic */ C1742o00Oo0 o0000OO0;
    private Object value;

    public C1748o0OoOo0(C1742o00Oo0 o00oo0, Comparable comparable, Object obj) {
        this.o0000OO0 = o00oo0;
        this.key = comparable;
        this.value = obj;
    }

    public final Comparable HISPj7KHQ7() {
        return this.key;
    }

    public final int compareTo(Object obj) {
        return this.key.compareTo(((C1748o0OoOo0) obj).key);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Comparable<Object> comparable = this.key;
        Object key2 = entry.getKey();
        if (comparable == null ? key2 == null : comparable.equals(key2)) {
            Object obj2 = this.value;
            Object value2 = entry.getValue();
            if (obj2 == null ? value2 == null : obj2.equals(value2)) {
                return true;
            }
        }
        return false;
    }

    public final Object getKey() {
        return this.key;
    }

    public final Object getValue() {
        return this.value;
    }

    public final int hashCode() {
        Comparable<Object> comparable = this.key;
        int i = 0;
        int hashCode = comparable == null ? 0 : comparable.hashCode();
        Object obj = this.value;
        if (obj != null) {
            i = obj.hashCode();
        }
        return hashCode ^ i;
    }

    public final Object setValue(Object obj) {
        this.o0000OO0.R7N8DF4OVS();
        Object obj2 = this.value;
        this.value = obj;
        return obj2;
    }

    public final String toString() {
        return this.key + d9.i.f4696b + this.value;
    }
}
