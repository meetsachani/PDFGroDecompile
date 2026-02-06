package oOOO0O0O.o0ooO0OO;

import com.ironsource.d9;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0ooO0OO.OooOoO0  reason: case insensitive filesystem */
public final class C6719OooOoO0 {
    public final int HISPj7KHQ7;
    public final int Wja3o2vx62;
    public final String eyd3OXAZgV;

    public C6719OooOoO0(int i, int i2, String str) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = i2;
        this.eyd3OXAZgV = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C6719OooOoO0.class != obj.getClass()) {
            return false;
        }
        C6719OooOoO0 oooOoO0 = (C6719OooOoO0) obj;
        String str = oooOoO0.eyd3OXAZgV;
        String str2 = this.eyd3OXAZgV;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        return this.HISPj7KHQ7 == oooOoO0.HISPj7KHQ7 && this.Wja3o2vx62 == oooOoO0.Wja3o2vx62;
    }

    public final int hashCode() {
        String str = this.eyd3OXAZgV;
        return (((((str == null ? 0 : str.hashCode()) + 31) * 31) + this.HISPj7KHQ7) * 31) + this.Wja3o2vx62;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(C6719OooOoO0.class.getSimpleName());
        sb.append(" [id=");
        sb.append(this.HISPj7KHQ7);
        sb.append(", width=");
        sb.append(this.Wja3o2vx62);
        sb.append(", chars=");
        return C2371HISPj7KHQ7.OooO0oO(sb, this.eyd3OXAZgV, d9.i.e);
    }
}
