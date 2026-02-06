package oOOO0O0O.oO0oOOoO;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oOOoO.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C8305eyd3OXAZgV extends C8297HISPj7KHQ7 {
    @NotNull
    private static final C8305eyd3OXAZgV EMPTY = new C8297HISPj7KHQ7(1, 0);

    public final boolean equals(Object obj) {
        if (obj instanceof C8305eyd3OXAZgV) {
            if (!isEmpty() || !((C8305eyd3OXAZgV) obj).isEmpty()) {
                C8305eyd3OXAZgV eyd3oxazgv = (C8305eyd3OXAZgV) obj;
                if (!(HISPj7KHQ7() == eyd3oxazgv.HISPj7KHQ7() && DxDJysLV5r() == eyd3oxazgv.DxDJysLV5r())) {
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
        return C8255OooO0o0.OooOOo(HISPj7KHQ7(), DxDJysLV5r()) > 0;
    }

    public final String toString() {
        return HISPj7KHQ7() + ".." + DxDJysLV5r();
    }
}
