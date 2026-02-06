package com.google.common.collect;

import oOOO0O0O.o0Ooo0oO.C5368OooO0o;

public final class o0OO00O implements C5368OooO0o {
    public static final o0OO00O o0000OO = new o0OO00O(0);
    public static final o0OO00O o0000OOO = new o0OO00O(1);
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ o0OO00O(int i) {
        this.o0000OO0 = i;
    }

    public final Object apply(Object obj) {
        switch (this.o0000OO0) {
            case 0:
                return ((Range) obj).lowerBound;
            default:
                return ((Range) obj).upperBound;
        }
    }
}
