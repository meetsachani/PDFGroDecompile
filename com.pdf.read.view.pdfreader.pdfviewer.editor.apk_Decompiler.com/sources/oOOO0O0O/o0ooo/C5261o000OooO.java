package oOOO0O0O.o0Ooo;

import com.google.common.collect.Range;
import java.util.Set;

/* renamed from: oOOO0O0O.o0Ooo.o000OooO  reason: case insensitive filesystem */
public interface C5261o000OooO {
    Set asRanges();

    C5261o000OooO complement();

    boolean encloses(Range range);

    boolean isEmpty();

    void removeAll(C5261o000OooO o000oooo);
}
