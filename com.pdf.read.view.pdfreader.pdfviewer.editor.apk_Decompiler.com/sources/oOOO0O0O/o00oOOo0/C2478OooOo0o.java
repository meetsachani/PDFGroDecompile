package oOOO0O0O.o00OoOO0;

import android.util.Log;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;
import kotlin.Pair;
import oOOO0O0O.o00OoOo0.C2530Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00OoOO0.OooOo0o  reason: case insensitive filesystem */
public final class C2478OooOo0o {
    private final Map<Integer, TreeMap<Integer, C2530Wja3o2vx62>> migrations = new LinkedHashMap();

    public final Pair DxDJysLV5r(int i) {
        TreeMap treeMap = this.migrations.get(Integer.valueOf(i));
        if (treeMap == null) {
            return null;
        }
        return new Pair(treeMap, treeMap.keySet());
    }

    public final void HISPj7KHQ7(C2530Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "migration");
        Map<Integer, TreeMap<Integer, C2530Wja3o2vx62>> map = this.migrations;
        Integer valueOf = Integer.valueOf(wja3o2vx62.HISPj7KHQ7);
        TreeMap<Integer, C2530Wja3o2vx62> treeMap = map.get(valueOf);
        if (treeMap == null) {
            treeMap = new TreeMap<>();
            map.put(valueOf, treeMap);
        }
        TreeMap treeMap2 = treeMap;
        int i = wja3o2vx62.Wja3o2vx62;
        if (treeMap2.containsKey(Integer.valueOf(i))) {
            Log.w("ROOM", "Overriding migration " + treeMap2.get(Integer.valueOf(i)) + " with " + wja3o2vx62);
        }
        treeMap2.put(Integer.valueOf(i), wja3o2vx62);
    }

    public final Map Wja3o2vx62() {
        return this.migrations;
    }

    public final Pair eyd3OXAZgV(int i) {
        TreeMap treeMap = this.migrations.get(Integer.valueOf(i));
        if (treeMap == null) {
            return null;
        }
        return new Pair(treeMap, treeMap.descendingKeySet());
    }
}
