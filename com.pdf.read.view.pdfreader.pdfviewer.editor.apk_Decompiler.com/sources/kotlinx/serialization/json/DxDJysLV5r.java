package kotlinx.serialization.json;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Function;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0o.C8271HISPj7KHQ7;
import oOOO0O0O.oO0oo0o0.C8599DxDJysLV5r;
import oOOO0O0O.oO0ooO0.C8633OooOO0o;
import org.jetbrains.annotations.NotNull;

@C8599DxDJysLV5r(with = C8633OooOO0o.class)
public final class DxDJysLV5r extends Wja3o2vx62 implements Map<String, Wja3o2vx62>, C8271HISPj7KHQ7 {
    @NotNull
    public static final JsonObject$Companion Companion = new Object();
    @NotNull
    private final Map<String, Wja3o2vx62> content;

    public DxDJysLV5r(Map map) {
        C8255OooO0o0.OooOOO0(map, "content");
        this.content = map;
    }

    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final /* bridge */ /* synthetic */ Object compute(Object obj, BiFunction biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final /* bridge */ /* synthetic */ Object computeIfAbsent(Object obj, Function function) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final /* bridge */ /* synthetic */ Object computeIfPresent(Object obj, BiFunction biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final boolean containsKey(Object obj) {
        if (!(obj instanceof String)) {
            return false;
        }
        String str = (String) obj;
        C8255OooO0o0.OooOOO0(str, "key");
        return this.content.containsKey(str);
    }

    public final boolean containsValue(Object obj) {
        if (!(obj instanceof Wja3o2vx62)) {
            return false;
        }
        Wja3o2vx62 wja3o2vx62 = (Wja3o2vx62) obj;
        C8255OooO0o0.OooOOO0(wja3o2vx62, "value");
        return this.content.containsValue(wja3o2vx62);
    }

    public final Set entrySet() {
        return this.content.entrySet();
    }

    public final boolean equals(Object obj) {
        return C8255OooO0o0.OooO0o(this.content, obj);
    }

    public final Object get(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        String str = (String) obj;
        C8255OooO0o0.OooOOO0(str, "key");
        return this.content.get(str);
    }

    public final int hashCode() {
        return this.content.hashCode();
    }

    public final boolean isEmpty() {
        return this.content.isEmpty();
    }

    public final Set keySet() {
        return this.content.keySet();
    }

    public final /* bridge */ /* synthetic */ Object merge(Object obj, Object obj2, BiFunction biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final void putAll(Map map) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final /* bridge */ /* synthetic */ Object putIfAbsent(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final Object remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final /* bridge */ /* synthetic */ Object replace(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final void replaceAll(BiFunction biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final int size() {
        return this.content.size();
    }

    public final String toString() {
        return OooOO0.o0000O0O(this.content.entrySet(), ",", "{", "}", JsonObject$toString$1.INSTANCE, 24);
    }

    public final Collection values() {
        return this.content.values();
    }

    public final boolean remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final /* bridge */ /* synthetic */ boolean replace(Object obj, Object obj2, Object obj3) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
