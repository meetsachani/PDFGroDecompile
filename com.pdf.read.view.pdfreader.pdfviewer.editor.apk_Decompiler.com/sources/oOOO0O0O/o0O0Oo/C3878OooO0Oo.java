package oOOO0O0O.o0O0oO;

import java.util.Arrays;

/* renamed from: oOOO0O0O.o0O0oO.OooO0Oo  reason: case insensitive filesystem */
public final class C3878OooO0Oo {
    public final String HISPj7KHQ7;
    public final long Wja3o2vx62;

    public C3878OooO0Oo(String str, long j) {
        if (str != null) {
            this.HISPj7KHQ7 = str;
            this.Wja3o2vx62 = j;
            return;
        }
        throw new IllegalArgumentException("Required value for 'sessionId' is null");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !obj.getClass().equals(C3878OooO0Oo.class)) {
            return false;
        }
        C3878OooO0Oo oooO0Oo = (C3878OooO0Oo) obj;
        String str = this.HISPj7KHQ7;
        String str2 = oooO0Oo.HISPj7KHQ7;
        return (str == str2 || str.equals(str2)) && this.Wja3o2vx62 == oooO0Oo.Wja3o2vx62;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.HISPj7KHQ7, Long.valueOf(this.Wja3o2vx62)});
    }

    public final String toString() {
        return C3874HISPj7KHQ7.SJowARcXwM.eyd3OXAZgV(this, false);
    }
}
