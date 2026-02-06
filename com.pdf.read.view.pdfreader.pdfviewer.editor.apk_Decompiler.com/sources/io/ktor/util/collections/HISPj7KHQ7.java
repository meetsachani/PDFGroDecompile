package io.ktor.util.collections;

import com.google.firebase.messaging.Constants;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.o0Ooo.o0OOO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0o.C8269BsUTWEAMAI;
import org.jetbrains.annotations.NotNull;

public final class HISPj7KHQ7 implements Map, C8269BsUTWEAMAI {
    @NotNull
    private final ConcurrentHashMap<Object, Object> delegate = new ConcurrentHashMap<>(32);

    public final Object HISPj7KHQ7(Function0 function0, Object obj) {
        C8255OooO0o0.OooOOO0(function0, "block");
        return this.delegate.computeIfAbsent(obj, new o0OOO0o(new ConcurrentMap$computeIfAbsent$1(function0), 1));
    }

    public final void clear() {
        this.delegate.clear();
    }

    public final boolean containsKey(Object obj) {
        return this.delegate.containsKey(obj);
    }

    public final boolean containsValue(Object obj) {
        return this.delegate.containsValue(obj);
    }

    public final Set entrySet() {
        Set<Map.Entry<Object, Object>> entrySet = this.delegate.entrySet();
        C8255OooO0o0.OooOO0o(entrySet, "delegate.entries");
        return entrySet;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Map)) {
            return false;
        }
        return C8255OooO0o0.OooO0o(obj, this.delegate);
    }

    public final Object get(Object obj) {
        return this.delegate.get(obj);
    }

    public final int hashCode() {
        return this.delegate.hashCode();
    }

    public final boolean isEmpty() {
        return this.delegate.isEmpty();
    }

    public final Set keySet() {
        Set<Object> keySet = this.delegate.keySet();
        C8255OooO0o0.OooOO0o(keySet, "delegate.keys");
        return keySet;
    }

    public final Object put(Object obj, Object obj2) {
        return this.delegate.put(obj, obj2);
    }

    public final void putAll(Map map) {
        C8255OooO0o0.OooOOO0(map, Constants.MessagePayloadKeys.FROM);
        this.delegate.putAll(map);
    }

    public final Object remove(Object obj) {
        return this.delegate.remove(obj);
    }

    public final int size() {
        return this.delegate.size();
    }

    public final String toString() {
        return "ConcurrentMapJvm by " + this.delegate;
    }

    public final Collection values() {
        Collection<Object> values = this.delegate.values();
        C8255OooO0o0.OooOO0o(values, "delegate.values");
        return values;
    }

    public final boolean remove(Object obj, Object obj2) {
        return this.delegate.remove(obj, obj2);
    }
}
