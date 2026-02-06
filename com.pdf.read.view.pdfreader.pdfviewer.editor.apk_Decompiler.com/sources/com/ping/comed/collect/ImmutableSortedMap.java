package com.ping.comed.collect;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import com.ping.comed.collect.ImmutableMap;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Map;
import java.util.SortedMap;
import oOOO0O0O.oO00OOO.OooO0o;
import oOOO0O0O.oOo00Oo0.C9806Ooooo0o;
import oOOO0O0O.oOo00Oo0.C9862ooOO;

public abstract class ImmutableSortedMap<K, V> extends ImmutableSortedMapFauxverideShim<K, V> implements SortedMap<K, V> {
    private static final ImmutableSortedMap<Comparable, Object> NATURAL_EMPTY_MAP;
    private static final Comparator<Comparable> NATURAL_ORDER;
    private static final long serialVersionUID = 0;
    private transient ImmutableSortedMap<K, V> descendingMap;

    public static class SerializedForm extends ImmutableMap.SerializedForm {
        private static final long serialVersionUID = 0;
        private final Comparator<Object> comparator;

        public SerializedForm(ImmutableSortedMap<?, ?> immutableSortedMap) {
            super(immutableSortedMap);
            this.comparator = immutableSortedMap.comparator();
        }

        public Object readResolve() {
            return createMap(new C9862ooOO(this.comparator));
        }
    }

    static {
        C7003OooooO0 natural = C7003OooooO0.natural();
        NATURAL_ORDER = natural;
        NATURAL_EMPTY_MAP = new EmptyImmutableSortedMap(natural);
    }

    public ImmutableSortedMap() {
    }

