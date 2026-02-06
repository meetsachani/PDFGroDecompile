package io.ktor.util;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class LRUCache<K, V> extends LinkedHashMap<K, V> {
    @NotNull
    private final Function1<V, Unit> close;
    private final int maxSize;
    @NotNull
    private final Function1<K, V> supplier;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public LRUCache(@NotNull Function1<? super K, ? extends V> function1, @NotNull Function1<? super V, Unit> function12, int i) {
        super(10, 0.75f, true);
        C8255OooO0o0.OooOOO0(function1, "supplier");
        C8255OooO0o0.OooOOO0(function12, "close");
        this.supplier = function1;
        this.close = function12;
        this.maxSize = i;
    }

    public final /* bridge */ Set<Map.Entry<K, V>> entrySet() {
        return getEntries();
    }

    public V get(Object obj) {
        if (this.maxSize == 0) {
            return this.supplier.invoke(obj);
        }
        synchronized (this) {
            V v = super.get(obj);
            if (v != null) {
                return v;
            }
            V invoke = this.supplier.invoke(obj);
            put(obj, invoke);
            return invoke;
        }
    }

    public /* bridge */ Set<Map.Entry<Object, Object>> getEntries() {
        return super.entrySet();
    }

    public /* bridge */ Set<Object> getKeys() {
        return super.keySet();
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public /* bridge */ Collection<Object> getValues() {
        return super.values();
    }

    public final /* bridge */ Set<K> keySet() {
        return getKeys();
    }

    public boolean removeEldestEntry(@NotNull Map.Entry<? extends K, ? extends V> entry) {
        C8255OooO0o0.OooOOO0(entry, "eldest");
        boolean z = size() > this.maxSize;
        if (z) {
            this.close.invoke(entry.getValue());
        }
        return z;
    }

    public final /* bridge */ int size() {
        return getSize();
    }

    public final /* bridge */ Collection<V> values() {
        return getValues();
    }
}
