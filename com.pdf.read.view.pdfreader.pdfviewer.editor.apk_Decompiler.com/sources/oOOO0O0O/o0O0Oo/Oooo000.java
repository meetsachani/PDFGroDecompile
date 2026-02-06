package oOOO0O0O.o0O0oO;

import java.util.Arrays;
import java.util.regex.Pattern;
import oOOO0O0O.o0O0oO0O.C3921OooO0O0;

public final class Oooo000 {
    public final C3921OooO0O0 BsUTWEAMAI;
    public final boolean DxDJysLV5r;
    public final String HISPj7KHQ7;
    public final boolean Wja3o2vx62;
    public final boolean eyd3OXAZgV;

    public Oooo000(String str, boolean z, boolean z2, boolean z3, C3921OooO0O0 oooO0O0) {
        if (str == null) {
            throw new IllegalArgumentException("Required value for 'path' is null");
        } else if (Pattern.matches("(/(.|[\\r\\n])*|id:.*)|(rev:[0-9a-f]{9,})|(ns:[0-9]+(/.*)?)", str)) {
            this.HISPj7KHQ7 = str;
            this.Wja3o2vx62 = z;
            this.eyd3OXAZgV = z2;
            this.DxDJysLV5r = z3;
            this.BsUTWEAMAI = oooO0O0;
        } else {
            throw new IllegalArgumentException("String 'path' does not match pattern");
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !obj.getClass().equals(Oooo000.class)) {
            return false;
        }
        Oooo000 oooo000 = (Oooo000) obj;
        String str = this.HISPj7KHQ7;
        String str2 = oooo000.HISPj7KHQ7;
        if ((str == str2 || str.equals(str2)) && this.Wja3o2vx62 == oooo000.Wja3o2vx62 && this.eyd3OXAZgV == oooo000.eyd3OXAZgV && this.DxDJysLV5r == oooo000.DxDJysLV5r) {
            C3921OooO0O0 oooO0O0 = this.BsUTWEAMAI;
            C3921OooO0O0 oooO0O02 = oooo000.BsUTWEAMAI;
            if (oooO0O0 == oooO0O02) {
                return true;
            }
            if (oooO0O0 != null && oooO0O0.equals(oooO0O02)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.HISPj7KHQ7, Boolean.valueOf(this.Wja3o2vx62), Boolean.valueOf(this.eyd3OXAZgV), Boolean.valueOf(this.DxDJysLV5r), this.BsUTWEAMAI});
    }

    public final String toString() {
        return C3874HISPj7KHQ7.OooOOO0.eyd3OXAZgV(this, false);
    }
}
