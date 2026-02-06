package com.ping.comed.collect;

import java.util.Map;
import oOOO0O0O.oOo00Oo0.C9836o0000ooO;

class RegularImmutableMultiset<E> extends ImmutableMultiset<E> {
    private final transient ImmutableMap<E, Integer> map;
    private final transient int size;

    public RegularImmutableMultiset(ImmutableMap<E, Integer> immutableMap, int i) {
        this.map = immutableMap;
        this.size = i;
    }

    public boolean contains(Object obj) {
        return this.map.containsKey(obj);
    }

    public int count(Object obj) {
        Integer num = this.map.get(obj);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public ImmutableSet<E> elementSet() {
        return this.map.keySet();
    }

    public C9836o0000ooO getEntry(int i) {
        Map.Entry entry = this.map.entrySet().asList().get(i);
        return C7001Ooooo00.eyd3OXAZgV(((Integer) entry.getValue()).intValue(), entry.getKey());
    }

    public int hashCode() {
        return this.map.hashCode();
    }

    public boolean isPartialView() {
        return this.map.isPartialView();
    }

    public int size() {
        return this.size;
    }
}
