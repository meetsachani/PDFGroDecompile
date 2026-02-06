package oOOO0O0O.oO0ooO00;

import java.util.Map;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0o.C8271HISPj7KHQ7;

/* renamed from: oOOO0O0O.oO0ooO00.Oooo0oo  reason: case insensitive filesystem */
public final class C8682Oooo0oo implements Map.Entry, C8271HISPj7KHQ7 {
    private final Object key;
    private final Object value;

    public C8682Oooo0oo(Object obj, Object obj2) {
        this.key = obj;
        this.value = obj2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8682Oooo0oo)) {
            return false;
        }
        C8682Oooo0oo oooo0oo = (C8682Oooo0oo) obj;
        return C8255OooO0o0.OooO0o(this.key, oooo0oo.key) && C8255OooO0o0.OooO0o(this.value, oooo0oo.value);
    }

    public final Object getKey() {
        return this.key;
    }

    public final Object getValue() {
        return this.value;
    }

    public final int hashCode() {
        Object obj = this.key;
        int i = 0;
        int hashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.value;
        if (obj2 != null) {
            i = obj2.hashCode();
        }
        return hashCode + i;
    }

    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final String toString() {
        return "MapEntry(key=" + this.key + ", value=" + this.value + ')';
    }
}
