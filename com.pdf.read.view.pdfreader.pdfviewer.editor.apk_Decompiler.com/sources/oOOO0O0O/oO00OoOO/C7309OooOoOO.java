package oOOO0O0O.oO00OOOo;

import com.ironsource.d9;
import com.ping.comed.cache.RemovalCause;
import java.util.Map;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;

/* renamed from: oOOO0O0O.oO00OOOo.OooOoOO  reason: case insensitive filesystem */
public final class C7309OooOoOO implements Map.Entry {
    private static final long serialVersionUID = 0;
    private final RemovalCause cause;
    private final Object key;
    private final Object value;

    public C7309OooOoOO(Object obj, Object obj2, RemovalCause removalCause) {
        this.key = obj;
        this.value = obj2;
        removalCause.getClass();
        this.cause = removalCause;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            return C9591OooOO0o.OooO0oo(this.key, entry.getKey()) && C9591OooOO0o.OooO0oo(this.value, entry.getValue());
        }
    }

    public final Object getKey() {
        return this.key;
    }

    public final Object getValue() {
        return this.value;
    }

    public final int hashCode() {
        Object obj = this.key;
        Object obj2 = this.value;
        int i = 0;
        int hashCode = obj == null ? 0 : obj.hashCode();
        if (obj2 != null) {
            i = obj2.hashCode();
        }
        return hashCode ^ i;
    }

    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final String toString() {
        return this.key + d9.i.f4696b + this.value;
    }
}
