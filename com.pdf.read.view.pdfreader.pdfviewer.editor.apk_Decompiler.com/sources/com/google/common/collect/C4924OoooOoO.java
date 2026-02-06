package com.google.common.collect;

import com.google.common.base.R7N8DF4OVS;
import com.ironsource.dc;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NavigableSet;
import java.util.RandomAccess;
import java.util.Set;
import java.util.SortedSet;
import oOOO0O0O.o0OO.SJowARcXwM;
import oOOO0O0O.o0Ooo.C5244o0000oo0;
import oOOO0O0O.o0Ooo.C5250o000OO0o;
import oOOO0O0O.o0Ooo.C5267o000o0O;
import oOOO0O0O.o0Ooo.C5268o000o0O0;
import oOOO0O0O.o0Ooo.o000OOO;
import oOOO0O0O.o0Ooo.o000OOoO;
import oOOO0O0O.o0Ooo0oO.C5368OooO0o;
import oOOO0O0O.o0Ooo0oO.C5380OooOOo0;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;

/* renamed from: com.google.common.collect.OoooOoO  reason: case insensitive filesystem */
public abstract class C4924OoooOoO {
    public static boolean BsUTWEAMAI(o000OOO o000ooo, Collection collection) {
        o000ooo.getClass();
        collection.getClass();
        if (collection instanceof o000OOO) {
            o000OOO o000ooo2 = (o000OOO) collection;
            if (o000ooo2 instanceof AbstractMapBasedMultiset) {
                AbstractMapBasedMultiset abstractMapBasedMultiset = (AbstractMapBasedMultiset) o000ooo2;
                if (abstractMapBasedMultiset.isEmpty()) {
                    return false;
                }
                abstractMapBasedMultiset.addTo(o000ooo);
            } else if (o000ooo2.isEmpty()) {
                return false;
            } else {
                for (C5250o000OO0o o000oo0o : o000ooo2.entrySet()) {
                    o000ooo.add(o000oo0o.getElement(), o000oo0o.getCount());
                }
            }
            return true;
        } else if (collection.isEmpty()) {
            return false;
        } else {
            return C6887OooO0oo.OooO00o(o000ooo, collection.iterator());
        }
    }

    public static C5244o0000oo0 DxDJysLV5r(Map.Entry entry) {
        if (entry == null) {
            return null;
        }
        return new C5244o0000oo0(entry);
    }

    public static Set HISPj7KHQ7(Set set, Object obj) {
        return set instanceof SortedSet ? new Synchronized$SynchronizedSortedSet((SortedSet) set, obj) : new Synchronized$SynchronizedSet(set, obj);
    }

    public static Object OooO(Map.Entry entry) {
        if (entry == null) {
            return null;
        }
        return entry.getKey();
    }

