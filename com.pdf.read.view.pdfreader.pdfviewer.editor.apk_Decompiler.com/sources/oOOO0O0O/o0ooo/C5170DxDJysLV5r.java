package oOOO0O0O.o0Ooo;

import com.ironsource.d9;
import java.util.Map;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;

/* renamed from: oOOO0O0O.o0Ooo.DxDJysLV5r  reason: case insensitive filesystem */
public abstract class C5170DxDJysLV5r implements Map.Entry {
    public boolean equals(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return C4651Wja3o2vx62.OooOo00(getKey(), entry.getKey()) && C4651Wja3o2vx62.OooOo00(getValue(), entry.getValue());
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
