package oOOO0O0O.o0OoooOo;

import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.o0Oo0oo;
import java.util.HashMap;

/* renamed from: oOOO0O0O.o0OoooOo.OooOO0  reason: case insensitive filesystem */
public abstract class C5501OooOO0 {
    public static final C5497OooO0o HISPj7KHQ7 = new C5497OooO0o(0);
    public static final C5497OooO0o Wja3o2vx62 = new C5497OooO0o(1);

    public abstract Object BsUTWEAMAI(Object obj);

    public abstract Class DxDJysLV5r(Object obj);

    public final int HISPj7KHQ7(Object obj, HashMap hashMap) {
        Integer num = (Integer) hashMap.get(obj);
        if (num != null) {
            return num.intValue();
        }
        int isInterface = DxDJysLV5r(obj).isInterface();
        for (Object HISPj7KHQ72 : eyd3OXAZgV(obj)) {
            isInterface = Math.max(isInterface, HISPj7KHQ7(HISPj7KHQ72, hashMap));
        }
        Object BsUTWEAMAI = BsUTWEAMAI(obj);
        if (BsUTWEAMAI != null) {
            isInterface = Math.max(isInterface, HISPj7KHQ7(BsUTWEAMAI, hashMap));
        }
        int i = isInterface + 1;
        hashMap.put(obj, Integer.valueOf(i));
        return i;
    }

    public ImmutableList Wja3o2vx62(ImmutableCollection immutableCollection) {
        HashMap hashMap = new HashMap();
        for (Object HISPj7KHQ72 : immutableCollection) {
            HISPj7KHQ7(HISPj7KHQ72, hashMap);
        }
        return new C5500OooO0oo(o0Oo0oo.natural().reverse(), hashMap).immutableSortedCopy(hashMap.keySet());
    }

    public abstract Iterable eyd3OXAZgV(Object obj);
}
