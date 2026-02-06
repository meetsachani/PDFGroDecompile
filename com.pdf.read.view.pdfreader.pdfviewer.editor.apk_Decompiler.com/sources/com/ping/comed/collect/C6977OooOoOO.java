package com.ping.comed.collect;

import com.ping.comed.collect.ImmutableEnumMap;
import java.util.Iterator;
import java.util.Map;
import oOOO0O0O.oO00OOO.OooO0o;
import oOOO0O0O.oOo00Oo0.C9852o000OooO;

/* renamed from: com.ping.comed.collect.OooOoOO  reason: case insensitive filesystem */
public final class C6977OooOoOO extends C9852o000OooO {
    private final Iterator<Map.Entry<Enum<Object>, Object>> backingIterator;

    public C6977OooOoOO(ImmutableEnumMap.AnonymousClass2 r1) {
        this.backingIterator = ImmutableEnumMap.this.delegate.entrySet().iterator();
    }

    public final boolean hasNext() {
        return this.backingIterator.hasNext();
    }

    public final Object next() {
        Map.Entry next = this.backingIterator.next();
        Object key = next.getKey();
        Object value = next.getValue();
        OooO0o oooO0o = C6997OoooOOo.HISPj7KHQ7;
        return new ImmutableEntry(key, value);
    }
}
