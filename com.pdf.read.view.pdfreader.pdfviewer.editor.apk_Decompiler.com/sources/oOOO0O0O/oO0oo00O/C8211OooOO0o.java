package oOOO0O0O.oO0oO00o;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import oOOO0O0O.oO0oO0.C8179OooO0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8265SJowARcXwM;
import oOOO0O0O.oO0oOO0o.C8271HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oO00o.OooOO0o  reason: case insensitive filesystem */
public final class C8211OooOO0o implements Collection, C8271HISPj7KHQ7 {
    @NotNull
    private final long[] storage;

    public /* synthetic */ C8211OooOO0o(long[] jArr) {
        this.storage = jArr;
    }

    public final /* synthetic */ long[] HISPj7KHQ7() {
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
        if (!(obj instanceof C8209OooOO0)) {
            return false;
        }
        return C8179OooO0oO.OoooOoo(this.storage, ((C8209OooOO0) obj).HISPj7KHQ7());
    }

    /* JADX WARNING: Removed duplicated region for block: B:5:0x001e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean containsAll(java.util.Collection r6) {
        /*
            r5 = this;
            java.lang.String r0 = "elements"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r6, r0)
            long[] r0 = r5.storage
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            r1 = r6
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            r2 = 1
            if (r1 == 0) goto L_0x0014
            goto L_0x0034
        L_0x0014:
            java.util.Iterator r6 = r6.iterator()
        L_0x0018:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto L_0x0034
            java.lang.Object r1 = r6.next()
            boolean r3 = r1 instanceof oOOO0O0O.oO0oO00o.C8209OooOO0
            if (r3 == 0) goto L_0x0033
            oOOO0O0O.oO0oO00o.OooOO0 r1 = (oOOO0O0O.oO0oO00o.C8209OooOO0) r1
            long r3 = r1.HISPj7KHQ7()
            boolean r1 = oOOO0O0O.oO0oO0.C8179OooO0oO.OoooOoo(r0, r3)
            if (r1 == 0) goto L_0x0033
            goto L_0x0018
        L_0x0033:
            r2 = 0
        L_0x0034:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0oO00o.C8211OooOO0o.containsAll(java.util.Collection):boolean");
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C8211OooOO0o) && C8255OooO0o0.OooO0o(this.storage, ((C8211OooOO0o) obj).storage);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.storage);
    }

    public final boolean isEmpty() {
        return this.storage.length == 0;
    }

    public final Iterator iterator() {
        return new C8210OooOO0O(this.storage);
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
        long[] jArr = this.storage;
        return "ULongArray(storage=" + Arrays.toString(jArr) + ')';
    }

    public final Object[] toArray(Object[] objArr) {
        C8255OooO0o0.OooOOO0(objArr, "array");
        return C8265SJowARcXwM.Wja3o2vx62(this, objArr);
    }
}
