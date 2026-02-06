package com.ping.comed.collect;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import oOOO0O0O.oO00OOO.OooO0OO;
import oOOO0O0O.oO00OOO.OooO0o;
import oOOO0O0O.oOo00Oo0.C9850o000Ooo;
import oOOO0O0O.oOo00Oo0.o000O0O;

/* renamed from: com.ping.comed.collect.OooooO0  reason: case insensitive filesystem */
public abstract class C7003OooooO0 implements Comparator {
    static final int LEFT_IS_GREATER = 1;
    static final int RIGHT_IS_GREATER = -1;

    public static C7003OooooO0 allEqual() {
        return AllEqualOrdering.INSTANCE;
    }

    public static C7003OooooO0 arbitrary() {
        return o000O0O.HISPj7KHQ7;
    }

    public static <T> C7003OooooO0 compound(Iterable<? extends Comparator<? super T>> iterable) {
        return new CompoundOrdering(iterable);
    }

    public static <T> C7003OooooO0 explicit(T t, T... tArr) {
        return explicit(new Lists$OnePlusArrayList(t, tArr));
    }

    @Deprecated
    public static <T> C7003OooooO0 from(C7003OooooO0 oooooO0) {
        oooooO0.getClass();
        return oooooO0;
    }

    public static <C extends Comparable> C7003OooooO0 natural() {
        return NaturalOrdering.INSTANCE;
    }

    public static C7003OooooO0 usingToString() {
        return UsingToStringOrdering.INSTANCE;
    }

    public int binarySearch(List<Object> list, Object obj) {
        return Collections.binarySearch(list, obj, this);
    }

    public <E> List<E> greatestOf(Iterable<E> iterable, int i) {
        return reverse().leastOf(iterable, i);
    }

    public <E> ImmutableList<E> immutableSortedCopy(Iterable<E> iterable) {
        Object[] OooOOOo = C9850o000Ooo.OooOOOo(iterable);
        for (Object obj : OooOOOo) {
            obj.getClass();
        }
        Arrays.sort(OooOOOo, this);
        return ImmutableList.asImmutableList(OooOOOo);
    }

    public boolean isOrdered(Iterable<Object> iterable) {
        Iterator<Object> it2 = iterable.iterator();
        if (!it2.hasNext()) {
            return true;
        }
        Object next = it2.next();
        while (it2.hasNext()) {
            Object next2 = it2.next();
            if (compare(next, next2) > 0) {
                return false;
            }
            next = next2;
        }
        return true;
    }

    public boolean isStrictlyOrdered(Iterable<Object> iterable) {
        Iterator<Object> it2 = iterable.iterator();
        if (!it2.hasNext()) {
            return true;
        }
        Object next = it2.next();
        while (it2.hasNext()) {
            Object next2 = it2.next();
            if (compare(next, next2) >= 0) {
                return false;
            }
            next = next2;
        }
        return true;
    }

