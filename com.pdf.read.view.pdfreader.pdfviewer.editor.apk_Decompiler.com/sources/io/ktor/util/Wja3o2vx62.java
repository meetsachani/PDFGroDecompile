package io.ktor.util;

import com.google.firebase.messaging.Constants;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV;
import oOOO0O0O.oO0O0o0O.DxDJysLV5r;
import oOOO0O0O.oO0O0o0O.SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0o.C8269BsUTWEAMAI;
import org.jetbrains.annotations.NotNull;

public final class Wja3o2vx62 implements Map, C8269BsUTWEAMAI {
    @NotNull
    private final Map<DxDJysLV5r, Object> delegate = new LinkedHashMap();

    public final void clear() {
        this.delegate.clear();
    }

    public final boolean containsKey(Object obj) {
        if (!(obj instanceof String)) {
            return false;
        }
        String str = (String) obj;
        C8255OooO0o0.OooOOO0(str, "key");
        return this.delegate.containsKey(new DxDJysLV5r(str));
    }

    public final boolean containsValue(Object obj) {
        if (obj == null) {
            return false;
        }
        return this.delegate.containsValue(obj);
    }

    public final Set entrySet() {
        return new SJowARcXwM(this.delegate.entrySet(), CaseInsensitiveMap$entries$1.INSTANCE, CaseInsensitiveMap$entries$2.INSTANCE);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof Wja3o2vx62)) {
            return false;
        }
        return C8255OooO0o0.OooO0o(((Wja3o2vx62) obj).delegate, this.delegate);
    }

    public final Object get(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        String str = (String) obj;
        C8255OooO0o0.OooOOO0(str, "key");
        return this.delegate.get(eyd3OXAZgV.OyIbF7L6XB(str));
    }

    public final int hashCode() {
        return this.delegate.hashCode();
    }

    public final boolean isEmpty() {
        return this.delegate.isEmpty();
    }

    public final Set keySet() {
        return new SJowARcXwM(this.delegate.keySet(), CaseInsensitiveMap$keys$1.INSTANCE, CaseInsensitiveMap$keys$2.INSTANCE);
    }

    public final Object put(Object obj, Object obj2) {
        String str = (String) obj;
        C8255OooO0o0.OooOOO0(str, "key");
        C8255OooO0o0.OooOOO0(obj2, "value");
        return this.delegate.put(eyd3OXAZgV.OyIbF7L6XB(str), obj2);
    }

    public final void putAll(Map map) {
        C8255OooO0o0.OooOOO0(map, Constants.MessagePayloadKeys.FROM);
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            C8255OooO0o0.OooOOO0(str, "key");
            C8255OooO0o0.OooOOO0(value, "value");
            this.delegate.put(eyd3OXAZgV.OyIbF7L6XB(str), value);
        }
    }

    public final Object remove(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        String str = (String) obj;
        C8255OooO0o0.OooOOO0(str, "key");
        return this.delegate.remove(eyd3OXAZgV.OyIbF7L6XB(str));
    }

    public final int size() {
        return this.delegate.size();
    }

    public final Collection values() {
        return this.delegate.values();
    }
}
