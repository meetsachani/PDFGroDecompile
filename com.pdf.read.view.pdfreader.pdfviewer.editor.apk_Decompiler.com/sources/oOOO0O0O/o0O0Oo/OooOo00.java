package oOOO0O0O.o0O0oO;

import java.util.Arrays;
import java.util.regex.Pattern;

public final class OooOo00 {
    public final String HISPj7KHQ7;
    public final String Wja3o2vx62;

    public OooOo00(String str, String str2) {
        if (str == null) {
            throw new IllegalArgumentException("Required value for 'path' is null");
        } else if (Pattern.matches("(/(.|[\\r\\n])*)|(ns:[0-9]+(/.*)?)|(id:.*)", str)) {
            this.HISPj7KHQ7 = str;
            if (str2 != null) {
                if (str2.length() < 9) {
                    throw new IllegalArgumentException("String 'parentRev' is shorter than 9");
                } else if (!Pattern.matches("[0-9a-f]+", str2)) {
                    throw new IllegalArgumentException("String 'parentRev' does not match pattern");
                }
            }
            this.Wja3o2vx62 = str2;
        } else {
            throw new IllegalArgumentException("String 'path' does not match pattern");
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !obj.getClass().equals(OooOo00.class)) {
            return false;
        }
        OooOo00 oooOo00 = (OooOo00) obj;
        String str = this.HISPj7KHQ7;
        String str2 = oooOo00.HISPj7KHQ7;
        if (str == str2 || str.equals(str2)) {
            String str3 = this.Wja3o2vx62;
            String str4 = oooOo00.Wja3o2vx62;
            if (str3 == str4) {
                return true;
            }
            if (str3 != null && str3.equals(str4)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.HISPj7KHQ7, this.Wja3o2vx62});
    }

    public final String toString() {
        return C3874HISPj7KHQ7.OooO0o0.eyd3OXAZgV(this, false);
    }
}
