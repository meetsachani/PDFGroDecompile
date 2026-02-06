package oOOO0O0O.o0oOoo00;

import android.os.Bundle;
import com.google.common.collect.ImmutableList;
import com.google.common.primitives.HISPj7KHQ7;
import java.util.Collections;
import java.util.List;
import oOOO0O0O.o0OOo0O.C4143OooO0O0;
import oOOO0O0O.o0Oo0.C4552Ooooooo;

public final class OooOOO0 implements C4143OooO0O0 {
    private static final int FIELD_TRACKS = 1;
    private static final int FIELD_TRACK_GROUP = 0;
    public final ImmutableList o0000OO;
    public final C4552Ooooooo o0000OO0;

    public OooOOO0(C4552Ooooooo ooooooo, List list) {
        if (list.isEmpty() || (((Integer) Collections.min(list)).intValue() >= 0 && ((Integer) Collections.max(list)).intValue() < ooooooo.o0000OO0)) {
            this.o0000OO0 = ooooooo;
            this.o0000OO = ImmutableList.copyOf(list);
            return;
        }
        throw new IndexOutOfBoundsException();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || OooOOO0.class != obj.getClass()) {
            return false;
        }
        OooOOO0 oooOOO0 = (OooOOO0) obj;
        return this.o0000OO0.equals(oooOOO0.o0000OO0) && this.o0000OO.equals(oooOOO0.o0000OO);
    }

    public final int hashCode() {
        return (this.o0000OO.hashCode() * 31) + this.o0000OO0.hashCode();
    }

    public final Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putBundle(Integer.toString(0, 36), this.o0000OO0.toBundle());
        bundle.putIntArray(Integer.toString(1, 36), HISPj7KHQ7.BsUTWEAMAI(this.o0000OO));
        return bundle;
    }
}
