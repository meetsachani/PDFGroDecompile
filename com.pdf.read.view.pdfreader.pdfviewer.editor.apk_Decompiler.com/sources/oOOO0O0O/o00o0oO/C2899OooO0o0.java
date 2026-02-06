package oOOO0O0O.o00o0oO;

import androidx.work.WorkInfo$State;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00o0oO.OooO0o0  reason: case insensitive filesystem */
public final class C2899OooO0o0 {
    public String HISPj7KHQ7;
    public WorkInfo$State Wja3o2vx62;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2899OooO0o0)) {
            return false;
        }
        C2899OooO0o0 oooO0o0 = (C2899OooO0o0) obj;
        return C8255OooO0o0.OooO0o(this.HISPj7KHQ7, oooO0o0.HISPj7KHQ7) && this.Wja3o2vx62 == oooO0o0.Wja3o2vx62;
    }

    public final int hashCode() {
        return this.Wja3o2vx62.hashCode() + (this.HISPj7KHQ7.hashCode() * 31);
    }

    public final String toString() {
        return "IdAndState(id=" + this.HISPj7KHQ7 + ", state=" + this.Wja3o2vx62 + ')';
    }
}
