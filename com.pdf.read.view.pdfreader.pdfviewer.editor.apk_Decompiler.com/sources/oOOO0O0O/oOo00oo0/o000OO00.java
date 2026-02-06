package oOOO0O0O.oOo00Oo0;

import java.util.Comparator;
import java.util.SortedSet;

public interface o000OO00 extends o000O0O0 {
    SortedSet get(Object obj);

    SortedSet removeAll(Object obj);

    SortedSet replaceValues(Object obj, Iterable iterable);

    Comparator valueComparator();
}
