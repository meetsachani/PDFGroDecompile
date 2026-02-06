package oOOO0O0O.oO0oO00o;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8265SJowARcXwM;
import oOOO0O0O.oO0oOO0o.C8271HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oO00o.OooO0o  reason: case insensitive filesystem */
public final class C8205OooO0o implements Collection, C8271HISPj7KHQ7 {
    @NotNull
    private final byte[] storage;

    public /* synthetic */ C8205OooO0o(byte[] bArr) {
        this.storage = bArr;
    }

    public final /* synthetic */ byte[] HISPj7KHQ7() {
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
        if (!(obj instanceof C8204OooO0Oo)) {
            return false;
        }
        byte HISPj7KHQ7 = ((C8204OooO0Oo) obj).HISPj7KHQ7();
        byte[] bArr = this.storage;
        C8255OooO0o0.OooOOO0(bArr, "<this>");
        int length = bArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                i = -1;
                break;
            } else if (HISPj7KHQ7 == bArr[i]) {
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
        byte[] bArr = this.storage;
        Iterable iterable = collection;
        if (((Collection) iterable).isEmpty()) {
            return true;
        }
        for (Object next : iterable) {
            if (next instanceof C8204OooO0Oo) {
                byte HISPj7KHQ7 = ((C8204OooO0Oo) next).HISPj7KHQ7();
                C8255OooO0o0.OooOOO0(bArr, "<this>");
                int length = bArr.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        i = -1;
                        break;
                    } else if (HISPj7KHQ7 == bArr[i]) {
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
        return (obj instanceof C8205OooO0o) && C8255OooO0o0.OooO0o(this.storage, ((C8205OooO0o) obj).storage);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.storage);
    }

    public final boolean isEmpty() {
        return this.storage.length == 0;
    }

    public final Iterator iterator() {
        return new C8206OooO0o0(this.storage);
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
        byte[] bArr = this.storage;
        return "UByteArray(storage=" + Arrays.toString(bArr) + ')';
    }

    public final Object[] toArray(Object[] objArr) {
        C8255OooO0o0.OooOOO0(objArr, "array");
        return C8265SJowARcXwM.Wja3o2vx62(this, objArr);
    }
}
