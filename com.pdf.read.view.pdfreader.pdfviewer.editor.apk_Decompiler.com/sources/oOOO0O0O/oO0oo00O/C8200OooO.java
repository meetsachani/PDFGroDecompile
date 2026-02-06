package oOOO0O0O.oO0oO00o;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import oOOO0O0O.oO0oO0.C8179OooO0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8265SJowARcXwM;
import oOOO0O0O.oO0oOO0o.C8271HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oO00o.OooO  reason: case insensitive filesystem */
public final class C8200OooO implements Collection, C8271HISPj7KHQ7 {
    @NotNull
    private final int[] storage;

    public /* synthetic */ C8200OooO(int[] iArr) {
        this.storage = iArr;
    }

    public final /* synthetic */ int[] HISPj7KHQ7() {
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
        if (!(obj instanceof C8207OooO0oO)) {
            return false;
        }
        return C8179OooO0oO.OoooOoO(this.storage, ((C8207OooO0oO) obj).HISPj7KHQ7());
    }

    /* JADX WARNING: Removed duplicated region for block: B:5:0x001e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean containsAll(java.util.Collection r5) {
        /*
            r4 = this;
            java.lang.String r0 = "elements"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r5, r0)
            int[] r0 = r4.storage
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            r1 = r5
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            r2 = 1
            if (r1 == 0) goto L_0x0014
            goto L_0x0034
        L_0x0014:
            java.util.Iterator r5 = r5.iterator()
        L_0x0018:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto L_0x0034
            java.lang.Object r1 = r5.next()
            boolean r3 = r1 instanceof oOOO0O0O.oO0oO00o.C8207OooO0oO
            if (r3 == 0) goto L_0x0033
            oOOO0O0O.oO0oO00o.OooO0oO r1 = (oOOO0O0O.oO0oO00o.C8207OooO0oO) r1
            int r1 = r1.HISPj7KHQ7()
            boolean r1 = oOOO0O0O.oO0oO0.C8179OooO0oO.OoooOoO(r0, r1)
            if (r1 == 0) goto L_0x0033
            goto L_0x0018
        L_0x0033:
            r2 = 0
        L_0x0034:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0oO00o.C8200OooO.containsAll(java.util.Collection):boolean");
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C8200OooO) && C8255OooO0o0.OooO0o(this.storage, ((C8200OooO) obj).storage);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.storage);
    }

    public final boolean isEmpty() {
        return this.storage.length == 0;
    }

    public final Iterator iterator() {
        return new C8208OooO0oo(this.storage);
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
        int[] iArr = this.storage;
        return "UIntArray(storage=" + Arrays.toString(iArr) + ')';
    }

    public final Object[] toArray(Object[] objArr) {
        C8255OooO0o0.OooOOO0(objArr, "array");
        return C8265SJowARcXwM.Wja3o2vx62(this, objArr);
    }
}
