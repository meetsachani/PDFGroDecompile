package oOOO0O0O.oO0oO0O0;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import kotlin.collections.builders.MapBuilder;
import oOOO0O0O.oO0oO0.OooO0OO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oO0O0.OyIbF7L6XB  reason: case insensitive filesystem */
public final class C8231OyIbF7L6XB extends OooO0OO {
    @NotNull
    private final MapBuilder<Object, Object> backing;

    public C8231OyIbF7L6XB(MapBuilder mapBuilder) {
        C8255OooO0o0.OooOOO0(mapBuilder, "backing");
        this.backing = mapBuilder;
    }

    public final boolean add(Object obj) {
        C8255OooO0o0.OooOOO0((Map.Entry) obj, "element");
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
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        C8255OooO0o0.OooOOO0(entry, "element");
        return this.backing.containsEntry$kotlin_stdlib(entry);
    }

    public final boolean containsAll(Collection collection) {
        C8255OooO0o0.OooOOO0(collection, "elements");
        return this.backing.containsAllEntries$kotlin_stdlib(collection);
    }

    public final int getSize() {
        return this.backing.size();
    }

    public final boolean isEmpty() {
        return this.backing.isEmpty();
    }

    public final Iterator iterator() {
        return this.backing.entriesIterator$kotlin_stdlib();
    }

    public final boolean remove(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        C8255OooO0o0.OooOOO0(entry, "element");
        return this.backing.removeEntry$kotlin_stdlib(entry);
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
