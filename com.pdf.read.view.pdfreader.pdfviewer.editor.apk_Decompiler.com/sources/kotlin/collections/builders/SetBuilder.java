package kotlin.collections.builders;

import java.io.NotSerializableException;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import oOOO0O0O.oO0oO0.OooO0OO;
import oOOO0O0O.oO0oO0O0.C8230OooO0o0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class SetBuilder<E> extends OooO0OO implements Set<E>, Serializable {
    @NotNull
    private static final C8230OooO0o0 Companion = new Object();
    @NotNull
    private static final SetBuilder Empty = new SetBuilder(MapBuilder.Empty);
    @NotNull
    private final MapBuilder<E, ?> backing;

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.oO0oO0O0.OooO0o0, java.lang.Object] */
    static {
        MapBuilder.Companion.getClass();
    }

    public SetBuilder(@NotNull MapBuilder<E, ?> mapBuilder) {
        C8255OooO0o0.OooOOO0(mapBuilder, "backing");
        this.backing = mapBuilder;
    }

    private final Object writeReplace() {
        if (this.backing.isReadOnly$kotlin_stdlib()) {
            return new SerializedCollection(this, 1);
        }
        throw new NotSerializableException("The set cannot be serialized while it is being built.");
    }

    public boolean add(E e) {
        return this.backing.addKey$kotlin_stdlib(e) >= 0;
    }

    public boolean addAll(@NotNull Collection<? extends E> collection) {
        C8255OooO0o0.OooOOO0(collection, "elements");
        this.backing.checkIsMutable$kotlin_stdlib();
        return super.addAll(collection);
    }

    @NotNull
    public final Set<E> build() {
        this.backing.build();
        return size() > 0 ? this : Empty;
    }

    public void clear() {
        this.backing.clear();
    }

    public boolean contains(Object obj) {
        return this.backing.containsKey(obj);
    }

    public int getSize() {
        return this.backing.size();
    }

    public boolean isEmpty() {
        return this.backing.isEmpty();
    }

    @NotNull
    public Iterator<E> iterator() {
        return this.backing.keysIterator$kotlin_stdlib();
    }

    public boolean remove(Object obj) {
        return this.backing.removeKey$kotlin_stdlib(obj);
    }

    public boolean removeAll(@NotNull Collection<? extends Object> collection) {
        C8255OooO0o0.OooOOO0(collection, "elements");
        this.backing.checkIsMutable$kotlin_stdlib();
        return super.removeAll(collection);
    }

    public boolean retainAll(@NotNull Collection<? extends Object> collection) {
        C8255OooO0o0.OooOOO0(collection, "elements");
        this.backing.checkIsMutable$kotlin_stdlib();
        return super.retainAll(collection);
    }

    public SetBuilder() {
        this(new MapBuilder());
    }

    public SetBuilder(int i) {
        this(new MapBuilder(i));
    }
}
