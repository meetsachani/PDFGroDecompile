package oOOO0O0O.o0Ooo;

import com.google.common.collect.BoundType;
import java.util.Comparator;
import java.util.NavigableSet;
import java.util.Set;

/* renamed from: oOOO0O0O.o0Ooo.o000o0oO  reason: case insensitive filesystem */
public interface C5273o000o0oO extends o000OOO, C5272o000o0o0 {
    Comparator comparator();

    C5273o000o0oO descendingMultiset();

    NavigableSet elementSet();

    Set entrySet();

    C5250o000OO0o firstEntry();

    C5273o000o0oO headMultiset(Object obj, BoundType boundType);

    C5250o000OO0o lastEntry();

    C5250o000OO0o pollFirstEntry();

    C5250o000OO0o pollLastEntry();

    C5273o000o0oO subMultiset(Object obj, BoundType boundType, Object obj2, BoundType boundType2);

    C5273o000o0oO tailMultiset(Object obj, BoundType boundType);
}
