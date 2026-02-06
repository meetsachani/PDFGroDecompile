package oOOO0O0O.o0o00oo0;

import java.util.List;
import java.util.RandomAccess;

/* renamed from: oOOO0O0O.o0o00oo0.OoooOOo  reason: case insensitive filesystem */
public interface C6147OoooOOo extends List, RandomAccess {
    boolean isModifiable();

    void makeImmutable();

    C6147OoooOOo mutableCopyWithCapacity(int i);
}
