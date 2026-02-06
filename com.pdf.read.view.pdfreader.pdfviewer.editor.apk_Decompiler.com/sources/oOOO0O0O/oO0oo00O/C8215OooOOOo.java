package oOOO0O0O.oO0oO00o;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8265SJowARcXwM;
import oOOO0O0O.oO0oOO0o.C8271HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oO00o.OooOOOo  reason: case insensitive filesystem */
public final class C8215OooOOOo implements Collection, C8271HISPj7KHQ7 {
    @NotNull
    private final short[] storage;

    public /* synthetic */ C8215OooOOOo(short[] sArr) {
        this.storage = sArr;
    }

    public final /* synthetic */ short[] HISPj7KHQ7() {
        return this.storage;
    }

    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final boolean contains(Object obj) {
        if (!(obj instanceof C8212OooOOO)) {
            return false;
        }
        short HISPj7KHQ7 = ((C8212OooOOO) obj).HISPj7KHQ7();
        short[] sArr = this.storage;
        C8255OooO0o0.OooOOO0(sArr, "<this>");
        int length = sArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                i = -1;
                break;
            } else if (HISPj7KHQ7 == sArr[i]) {
                break;
            } else {
                i++;
            }
        }
        return i >= 0;
    }

    public final boolean containsAll(Collection collection) {
        boolean z;
        C8255OooO0o0.OooOOO0(collection, "elements");
        short[] sArr = this.storage;
        Iterable iterable = collection;
        if (((Collection) iterable).isEmpty()) {
            return true;
        }
        for (Object next : iterable) {
            if (next instanceof C8212OooOOO) {
                short HISPj7KHQ7 = ((C8212OooOOO) next).HISPj7KHQ7();
                C8255OooO0o0.OooOOO0(sArr, "<this>");
                int length = sArr.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        i = -1;
                        break;
                    } else if (HISPj7KHQ7 == sArr[i]) {
                        break;
                    } else {
                        i++;
                    }
                }
                if (i >= 0) {
                    z = true;
                    continue;
                } else {
                    z = false;
                    continue;
                }
                if (!z) {
                }
            }
            return false;
        }
        return true;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C8215OooOOOo) && C8255OooO0o0.OooO0o(this.storage, ((C8215OooOOOo) obj).storage);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.storage);
    }

    public final boolean isEmpty() {
        return this.storage.length == 0;
    }

    public final Iterator iterator() {
        return new C8214OooOOOO(this.storage);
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
        return this.storage.length;
    }

    public final Object[] toArray() {
        return C8265SJowARcXwM.HISPj7KHQ7(this);
    }

    public final String toString() {
        short[] sArr = this.storage;
        return "UShortArray(storage=" + Arrays.toString(sArr) + ')';
    }

    public final Object[] toArray(Object[] objArr) {
        C8255OooO0o0.OooOOO0(objArr, "array");
        return C8265SJowARcXwM.Wja3o2vx62(this, objArr);
    }
}
