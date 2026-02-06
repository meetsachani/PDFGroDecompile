package oOOO0O0O.oOo00Oo0;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import com.ping.comed.base.BsUTWEAMAI;
import java.util.Collection;
import java.util.Iterator;
import oOOO0O0O.oO00OOO.OooO0OO;
import oOOO0O0O.oO00OOO.OooOO0O;

public abstract class o0OOO0o {
    private static final Iterator<Object> EMPTY_MODIFIABLE_ITERATOR = new Object();
    public static final oo000o HISPj7KHQ7 = new Object();

    public static C9853o000Oooo BsUTWEAMAI(Object[] objArr, int i, int i2, int i3) {
        C6887OooO0oo.OooO(i2 >= 0);
        C6887OooO0oo.OooOOOo(i, i + i2, objArr.length);
        C6887OooO0oo.OooOOOO(i3, i2);
        return i2 == 0 ? HISPj7KHQ7 : new C9856o00o0O(objArr, i2, i3, i);
    }

    public static Iterator DxDJysLV5r() {
        return EMPTY_MODIFIABLE_ITERATOR;
    }

    public static boolean HISPj7KHQ7(Collection collection, Iterator it2) {
        collection.getClass();
        it2.getClass();
        boolean z = false;
        while (it2.hasNext()) {
            z |= collection.add(it2.next());
        }
        return z;
    }

    public static o0ooOOo R7N8DF4OVS(Iterator it2, OooO0OO oooO0OO) {
        oooO0OO.getClass();
        return new o0ooOOo(it2, oooO0OO);
    }

    public static void Wja3o2vx62(Iterator it2) {
        it2.getClass();
        while (it2.hasNext()) {
            it2.next();
            it2.remove();
        }
    }

    public static boolean eyd3OXAZgV(Object obj, Iterator it2) {
        OooOO0O DxDJysLV5r = BsUTWEAMAI.DxDJysLV5r(obj);
        C6887OooO0oo.OooOOO(DxDJysLV5r, "predicate");
        int i = 0;
        while (true) {
            if (!it2.hasNext()) {
                i = -1;
                break;
            } else if (DxDJysLV5r.apply(it2.next())) {
                break;
            } else {
                i++;
            }
        }
        return i != -1;
    }
}
