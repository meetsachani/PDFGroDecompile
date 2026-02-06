package oOOO0O0O.o00O0OoO;

import com.ironsource.d9;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public final class Oooo0 {
    public final C2205Oooo0o0 HISPj7KHQ7;
    public final C2205Oooo0o0 Wja3o2vx62;

    public Oooo0(C2205Oooo0o0 oooo0o0, C2205Oooo0o0 oooo0o02) {
        this.HISPj7KHQ7 = oooo0o0;
        this.Wja3o2vx62 = oooo0o02;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Oooo0.class != obj.getClass()) {
            return false;
        }
        Oooo0 oooo0 = (Oooo0) obj;
        return this.HISPj7KHQ7.equals(oooo0.HISPj7KHQ7) && this.Wja3o2vx62.equals(oooo0.Wja3o2vx62);
    }

    public final int hashCode() {
        return this.Wja3o2vx62.hashCode() + (this.HISPj7KHQ7.hashCode() * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder(d9.i.d);
        C2205Oooo0o0 oooo0o0 = this.HISPj7KHQ7;
        sb.append(oooo0o0);
        C2205Oooo0o0 oooo0o02 = this.Wja3o2vx62;
        if (oooo0o0.equals(oooo0o02)) {
            str = "";
        } else {
            str = ", " + oooo0o02;
        }
        return C2371HISPj7KHQ7.OooO0oO(sb, str, d9.i.e);
    }
}
