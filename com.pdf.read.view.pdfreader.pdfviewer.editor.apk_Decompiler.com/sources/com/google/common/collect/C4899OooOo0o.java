package com.google.common.collect;

import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.google.common.collect.OooOo0o  reason: case insensitive filesystem */
public final class C4899OooOo0o extends R7N8DF4OVS {
    private final Iterator<Map.Entry<Object, AtomicInteger>> mapEntries;

    public C4899OooOo0o(ConcurrentHashMultiset concurrentHashMultiset) {
        this.mapEntries = concurrentHashMultiset.countMap.entrySet().iterator();
    }

    public final Object HISPj7KHQ7() {
        while (this.mapEntries.hasNext()) {
            Map.Entry next = this.mapEntries.next();
            int i = ((AtomicInteger) next.getValue()).get();
            if (i != 0) {
                return new Multisets$ImmutableEntry(next.getKey(), i);
            }
        }
        Wja3o2vx62();
        return null;
    }
}
