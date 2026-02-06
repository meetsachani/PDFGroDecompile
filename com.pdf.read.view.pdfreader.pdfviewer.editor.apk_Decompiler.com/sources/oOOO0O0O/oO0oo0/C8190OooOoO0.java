package oOOO0O0O.oO0oO0;

import java.util.Collections;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Pair;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.oO0oO0.OooOoO0  reason: case insensitive filesystem */
public abstract class C8190OooOoO0 {
    private static final int INT_MAX_POWER_OF_TWO = 1073741824;

    public static final Map DxDJysLV5r(Map map) {
        C8255OooO0o0.OooOOO0(map, "<this>");
        Map.Entry entry = (Map.Entry) map.entrySet().iterator().next();
        Map singletonMap = Collections.singletonMap(entry.getKey(), entry.getValue());
        C8255OooO0o0.OooOO0o(singletonMap, "with(...)");
        return singletonMap;
    }

    public static Object HISPj7KHQ7(Object obj, Map map) {
        C8255OooO0o0.OooOOO0(map, "<this>");
        if (map instanceof C8188OooOo0o) {
            return ((C8188OooOo0o) map).Wja3o2vx62();
        }
        Object obj2 = map.get(obj);
        if (obj2 != null || map.containsKey(obj)) {
            return obj2;
        }
        throw new NoSuchElementException("Key " + obj + " is missing in the map.");
    }

    public static int Wja3o2vx62(int i) {
        if (i < 0) {
            return i;
        }
        if (i < 3) {
            return i + 1;
        }
        if (i < 1073741824) {
            return (int) ((((float) i) / 0.75f) + 1.0f);
        }
        return Integer.MAX_VALUE;
    }

    public static Map eyd3OXAZgV(Pair pair) {
        C8255OooO0o0.OooOOO0(pair, "pair");
        Map singletonMap = Collections.singletonMap(pair.getFirst(), pair.getSecond());
        C8255OooO0o0.OooOO0o(singletonMap, "singletonMap(...)");
        return singletonMap;
    }
}
