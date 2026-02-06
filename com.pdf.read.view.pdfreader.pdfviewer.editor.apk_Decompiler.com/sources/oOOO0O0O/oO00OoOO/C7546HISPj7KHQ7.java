package oOOO0O0O.oO00ooOO;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import oOOO0O0O.o0ooO00O.C6668Wja3o2vx62;
import oOOO0O0O.oO00ooO0.C7544HISPj7KHQ7;

/* renamed from: oOOO0O0O.oO00ooOO.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C7546HISPj7KHQ7 {
    private static final C7544HISPj7KHQ7 NOOP_FUNCTION = new C6668Wja3o2vx62(26);

    public static boolean BsUTWEAMAI(Collection collection) {
        return !DxDJysLV5r(collection);
    }

    public static boolean DxDJysLV5r(Collection collection) {
        return collection == null || collection.isEmpty();
    }

    public static ArrayList HISPj7KHQ7(List list) {
        if (list == null) {
            return new ArrayList();
        }
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList(list);
        ArrayList arrayList = new ArrayList(copyOnWriteArrayList.size());
        Iterator it2 = copyOnWriteArrayList.iterator();
        while (it2.hasNext()) {
            arrayList.add(it2.next());
        }
        return arrayList;
    }

    public static HashMap Wja3o2vx62(Map map) {
        if (map == null) {
            return new HashMap();
        }
        Map synchronizedMap = Collections.synchronizedMap(map);
        HashMap hashMap = new HashMap();
        hashMap.putAll(synchronizedMap);
        return hashMap;
    }

    public static List eyd3OXAZgV(List list) {
        return DxDJysLV5r(list) ? new ArrayList() : list;
    }
}
