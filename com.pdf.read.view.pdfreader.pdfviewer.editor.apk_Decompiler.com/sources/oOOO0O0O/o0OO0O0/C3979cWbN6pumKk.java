package oOOO0O0O.o0OO0o0;

import java.util.Objects;
import oOOO0O0O.o000ooo0.OooOOO0;

/* renamed from: oOOO0O0O.o0OO0o0.cWbN6pumKk  reason: case insensitive filesystem */
public final class C3979cWbN6pumKk {
    public final boolean BsUTWEAMAI;
    public final int DxDJysLV5r;
    public final String HISPj7KHQ7;
    public final String Wja3o2vx62;
    public final int eyd3OXAZgV;

    public C3979cWbN6pumKk(String str, String str2, int i, int i2, boolean z) {
        this.HISPj7KHQ7 = str;
        this.Wja3o2vx62 = str2;
        this.eyd3OXAZgV = i;
        this.DxDJysLV5r = i2;
        this.BsUTWEAMAI = z;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C3979cWbN6pumKk)) {
            return false;
        }
        C3979cWbN6pumKk cwbn6pumkk = (C3979cWbN6pumKk) obj;
        return this.HISPj7KHQ7.equals(cwbn6pumkk.HISPj7KHQ7) && Objects.equals(this.Wja3o2vx62, cwbn6pumkk.Wja3o2vx62) && this.eyd3OXAZgV == cwbn6pumkk.eyd3OXAZgV && this.DxDJysLV5r == cwbn6pumkk.DxDJysLV5r;
    }

    public final int hashCode() {
        int HISPj7KHQ72 = OooOOO0.HISPj7KHQ7(31, 31, this.HISPj7KHQ7);
        String str = this.Wja3o2vx62;
        return ((((HISPj7KHQ72 + (str == null ? 0 : str.hashCode())) * 31) + this.eyd3OXAZgV) * 31) + this.DxDJysLV5r;
    }
}
