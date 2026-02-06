package oOOO0O0O.o0OOo0oO;

import com.ironsource.d9;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0OOo0oO.OooOo00  reason: case insensitive filesystem */
public final class C4332OooOo00 {
    public final C4334OooOo0o HISPj7KHQ7;
    public final C4334OooOo0o Wja3o2vx62;

    public C4332OooOo00(C4334OooOo0o oooOo0o, C4334OooOo0o oooOo0o2) {
        this.HISPj7KHQ7 = oooOo0o;
        this.Wja3o2vx62 = oooOo0o2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C4332OooOo00.class != obj.getClass()) {
            return false;
        }
        C4332OooOo00 oooOo00 = (C4332OooOo00) obj;
        return this.HISPj7KHQ7.equals(oooOo00.HISPj7KHQ7) && this.Wja3o2vx62.equals(oooOo00.Wja3o2vx62);
    }

    public final int hashCode() {
        return this.Wja3o2vx62.hashCode() + (this.HISPj7KHQ7.hashCode() * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder(d9.i.d);
        C4334OooOo0o oooOo0o = this.HISPj7KHQ7;
        sb.append(oooOo0o);
        C4334OooOo0o oooOo0o2 = this.Wja3o2vx62;
        if (oooOo0o.equals(oooOo0o2)) {
            str = "";
        } else {
            str = ", " + oooOo0o2;
        }
        return C2371HISPj7KHQ7.OooO0oO(sb, str, d9.i.e);
    }
}
