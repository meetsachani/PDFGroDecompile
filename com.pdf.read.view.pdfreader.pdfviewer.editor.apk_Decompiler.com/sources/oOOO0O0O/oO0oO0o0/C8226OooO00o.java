package oOOO0O0O.oO0oO0O0;

import java.util.Collection;
import java.util.Iterator;
import kotlin.collections.builders.MapBuilder;
import oOOO0O0O.oO0oO0.OooO0OO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oO0O0.OooO00o  reason: case insensitive filesystem */
public final class C8226OooO00o extends OooO0OO {
    @NotNull
    private final MapBuilder<Object, ?> backing;

    public C8226OooO00o(MapBuilder mapBuilder) {
        C8255OooO0o0.OooOOO0(mapBuilder, "backing");
        this.backing = mapBuilder;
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
        return this.backing.containsKey(obj);
    }

    public final int getSize() {
        return this.backing.size();
    }

    public final boolean isEmpty() {
        return this.backing.isEmpty();
    }

    public final Iterator iterator() {
        return this.backing.keysIterator$kotlin_stdlib();
    }

    public final boolean remove(Object obj) {
        return this.backing.removeKey$kotlin_stdlib(obj);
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
