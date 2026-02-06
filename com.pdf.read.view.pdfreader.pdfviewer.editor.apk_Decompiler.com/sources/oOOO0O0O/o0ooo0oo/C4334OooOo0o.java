package oOOO0O0O.o0OOo0oO;

import com.ironsource.d9;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0OOo0oO.OooOo0o  reason: case insensitive filesystem */
public final class C4334OooOo0o {
    public static final C4334OooOo0o eyd3OXAZgV = new C4334OooOo0o(0, 0);
    public final long HISPj7KHQ7;
    public final long Wja3o2vx62;

    public C4334OooOo0o(long j, long j2) {
        this.HISPj7KHQ7 = j;
        this.Wja3o2vx62 = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C4334OooOo0o.class != obj.getClass()) {
            return false;
        }
        C4334OooOo0o oooOo0o = (C4334OooOo0o) obj;
        return this.HISPj7KHQ7 == oooOo0o.HISPj7KHQ7 && this.Wja3o2vx62 == oooOo0o.Wja3o2vx62;
    }

    public final int hashCode() {
        return (((int) this.HISPj7KHQ7) * 31) + ((int) this.Wja3o2vx62);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[timeUs=");
        sb.append(this.HISPj7KHQ7);
        sb.append(", position=");
        return C2371HISPj7KHQ7.OooO0o(sb, this.Wja3o2vx62, d9.i.e);
    }
}
