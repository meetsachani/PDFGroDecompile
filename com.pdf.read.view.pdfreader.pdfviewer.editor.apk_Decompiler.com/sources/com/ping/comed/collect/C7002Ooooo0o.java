package com.ping.comed.collect;

import com.ping.comed.collect.MapMakerInternalMap;
import java.util.Map;
import oOOO0O0O.o0ooOO.C3471R7N8DF4OVS;

/* renamed from: com.ping.comed.collect.Ooooo0o  reason: case insensitive filesystem */
public final class C7002Ooooo0o extends C7003OooooO0 {
    private Map<Object, Integer> uids;

    public C7002Ooooo0o() {
        C6989Oooo0oO oooo0oO = new C6989Oooo0oO();
        oooo0oO.OooOo0(MapMakerInternalMap.Strength.WEAK);
        C3471R7N8DF4OVS r7n8df4ovs = new C3471R7N8DF4OVS(25);
        this.uids = oooo0oO.o0000o0o == null ? new MapMaker$ComputingMapAdapter<>(oooo0oO, r7n8df4ovs) : new MapMaker$NullComputingConcurrentMap<>(oooo0oO, r7n8df4ovs);
    }

    public final int compare(Object obj, Object obj2) {
        if (obj == obj2) {
            return 0;
        }
        if (obj == null) {
            return -1;
        }
        if (obj2 == null) {
            return 1;
        }
        int identityHashCode = System.identityHashCode(obj);
        int identityHashCode2 = System.identityHashCode(obj2);
        if (identityHashCode != identityHashCode2) {
            return identityHashCode < identityHashCode2 ? -1 : 1;
        }
        int compareTo = this.uids.get(obj).compareTo(this.uids.get(obj2));
        if (compareTo != 0) {
            return compareTo;
        }
        throw new AssertionError();
    }

    public final String toString() {
        return "Ordering.arbitrary()";
    }
}
