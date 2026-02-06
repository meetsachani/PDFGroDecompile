package oOOO0O0O.o0OOo0O;

import android.os.Bundle;
import oOOO0O0O.o0OO00oo.C3962HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0OOo0O.OoooO0O  reason: case insensitive filesystem */
public final class C4179OoooO0O implements C4143OooO0O0 {
    private static final int FIELD_MAX_OFFSET_MS = 2;
    private static final int FIELD_MAX_PLAYBACK_SPEED = 4;
    private static final int FIELD_MIN_OFFSET_MS = 1;
    private static final int FIELD_MIN_PLAYBACK_SPEED = 3;
    private static final int FIELD_TARGET_OFFSET_MS = 0;
    public static final C4179OoooO0O o0000Oo = new C4177OoooO0().HISPj7KHQ7();
    public static final C3962HISPj7KHQ7 o0000OoO = new C3962HISPj7KHQ7(15);
    public final long o0000OO;
    public final long o0000OO0;
    public final long o0000OOO;
    public final float o0000OOo;
    public final float o0000Oo0;

    public C4179OoooO0O(long j, long j2, long j3, float f, float f2) {
        this.o0000OO0 = j;
        this.o0000OO = j2;
        this.o0000OOO = j3;
        this.o0000OOo = f;
        this.o0000Oo0 = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4179OoooO0O)) {
            return false;
        }
        C4179OoooO0O ooooO0O = (C4179OoooO0O) obj;
        return this.o0000OO0 == ooooO0O.o0000OO0 && this.o0000OO == ooooO0O.o0000OO && this.o0000OOO == ooooO0O.o0000OOO && this.o0000OOo == ooooO0O.o0000OOo && this.o0000Oo0 == ooooO0O.o0000Oo0;
    }

    public final int hashCode() {
        long j = this.o0000OO0;
        long j2 = this.o0000OO;
        long j3 = this.o0000OOO;
        int i = ((((((int) (j ^ (j >>> 32))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + ((int) ((j3 >>> 32) ^ j3))) * 31;
        float f = this.o0000OOo;
        int i2 = 0;
        int floatToIntBits = (i + (f != 0.0f ? Float.floatToIntBits(f) : 0)) * 31;
        float f2 = this.o0000Oo0;
        if (f2 != 0.0f) {
            i2 = Float.floatToIntBits(f2);
        }
        return floatToIntBits + i2;
    }

    public final Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putLong(Integer.toString(0, 36), this.o0000OO0);
        bundle.putLong(Integer.toString(1, 36), this.o0000OO);
        bundle.putLong(Integer.toString(2, 36), this.o0000OOO);
        bundle.putFloat(Integer.toString(3, 36), this.o0000OOo);
        bundle.putFloat(Integer.toString(4, 36), this.o0000Oo0);
        return bundle;
    }
}
