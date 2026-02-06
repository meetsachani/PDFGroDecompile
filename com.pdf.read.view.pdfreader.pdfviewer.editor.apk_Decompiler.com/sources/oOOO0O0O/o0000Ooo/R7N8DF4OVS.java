package oOOO0O0O.o0000OOo;

import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.function.UnaryOperator;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.o00oo000.OooO0O0;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0oO0.C8179OooO0oO;
import oOOO0O0O.oO0oO0.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8265SJowARcXwM;
import oOOO0O0O.oO0oOO0o.C8271HISPj7KHQ7;

public final class R7N8DF4OVS implements List, C8271HISPj7KHQ7 {
    private long[] distanceFromEdgeAndInLayer = new long[16];
    /* access modifiers changed from: private */
    public int hitDepth = -1;
    private int size;
    /* access modifiers changed from: private */
    public Object[] values = new Object[16];

    public final void HISPj7KHQ7() {
        this.hitDepth = this.size - 1;
    }

    public final boolean OooO00o(float f, boolean z) {
        if (this.hitDepth == OooOO0O.o00Oo0(this)) {
            return true;
        }
        return OooO0O0.OooO0oO(cWbN6pumKk(), C3607eyd3OXAZgV.DxDJysLV5r(f, z)) > 0;
    }

    public final void OooO0O0() {
        int i = this.hitDepth + 1;
        int o00Oo0 = OooOO0O.o00Oo0(this);
        if (i <= o00Oo0) {
            while (true) {
                this.values[i] = null;
                if (i == o00Oo0) {
                    break;
                }
                i++;
            }
        }
        this.size = this.hitDepth + 1;
    }

    public final void OooO0OO(Object obj, float f, boolean z, Function0 function0) {
        if (this.hitDepth == OooOO0O.o00Oo0(this)) {
            SJowARcXwM(obj, f, z, function0);
            if (this.hitDepth + 1 == OooOO0O.o00Oo0(this)) {
                OooO0O0();
                return;
            }
            return;
        }
        long cWbN6pumKk = cWbN6pumKk();
        int i = this.hitDepth;
        this.hitDepth = OooOO0O.o00Oo0(this);
        SJowARcXwM(obj, f, z, function0);
        if (this.hitDepth + 1 < OooOO0O.o00Oo0(this) && OooO0O0.OooO0oO(cWbN6pumKk, cWbN6pumKk()) > 0) {
            int i2 = this.hitDepth + 1;
            int i3 = i + 1;
            Object[] objArr = this.values;
            C8179OooO0oO.Oooooo0(objArr, i3, objArr, i2, this.size);
            long[] jArr = this.distanceFromEdgeAndInLayer;
            int i4 = this.size;
            C8255OooO0o0.OooOOO0(jArr, "<this>");
            System.arraycopy(jArr, i2, jArr, i3, i4 - i2);
            this.hitDepth = ((this.size + i) - this.hitDepth) - 1;
        }
        OooO0O0();
        this.hitDepth = i;
    }

    public final void SJowARcXwM(Object obj, float f, boolean z, Function0 function0) {
        int i = this.hitDepth;
        int i2 = i + 1;
        this.hitDepth = i2;
        Object[] objArr = this.values;
        if (i2 >= objArr.length) {
            int length = objArr.length + 16;
            Object[] copyOf = Arrays.copyOf(objArr, length);
            C8255OooO0o0.OooOO0o(copyOf, "copyOf(this, newSize)");
            this.values = copyOf;
            long[] copyOf2 = Arrays.copyOf(this.distanceFromEdgeAndInLayer, length);
            C8255OooO0o0.OooOO0o(copyOf2, "copyOf(this, newSize)");
            this.distanceFromEdgeAndInLayer = copyOf2;
        }
        Object[] objArr2 = this.values;
        int i3 = this.hitDepth;
        objArr2[i3] = obj;
        this.distanceFromEdgeAndInLayer[i3] = C3607eyd3OXAZgV.DxDJysLV5r(f, z);
        OooO0O0();
        function0.invoke();
        this.hitDepth = i;
    }

    public final void add(int i, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final boolean addAll(int i, Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final long cWbN6pumKk() {
        long DxDJysLV5r = C3607eyd3OXAZgV.DxDJysLV5r(Float.POSITIVE_INFINITY, false);
        int i = this.hitDepth + 1;
        int o00Oo0 = OooOO0O.o00Oo0(this);
        if (i <= o00Oo0) {
            while (true) {
                long j = this.distanceFromEdgeAndInLayer[i];
                if (OooO0O0.OooO0oO(j, DxDJysLV5r) < 0) {
                    DxDJysLV5r = j;
                }
                if (Float.intBitsToFloat((int) (DxDJysLV5r >> 32)) >= 0.0f || ((int) (4294967295L & DxDJysLV5r)) == 0) {
                    if (i == o00Oo0) {
                        break;
                    }
                    i++;
                } else {
                    return DxDJysLV5r;
                }
            }
        }
        return DxDJysLV5r;
    }

    public final void clear() {
        this.hitDepth = -1;
        OooO0O0();
    }

    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final boolean containsAll(Collection collection) {
        C8255OooO0o0.OooOOO0(collection, "elements");
        for (Object contains : collection) {
            if (!contains(contains)) {
                return false;
            }
        }
        return true;
    }

    public final Object get(int i) {
        return this.values[i];
    }

    public final int indexOf(Object obj) {
        int o00Oo0 = OooOO0O.o00Oo0(this);
        if (o00Oo0 < 0) {
            return -1;
        }
        int i = 0;
        while (!C8255OooO0o0.OooO0o(this.values[i], obj)) {
            if (i == o00Oo0) {
                return -1;
            }
            i++;
        }
        return i;
    }

    public final boolean isEmpty() {
        return this.size == 0;
    }

    public final Iterator iterator() {
        return new C1196DxDJysLV5r(this, 0, 7);
    }

    public final int lastIndexOf(Object obj) {
        for (int o00Oo0 = OooOO0O.o00Oo0(this); -1 < o00Oo0; o00Oo0--) {
            if (C8255OooO0o0.OooO0o(this.values[o00Oo0], obj)) {
                return o00Oo0;
            }
        }
        return -1;
    }

    public final ListIterator listIterator() {
        return new C1196DxDJysLV5r(this, 0, 7);
    }

    public final Object remove(int i) {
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

    public final Object set(int i, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final int size() {
        return this.size;
    }

    public final void sort(Comparator comparator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final List subList(int i, int i2) {
        return new C1195BsUTWEAMAI(this, i, i2);
    }

    public final Object[] toArray() {
        return C8265SJowARcXwM.HISPj7KHQ7(this);
    }

    public final boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final ListIterator listIterator(int i) {
        return new C1196DxDJysLV5r(this, i, 6);
    }

    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final Object[] toArray(Object[] objArr) {
        C8255OooO0o0.OooOOO0(objArr, "array");
        return C8265SJowARcXwM.Wja3o2vx62(this, objArr);
    }
}
