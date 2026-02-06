package oOOO0O0O.oO0oO0O0;

import java.util.Collection;
import java.util.Iterator;
import kotlin.collections.builders.MapBuilder;
import oOOO0O0O.oO0oO0.OyIbF7L6XB;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oO0O0.OooO0O0  reason: case insensitive filesystem */
public final class C8227OooO0O0 extends OyIbF7L6XB {
    @NotNull
    private final MapBuilder<?, Object> backing;

    public C8227OooO0O0(MapBuilder mapBuilder) {
        C8255OooO0o0.OooOOO0(mapBuilder, "backing");
        this.backing = mapBuilder;
    }

    public final int HISPj7KHQ7() {
        return this.backing.size();
    }

    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final boolean addAll(Collection collection) {
        C8255OooO0o0.OooOOO0(collection, "elements");
        throw new UnsupportedOperationException();
    }

    public final void clear() {
        this.backing.clear();
    }

    public final boolean contains(Object obj) {
        return this.backing.containsValue(obj);
    }

    public final boolean isEmpty() {
        return this.backing.isEmpty();
    }

    public final Iterator iterator() {
        return this.backing.valuesIterator$kotlin_stdlib();
    }

    public final boolean remove(Object obj) {
        return this.backing.removeValue$kotlin_stdlib(obj);
    }

    public final boolean removeAll(Collection collection) {
        C8255OooO0o0.OooOOO0(collection, "elements");
        this.backing.checkIsMutable$kotlin_stdlib();
        return super.removeAll(collection);
    }

    public final boolean retainAll(Collection collection) {
        C8255OooO0o0.OooOOO0(collection, "elements");
        this.backing.checkIsMutable$kotlin_stdlib();
        return super.retainAll(collection);
    }
}
