package oOOO0O0O.oO0oO0;

import com.ironsource.d9;
import com.moloco.sdk.acm.db.eyd3OXAZgV;
import java.util.Collection;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8265SJowARcXwM;
import oOOO0O0O.oO0oOO0o.C8271HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oO0.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C8176HISPj7KHQ7 implements Collection, C8271HISPj7KHQ7 {
    public boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public boolean addAll(Collection<Object> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public boolean contains(Object obj) {
        if (isEmpty()) {
            return false;
        }
        for (Object OooO0o : this) {
            if (C8255OooO0o0.OooO0o(OooO0o, obj)) {
                return true;
            }
        }
        return false;
    }

    public boolean containsAll(@NotNull Collection<? extends Object> collection) {
        C8255OooO0o0.OooOOO0(collection, "elements");
        Iterable<Object> iterable = collection;
        if (((Collection) iterable).isEmpty()) {
            return true;
        }
        for (Object contains : iterable) {
            if (!contains(contains)) {
                return false;
            }
        }
        return true;
    }

    public abstract int getSize();

    public boolean isEmpty() {
        return size() == 0;
    }

    public boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public boolean removeAll(Collection<? extends Object> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public boolean retainAll(Collection<? extends Object> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final /* bridge */ int size() {
        return getSize();
    }

    @NotNull
    public Object[] toArray() {
        return C8265SJowARcXwM.HISPj7KHQ7(this);
    }

    @NotNull
    public String toString() {
        return OooOO0.o0000O0O(this, ", ", d9.i.d, d9.i.e, new eyd3OXAZgV(this, 28), 24);
    }

    @NotNull
    public <T> T[] toArray(@NotNull T[] tArr) {
        C8255OooO0o0.OooOOO0(tArr, "array");
        return C8265SJowARcXwM.Wja3o2vx62(this, tArr);
    }
}
