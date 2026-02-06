package oOOO0O0O.o0O0oO;

import java.util.Arrays;
import java.util.regex.Pattern;
import oOOO0O0O.o0O0oO0O.C3921OooO0O0;

/* renamed from: oOOO0O0O.o0O0oO.Oooo0O0  reason: case insensitive filesystem */
public final class C3901Oooo0O0 {
    public final boolean BsUTWEAMAI;
    public final boolean DxDJysLV5r;
    public final String HISPj7KHQ7;
    public final C3921OooO0O0 OyIbF7L6XB;
    public final boolean R7N8DF4OVS;
    public final C3912SJowARcXwM SJowARcXwM;
    public final boolean Wja3o2vx62;
    public final Long cWbN6pumKk;
    public final boolean eyd3OXAZgV;

    public C3901Oooo0O0(String str, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, Long l, C3912SJowARcXwM sJowARcXwM, C3921OooO0O0 oooO0O0) {
        if (Pattern.matches("(/(.|[\\r\\n])*)?|id:.*|(ns:[0-9]+(/.*)?)", str)) {
            this.HISPj7KHQ7 = str;
            this.Wja3o2vx62 = z;
            this.eyd3OXAZgV = z2;
            this.DxDJysLV5r = z3;
            this.BsUTWEAMAI = z4;
            this.R7N8DF4OVS = z5;
            if (l != null) {
                if (l.longValue() < 1) {
                    throw new IllegalArgumentException("Number 'limit' is smaller than 1L");
                } else if (l.longValue() > 2000) {
                    throw new IllegalArgumentException("Number 'limit' is larger than 2000L");
                }
            }
            this.cWbN6pumKk = l;
            this.SJowARcXwM = sJowARcXwM;
            this.OyIbF7L6XB = oooO0O0;
            return;
        }
        throw new IllegalArgumentException("String 'path' does not match pattern");
    }

    public final boolean equals(Object obj) {
        Long l;
        Long l2;
        C3912SJowARcXwM sJowARcXwM;
        C3912SJowARcXwM sJowARcXwM2;
        if (obj == this) {
            return true;
        }
        if (obj == null || !obj.getClass().equals(C3901Oooo0O0.class)) {
            return false;
        }
        C3901Oooo0O0 oooo0O0 = (C3901Oooo0O0) obj;
        String str = this.HISPj7KHQ7;
        String str2 = oooo0O0.HISPj7KHQ7;
        if ((str == str2 || str.equals(str2)) && this.Wja3o2vx62 == oooo0O0.Wja3o2vx62 && this.eyd3OXAZgV == oooo0O0.eyd3OXAZgV && this.DxDJysLV5r == oooo0O0.DxDJysLV5r && this.BsUTWEAMAI == oooo0O0.BsUTWEAMAI && this.R7N8DF4OVS == oooo0O0.R7N8DF4OVS && (((l = this.cWbN6pumKk) == (l2 = oooo0O0.cWbN6pumKk) || (l != null && l.equals(l2))) && ((sJowARcXwM = this.SJowARcXwM) == (sJowARcXwM2 = oooo0O0.SJowARcXwM) || (sJowARcXwM != null && sJowARcXwM.equals(sJowARcXwM2))))) {
            C3921OooO0O0 oooO0O0 = this.OyIbF7L6XB;
            C3921OooO0O0 oooO0O02 = oooo0O0.OyIbF7L6XB;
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
        return Arrays.hashCode(new Object[]{this.HISPj7KHQ7, Boolean.valueOf(this.Wja3o2vx62), Boolean.valueOf(this.eyd3OXAZgV), Boolean.valueOf(this.DxDJysLV5r), Boolean.valueOf(this.BsUTWEAMAI), Boolean.valueOf(this.R7N8DF4OVS), this.cWbN6pumKk, this.SJowARcXwM, this.OyIbF7L6XB});
    }

    public final String toString() {
        return C3874HISPj7KHQ7.OooOOOO.eyd3OXAZgV(this, false);
    }
}
