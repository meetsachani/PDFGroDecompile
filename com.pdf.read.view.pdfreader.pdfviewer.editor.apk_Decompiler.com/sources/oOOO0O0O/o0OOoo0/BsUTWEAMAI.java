package oOOO0O0O.o0ooOO0;

import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import oOOO0O0O.oO0oO0.C8179OooO0oO;
import oOOO0O0O.oO0oO0.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class BsUTWEAMAI implements RandomAccess {
    private Object[] content;
    private List<Object> list;
    private int size = 0;

    public BsUTWEAMAI(Object[] objArr) {
        this.content = objArr;
    }

    public final boolean BsUTWEAMAI(int i, Collection collection) {
        int i2 = 0;
        if (collection.isEmpty()) {
            return false;
        }
        OooO00o(collection.size() + this.size);
        Object[] objArr = this.content;
        if (i != this.size) {
            C8179OooO0oO.Oooooo0(objArr, collection.size() + i, objArr, i, this.size);
        }
        for (Object next : collection) {
            int i3 = i2 + 1;
            if (i2 >= 0) {
                objArr[i2 + i] = next;
                i2 = i3;
            } else {
                OooOO0O.o00oO0O();
                throw null;
            }
        }
        this.size = collection.size() + this.size;
        return true;
    }

    public final void DxDJysLV5r(int i, BsUTWEAMAI bsUTWEAMAI) {
        if (!bsUTWEAMAI.OooO0o()) {
            OooO00o(this.size + bsUTWEAMAI.size);
            Object[] objArr = this.content;
            int i2 = this.size;
            if (i != i2) {
                C8179OooO0oO.Oooooo0(objArr, bsUTWEAMAI.size + i, objArr, i, i2);
            }
            C8179OooO0oO.Oooooo0(bsUTWEAMAI.content, i, objArr, 0, bsUTWEAMAI.size);
            this.size += bsUTWEAMAI.size;
        }
    }

    public final void HISPj7KHQ7(int i, Object obj) {
        OooO00o(this.size + 1);
        Object[] objArr = this.content;
        int i2 = this.size;
        if (i != i2) {
            C8179OooO0oO.Oooooo0(objArr, i + 1, objArr, i, i2);
        }
        objArr[i] = obj;
        this.size++;
    }

    public final boolean OooO(Object obj) {
        int OooO0o0 = OooO0o0(obj);
        if (OooO0o0 < 0) {
            return false;
        }
        OooOO0o(OooO0o0);
        return true;
    }

    public final void OooO00o(int i) {
        Object[] objArr = this.content;
        if (objArr.length < i) {
            Object[] copyOf = Arrays.copyOf(objArr, Math.max(i, objArr.length * 2));
            C8255OooO0o0.OooOO0o(copyOf, "copyOf(this, newSize)");
            this.content = copyOf;
        }
    }

    public final Object OooO0O0() {
        if (!OooO0o()) {
            return this.content[0];
        }
        throw new NoSuchElementException("MutableVector is empty.");
    }

    public final Object[] OooO0OO() {
        return this.content;
    }

    public final int OooO0Oo() {
        return this.size;
    }

    public final boolean OooO0o() {
        return this.size == 0;
    }

    public final int OooO0o0(Object obj) {
        int i = this.size;
        if (i <= 0) {
            return -1;
        }
        Object[] objArr = this.content;
        int i2 = 0;
        while (!C8255OooO0o0.OooO0o(obj, objArr[i2])) {
            i2++;
            if (i2 >= i) {
                return -1;
            }
        }
        return i2;
    }

    public final boolean OooO0oO() {
        return this.size != 0;
    }

    public final int OooO0oo(Object obj) {
        int i = this.size;
        if (i <= 0) {
            return -1;
        }
        int i2 = i - 1;
        Object[] objArr = this.content;
        while (!C8255OooO0o0.OooO0o(obj, objArr[i2])) {
            i2--;
            if (i2 < 0) {
                return -1;
            }
        }
        return i2;
    }

    public final void OooOO0(BsUTWEAMAI bsUTWEAMAI) {
        int i = bsUTWEAMAI.size - 1;
        if (i >= 0) {
            int i2 = 0;
            while (true) {
                OooO(bsUTWEAMAI.content[i2]);
                if (i2 != i) {
                    i2++;
                } else {
                    return;
                }
            }
        }
    }

    public final boolean OooOO0O(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int i = this.size;
        for (Object OooO : collection) {
            OooO(OooO);
        }
        return i != this.size;
    }

    public final Object OooOO0o(int i) {
        Object[] objArr = this.content;
        Object obj = objArr[i];
        int i2 = this.size;
        if (i != i2 - 1) {
            C8179OooO0oO.Oooooo0(objArr, i, objArr, i + 1, i2);
        }
        int i3 = this.size - 1;
        this.size = i3;
        objArr[i3] = null;
        return obj;
    }

    public final boolean OooOOO(Collection collection) {
        int i = this.size;
        for (int i2 = i - 1; -1 < i2; i2--) {
            if (!collection.contains(this.content[i2])) {
                OooOO0o(i2);
            }
        }
        return i != this.size;
    }

    public final void OooOOO0(int i) {
        if (i > 0) {
            int i2 = this.size;
            if (i < i2) {
                Object[] objArr = this.content;
                C8179OooO0oO.Oooooo0(objArr, 0, objArr, i, i2);
            }
            int i3 = this.size;
            int i4 = i3 - i;
            int i5 = i3 - 1;
            if (i4 <= i5) {
                int i6 = i4;
                while (true) {
                    this.content[i6] = null;
                    if (i6 == i5) {
                        break;
                    }
                    i6++;
                }
            }
            this.size = i4;
        }
    }

    public final Object OooOOOO(int i, Object obj) {
        Object[] objArr = this.content;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        return obj2;
    }

    public final void OooOOOo(int i) {
        this.size = i;
    }

    public final void OooOOo0(Comparator comparator) {
        Object[] objArr = this.content;
        int i = this.size;
        C8255OooO0o0.OooOOO0(objArr, "<this>");
        C8255OooO0o0.OooOOO0(comparator, "comparator");
        Arrays.sort(objArr, 0, i, comparator);
    }

    public final boolean OyIbF7L6XB(Object obj) {
        int i = this.size - 1;
        if (i >= 0) {
            int i2 = 0;
            while (!C8255OooO0o0.OooO0o(this.content[i2], obj)) {
                if (i2 != i) {
                    i2++;
                }
            }
            return true;
        }
        return false;
    }

    public final boolean R7N8DF4OVS(Collection collection) {
        return BsUTWEAMAI(this.size, collection);
    }

    public final void SJowARcXwM() {
        Object[] objArr = this.content;
        int i = this.size;
        while (true) {
            i--;
            if (-1 < i) {
                objArr[i] = null;
            } else {
                this.size = 0;
                return;
            }
        }
    }

    public final void Wja3o2vx62(Object obj) {
        OooO00o(this.size + 1);
        Object[] objArr = this.content;
        int i = this.size;
        objArr[i] = obj;
        this.size = i + 1;
    }

    public final List cWbN6pumKk() {
        List<Object> list2 = this.list;
        if (list2 != null) {
            return list2;
        }
        Wja3o2vx62 wja3o2vx62 = new Wja3o2vx62(this);
        this.list = wja3o2vx62;
        return wja3o2vx62;
    }

    public final void eyd3OXAZgV(int i, List list2) {
        if (!list2.isEmpty()) {
            OooO00o(list2.size() + this.size);
            Object[] objArr = this.content;
            if (i != this.size) {
                C8179OooO0oO.Oooooo0(objArr, list2.size() + i, objArr, i, this.size);
            }
            int size2 = list2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                objArr[i + i2] = list2.get(i2);
            }
            this.size = list2.size() + this.size;
        }
    }
}
