package oOOO0O0O.o0O0oO;

import java.util.Arrays;
import java.util.regex.Pattern;

/* renamed from: oOOO0O0O.o0O0oO.OooOoo  reason: case insensitive filesystem */
public final class C3894OooOoo extends C3910OyIbF7L6XB {
    public final String Wja3o2vx62;
    public final String eyd3OXAZgV;

    public C3894OooOoo(boolean z, String str, String str2) {
        super(z);
        if (Pattern.matches("[-_0-9a-zA-Z:]+", str)) {
            this.Wja3o2vx62 = str;
            if (str2 != null) {
                if (str2.length() < 40) {
                    throw new IllegalArgumentException("String 'modifiedBy' is shorter than 40");
                } else if (str2.length() > 40) {
                    throw new IllegalArgumentException("String 'modifiedBy' is longer than 40");
                }
            }
            this.eyd3OXAZgV = str2;
            return;
        }
        throw new IllegalArgumentException("String 'parentSharedFolderId' does not match pattern");
    }

    public final boolean equals(Object obj) {
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        if (obj == null || !obj.getClass().equals(C3894OooOoo.class)) {
            return false;
        }
        C3894OooOoo oooOoo = (C3894OooOoo) obj;
        if (this.HISPj7KHQ7 == oooOoo.HISPj7KHQ7 && ((str = this.Wja3o2vx62) == (str2 = oooOoo.Wja3o2vx62) || str.equals(str2))) {
            String str3 = this.eyd3OXAZgV;
            String str4 = oooOoo.eyd3OXAZgV;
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
        return (super.hashCode() * 31) + Arrays.hashCode(new Object[]{this.Wja3o2vx62, this.eyd3OXAZgV});
    }

    public final String toString() {
        return C3874HISPj7KHQ7.OooOO0.eyd3OXAZgV(this, false);
    }
}
