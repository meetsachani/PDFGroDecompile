package com.ping.comed.collect;

import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

public final class OooOOOO extends R7N8DF4OVS {
    private Iterator<Map.Entry<Object, AtomicInteger>> mapEntries;

    public OooOOOO(ConcurrentHashMultiset concurrentHashMultiset) {
        this.mapEntries = concurrentHashMultiset.countMap.entrySet().iterator();
    }

    public final Object HISPj7KHQ7() {
        while (this.mapEntries.hasNext()) {
            Map.Entry next = this.mapEntries.next();
            int i = ((AtomicInteger) next.getValue()).get();
            if (i != 0) {
                Object key = next.getKey();
                int i2 = C7001Ooooo00.HISPj7KHQ7;
                return new Multisets$ImmutableEntry(key, i);
            }
        }
        Wja3o2vx62();
        return null;
    }
}