    public static <K, V> ImmutableSortedMap<K, V> copyOf(Map<? extends K, ? extends V> map) {
        return copyOfInternal(map, C7003OooooO0.natural());
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0029 A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static <K, V> com.ping.comed.collect.ImmutableSortedMap<K, V> copyOfInternal(java.util.Map<? extends K, ? extends V> r4, java.util.Comparator<? super K> r5) {
        /*
            boolean r0 = r4 instanceof java.util.SortedMap
            r1 = 0
            if (r0 == 0) goto L_0x0019
            r0 = r4
            java.util.SortedMap r0 = (java.util.SortedMap) r0
            java.util.Comparator r0 = r0.comparator()
            if (r0 != 0) goto L_0x0014
            java.util.Comparator<java.lang.Comparable> r0 = NATURAL_ORDER
            if (r5 != r0) goto L_0x0019
            r0 = 1
            goto L_0x001a
        L_0x0014:
            boolean r0 = r5.equals(r0)
            goto L_0x001a
        L_0x0019:
            r0 = r1
        L_0x001a:
            if (r0 == 0) goto L_0x002a
            boolean r2 = r4 instanceof com.ping.comed.collect.ImmutableSortedMap
            if (r2 == 0) goto L_0x002a
            r2 = r4
            com.ping.comed.collect.ImmutableSortedMap r2 = (com.ping.comed.collect.ImmutableSortedMap) r2
            boolean r3 = r2.isPartialView()
            if (r3 != 0) goto L_0x002a
            return r2
        L_0x002a:
            java.util.Set r4 = r4.entrySet()
            java.util.Map$Entry[] r1 = new java.util.Map.Entry[r1]
            java.lang.Object[] r4 = r4.toArray(r1)
            java.util.Map$Entry[] r4 = (java.util.Map.Entry[]) r4
            int r1 = r4.length
            com.ping.comed.collect.ImmutableSortedMap r4 = fromEntries(r5, r0, r1, r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ping.comed.collect.ImmutableSortedMap.copyOfInternal(java.util.Map, java.util.Comparator):com.ping.comed.collect.ImmutableSortedMap");
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [java.util.Map, java.util.SortedMap<K, ? extends V>, java.util.SortedMap] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static <K, V> com.ping.comed.collect.ImmutableSortedMap<K, V> copyOfSorted(java.util.SortedMap<K, ? extends V> r1) {
        /*
            java.util.Comparator r0 = r1.comparator()
            if (r0 != 0) goto L_0x0008
            java.util.Comparator<java.lang.Comparable> r0 = NATURAL_ORDER
        L_0x0008:
            com.ping.comed.collect.ImmutableSortedMap r1 = copyOfInternal(r1, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ping.comed.collect.ImmutableSortedMap.copyOfSorted(java.util.SortedMap):com.ping.comed.collect.ImmutableSortedMap");
    }

    public static <K, V> ImmutableSortedMap<K, V> emptyMap(Comparator<? super K> comparator) {
        return C7003OooooO0.natural().equals(comparator) ? of() : new EmptyImmutableSortedMap(comparator);
    }

    public static <K, V> ImmutableSortedMap<K, V> from(ImmutableSortedSet<K> immutableSortedSet, ImmutableList<V> immutableList) {
        return immutableSortedSet.isEmpty() ? emptyMap(immutableSortedSet.comparator()) : new RegularImmutableSortedMap((RegularImmutableSortedSet) immutableSortedSet, immutableList);
    }

    public static <K, V> ImmutableSortedMap<K, V> fromEntries(Comparator<? super K> comparator, boolean z, int i, Map.Entry<K, V>... entryArr) {
        for (int i2 = 0; i2 < i; i2++) {
            Map.Entry<K, V> entry = entryArr[i2];
            entryArr[i2] = ImmutableMap.entryOf(entry.getKey(), entry.getValue());
        }
        if (!z) {
            sortEntries(comparator, i, entryArr);
            validateEntries(i, entryArr, comparator);
        }
        return fromSortedEntries(comparator, i, entryArr);
    }

    public static <K, V> ImmutableSortedMap<K, V> fromSortedEntries(Comparator<? super K> comparator, int i, Map.Entry<K, V>[] entryArr) {
        if (i == 0) {
            return emptyMap(comparator);
        }
        C9806Ooooo0o builder = ImmutableList.builder();
        C9806Ooooo0o builder2 = ImmutableList.builder();
        for (int i2 = 0; i2 < i; i2++) {
            Map.Entry<K, V> entry = entryArr[i2];
            builder.OooOo00(entry.getKey());
            builder2.OooOo00(entry.getValue());
        }
        return new RegularImmutableSortedMap(new RegularImmutableSortedSet(builder.OooOo0(), comparator), builder2.OooOo0());
    }

    public static <K extends Comparable<?>, V> C9862ooOO naturalOrder() {
        return new C9862ooOO(C7003OooooO0.natural());
    }

    public static <K, V> ImmutableSortedMap<K, V> of() {
        return NATURAL_EMPTY_MAP;
    }

    public static <K, V> C9862ooOO orderedBy(Comparator<K> comparator) {
        return new C9862ooOO(comparator);
    }

    public static <K extends Comparable<?>, V> C9862ooOO reverseOrder() {
        return new C9862ooOO(C7003OooooO0.natural().reverse());
    }

    private static <K, V> void sortEntries(Comparator<? super K> comparator, int i, Map.Entry<K, V>[] entryArr) {
        Arrays.sort(entryArr, 0, i, C7003OooooO0.from(comparator).onKeys());
    }

    private static <K, V> void validateEntries(int i, Map.Entry<K, V>[] entryArr, Comparator<? super K> comparator) {
        for (int i2 = 1; i2 < i; i2++) {
            int i3 = i2 - 1;
            ImmutableMap.checkNoConflict(comparator.compare(entryArr[i3].getKey(), entryArr[i2].getKey()) != 0, "key", entryArr[i3], entryArr[i2]);
        }
    }

    public Map.Entry<K, V> ceilingEntry(K k) {
        return tailMap(k, true).firstEntry();
    }

    public K ceilingKey(K k) {
        Map.Entry ceilingEntry = ceilingEntry(k);
        OooO0o oooO0o = C6997OoooOOo.HISPj7KHQ7;
        if (ceilingEntry == null) {
            return null;
        }
        return ceilingEntry.getKey();
    }

    public Comparator<? super K> comparator() {
        return keySet().comparator();
    }

    public boolean containsValue(Object obj) {
        return values().contains(obj);
    }

    public abstract ImmutableSortedMap<K, V> createDescendingMap();

    public ImmutableSortedSet<K> descendingKeySet() {
        return keySet().descendingSet();
    }

    public ImmutableSortedMap<K, V> descendingMap() {
        ImmutableSortedMap<K, V> immutableSortedMap = this.descendingMap;
        if (immutableSortedMap != null) {
            return immutableSortedMap;
        }
        ImmutableSortedMap<K, V> createDescendingMap = createDescendingMap();
        this.descendingMap = createDescendingMap;
        return createDescendingMap;
    }

    public ImmutableSet<Map.Entry<K, V>> entrySet() {
        return super.entrySet();
    }

    public Map.Entry<K, V> firstEntry() {
        if (isEmpty()) {
            return null;
        }
        return (Map.Entry) entrySet().asList().get(0);
    }

    public K firstKey() {
        return keySet().first();
    }

    public Map.Entry<K, V> floorEntry(K k) {
        return headMap(k, true).lastEntry();
    }

    public K floorKey(K k) {
        Map.Entry floorEntry = floorEntry(k);
        OooO0o oooO0o = C6997OoooOOo.HISPj7KHQ7;
        if (floorEntry == null) {
            return null;
        }
        return floorEntry.getKey();
    }

    public ImmutableSortedMap<K, V> headMap(K k) {
        return headMap(k, false);
    }

    public abstract ImmutableSortedMap<K, V> headMap(K k, boolean z);

    public Map.Entry<K, V> higherEntry(K k) {
        return tailMap(k, false).firstEntry();
    }

    public K higherKey(K k) {
        Map.Entry higherEntry = higherEntry(k);
        OooO0o oooO0o = C6997OoooOOo.HISPj7KHQ7;
        if (higherEntry == null) {
            return null;
        }
        return higherEntry.getKey();
    }

    public boolean isPartialView() {
        return keySet().isPartialView() || values().isPartialView();
    }

    public abstract ImmutableSortedSet<K> keySet();

    public Map.Entry<K, V> lastEntry() {
        if (isEmpty()) {
            return null;
        }
        return (Map.Entry) entrySet().asList().get(size() - 1);
    }

    public K lastKey() {
        return keySet().last();
    }

    public Map.Entry<K, V> lowerEntry(K k) {
        return headMap(k, false).lastEntry();
    }

    public K lowerKey(K k) {
        Map.Entry lowerEntry = lowerEntry(k);
        OooO0o oooO0o = C6997OoooOOo.HISPj7KHQ7;
        if (lowerEntry == null) {
            return null;
        }
        return lowerEntry.getKey();
    }

    public ImmutableSortedSet<K> navigableKeySet() {
        return keySet();
    }

    @Deprecated
    public final Map.Entry<K, V> pollFirstEntry() {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public final Map.Entry<K, V> pollLastEntry() {
        throw new UnsupportedOperationException();
    }

    public int size() {
        return values().size();
    }

    public ImmutableSortedMap<K, V> subMap(K k, K k2) {
        return subMap(k, true, k2, false);
    }

    public ImmutableSortedMap<K, V> tailMap(K k) {
        return tailMap(k, true);
    }

    public abstract ImmutableSortedMap<K, V> tailMap(K k, boolean z);

    public abstract ImmutableCollection<V> values();

    public Object writeReplace() {
        return new SerializedForm(this);
    }

    public ImmutableSortedMap(ImmutableSortedMap<K, V> immutableSortedMap) {
        this.descendingMap = immutableSortedMap;
    }

    public static <K, V> ImmutableSortedMap<K, V> copyOf(Map<? extends K, ? extends V> map, Comparator<? super K> comparator) {
        comparator.getClass();
        return copyOfInternal(map, comparator);
    }

    public static <K extends Comparable<? super K>, V> ImmutableSortedMap<K, V> of(K k, V v) {
        return from(ImmutableSortedSet.of(k), ImmutableList.of(v));
    }

    public ImmutableSortedMap<K, V> subMap(K k, boolean z, K k2, boolean z2) {
        k.getClass();
        k2.getClass();
        C6887OooO0oo.OooOO0O(comparator().compare(k, k2) <= 0, "expected fromKey <= toKey but %s > %s", k, k2);
        return headMap(k2, z2).tailMap(k, z);
    }

    public static <K extends Comparable<? super K>, V> ImmutableSortedMap<K, V> of(K k, V v, K k2, V v2) {
        return fromEntries(C7003OooooO0.natural(), false, 2, ImmutableMap.entryOf(k, v), ImmutableMap.entryOf(k2, v2));
    }

    public static <K extends Comparable<? super K>, V> ImmutableSortedMap<K, V> of(K k, V v, K k2, V v2, K k3, V v3) {
        return fromEntries(C7003OooooO0.natural(), false, 3, ImmutableMap.entryOf(k, v), ImmutableMap.entryOf(k2, v2), ImmutableMap.entryOf(k3, v3));
    }

    public static <K extends Comparable<? super K>, V> ImmutableSortedMap<K, V> of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4) {
        return fromEntries(C7003OooooO0.natural(), false, 4, ImmutableMap.entryOf(k, v), ImmutableMap.entryOf(k2, v2), ImmutableMap.entryOf(k3, v3), ImmutableMap.entryOf(k4, v4));
    }

    public static <K extends Comparable<? super K>, V> ImmutableSortedMap<K, V> of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5) {
        return fromEntries(C7003OooooO0.natural(), false, 5, ImmutableMap.entryOf(k, v), ImmutableMap.entryOf(k2, v2), ImmutableMap.entryOf(k3, v3), ImmutableMap.entryOf(k4, v4), ImmutableMap.entryOf(k5, v5));
    }
}
