package oOOO0O0O.o0O0oO;

import java.util.Arrays;
import java.util.regex.Pattern;

/* renamed from: oOOO0O0O.o0O0oO.OoooO0O  reason: case insensitive filesystem */
public class C3909OoooO0O {
    public final String DxDJysLV5r;
    public final String HISPj7KHQ7;
    public final String Wja3o2vx62;
    public final String eyd3OXAZgV;

    public C3909OoooO0O(String str, String str2, String str3, String str4) {
        this.HISPj7KHQ7 = str;
        this.Wja3o2vx62 = str2;
        this.eyd3OXAZgV = str3;
        if (str4 == null || Pattern.matches("[-_0-9a-zA-Z:]+", str4)) {
            this.DxDJysLV5r = str4;
            return;
        }
        throw new IllegalArgumentException("String 'parentSharedFolderId' does not match pattern");
    }

    public String HISPj7KHQ7() {
        return this.HISPj7KHQ7;
    }

    public String Wja3o2vx62() {
        return C3874HISPj7KHQ7.OooOOo.eyd3OXAZgV(this, true);
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        String str3;
        String str4;
        if (obj == this) {
            return true;
        }
        if (obj == null || !obj.getClass().equals(getClass())) {
            return false;
        }
        C3909OoooO0O ooooO0O = (C3909OoooO0O) obj;
        String str5 = this.HISPj7KHQ7;
        String str6 = ooooO0O.HISPj7KHQ7;
        if ((str5 == str6 || str5.equals(str6)) && (((str = this.Wja3o2vx62) == (str2 = ooooO0O.Wja3o2vx62) || (str != null && str.equals(str2))) && ((str3 = this.eyd3OXAZgV) == (str4 = ooooO0O.eyd3OXAZgV) || (str3 != null && str3.equals(str4))))) {
            String str7 = this.DxDJysLV5r;
            String str8 = ooooO0O.DxDJysLV5r;
            if (str7 == str8) {
                return true;
            }
            if (str7 != null && str7.equals(str8)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.HISPj7KHQ7, this.Wja3o2vx62, this.eyd3OXAZgV, this.DxDJysLV5r});
    }

    public String toString() {
        return C3874HISPj7KHQ7.OooOOo.eyd3OXAZgV(this, false);
    }
}
