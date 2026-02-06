package oOOO0O0O.o0OOo0O;

import android.os.Bundle;
import oOOO0O0O.o0OO00oo.C3962HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0OOo0O.Oooo0oO  reason: case insensitive filesystem */
public abstract class C4174Oooo0oO implements C4143OooO0O0 {
    private static final int FIELD_END_POSITION_MS = 1;
    private static final int FIELD_RELATIVE_TO_DEFAULT_POSITION = 3;
    private static final int FIELD_RELATIVE_TO_LIVE_WINDOW = 2;
    private static final int FIELD_STARTS_AT_KEY_FRAME = 4;
    private static final int FIELD_START_POSITION_MS = 0;
    public static final C3962HISPj7KHQ7 o0000Oo = new C3962HISPj7KHQ7(14);
    public final long o0000OO;
    public final long o0000OO0;
    public final boolean o0000OOO;
    public final boolean o0000OOo;
    public final boolean o0000Oo0;

    static {
        new C4174Oooo0oO(new C4172Oooo0o());
    }

    public C4174Oooo0oO(C4172Oooo0o oooo0o) {
        this.o0000OO0 = oooo0o.startPositionMs;
        this.o0000OO = oooo0o.endPositionMs;
        this.o0000OOO = oooo0o.relativeToLiveWindow;
        this.o0000OOo = oooo0o.relativeToDefaultPosition;
        this.o0000Oo0 = oooo0o.startsAtKeyFrame;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4174Oooo0oO)) {
            return false;
        }
        C4174Oooo0oO oooo0oO = (C4174Oooo0oO) obj;
        return this.o0000OO0 == oooo0oO.o0000OO0 && this.o0000OO == oooo0oO.o0000OO && this.o0000OOO == oooo0oO.o0000OOO && this.o0000OOo == oooo0oO.o0000OOo && this.o0000Oo0 == oooo0oO.o0000Oo0;
    }

    public final int hashCode() {
        long j = this.o0000OO0;
        long j2 = this.o0000OO;
        return (((((((((int) (j ^ (j >>> 32))) * 31) + ((int) ((j2 >>> 32) ^ j2))) * 31) + (this.o0000OOO ? 1 : 0)) * 31) + (this.o0000OOo ? 1 : 0)) * 31) + (this.o0000Oo0 ? 1 : 0);
    }

    public final Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putLong(Integer.toString(0, 36), this.o0000OO0);
        bundle.putLong(Integer.toString(1, 36), this.o0000OO);
        bundle.putBoolean(Integer.toString(2, 36), this.o0000OOO);
        bundle.putBoolean(Integer.toString(3, 36), this.o0000OOo);
        bundle.putBoolean(Integer.toString(4, 36), this.o0000Oo0);
        return bundle;
    }
}
