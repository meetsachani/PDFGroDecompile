package oOOO0O0O.oO0oOOoO;

import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oOOoO.SJowARcXwM  reason: case insensitive filesystem */
public final class C8302SJowARcXwM extends C8301R7N8DF4OVS {
    /* access modifiers changed from: private */
    @NotNull
    public static final C8302SJowARcXwM EMPTY = new C8301R7N8DF4OVS(1, 0, 1);
    public static final /* synthetic */ int o0000OO0 = 0;

    public final Integer OooO00o() {
        return Integer.valueOf(DxDJysLV5r());
    }

    public final Integer OooO0O0() {
        return Integer.valueOf(HISPj7KHQ7());
    }

    public final boolean SJowARcXwM(int i) {
        return HISPj7KHQ7() <= i && i <= DxDJysLV5r();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C8302SJowARcXwM) {
            if (!isEmpty() || !((C8302SJowARcXwM) obj).isEmpty()) {
                C8302SJowARcXwM sJowARcXwM = (C8302SJowARcXwM) obj;
                if (!(HISPj7KHQ7() == sJowARcXwM.HISPj7KHQ7() && DxDJysLV5r() == sJowARcXwM.DxDJysLV5r())) {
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
        return (HISPj7KHQ7() * 31) + DxDJysLV5r();
    }

    public final boolean isEmpty() {
        return HISPj7KHQ7() > DxDJysLV5r();
    }

    public final String toString() {
        return HISPj7KHQ7() + ".." + DxDJysLV5r();
    }
}
