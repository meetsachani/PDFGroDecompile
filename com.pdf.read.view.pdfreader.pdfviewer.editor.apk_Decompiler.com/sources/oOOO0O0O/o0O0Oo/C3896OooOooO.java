package oOOO0O0O.o0O0oO;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import oOOO0O0O.o0O0oO0O.C3922OyIbF7L6XB;

/* renamed from: oOOO0O0O.o0O0oO.OooOooO  reason: case insensitive filesystem */
public final class C3896OooOooO extends C3909OoooO0O {
    public final String BsUTWEAMAI;
    public final String R7N8DF4OVS;
    public final List SJowARcXwM;
    public final C3897OooOooo cWbN6pumKk;

    public C3896OooOooO(String str, String str2, String str3, String str4, String str5, String str6, C3897OooOooo oooOooo, List list) {
        super(str, str3, str4, str5);
        if (str2.length() >= 1) {
            this.BsUTWEAMAI = str2;
            if (str6 == null || Pattern.matches("[-_0-9a-zA-Z:]+", str6)) {
                this.R7N8DF4OVS = str6;
                this.cWbN6pumKk = oooOooo;
                if (list != null) {
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        if (((C3922OyIbF7L6XB) it2.next()) == null) {
                            throw new IllegalArgumentException("An item in list 'propertyGroups' is null");
                        }
                    }
                }
                this.SJowARcXwM = list;
                return;
            }
            throw new IllegalArgumentException("String 'sharedFolderId' does not match pattern");
        }
        throw new IllegalArgumentException("String 'id' is shorter than 1");
    }

    public final String HISPj7KHQ7() {
        return this.HISPj7KHQ7;
    }

    public final String Wja3o2vx62() {
        return C3874HISPj7KHQ7.OooOO0O.eyd3OXAZgV(this, true);
    }

    public final boolean equals(Object obj) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        C3897OooOooo oooOooo;
        C3897OooOooo oooOooo2;
        if (obj == this) {
            return true;
        }
        if (obj == null || !obj.getClass().equals(C3896OooOooO.class)) {
            return false;
        }
        C3896OooOooO oooOooO = (C3896OooOooO) obj;
        String str11 = this.HISPj7KHQ7;
        String str12 = oooOooO.HISPj7KHQ7;
        if ((str11 == str12 || str11.equals(str12)) && (((str = this.BsUTWEAMAI) == (str2 = oooOooO.BsUTWEAMAI) || str.equals(str2)) && (((str3 = this.Wja3o2vx62) == (str4 = oooOooO.Wja3o2vx62) || (str3 != null && str3.equals(str4))) && (((str5 = this.eyd3OXAZgV) == (str6 = oooOooO.eyd3OXAZgV) || (str5 != null && str5.equals(str6))) && (((str7 = this.DxDJysLV5r) == (str8 = oooOooO.DxDJysLV5r) || (str7 != null && str7.equals(str8))) && (((str9 = this.R7N8DF4OVS) == (str10 = oooOooO.R7N8DF4OVS) || (str9 != null && str9.equals(str10))) && ((oooOooo = this.cWbN6pumKk) == (oooOooo2 = oooOooO.cWbN6pumKk) || (oooOooo != null && oooOooo.equals(oooOooo2))))))))) {
            List list = this.SJowARcXwM;
            List list2 = oooOooO.SJowARcXwM;
            if (list == list2) {
                return true;
            }
            if (list != null && list.equals(list2)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (super.hashCode() * 31) + Arrays.hashCode(new Object[]{this.BsUTWEAMAI, this.R7N8DF4OVS, this.cWbN6pumKk, this.SJowARcXwM});
    }

    public final String toString() {
        return C3874HISPj7KHQ7.OooOO0O.eyd3OXAZgV(this, false);
    }
}
