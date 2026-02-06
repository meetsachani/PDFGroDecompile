package io.reactivex.rxjava3.internal.functions;

import java.util.Comparator;

enum Functions$NaturalComparator implements Comparator<Object> {
    INSTANCE;

    public int compare(Object obj, Object obj2) {
        return ((Comparable) obj).compareTo(obj2);
    }
}
