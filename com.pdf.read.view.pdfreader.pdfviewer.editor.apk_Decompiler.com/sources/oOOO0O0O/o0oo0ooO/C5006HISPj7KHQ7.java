package oOOO0O0O.o0Oo0ooO;

import sun.misc.Unsafe;

/* renamed from: oOOO0O0O.o0Oo0ooO.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract /* synthetic */ class C5006HISPj7KHQ7 {
    public static /* synthetic */ boolean HISPj7KHQ7(Unsafe unsafe, Object obj, long j, Object obj2, Object obj3) {
        while (!unsafe.compareAndSwapObject(obj, j, obj2, obj3)) {
            if (unsafe.getObject(obj, j) != obj2) {
                return false;
            }
        }
        return true;
    }
}
