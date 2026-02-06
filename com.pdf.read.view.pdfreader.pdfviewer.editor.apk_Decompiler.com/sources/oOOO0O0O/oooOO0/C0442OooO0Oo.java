package oOOO0O0O.OooOo0;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* renamed from: oOOO0O0O.OooOo0.OooO0Oo  reason: case insensitive filesystem */
public abstract class C0442OooO0Oo {
    public C0439OooO00o HISPj7KHQ7;
    public C0439OooO00o Wja3o2vx62;
    public C0441OooO0OO eyd3OXAZgV;

    public static boolean OooO00o(Set set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set2 = (Set) obj;
            try {
                return set.size() == set2.size() && set.containsAll(set2);
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    public static boolean OooO0O0(Map map, Collection collection) {
        int size = map.size();
        Iterator it2 = map.keySet().iterator();
        while (it2.hasNext()) {
            if (!collection.contains(it2.next())) {
                it2.remove();
            }
        }
        return size != map.size();
    }

    public abstract int BsUTWEAMAI(Object obj);

    public abstract int DxDJysLV5r();

    public abstract void HISPj7KHQ7();

    public final Object[] OooO0OO(int i, Object[] objArr) {
        int DxDJysLV5r = DxDJysLV5r();
        if (objArr.length < DxDJysLV5r) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), DxDJysLV5r);
        }
        for (int i2 = 0; i2 < DxDJysLV5r; i2++) {
            objArr[i2] = Wja3o2vx62(i2, i);
        }
        if (objArr.length > DxDJysLV5r) {
            objArr[DxDJysLV5r] = null;
        }
        return objArr;
    }

    public abstract Object OyIbF7L6XB(int i, Object obj);

    public abstract int R7N8DF4OVS(Object obj);

    public abstract void SJowARcXwM(int i);

    public abstract Object Wja3o2vx62(int i, int i2);

    public abstract void cWbN6pumKk(Object obj, Object obj2);

    public abstract Map eyd3OXAZgV();
}
