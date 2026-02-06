package oOOO0O0O.o00OoOoo;

import com.google.android.gms.ads.AdError;
import java.util.Locale;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.OooOO0;
import oOOO0O0O.oO0oOo00.OooOO0O;

/* renamed from: oOOO0O0O.o00OoOoo.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C2538eyd3OXAZgV {
    public final String BsUTWEAMAI;
    public final int DxDJysLV5r;
    public final String HISPj7KHQ7;
    public final int R7N8DF4OVS;
    public final String Wja3o2vx62;
    public final int cWbN6pumKk;
    public final boolean eyd3OXAZgV;

    public C2538eyd3OXAZgV(int i, String str, String str2, String str3, boolean z, int i2) {
        C8255OooO0o0.OooOOO0(str, "name");
        C8255OooO0o0.OooOOO0(str2, "type");
        this.HISPj7KHQ7 = str;
        this.Wja3o2vx62 = str2;
        this.eyd3OXAZgV = z;
        this.DxDJysLV5r = i;
        this.BsUTWEAMAI = str3;
        this.R7N8DF4OVS = i2;
        String upperCase = str2.toUpperCase(Locale.ROOT);
        C8255OooO0o0.OooOO0o(upperCase, "toUpperCase(...)");
        this.cWbN6pumKk = OooOO0.o0Oo0oo(upperCase, "INT", false) ? 3 : (OooOO0.o0Oo0oo(upperCase, "CHAR", false) || OooOO0.o0Oo0oo(upperCase, "CLOB", false) || OooOO0.o0Oo0oo(upperCase, "TEXT", false)) ? 2 : OooOO0.o0Oo0oo(upperCase, "BLOB", false) ? 5 : (OooOO0.o0Oo0oo(upperCase, "REAL", false) || OooOO0.o0Oo0oo(upperCase, "FLOA", false) || OooOO0.o0Oo0oo(upperCase, "DOUB", false)) ? 4 : 1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2538eyd3OXAZgV) {
            C2538eyd3OXAZgV eyd3oxazgv = (C2538eyd3OXAZgV) obj;
            if ((this.DxDJysLV5r > 0) == (eyd3oxazgv.DxDJysLV5r > 0) && C8255OooO0o0.OooO0o(this.HISPj7KHQ7, eyd3oxazgv.HISPj7KHQ7) && this.eyd3OXAZgV == eyd3oxazgv.eyd3OXAZgV) {
                int i = eyd3oxazgv.R7N8DF4OVS;
                String str = eyd3oxazgv.BsUTWEAMAI;
                int i2 = this.R7N8DF4OVS;
                String str2 = this.BsUTWEAMAI;
                if ((i2 != 1 || i != 2 || str2 == null || C8255OooO0o0.OooOo0O(str2, str)) && ((i2 != 2 || i != 1 || str == null || C8255OooO0o0.OooOo0O(str, str2)) && ((i2 == 0 || i2 != i || (str2 == null ? str == null : C8255OooO0o0.OooOo0O(str2, str))) && this.cWbN6pumKk == eyd3oxazgv.cWbN6pumKk))) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((((this.HISPj7KHQ7.hashCode() * 31) + this.cWbN6pumKk) * 31) + (this.eyd3OXAZgV ? 1231 : 1237)) * 31) + this.DxDJysLV5r;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("\n            |Column {\n            |   name = '");
        sb.append(this.HISPj7KHQ7);
        sb.append("',\n            |   type = '");
        sb.append(this.Wja3o2vx62);
        sb.append("',\n            |   affinity = '");
        sb.append(this.cWbN6pumKk);
        sb.append("',\n            |   notNull = '");
        sb.append(this.eyd3OXAZgV);
        sb.append("',\n            |   primaryKeyPosition = '");
        sb.append(this.DxDJysLV5r);
        sb.append("',\n            |   defaultValue = '");
        String str = this.BsUTWEAMAI;
        if (str == null) {
            str = AdError.UNDEFINED_DOMAIN;
        }
        sb.append(str);
        sb.append("'\n            |}\n        ");
        return OooOO0O.OooooOo(OooOO0O.Oooooo(sb.toString()));
    }
}
