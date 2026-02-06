package com.google.common.collect;

import java.util.Comparator;
import oOOO0O0O.o0Ooo.C5280o000oo0O;

public final /* synthetic */ class o000OOo implements Comparator {
    public final /* synthetic */ Comparator o0000OO;
    public final /* synthetic */ Comparator o0000OO0;

    public /* synthetic */ o000OOo(Comparator comparator, Comparator comparator2) {
        this.o0000OO0 = comparator;
        this.o0000OO = comparator2;
    }

    public final int compare(Object obj, Object obj2) {
        return RegularImmutableTable.lambda$forCells$0(this.o0000OO0, this.o0000OO, (C5280o000oo0O) obj, (C5280o000oo0O) obj2);
    }
}
