package com.ping.comed.collect;

import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;
import java.util.Set;
import java.util.SortedSet;

public abstract class o0ooOOo {
    public static Set HISPj7KHQ7(Set set, Object obj) {
        return set instanceof SortedSet ? new Synchronized$SynchronizedSortedSet((SortedSet) set, obj) : new Synchronized$SynchronizedSet(set, obj);
    }

    public static Collection Wja3o2vx62(Object obj, Collection collection) {
        return collection instanceof SortedSet ? new Synchronized$SynchronizedSortedSet((SortedSet) collection, obj) : collection instanceof Set ? new Synchronized$SynchronizedSet((Set) collection, obj) : collection instanceof List ? eyd3OXAZgV(obj, (List) collection) : new Synchronized$SynchronizedCollection(collection, obj);
    }

    public static List eyd3OXAZgV(Object obj, List list) {
        return list instanceof RandomAccess ? new Synchronized$SynchronizedRandomAccessList(list, obj) : new Synchronized$SynchronizedList(list, obj);
    }
}
