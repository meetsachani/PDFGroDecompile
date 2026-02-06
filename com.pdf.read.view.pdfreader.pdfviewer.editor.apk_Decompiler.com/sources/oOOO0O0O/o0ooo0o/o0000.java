package oOOO0O0O.o0OOo0O;

import android.os.Bundle;
import com.google.common.collect.ImmutableList;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;

public final class o0000 implements C4143OooO0O0 {
    private static final int FIELD_TRACK_GROUPS = 0;
    public static final o0000 o0000OO0 = new o0000(ImmutableList.of());
    private final ImmutableList<C4205o00000oo> groups;

    public o0000(ImmutableList immutableList) {
        this.groups = ImmutableList.copyOf(immutableList);
    }

    public final ImmutableList HISPj7KHQ7() {
        return this.groups;
    }

    public final boolean Wja3o2vx62() {
        return this.groups.isEmpty();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || o0000.class != obj.getClass()) {
            return false;
        }
        return this.groups.equals(((o0000) obj).groups);
    }

    public final boolean eyd3OXAZgV(int i) {
        for (int i2 = 0; i2 < this.groups.size(); i2++) {
            C4205o00000oo o00000oo = this.groups.get(i2);
            if (o00000oo.BsUTWEAMAI() && o00000oo.eyd3OXAZgV() == i) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.groups.hashCode();
    }

    public final Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList(Integer.toString(0, 36), C4651Wja3o2vx62.OoooOoO(this.groups));
        return bundle;
    }
}
