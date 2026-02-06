package oOOO0O0O.Oooooo;

import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oOOoO.C8302SJowARcXwM;

/* renamed from: oOOO0O0O.Oooooo.OyIbF7L6XB  reason: case insensitive filesystem */
public abstract class C1010OyIbF7L6XB {
    private static final int ExtraItemsNearTheSlidingWindow = 200;
    private static final int VisibleItemsSlidingWindowSize = 90;

    public static final C8302SJowARcXwM HISPj7KHQ7(int i) {
        int i2 = VisibleItemsSlidingWindowSize;
        int i3 = (i / i2) * i2;
        int i4 = ExtraItemsNearTheSlidingWindow;
        return C6676OooO0o.o0000oo(Math.max(i3 - i4, 0), i3 + i2 + i4);
    }
}
