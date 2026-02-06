package oOOO0O0O.oO0oOOoO;

import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oOOoO.OooO0O0  reason: case insensitive filesystem */
public final class C8299OooO0O0 extends C8300OyIbF7L6XB {
    @NotNull
    private static final C8299OooO0O0 EMPTY = new C8300OyIbF7L6XB();

    public final boolean equals(Object obj) {
        if (obj instanceof C8299OooO0O0) {
            if (!isEmpty() || !((C8299OooO0O0) obj).isEmpty()) {
                C8299OooO0O0 oooO0O0 = (C8299OooO0O0) obj;
                if (!(HISPj7KHQ7() == oooO0O0.HISPj7KHQ7() && DxDJysLV5r() == oooO0O0.DxDJysLV5r())) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (int) ((((long) 31) * (HISPj7KHQ7() ^ (HISPj7KHQ7() >>> 32))) + (DxDJysLV5r() ^ (DxDJysLV5r() >>> 32)));
    }

    public final boolean isEmpty() {
        return HISPj7KHQ7() > DxDJysLV5r();
    }

    public final String toString() {
        return HISPj7KHQ7() + ".." + DxDJysLV5r();
    }
}
