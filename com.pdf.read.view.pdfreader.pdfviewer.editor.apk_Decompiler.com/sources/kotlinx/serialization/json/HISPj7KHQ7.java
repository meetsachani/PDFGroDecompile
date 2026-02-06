package kotlinx.serialization.json;

import com.ironsource.d9;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.function.UnaryOperator;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8265SJowARcXwM;
import oOOO0O0O.oO0oOO0o.C8271HISPj7KHQ7;
import oOOO0O0O.oO0oo0o0.C8599DxDJysLV5r;
import oOOO0O0O.oO0ooO0.C8620DxDJysLV5r;
import org.jetbrains.annotations.NotNull;

@C8599DxDJysLV5r(with = C8620DxDJysLV5r.class)
public final class HISPj7KHQ7 extends Wja3o2vx62 implements List<Wja3o2vx62>, C8271HISPj7KHQ7 {
    @NotNull
    public static final JsonArray$Companion Companion = new Object();
    @NotNull
    private final List<Wja3o2vx62> content;

    public HISPj7KHQ7(List list) {
        C8255OooO0o0.OooOOO0(list, "content");
        this.content = list;
    }

    /* renamed from: HISPj7KHQ7 */
    public final Wja3o2vx62 get(int i) {
        return this.content.get(i);
    }

    public final /* bridge */ /* synthetic */ void add(int i, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final boolean addAll(int i, Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final boolean contains(Object obj) {
        if (!(obj instanceof Wja3o2vx62)) {
            return false;
        }
        Wja3o2vx62 wja3o2vx62 = (Wja3o2vx62) obj;
        C8255OooO0o0.OooOOO0(wja3o2vx62, "element");
        return this.content.contains(wja3o2vx62);
    }

    public final boolean containsAll(Collection collection) {
        C8255OooO0o0.OooOOO0(collection, "elements");
        return this.content.containsAll(collection);
    }

    public final boolean equals(Object obj) {
        return C8255OooO0o0.OooO0o(this.content, obj);
    }

    public final int hashCode() {
        return this.content.hashCode();
    }

    public final int indexOf(Object obj) {
        if (!(obj instanceof Wja3o2vx62)) {
            return -1;
        }
        Wja3o2vx62 wja3o2vx62 = (Wja3o2vx62) obj;
        C8255OooO0o0.OooOOO0(wja3o2vx62, "element");
        return this.content.indexOf(wja3o2vx62);
    }

    public final boolean isEmpty() {
        return this.content.isEmpty();
    }

    public final Iterator iterator() {
        return this.content.iterator();
    }

    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof Wja3o2vx62)) {
            return -1;
        }
        Wja3o2vx62 wja3o2vx62 = (Wja3o2vx62) obj;
        C8255OooO0o0.OooOOO0(wja3o2vx62, "element");
        return this.content.lastIndexOf(wja3o2vx62);
    }

    public final ListIterator listIterator() {
        return this.content.listIterator();
    }

    public final /* bridge */ /* synthetic */ Object remove(int i) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final void replaceAll(UnaryOperator unaryOperator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final /* bridge */ /* synthetic */ Object set(int i, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final int size() {
        return this.content.size();
    }

    public final void sort(Comparator comparator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final List subList(int i, int i2) {
        return this.content.subList(i, i2);
    }

    public final Object[] toArray() {
        return C8265SJowARcXwM.HISPj7KHQ7(this);
    }

    public final String toString() {
        return OooOO0.o0000O0O(this.content, ",", d9.i.d, d9.i.e, (Function1) null, 56);
    }

    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final ListIterator listIterator(int i) {
        return this.content.listIterator(i);
    }

    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final Object[] toArray(Object[] objArr) {
        C8255OooO0o0.OooOOO0(objArr, "array");
        return C8265SJowARcXwM.Wja3o2vx62(this, objArr);
    }
}
