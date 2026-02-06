package oOOO0O0O.OooOo0;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import oOOO0O0O.OoooOo0.C0796Wja3o2vx62;
import oOOO0O0O.OoooOo0.C0798eyd3OXAZgV;

/* renamed from: oOOO0O0O.OooOo0.OooO0OO  reason: case insensitive filesystem */
public final class C0441OooO0OO implements Collection {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C0441OooO0OO(Object obj, int i) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
    }

    public final boolean add(Object obj) {
        switch (this.o0000OO0) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    public final boolean addAll(Collection collection) {
        switch (this.o0000OO0) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    public final void clear() {
        switch (this.o0000OO0) {
            case 0:
                ((C0442OooO0Oo) this.o0000OO).HISPj7KHQ7();
                return;
            default:
                ((C0798eyd3OXAZgV) this.o0000OO).clear();
                return;
        }
    }

    public final boolean contains(Object obj) {
        switch (this.o0000OO0) {
            case 0:
                return ((C0442OooO0Oo) this.o0000OO).R7N8DF4OVS(obj) >= 0;
            default:
                return ((C0798eyd3OXAZgV) this.o0000OO).HISPj7KHQ7(obj) >= 0;
        }
    }

    public final boolean containsAll(Collection collection) {
        switch (this.o0000OO0) {
            case 0:
                for (Object contains : collection) {
                    if (!contains(contains)) {
                        return false;
                    }
                }
                return true;
            default:
                for (Object contains2 : collection) {
                    if (!contains(contains2)) {
                        return false;
                    }
                }
                return true;
        }
    }

    public final boolean isEmpty() {
        switch (this.o0000OO0) {
            case 0:
                return ((C0442OooO0Oo) this.o0000OO).DxDJysLV5r() == 0;
            default:
                return ((C0798eyd3OXAZgV) this.o0000OO).isEmpty();
        }
    }

    public final Iterator iterator() {
        switch (this.o0000OO0) {
            case 0:
                return new C0447OyIbF7L6XB((C0442OooO0Oo) this.o0000OO, 1);
            default:
                return new C0796Wja3o2vx62((C0798eyd3OXAZgV) this.o0000OO, 1);
        }
    }

    public final boolean remove(Object obj) {
        switch (this.o0000OO0) {
            case 0:
                C0442OooO0Oo oooO0Oo = (C0442OooO0Oo) this.o0000OO;
                int R7N8DF4OVS = oooO0Oo.R7N8DF4OVS(obj);
                if (R7N8DF4OVS < 0) {
                    return false;
                }
                oooO0Oo.SJowARcXwM(R7N8DF4OVS);
                return true;
            default:
                C0798eyd3OXAZgV eyd3oxazgv = (C0798eyd3OXAZgV) this.o0000OO;
                int HISPj7KHQ7 = eyd3oxazgv.HISPj7KHQ7(obj);
                if (HISPj7KHQ7 < 0) {
                    return false;
                }
                eyd3oxazgv.OooO00o(HISPj7KHQ7);
                return true;
        }
    }

    public final boolean removeAll(Collection collection) {
        switch (this.o0000OO0) {
            case 0:
                C0442OooO0Oo oooO0Oo = (C0442OooO0Oo) this.o0000OO;
                int DxDJysLV5r = oooO0Oo.DxDJysLV5r();
                int i = 0;
                boolean z = false;
                while (i < DxDJysLV5r) {
                    if (collection.contains(oooO0Oo.Wja3o2vx62(i, 1))) {
                        oooO0Oo.SJowARcXwM(i);
                        i--;
                        DxDJysLV5r--;
                        z = true;
                    }
                    i++;
                }
                return z;
            default:
                C0798eyd3OXAZgV eyd3oxazgv = (C0798eyd3OXAZgV) this.o0000OO;
                int size = eyd3oxazgv.size();
                int i2 = 0;
                boolean z2 = false;
                while (i2 < size) {
                    if (collection.contains(eyd3oxazgv.OooO0OO(i2))) {
                        eyd3oxazgv.OooO00o(i2);
                        i2--;
                        size--;
                        z2 = true;
                    }
                    i2++;
                }
                return z2;
        }
    }

    public final boolean retainAll(Collection collection) {
        switch (this.o0000OO0) {
            case 0:
                C0442OooO0Oo oooO0Oo = (C0442OooO0Oo) this.o0000OO;
                int DxDJysLV5r = oooO0Oo.DxDJysLV5r();
                int i = 0;
                boolean z = false;
                while (i < DxDJysLV5r) {
                    if (!collection.contains(oooO0Oo.Wja3o2vx62(i, 1))) {
                        oooO0Oo.SJowARcXwM(i);
                        i--;
                        DxDJysLV5r--;
                        z = true;
                    }
                    i++;
                }
                return z;
            default:
                C0798eyd3OXAZgV eyd3oxazgv = (C0798eyd3OXAZgV) this.o0000OO;
                int size = eyd3oxazgv.size();
                int i2 = 0;
                boolean z2 = false;
                while (i2 < size) {
                    if (!collection.contains(eyd3oxazgv.OooO0OO(i2))) {
                        eyd3oxazgv.OooO00o(i2);
                        i2--;
                        size--;
                        z2 = true;
                    }
                    i2++;
                }
                return z2;
        }
    }

    public final int size() {
        switch (this.o0000OO0) {
            case 0:
                return ((C0442OooO0Oo) this.o0000OO).DxDJysLV5r();
            default:
                return ((C0798eyd3OXAZgV) this.o0000OO).size();
        }
    }

    public final Object[] toArray(Object[] objArr) {
        switch (this.o0000OO0) {
            case 0:
                return ((C0442OooO0Oo) this.o0000OO).OooO0OO(1, objArr);
            default:
                C0798eyd3OXAZgV eyd3oxazgv = (C0798eyd3OXAZgV) this.o0000OO;
                int size = eyd3oxazgv.size();
                if (objArr.length < size) {
                    objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), size);
                }
                for (int i = 0; i < size; i++) {
                    objArr[i] = eyd3oxazgv.OooO0OO(i);
                }
                if (objArr.length > size) {
                    objArr[size] = null;
                }
                return objArr;
        }
    }

    public final Object[] toArray() {
        switch (this.o0000OO0) {
            case 0:
                C0442OooO0Oo oooO0Oo = (C0442OooO0Oo) this.o0000OO;
                int DxDJysLV5r = oooO0Oo.DxDJysLV5r();
                Object[] objArr = new Object[DxDJysLV5r];
                for (int i = 0; i < DxDJysLV5r; i++) {
                    objArr[i] = oooO0Oo.Wja3o2vx62(i, 1);
                }
                return objArr;
            default:
                C0798eyd3OXAZgV eyd3oxazgv = (C0798eyd3OXAZgV) this.o0000OO;
                int size = eyd3oxazgv.size();
                Object[] objArr2 = new Object[size];
                for (int i2 = 0; i2 < size; i2++) {
                    objArr2[i2] = eyd3oxazgv.OooO0OO(i2);
                }
                return objArr2;
        }
    }
}
