package oOOO0O0O.o0oOoo00;

import android.os.Bundle;
import java.util.Arrays;
import oOOO0O0O.o0OOo0O.C4143OooO0O0;

/* renamed from: oOOO0O0O.o0oOoo00.OyIbF7L6XB  reason: case insensitive filesystem */
public final class C4856OyIbF7L6XB implements C4143OooO0O0 {
    private static final int FIELD_GROUP_INDEX = 0;
    private static final int FIELD_TRACKS = 1;
    private static final int FIELD_TRACK_TYPE = 2;
    public final int[] o0000OO;
    public final int o0000OO0;
    public final int o0000OOO;

    public C4856OyIbF7L6XB(int i, int i2, int[] iArr) {
        this.o0000OO0 = i;
        int[] copyOf = Arrays.copyOf(iArr, iArr.length);
        this.o0000OO = copyOf;
        this.o0000OOO = i2;
        Arrays.sort(copyOf);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C4856OyIbF7L6XB.class != obj.getClass()) {
            return false;
        }
        C4856OyIbF7L6XB oyIbF7L6XB = (C4856OyIbF7L6XB) obj;
        return this.o0000OO0 == oyIbF7L6XB.o0000OO0 && Arrays.equals(this.o0000OO, oyIbF7L6XB.o0000OO) && this.o0000OOO == oyIbF7L6XB.o0000OOO;
    }

    public final int hashCode() {
        return ((Arrays.hashCode(this.o0000OO) + (this.o0000OO0 * 31)) * 31) + this.o0000OOO;
    }

    public final Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(Integer.toString(0, 36), this.o0000OO0);
        bundle.putIntArray(Integer.toString(1, 36), this.o0000OO);
        bundle.putInt(Integer.toString(2, 36), this.o0000OOO);
        return bundle;
    }
}