    public static boolean OooO00o(Set set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set2 = (Set) obj;
            try {
                return set.size() == set2.size() && set.containsAll(set2);
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    public static boolean OooO0O0(o000OOO o000ooo, Object obj) {
        if (obj == o000ooo) {
            return true;
        }
        if (obj instanceof o000OOO) {
            o000OOO o000ooo2 = (o000OOO) obj;
            if (o000ooo.size() == o000ooo2.size() && o000ooo.entrySet().size() == o000ooo2.entrySet().size()) {
                for (C5250o000OO0o o000oo0o : o000ooo2.entrySet()) {
                    if (o000ooo.count(o000oo0o.getElement()) != o000oo0o.getCount()) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public static C5267o000o0O OooO0OO(Set set, C5380OooOOo0 oooOOo0) {
        if (set instanceof SortedSet) {
            SortedSet sortedSet = (SortedSet) set;
            if (sortedSet instanceof C5267o000o0O) {
                C5267o000o0O o000o0o = (C5267o000o0O) sortedSet;
                return new C5267o000o0O((SortedSet) o000o0o.o0000OO0, R7N8DF4OVS.eyd3OXAZgV(o000o0o.o0000OO, oooOOo0));
            }
            sortedSet.getClass();
            return new C5267o000o0O(sortedSet, oooOOo0);
        } else if (set instanceof C5267o000o0O) {
            C5267o000o0O o000o0o2 = (C5267o000o0O) set;
            return new C5267o000o0O((Set) o000o0o2.o0000OO0, R7N8DF4OVS.eyd3OXAZgV(o000o0o2.o0000OO, oooOOo0));
        } else {
            set.getClass();
            return new C5267o000o0O(set, oooOOo0);
        }
    }

    public static int OooO0Oo(Set set) {
        Iterator it2 = set.iterator();
        int i = 0;
        while (it2.hasNext()) {
            Object next = it2.next();
            i = ~(~(i + (next != null ? next.hashCode() : 0)));
        }
        return i;
    }

    public static ImmutableMap OooO0o(Collection collection) {
        Oooo000 oooo000 = new Oooo000(collection.size());
        int i = 0;
        for (Object R7N8DF4OVS : collection) {
            oooo000.R7N8DF4OVS(R7N8DF4OVS, Integer.valueOf(i));
            i++;
        }
        return oooo000.HISPj7KHQ7(true);
    }

    public static C5250o000OO0o OooO0o0(int i, Object obj) {
        return new Multisets$ImmutableEntry(obj, i);
    }

    public static C5268o000o0O0 OooO0oO(Set set, ImmutableSet immutableSet) {
        C5505OooOOO0.OoooO0O(set, "set1");
        C5505OooOOO0.OoooO0O(immutableSet, "set2");
        return new C5268o000o0O0(set, immutableSet, 1);
    }

    public static o000OOoO OooO0oo(o000OOO o000ooo) {
        return new o000OOoO(o000ooo, o000ooo.entrySet().iterator());
    }

    public static List OooOO0(Object obj, List list) {
        return list instanceof RandomAccess ? new Synchronized$SynchronizedRandomAccessList(list, obj) : new Synchronized$SynchronizedList(list, obj);
    }

    public static ArrayList OooOO0O(Iterable iterable) {
        iterable.getClass();
        return iterable instanceof Collection ? new ArrayList((Collection) iterable) : OooOO0o(iterable.iterator());
    }

    public static ArrayList OooOO0o(Iterator it2) {
        ArrayList arrayList = new ArrayList();
        C6887OooO0oo.OooO00o(arrayList, it2);
        return arrayList;
    }

    public static LinkedHashMap OooOOO() {
        return new LinkedHashMap();
    }

    public static Set OooOOO0() {
        return Collections.newSetFromMap(new IdentityHashMap());
    }

    public static boolean OooOOOO(Set set, Collection collection) {
        collection.getClass();
        if (collection instanceof o000OOO) {
            collection = ((o000OOO) collection).elementSet();
        }
        return (!(collection instanceof Set) || collection.size() <= set.size()) ? OooOOOo(set, collection.iterator()) : C6887OooO0oo.Oooo(collection, set.iterator());
    }

    public static boolean OooOOOo(Set set, Iterator it2) {
        boolean z = false;
        while (it2.hasNext()) {
            z |= set.remove(it2.next());
        }
        return z;
    }

    public static Object OooOOo(Object obj, Map map) {
        map.getClass();
        try {
            return map.get(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return null;
        }
    }

    public static boolean OooOOo0(Object obj, Map map) {
        map.getClass();
        try {
            return map.containsKey(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    public static boolean OooOOoo(o000OOO o000ooo, Object obj, int i, int i2) {
        C8275HISPj7KHQ7.OooO(i, "oldCount");
        C8275HISPj7KHQ7.OooO(i2, "newCount");
        if (o000ooo.count(obj) != i) {
            return false;
        }
        o000ooo.setCount(obj, i2);
        return true;
    }

    public static AbstractList OooOo0(List list, C5368OooO0o oooO0o) {
        return list instanceof RandomAccess ? new Lists$TransformingRandomAccessList(list, oooO0o) : new Lists$TransformingSequentialList(list, oooO0o);
    }

    public static String OooOo00(Map map) {
        int size = map.size();
        C8275HISPj7KHQ7.OooO(size, "size");
        StringBuilder sb = new StringBuilder((int) Math.min(((long) size) * 8, 1073741824));
        sb.append('{');
        boolean z = true;
        for (Map.Entry entry : map.entrySet()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append(entry.getKey());
            sb.append(dc.T);
            sb.append(entry.getValue());
            z = false;
        }
        sb.append('}');
        return sb.toString();
    }

    public static NavigableSet OooOo0O(NavigableSet navigableSet) {
        return ((navigableSet instanceof ImmutableCollection) || (navigableSet instanceof Sets$UnmodifiableNavigableSet)) ? navigableSet : new Sets$UnmodifiableNavigableSet(navigableSet);
    }

    public static int OyIbF7L6XB(int i) {
        if (i < 3) {
            C8275HISPj7KHQ7.OooO(i, "expectedSize");
            return i + 1;
        } else if (i < 1073741824) {
            return (int) Math.ceil(((double) i) / 0.75d);
        } else {
            return Integer.MAX_VALUE;
        }
    }

    public static SJowARcXwM R7N8DF4OVS(C5368OooO0o oooO0o) {
        oooO0o.getClass();
        return new SJowARcXwM(oooO0o, 22);
    }

    public static int SJowARcXwM(List list, C5368OooO0o oooO0o, Object obj, o0Oo0oo o0oo0oo, SortedLists$KeyPresentBehavior sortedLists$KeyPresentBehavior, SortedLists$KeyAbsentBehavior sortedLists$KeyAbsentBehavior) {
        List OooOo0 = OooOo0(list, oooO0o);
        o0oo0oo.getClass();
        sortedLists$KeyPresentBehavior.getClass();
        sortedLists$KeyAbsentBehavior.getClass();
        if (!(OooOo0 instanceof RandomAccess)) {
            OooOo0 = OooOO0O(OooOo0);
        }
        int size = OooOo0.size() - 1;
        int i = 0;
        while (i <= size) {
            int i2 = (i + size) >>> 1;
            int compare = o0oo0oo.compare(obj, OooOo0.get(i2));
            if (compare < 0) {
                size = i2 - 1;
            } else if (compare <= 0) {
                return i + sortedLists$KeyPresentBehavior.resultIndex(o0oo0oo, obj, OooOo0.subList(i, size + 1), i2 - i);
            } else {
                i = i2 + 1;
            }
        }
        return sortedLists$KeyAbsentBehavior.resultIndex(i);
    }

    public static Collection Wja3o2vx62(Object obj, Collection collection) {
        return collection instanceof SortedSet ? new Synchronized$SynchronizedSortedSet((SortedSet) collection, obj) : collection instanceof Set ? new Synchronized$SynchronizedSet((Set) collection, obj) : collection instanceof List ? OooOO0(obj, (List) collection) : new Synchronized$SynchronizedCollection(collection, obj);
    }

    public static int cWbN6pumKk(List list, C5368OooO0o oooO0o, Comparable comparable, SortedLists$KeyPresentBehavior sortedLists$KeyPresentBehavior, SortedLists$KeyAbsentBehavior sortedLists$KeyAbsentBehavior) {
        comparable.getClass();
        return SJowARcXwM(list, oooO0o, comparable, o0Oo0oo.natural(), sortedLists$KeyPresentBehavior, sortedLists$KeyAbsentBehavior);
    }

    public static Map.Entry eyd3OXAZgV(Map.Entry entry, Object obj) {
        if (entry == null) {
            return null;
        }
        return new Synchronized$SynchronizedEntry(entry, obj);
    }
}
