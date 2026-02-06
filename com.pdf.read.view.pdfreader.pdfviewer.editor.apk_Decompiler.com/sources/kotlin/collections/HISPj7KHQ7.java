package kotlin.collections;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import oOOO0O0O.oO0oO0.C8190OooOoO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOoo.C8309OooO;
import oOOO0O0O.oO0oOOoo.C8318OooOO0;

public abstract class HISPj7KHQ7 extends C8190OooOoO0 {
    public static Map BsUTWEAMAI() {
        EmptyMap emptyMap = EmptyMap.INSTANCE;
        C8255OooO0o0.OooOO0O(emptyMap, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.emptyMap, V of kotlin.collections.MapsKt__MapsKt.emptyMap>");
        return emptyMap;
    }

    public static LinkedHashMap OooO00o(Map map, Map map2) {
        C8255OooO0o0.OooOOO0(map, "<this>");
        C8255OooO0o0.OooOOO0(map2, "map");
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.putAll(map2);
        return linkedHashMap;
    }

    public static final void OooO0O0(HashMap hashMap, Pair[] pairArr) {
        for (Pair pair : pairArr) {
            hashMap.put(pair.component1(), pair.component2());
        }
    }

    public static Map OooO0OO(ArrayList arrayList) {
        int size = arrayList.size();
        if (size == 0) {
            return BsUTWEAMAI();
        }
        if (size == 1) {
            return C8190OooOoO0.eyd3OXAZgV((Pair) arrayList.get(0));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(C8190OooOoO0.Wja3o2vx62(arrayList.size()));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Pair pair = (Pair) it2.next();
            linkedHashMap.put(pair.component1(), pair.component2());
        }
        return linkedHashMap;
    }

    public static Map OooO0Oo(Map map) {
        C8255OooO0o0.OooOOO0(map, "<this>");
        int size = map.size();
        return size != 0 ? size != 1 ? OooO0o(map) : C8190OooOoO0.DxDJysLV5r(map) : BsUTWEAMAI();
    }

    public static LinkedHashMap OooO0o(Map map) {
        C8255OooO0o0.OooOOO0(map, "<this>");
        return new LinkedHashMap(map);
    }

    public static Map OooO0o0(C8318OooOO0 oooOO0) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C8309OooO oooO = new C8309OooO(oooOO0);
        while (oooO.hasNext()) {
            Pair pair = (Pair) oooO.next();
            linkedHashMap.put(pair.component1(), pair.component2());
        }
        int size = linkedHashMap.size();
        return size != 0 ? size != 1 ? linkedHashMap : C8190OooOoO0.DxDJysLV5r(linkedHashMap) : BsUTWEAMAI();
    }

    public static LinkedHashMap OyIbF7L6XB(Pair... pairArr) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(C8190OooOoO0.Wja3o2vx62(pairArr.length));
        OooO0O0(linkedHashMap, pairArr);
        return linkedHashMap;
    }

    public static Object R7N8DF4OVS(Object obj, Map map) {
        C8255OooO0o0.OooOOO0(map, "<this>");
        return C8190OooOoO0.HISPj7KHQ7(obj, map);
    }

    public static Map SJowARcXwM(Pair... pairArr) {
        if (pairArr.length <= 0) {
            return BsUTWEAMAI();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(C8190OooOoO0.Wja3o2vx62(pairArr.length));
        OooO0O0(linkedHashMap, pairArr);
        return linkedHashMap;
    }

    public static HashMap cWbN6pumKk(Pair... pairArr) {
        HashMap hashMap = new HashMap(C8190OooOoO0.Wja3o2vx62(pairArr.length));
        OooO0O0(hashMap, pairArr);
        return hashMap;
    }
}
