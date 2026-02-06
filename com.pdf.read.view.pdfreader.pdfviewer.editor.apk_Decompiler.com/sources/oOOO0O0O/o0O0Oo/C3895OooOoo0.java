package oOOO0O0O.o0O0oO;

import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.o0O0oO0O.C3922OyIbF7L6XB;

/* renamed from: oOOO0O0O.o0O0oO.OooOoo0  reason: case insensitive filesystem */
public final class C3895OooOoo0 extends C3909OoooO0O {
    public final String BsUTWEAMAI;
    public final C3908OoooO00 OooO00o;
    public final C3875OooO00o OooO0O0;
    public final C3894OooOoo OooO0OO;
    public final List OooO0Oo;
    public final String OooO0o;
    public final Boolean OooO0o0;
    public final long OyIbF7L6XB;
    public final Date R7N8DF4OVS;
    public final String SJowARcXwM;
    public final Date cWbN6pumKk;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C3895OooOoo0(String str, String str2, Date date, Date date2, String str3, long j, String str4, String str5, String str6, C3908OoooO00 ooooO00, C3875OooO00o oooO00o, C3894OooOoo oooOoo, List list, Boolean bool, String str7) {
        super(str, str4, str5, str6);
        String str8 = str3;
        List list2 = list;
        String str9 = str;
        String str10 = str7;
        if (str2.length() >= 1) {
            this.BsUTWEAMAI = str2;
            this.R7N8DF4OVS = SJowARcXwM.cWbN6pumKk(date);
            this.cWbN6pumKk = SJowARcXwM.cWbN6pumKk(date2);
            if (str3.length() < 9) {
                throw new IllegalArgumentException("String 'rev' is shorter than 9");
            } else if (Pattern.matches("[0-9a-f]+", str3)) {
                this.SJowARcXwM = str8;
                this.OyIbF7L6XB = j;
                this.OooO00o = ooooO00;
                this.OooO0O0 = oooO00o;
                this.OooO0OO = oooOoo;
                if (list2 != null) {
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        if (((C3922OyIbF7L6XB) it2.next()) == null) {
                            throw new IllegalArgumentException("An item in list 'propertyGroups' is null");
                        }
                    }
                }
                this.OooO0Oo = list2;
                this.OooO0o0 = bool;
                if (str10 != null) {
                    if (str7.length() < 64) {
                        throw new IllegalArgumentException("String 'contentHash' is shorter than 64");
                    } else if (str7.length() > 64) {
                        throw new IllegalArgumentException("String 'contentHash' is longer than 64");
                    }
                }
                this.OooO0o = str10;
            } else {
                throw new IllegalArgumentException("String 'rev' does not match pattern");
            }
        } else {
            throw new IllegalArgumentException("String 'id' is shorter than 1");
        }
    }

    public final String HISPj7KHQ7() {
        return this.HISPj7KHQ7;
    }

    public final String Wja3o2vx62() {
        return C3874HISPj7KHQ7.OooO.eyd3OXAZgV(this, true);
    }

    public final boolean equals(Object obj) {
        String str;
        String str2;
        Date date;
        Date date2;
        Date date3;
        Date date4;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        C3908OoooO00 ooooO00;
        C3908OoooO00 ooooO002;
        C3875OooO00o oooO00o;
        C3875OooO00o oooO00o2;
        C3894OooOoo oooOoo;
        C3894OooOoo oooOoo2;
        List list;
        List list2;
        Boolean bool;
        Boolean bool2;
        if (obj == this) {
            return true;
        }
        if (obj == null || !obj.getClass().equals(C3895OooOoo0.class)) {
            return false;
        }
        C3895OooOoo0 oooOoo0 = (C3895OooOoo0) obj;
        String str11 = this.HISPj7KHQ7;
        String str12 = oooOoo0.HISPj7KHQ7;
        if ((str11 == str12 || str11.equals(str12)) && (((str = this.BsUTWEAMAI) == (str2 = oooOoo0.BsUTWEAMAI) || str.equals(str2)) && (((date = this.R7N8DF4OVS) == (date2 = oooOoo0.R7N8DF4OVS) || date.equals(date2)) && (((date3 = this.cWbN6pumKk) == (date4 = oooOoo0.cWbN6pumKk) || date3.equals(date4)) && (((str3 = this.SJowARcXwM) == (str4 = oooOoo0.SJowARcXwM) || str3.equals(str4)) && this.OyIbF7L6XB == oooOoo0.OyIbF7L6XB && (((str5 = this.Wja3o2vx62) == (str6 = oooOoo0.Wja3o2vx62) || (str5 != null && str5.equals(str6))) && (((str7 = this.eyd3OXAZgV) == (str8 = oooOoo0.eyd3OXAZgV) || (str7 != null && str7.equals(str8))) && (((str9 = this.DxDJysLV5r) == (str10 = oooOoo0.DxDJysLV5r) || (str9 != null && str9.equals(str10))) && (((ooooO00 = this.OooO00o) == (ooooO002 = oooOoo0.OooO00o) || (ooooO00 != null && ooooO00.equals(ooooO002))) && (((oooO00o = this.OooO0O0) == (oooO00o2 = oooOoo0.OooO0O0) || (oooO00o != null && oooO00o.equals(oooO00o2))) && (((oooOoo = this.OooO0OO) == (oooOoo2 = oooOoo0.OooO0OO) || (oooOoo != null && oooOoo.equals(oooOoo2))) && (((list = this.OooO0Oo) == (list2 = oooOoo0.OooO0Oo) || (list != null && list.equals(list2))) && ((bool = this.OooO0o0) == (bool2 = oooOoo0.OooO0o0) || (bool != null && bool.equals(bool2))))))))))))))) {
            String str13 = this.OooO0o;
            String str14 = oooOoo0.OooO0o;
            if (str13 == str14) {
                return true;
            }
            if (str13 != null && str13.equals(str14)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (super.hashCode() * 31) + Arrays.hashCode(new Object[]{this.BsUTWEAMAI, this.R7N8DF4OVS, this.cWbN6pumKk, this.SJowARcXwM, Long.valueOf(this.OyIbF7L6XB), this.OooO00o, this.OooO0O0, this.OooO0OO, this.OooO0Oo, this.OooO0o0, this.OooO0o});
    }

    public final String toString() {
        return C3874HISPj7KHQ7.OooO.eyd3OXAZgV(this, false);
    }
}
