package oOOO0O0O.oOo00Oo0;

import com.ironsource.d9;
import java.util.Map;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;

public abstract class BsUTWEAMAI implements Map.Entry {
    public boolean equals(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            return C9591OooOO0o.OooO0oo(getKey(), entry.getKey()) && C9591OooOO0o.OooO0oo(getValue(), entry.getValue());
        }
    }

    public int hashCode() {
        Object key = getKey();
        Object value = getValue();
        int i = 0;
        int hashCode = key == null ? 0 : key.hashCode();
        if (value != null) {
            i = value.hashCode();
        }
        return hashCode ^ i;
    }

    public Object setValue(Object obj) {
        throw new UnsupportedOperationException();
    }

    public String toString() {
        return getKey() + d9.i.f4696b + getValue();
    }
}
