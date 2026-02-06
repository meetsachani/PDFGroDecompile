package com.ping.comed.collect;

import java.util.Comparator;
import java.util.List;
import java.util.RandomAccess;
import oOOO0O0O.oOo00Oo0.C9850o000Ooo;

/* renamed from: com.ping.comed.collect.Ooooooo  reason: case insensitive filesystem */
public abstract class C7009Ooooooo {
    public static int HISPj7KHQ7(List list, Object obj, Comparator comparator, SortedLists$KeyPresentBehavior sortedLists$KeyPresentBehavior, SortedLists$KeyAbsentBehavior sortedLists$KeyAbsentBehavior) {
        comparator.getClass();
        list.getClass();
        sortedLists$KeyPresentBehavior.getClass();
        sortedLists$KeyAbsentBehavior.getClass();
        if (!(list instanceof RandomAccess)) {
            list = C9850o000Ooo.OooO(list);
        }
        int size = list.size() - 1;
        int i = 0;
        while (i <= size) {
            int i2 = (i + size) >>> 1;
            int compare = comparator.compare(obj, list.get(i2));
            if (compare < 0) {
                size = i2 - 1;
            } else if (compare <= 0) {
                return sortedLists$KeyPresentBehavior.resultIndex(comparator, obj, list.subList(i, size + 1), i2 - i) + i;
            } else {
                i = i2 + 1;
            }
        }
        return sortedLists$KeyAbsentBehavior.resultIndex(i);
    }
}
