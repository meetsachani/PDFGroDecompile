package oOOO0O0O.Oooooo0;

import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oOOoO.C8302SJowARcXwM;

/* renamed from: oOOO0O0O.Oooooo0.OooO0o0  reason: case insensitive filesystem */
public abstract class C1025OooO0o0 {
    private static final int ExtraItemsNearTheSlidingWindow = 100;
    private static final int VisibleItemsSlidingWindowSize = 30;

    public static final C8302SJowARcXwM HISPj7KHQ7(int i) {
        int i2 = VisibleItemsSlidingWindowSize;
        int i3 = (i / i2) * i2;
        int i4 = ExtraItemsNearTheSlidingWindow;
        return C6676OooO0o.o0000oo(Math.max(i3 - i4, 0), i3 + i2 + i4);
    }
}