    public <E> List<E> leastOf(Iterable<E> iterable, int i) {
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            if (((long) collection.size()) <= ((long) i) * 2) {
                Object[] array = collection.toArray();
                Arrays.sort(array, this);
                if (array.length > i) {
                    array = C9850o000Ooo.R7N8DF4OVS(i, array);
                }
                return Collections.unmodifiableList(Arrays.asList(array));
            }
        }
        return leastOf(iterable.iterator(), i);
    }

    public <S> C7003OooooO0 lexicographical() {
        return new LexicographicalOrdering(this);
    }

    public <E> E max(Iterable<E> iterable) {
        return max(iterable.iterator());
    }

    public <E> E min(Iterable<E> iterable) {
        return min(iterable.iterator());
    }

    public <S> C7003OooooO0 nullsFirst() {
        return new NullsFirstOrdering(this);
    }

    public <S> C7003OooooO0 nullsLast() {
        return new NullsLastOrdering(this);
    }

    public <T2> C7003OooooO0 onKeys() {
        OooO0o oooO0o = C6997OoooOOo.HISPj7KHQ7;
        return onResultOf(Maps$EntryFunction.KEY);
    }

    public <F> C7003OooooO0 onResultOf(OooO0OO oooO0OO) {
        return new ByFunctionOrdering(oooO0OO, this);
    }

    public <S> C7003OooooO0 reverse() {
        return new ReverseOrdering(this);
    }

    public <E> List<E> sortedCopy(Iterable<E> iterable) {
        Object[] OooOOOo = C9850o000Ooo.OooOOOo(iterable);
        Arrays.sort(OooOOOo, this);
        return C9850o000Ooo.OooO(Arrays.asList(OooOOOo));
    }

    public static <T> C7003OooooO0 from(Comparator<T> comparator) {
        return comparator instanceof C7003OooooO0 ? (C7003OooooO0) comparator : new ComparatorOrdering(comparator);
    }

    public <U> C7003OooooO0 compound(Comparator<? super U> comparator) {
        comparator.getClass();
        return new CompoundOrdering(this, comparator);
    }

    public <E> List<E> greatestOf(Iterator<E> it2, int i) {
        return reverse().leastOf(it2, i);
    }

    public <E> List<E> leastOf(Iterator<E> it2, int i) {
        ArrayList arrayList;
        E e;
        it2.getClass();
        C9850o000Ooo.OyIbF7L6XB(i, CampaignEx.JSON_KEY_AD_K);
        if (i == 0 || !it2.hasNext()) {
            return ImmutableList.of();
        }
        if (i >= 1073741823) {
            ArrayList OooOO0 = C9850o000Ooo.OooOO0(it2);
            Collections.sort(OooOO0, this);
            if (OooOO0.size() > i) {
                OooOO0.subList(i, OooOO0.size()).clear();
            }
            OooOO0.trimToSize();
            arrayList = OooOO0;
        } else {
            int i2 = i * 2;
            E[] eArr = new Object[i2];
            E next = it2.next();
            eArr[0] = next;
            int i3 = 1;
            while (i3 < i && it2.hasNext()) {
                E next2 = it2.next();
                eArr[i3] = next2;
                next = max(e, next2);
                i3++;
            }
            while (it2.hasNext()) {
                E next3 = it2.next();
                if (compare(next3, e) < 0) {
                    int i4 = i3 + 1;
                    eArr[i3] = next3;
                    if (i4 == i2) {
                        int i5 = i2 - 1;
                        int i6 = 0;
                        int i7 = 0;
                        while (i6 < i5) {
                            int i8 = ((i6 + i5) + 1) >>> 1;
                            E e2 = eArr[i8];
                            eArr[i8] = eArr[i5];
                            eArr[i5] = e2;
                            int i9 = i6;
                            int i10 = i9;
                            while (i9 < i5) {
                                if (compare(eArr[i9], e2) < 0) {
                                    E e3 = eArr[i10];
                                    eArr[i10] = eArr[i9];
                                    eArr[i9] = e3;
                                    i10++;
                                }
                                i9++;
                            }
                            E e4 = eArr[i5];
                            eArr[i5] = eArr[i10];
                            eArr[i10] = e4;
                            if (i10 <= i) {
                                if (i10 >= i) {
                                    break;
                                }
                                i6 = Math.max(i10, i6 + 1);
                                i7 = i10;
                            } else {
                                i5 = i10 - 1;
                            }
                        }
                        e = eArr[i7];
                        while (true) {
                            i7++;
                            if (i7 >= i) {
                                break;
                            }
                            e = max(e, eArr[i7]);
                        }
                        i3 = i;
                    } else {
                        i3 = i4;
                    }
                }
            }
            Arrays.sort(eArr, 0, i3, this);
            arrayList = Arrays.asList(C9850o000Ooo.R7N8DF4OVS(Math.min(i3, i), eArr));
        }
        return Collections.unmodifiableList(arrayList);
    }

    public <E> E max(E e, E e2) {
        return compare(e, e2) >= 0 ? e : e2;
    }

    public <E> E min(E e, E e2) {
        return compare(e, e2) <= 0 ? e : e2;
    }

    public static <T> C7003OooooO0 explicit(List<T> list) {
        return new ExplicitOrdering(list);
    }

    public <E> E max(E e, E e2, E e3, E... eArr) {
        E max = max(max(e, e2), e3);
        for (E max2 : eArr) {
            max = max(max, max2);
        }
        return max;
    }

    public <E> E min(E e, E e2, E e3, E... eArr) {
        E min = min(min(e, e2), e3);
        for (E min2 : eArr) {
            min = min(min, min2);
        }
        return min;
    }

    public <E> E max(Iterator<E> it2) {
        E next = it2.next();
        while (it2.hasNext()) {
            next = max(next, it2.next());
        }
        return next;
    }

    public <E> E min(Iterator<E> it2) {
        E next = it2.next();
        while (it2.hasNext()) {
            next = min(next, it2.next());
        }
        return next;
    }
}
