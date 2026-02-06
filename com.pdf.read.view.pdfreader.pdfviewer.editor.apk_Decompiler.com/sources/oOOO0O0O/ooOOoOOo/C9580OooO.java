package oOOO0O0O.oOOoOoOO;

import com.ping.comed.collect.C6997OoooOOo;
import com.ping.comed.collect.C7003OooooO0;
import com.ping.comed.collect.ImmutableCollection;
import com.ping.comed.collect.ImmutableList;
import java.util.HashMap;
import oOOO0O0O.oO00OOO.OooO0o;

/* renamed from: oOOO0O0O.oOOoOoOO.OooO  reason: case insensitive filesystem */
public abstract class C9580OooO {
    public static final C9586OooO0o0 HISPj7KHQ7 = new C9586OooO0o0(0);
    public static final C9586OooO0o0 Wja3o2vx62 = new C9586OooO0o0(1);

    public abstract Object BsUTWEAMAI(Object obj);

    public abstract Class DxDJysLV5r(Object obj);

    public final int HISPj7KHQ7(Object obj, HashMap hashMap) {
        Integer num = (Integer) hashMap.get(this);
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
        OooO0o oooO0o = C6997OoooOOo.HISPj7KHQ7;
        HashMap hashMap = new HashMap();
        for (Object HISPj7KHQ72 : immutableCollection) {
            HISPj7KHQ7(HISPj7KHQ72, hashMap);
        }
        return new C9587OooO0oO(C7003OooooO0.natural().reverse(), hashMap).immutableSortedCopy(hashMap.keySet());
    }

    public abstract Iterable eyd3OXAZgV(Object obj);
}
