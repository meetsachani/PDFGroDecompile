package oOOO0O0O.oOo00Oo0;

import com.ping.comed.collect.BoundType;
import java.util.Comparator;
import java.util.Set;
import java.util.SortedSet;

/* renamed from: oOOO0O0O.oOo00Oo0.o000O0oo  reason: case insensitive filesystem */
public interface C9840o000O0oo extends C9838o000O0o0, o000 {
    Comparator comparator();

    C9840o000O0oo descendingMultiset();

    SortedSet elementSet();

    Set entrySet();

    C9836o0000ooO firstEntry();

    C9840o000O0oo headMultiset(Object obj, BoundType boundType);

    C9836o0000ooO lastEntry();

    C9840o000O0oo subMultiset(Object obj, BoundType boundType, Object obj2, BoundType boundType2);

    C9840o000O0oo tailMultiset(Object obj, BoundType boundType);
}
