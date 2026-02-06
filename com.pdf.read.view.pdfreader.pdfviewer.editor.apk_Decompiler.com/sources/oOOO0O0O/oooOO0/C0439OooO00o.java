package oOOO0O0O.OooOo0;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import oOOO0O0O.OoooOo0.C0796Wja3o2vx62;
import oOOO0O0O.OoooOo0.C0798eyd3OXAZgV;

/* renamed from: oOOO0O0O.OooOo0.OooO00o  reason: case insensitive filesystem */
public final class C0439OooO00o implements Set {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C0439OooO00o(Object obj, int i) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
    }

    public final boolean add(Object obj) {
        switch (this.o0000OO0) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                throw new UnsupportedOperationException();
            case 1:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    public final boolean addAll(Collection collection) {
        switch (this.o0000OO0) {
            case 0:
                C0442OooO0Oo oooO0Oo = (C0442OooO0Oo) this.o0000OO;
                int DxDJysLV5r = oooO0Oo.DxDJysLV5r();
                Iterator it2 = collection.iterator();
                while (it2.hasNext()) {
                    Map.Entry entry = (Map.Entry) it2.next();
                    oooO0Oo.cWbN6pumKk(entry.getKey(), entry.getValue());
                }
                return DxDJysLV5r != oooO0Oo.DxDJysLV5r();
            case 1:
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
            case 1:
                ((C0442OooO0Oo) this.o0000OO).HISPj7KHQ7();
                return;
            default:
                ((C0798eyd3OXAZgV) this.o0000OO).clear();
                return;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0022, code lost:
        r5 = (java.util.Map.Entry) r5;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean contains(java.lang.Object r5) {
        /*
            r4 = this;
            int r0 = r4.o0000OO0
            switch(r0) {
                case 0: goto L_0x001c;
                case 1: goto L_0x000e;
                default: goto L_0x0005;
            }
        L_0x0005:
            java.lang.Object r0 = r4.o0000OO
            oOOO0O0O.OoooOo0.eyd3OXAZgV r0 = (oOOO0O0O.OoooOo0.C0798eyd3OXAZgV) r0
            boolean r5 = r0.containsKey(r5)
            return r5
        L_0x000e:
            java.lang.Object r0 = r4.o0000OO
            oOOO0O0O.OooOo0.OooO0Oo r0 = (oOOO0O0O.OooOo0.C0442OooO0Oo) r0
            int r5 = r0.BsUTWEAMAI(r5)
            if (r5 < 0) goto L_0x001a
            r5 = 1
            goto L_0x001b
        L_0x001a:
            r5 = 0
        L_0x001b:
            return r5
        L_0x001c:
            boolean r0 = r5 instanceof java.util.Map.Entry
            r1 = 0
            if (r0 != 0) goto L_0x0022
            goto L_0x0047
        L_0x0022:
            java.util.Map$Entry r5 = (java.util.Map.Entry) r5
            java.lang.Object r0 = r5.getKey()
            java.lang.Object r2 = r4.o0000OO
            oOOO0O0O.OooOo0.OooO0Oo r2 = (oOOO0O0O.OooOo0.C0442OooO0Oo) r2
            int r0 = r2.BsUTWEAMAI(r0)
            if (r0 >= 0) goto L_0x0033
            goto L_0x0047
        L_0x0033:
            r3 = 1
            java.lang.Object r0 = r2.Wja3o2vx62(r0, r3)
            java.lang.Object r5 = r5.getValue()
            if (r0 == r5) goto L_0x0046
            if (r0 == 0) goto L_0x0047
            boolean r5 = r0.equals(r5)
            if (r5 == 0) goto L_0x0047
        L_0x0046:
            r1 = r3
        L_0x0047:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.OooOo0.C0439OooO00o.contains(java.lang.Object):boolean");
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
            case 1:
                Map eyd3OXAZgV = ((C0442OooO0Oo) this.o0000OO).eyd3OXAZgV();
                for (Object containsKey : collection) {
                    if (!eyd3OXAZgV.containsKey(containsKey)) {
                        return false;
                    }
                }
                return true;
            default:
                return ((C0798eyd3OXAZgV) this.o0000OO).OooO0Oo(collection);
        }
    }

    public final boolean equals(Object obj) {
        switch (this.o0000OO0) {
            case 0:
                return C0442OooO0Oo.OooO00o(this, obj);
            case 1:
                return C0442OooO0Oo.OooO00o(this, obj);
            default:
                if (this == obj) {
                    return true;
                }
                if (obj instanceof Set) {
                    Set set = (Set) obj;
                    try {
                        if (size() == set.size() && containsAll(set)) {
                            return true;
                        }
                    } catch (ClassCastException | NullPointerException unused) {
                    }
                }
                return false;
        }
    }

    public final int hashCode() {
        switch (this.o0000OO0) {
            case 0:
                C0442OooO0Oo oooO0Oo = (C0442OooO0Oo) this.o0000OO;
                int i = 0;
                for (int DxDJysLV5r = oooO0Oo.DxDJysLV5r() - 1; DxDJysLV5r >= 0; DxDJysLV5r--) {
                    Object Wja3o2vx62 = oooO0Oo.Wja3o2vx62(DxDJysLV5r, 0);
                    Object Wja3o2vx622 = oooO0Oo.Wja3o2vx62(DxDJysLV5r, 1);
                    i += (Wja3o2vx62 == null ? 0 : Wja3o2vx62.hashCode()) ^ (Wja3o2vx622 == null ? 0 : Wja3o2vx622.hashCode());
                }
                return i;
            case 1:
                C0442OooO0Oo oooO0Oo2 = (C0442OooO0Oo) this.o0000OO;
                int i2 = 0;
                for (int DxDJysLV5r2 = oooO0Oo2.DxDJysLV5r() - 1; DxDJysLV5r2 >= 0; DxDJysLV5r2--) {
                    Object Wja3o2vx623 = oooO0Oo2.Wja3o2vx62(DxDJysLV5r2, 0);
                    i2 += Wja3o2vx623 == null ? 0 : Wja3o2vx623.hashCode();
                }
                return i2;
            default:
                C0798eyd3OXAZgV eyd3oxazgv = (C0798eyd3OXAZgV) this.o0000OO;
                int i3 = 0;
                for (int size = eyd3oxazgv.size() - 1; size >= 0; size--) {
                    Object SJowARcXwM = eyd3oxazgv.SJowARcXwM(size);
                    i3 += SJowARcXwM == null ? 0 : SJowARcXwM.hashCode();
                }
                return i3;
        }
    }

    public final boolean isEmpty() {
        switch (this.o0000OO0) {
            case 0:
                return ((C0442OooO0Oo) this.o0000OO).DxDJysLV5r() == 0;
            case 1:
                return ((C0442OooO0Oo) this.o0000OO).DxDJysLV5r() == 0;
            default:
                return ((C0798eyd3OXAZgV) this.o0000OO).isEmpty();
        }
    }

    public final Iterator iterator() {
        switch (this.o0000OO0) {
            case 0:
                return new C0440OooO0O0((C0442OooO0Oo) this.o0000OO);
            case 1:
                return new C0447OyIbF7L6XB((C0442OooO0Oo) this.o0000OO, 0);
            default:
                return new C0796Wja3o2vx62((C0798eyd3OXAZgV) this.o0000OO, 0);
        }
    }

    public final boolean remove(Object obj) {
        switch (this.o0000OO0) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                C0442OooO0Oo oooO0Oo = (C0442OooO0Oo) this.o0000OO;
                int BsUTWEAMAI = oooO0Oo.BsUTWEAMAI(obj);
                if (BsUTWEAMAI < 0) {
                    return false;
                }
                oooO0Oo.SJowARcXwM(BsUTWEAMAI);
                return true;
            default:
                C0798eyd3OXAZgV eyd3oxazgv = (C0798eyd3OXAZgV) this.o0000OO;
                int R7N8DF4OVS = eyd3oxazgv.R7N8DF4OVS(obj);
                if (R7N8DF4OVS < 0) {
                    return false;
                }
                eyd3oxazgv.OooO00o(R7N8DF4OVS);
                return true;
        }
    }

    public final boolean removeAll(Collection collection) {
        switch (this.o0000OO0) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                Map eyd3OXAZgV = ((C0442OooO0Oo) this.o0000OO).eyd3OXAZgV();
                int size = eyd3OXAZgV.size();
                for (Object remove : collection) {
                    eyd3OXAZgV.remove(remove);
                }
                return size != eyd3OXAZgV.size();
            default:
                return ((C0798eyd3OXAZgV) this.o0000OO).OooO0o0(collection);
        }
    }

    public final boolean retainAll(Collection collection) {
        switch (this.o0000OO0) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                return C0442OooO0Oo.OooO0O0(((C0442OooO0Oo) this.o0000OO).eyd3OXAZgV(), collection);
            default:
                return ((C0798eyd3OXAZgV) this.o0000OO).OooO0o(collection);
        }
    }

    public final int size() {
        switch (this.o0000OO0) {
            case 0:
                return ((C0442OooO0Oo) this.o0000OO).DxDJysLV5r();
            case 1:
                return ((C0442OooO0Oo) this.o0000OO).DxDJysLV5r();
            default:
                return ((C0798eyd3OXAZgV) this.o0000OO).size();
        }
    }

    public final Object[] toArray(Object[] objArr) {
        switch (this.o0000OO0) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                return ((C0442OooO0Oo) this.o0000OO).OooO0OO(0, objArr);
            default:
                C0798eyd3OXAZgV eyd3oxazgv = (C0798eyd3OXAZgV) this.o0000OO;
                int size = eyd3oxazgv.size();
                if (objArr.length < size) {
                    objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), size);
                }
                for (int i = 0; i < size; i++) {
                    objArr[i] = eyd3oxazgv.SJowARcXwM(i);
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
                throw new UnsupportedOperationException();
            case 1:
                C0442OooO0Oo oooO0Oo = (C0442OooO0Oo) this.o0000OO;
                int DxDJysLV5r = oooO0Oo.DxDJysLV5r();
                Object[] objArr = new Object[DxDJysLV5r];
                for (int i = 0; i < DxDJysLV5r; i++) {
                    objArr[i] = oooO0Oo.Wja3o2vx62(i, 0);
                }
                return objArr;
            default:
                C0798eyd3OXAZgV eyd3oxazgv = (C0798eyd3OXAZgV) this.o0000OO;
                int size = eyd3oxazgv.size();
                Object[] objArr2 = new Object[size];
                for (int i2 = 0; i2 < size; i2++) {
                    objArr2[i2] = eyd3oxazgv.SJowARcXwM(i2);
                }
                return objArr2;
        }
    }
}
