package oOOO0O0O.o0Oo0Oo;

import android.util.SparseBooleanArray;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;

/* renamed from: oOOO0O0O.o0Oo0Oo.OooO0o0  reason: case insensitive filesystem */
public final class C4628OooO0o0 {
    private final SparseBooleanArray flags;

    public C4628OooO0o0(SparseBooleanArray sparseBooleanArray) {
        this.flags = sparseBooleanArray;
    }

    public final int DxDJysLV5r() {
        return this.flags.size();
    }

    public final boolean HISPj7KHQ7(int i) {
        return this.flags.get(i);
    }

    public final boolean Wja3o2vx62(int... iArr) {
        for (int i : iArr) {
            if (this.flags.get(i)) {
                return true;
            }
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4628OooO0o0)) {
            return false;
        }
        C4628OooO0o0 oooO0o0 = (C4628OooO0o0) obj;
        if (C4650Oooo0o0.HISPj7KHQ7 >= 24) {
            return this.flags.equals(oooO0o0.flags);
        }
        if (this.flags.size() != oooO0o0.flags.size()) {
            return false;
        }
        for (int i = 0; i < this.flags.size(); i++) {
            if (eyd3OXAZgV(i) != oooO0o0.eyd3OXAZgV(i)) {
                return false;
            }
        }
        return true;
    }

    public final int eyd3OXAZgV(int i) {
        C3607eyd3OXAZgV.OooO0OO(i, this.flags.size());
        return this.flags.keyAt(i);
    }

    public final int hashCode() {
        if (C4650Oooo0o0.HISPj7KHQ7 >= 24) {
            return this.flags.hashCode();
        }
        int size = this.flags.size();
        for (int i = 0; i < this.flags.size(); i++) {
            size = (size * 31) + eyd3OXAZgV(i);
        }
        return size;
    }
}
