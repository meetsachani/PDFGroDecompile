package oOOO0O0O.o00O000;

import android.util.SparseBooleanArray;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

public final class OooOO0 {
    private final SparseBooleanArray flags;

    public OooOO0(SparseBooleanArray sparseBooleanArray) {
        this.flags = sparseBooleanArray;
    }

    public final boolean HISPj7KHQ7(int i) {
        return this.flags.get(i);
    }

    public final int Wja3o2vx62(int i) {
        C8253OooO0Oo.OooOO0(i, this.flags.size());
        return this.flags.keyAt(i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OooOO0)) {
            return false;
        }
        OooOO0 oooOO0 = (OooOO0) obj;
        if (C1919OooOo0o.HISPj7KHQ7 >= 24) {
            return this.flags.equals(oooOO0.flags);
        }
        if (this.flags.size() != oooOO0.flags.size()) {
            return false;
        }
        for (int i = 0; i < this.flags.size(); i++) {
            if (Wja3o2vx62(i) != oooOO0.Wja3o2vx62(i)) {
                return false;
            }
        }
        return true;
    }

    public final int eyd3OXAZgV() {
        return this.flags.size();
    }

    public final int hashCode() {
        if (C1919OooOo0o.HISPj7KHQ7 >= 24) {
            return this.flags.hashCode();
        }
        int size = this.flags.size();
        for (int i = 0; i < this.flags.size(); i++) {
            size = (size * 31) + Wja3o2vx62(i);
        }
        return size;
    }
}
