package androidx.compose.runtime.collection;

import androidx.collection.Wja3o2vx62;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import oOOO0O0O.oO0oOO0O.C8265SJowARcXwM;
import oOOO0O0O.oO0oOO0o.C8271HISPj7KHQ7;
import oOOO0O0O.oO0oOOoo.C8315OooO0o0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class HISPj7KHQ7 implements Set, C8271HISPj7KHQ7 {
    private final Wja3o2vx62 set;

    public HISPj7KHQ7(Wja3o2vx62 wja3o2vx62) {
        this.set = wja3o2vx62;
    }

    public final Wja3o2vx62 HISPj7KHQ7() {
        return this.set;
    }

    public final boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final boolean contains(Object obj) {
        return this.set.HISPj7KHQ7(obj);
    }

    public final boolean containsAll(Collection collection) {
        Iterable<Object> iterable = collection;
        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
            return true;
        }
        for (Object HISPj7KHQ7 : iterable) {
            if (!this.set.HISPj7KHQ7(HISPj7KHQ7)) {
                return false;
            }
        }
        return true;
    }

    public final boolean isEmpty() {
        return this.set.Wja3o2vx62();
    }

    public final Iterator iterator() {
        return C8315OooO0o0.HISPj7KHQ7(new ScatterSetWrapper$iterator$1(this, (C9872eyd3OXAZgV<? super ScatterSetWrapper$iterator$1>) null));
    }

    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final int size() {
        return this.set.DxDJysLV5r;
    }

    public final Object[] toArray() {
        return C8265SJowARcXwM.HISPj7KHQ7(this);
    }

    public final Object[] toArray(Object[] objArr) {
        return C8265SJowARcXwM.Wja3o2vx62(this, objArr);
    }
}
