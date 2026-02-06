package oOOO0O0O.oO0O0o0O;

import com.ironsource.dc;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.Map;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0o.C8270DxDJysLV5r;

public final class OooO00o implements Map.Entry, C8270DxDJysLV5r {
    private final Object key;
    private Object value;

    public OooO00o(Object obj, Object obj2) {
        this.key = obj;
        this.value = obj2;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return C8255OooO0o0.OooO0o(entry.getKey(), this.key) && C8255OooO0o0.OooO0o(entry.getValue(), this.value);
    }

    public final Object getKey() {
        return this.key;
    }

    public final Object getValue() {
        return this.value;
    }

    public final int hashCode() {
        Object obj = this.key;
        C8255OooO0o0.OooOO0(obj);
        int hashCode = obj.hashCode() + IronSourceError.ERROR_NON_EXISTENT_INSTANCE;
        Object obj2 = this.value;
        C8255OooO0o0.OooOO0(obj2);
        return obj2.hashCode() + hashCode;
    }

    public final Object setValue(Object obj) {
        this.value = obj;
        return obj;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.key);
        sb.append(dc.T);
        sb.append(this.value);
        return sb.toString();
    }
}
