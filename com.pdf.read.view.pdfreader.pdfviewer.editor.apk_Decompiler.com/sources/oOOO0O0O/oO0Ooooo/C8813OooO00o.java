package oOOO0O0O.oO0oooOo;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.SimpleTimeZone;
import java.util.TimeZone;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oOOO00oO.OooO00o;
import org.slf4j.Marker;

/* renamed from: oOOO0O0O.oO0oooOo.OooO00o  reason: case insensitive filesystem */
public class C8813OooO00o extends C8825OooOOO0 {
    public static final C8876Wja3o2vx62 o0000OO = new C8876Wja3o2vx62(C8813OooO00o.class, 6);
    public final byte[] o0000OO0;

    public C8813OooO00o(byte[] bArr) {
        if (bArr.length >= 4) {
            this.o0000OO0 = bArr;
            if (!OooOo00(0) || !OooOo00(1) || !OooOo00(2) || !OooOo00(3)) {
                throw new IllegalArgumentException("illegal characters in GeneralizedTime string");
            }
            return;
        }
        throw new IllegalArgumentException("GeneralizedTime string too short");
    }

    public static String OooOO0o(int i) {
        return i < 10 ? C2371HISPj7KHQ7.cWbN6pumKk(i, "0") : Integer.toString(i);
    }

    public static C8813OooO00o OooOOO(C8877cWbN6pumKk cwbn6pumkk) {
        if (cwbn6pumkk == null || (cwbn6pumkk instanceof C8813OooO00o)) {
            return (C8813OooO00o) cwbn6pumkk;
        }
        C8825OooOOO0 BsUTWEAMAI = cwbn6pumkk.BsUTWEAMAI();
        if (BsUTWEAMAI instanceof C8813OooO00o) {
            return (C8813OooO00o) BsUTWEAMAI;
        }
        if (cwbn6pumkk instanceof byte[]) {
            try {
                return (C8813OooO00o) o0000OO.OooO0Oo((byte[]) cwbn6pumkk);
            } catch (Exception e) {
                throw new IllegalArgumentException("encoding error in getInstance: " + e.toString());
            }
        } else {
            throw new IllegalArgumentException("illegal object in getInstance: ".concat(cwbn6pumkk.getClass().getName()));
        }
    }

    public static String OooOo0(String str) {
        String str2;
        StringBuilder sb;
        String substring = str.substring(14);
        int i = 1;
        while (i < substring.length() && '0' <= (r4 = substring.charAt(i)) && r4 <= '9') {
            i++;
        }
        int i2 = i - 1;
        if (i2 > 3) {
            str2 = substring.substring(0, 4) + substring.substring(i);
            sb = new StringBuilder();
        } else if (i2 == 1) {
            str2 = substring.substring(0, i) + "00" + substring.substring(i);
            sb = new StringBuilder();
        } else if (i2 != 2) {
            return str;
        } else {
            str2 = substring.substring(0, i) + "0" + substring.substring(i);
            sb = new StringBuilder();
        }
        sb.append(str.substring(0, 14));
        sb.append(str2);
        return sb.toString();
    }

    public C8825OooOOO0 OooO() {
        return new C8813OooO00o(this.o0000OO0);
    }

    public final boolean OooO00o(C8825OooOOO0 oooOOO0) {
        if (!(oooOOO0 instanceof C8813OooO00o)) {
            return false;
        }
        return Arrays.equals(this.o0000OO0, ((C8813OooO00o) oooOOO0).o0000OO0);
    }

    public void OooO0O0(C8823OooOO0o oooOO0o, boolean z) {
        oooOO0o.OooO00o(this.o0000OO0, 24, z);
    }

    public final boolean OooO0OO() {
        return false;
    }

    public int OooO0o0(boolean z) {
        return C8823OooOO0o.DxDJysLV5r(this.o0000OO0.length, z);
    }

    public final SimpleDateFormat OooOO0O() {
        SimpleDateFormat simpleDateFormat = OooOOOo() ? new SimpleDateFormat("yyyyMMddHHmmss.SSSz") : OooOOo() ? new SimpleDateFormat("yyyyMMddHHmmssz") : OooOOo0() ? new SimpleDateFormat("yyyyMMddHHmmz") : new SimpleDateFormat("yyyyMMddHHz");
        simpleDateFormat.setTimeZone(new SimpleTimeZone(0, "Z"));
        return simpleDateFormat;
    }

    public final Date OooOOO0() {
        SimpleDateFormat simpleDateFormat;
        String HISPj7KHQ7 = OooO00o.HISPj7KHQ7(this.o0000OO0);
        if (HISPj7KHQ7.endsWith("Z")) {
            simpleDateFormat = OooOOOo() ? new SimpleDateFormat("yyyyMMddHHmmss.SSS'Z'") : OooOOo() ? new SimpleDateFormat("yyyyMMddHHmmss'Z'") : OooOOo0() ? new SimpleDateFormat("yyyyMMddHHmm'Z'") : new SimpleDateFormat("yyyyMMddHH'Z'");
            simpleDateFormat.setTimeZone(new SimpleTimeZone(0, "Z"));
        } else if (HISPj7KHQ7.indexOf(45) > 0 || HISPj7KHQ7.indexOf(43) > 0) {
            HISPj7KHQ7 = OooOOOO();
            simpleDateFormat = OooOO0O();
        } else {
            simpleDateFormat = OooOOOo() ? new SimpleDateFormat("yyyyMMddHHmmss.SSS") : OooOOo() ? new SimpleDateFormat("yyyyMMddHHmmss") : OooOOo0() ? new SimpleDateFormat("yyyyMMddHHmm") : new SimpleDateFormat("yyyyMMddHH");
            simpleDateFormat.setTimeZone(new SimpleTimeZone(0, TimeZone.getDefault().getID()));
        }
        if (OooOOOo()) {
            HISPj7KHQ7 = OooOo0(HISPj7KHQ7);
        }
        return C8880o00oO0o.HISPj7KHQ7(simpleDateFormat.parse(HISPj7KHQ7));
    }

    public final String OooOOOO() {
        String str;
        String HISPj7KHQ7 = OooO00o.HISPj7KHQ7(this.o0000OO0);
        int i = 1;
        if (HISPj7KHQ7.charAt(HISPj7KHQ7.length() - 1) == 'Z') {
            return HISPj7KHQ7.substring(0, HISPj7KHQ7.length() - 1) + "GMT+00:00";
        }
        int length = HISPj7KHQ7.length();
        char charAt = HISPj7KHQ7.charAt(length - 6);
        if ((charAt == '-' || charAt == '+') && HISPj7KHQ7.indexOf("GMT") == length - 9) {
            return HISPj7KHQ7;
        }
        int length2 = HISPj7KHQ7.length();
        int i2 = length2 - 5;
        char charAt2 = HISPj7KHQ7.charAt(i2);
        if (charAt2 == '-' || charAt2 == '+') {
            StringBuilder sb = new StringBuilder();
            sb.append(HISPj7KHQ7.substring(0, i2));
            sb.append("GMT");
            int i3 = length2 - 2;
            sb.append(HISPj7KHQ7.substring(i2, i3));
            sb.append(":");
            sb.append(HISPj7KHQ7.substring(i3));
            return sb.toString();
        }
        int length3 = HISPj7KHQ7.length() - 3;
        char charAt3 = HISPj7KHQ7.charAt(length3);
        if (charAt3 == '-' || charAt3 == '+') {
            return HISPj7KHQ7.substring(0, length3) + "GMT" + HISPj7KHQ7.substring(length3) + ":00";
        }
        StringBuilder OooOO0O = C2371HISPj7KHQ7.OooOO0O(HISPj7KHQ7);
        TimeZone timeZone = TimeZone.getDefault();
        int rawOffset = timeZone.getRawOffset();
        if (rawOffset < 0) {
            rawOffset = -rawOffset;
            str = "-";
        } else {
            str = Marker.ANY_NON_NULL_MARKER;
        }
        int i4 = rawOffset / 3600000;
        int i5 = (rawOffset - (3600000 * i4)) / 60000;
        try {
            if (timeZone.useDaylightTime()) {
                if (OooOOOo()) {
                    HISPj7KHQ7 = OooOo0(HISPj7KHQ7);
                }
                if (timeZone.inDaylightTime(OooOO0O().parse(HISPj7KHQ7 + "GMT" + str + OooOO0o(i4) + ":" + OooOO0o(i5)))) {
                    if (!str.equals(Marker.ANY_NON_NULL_MARKER)) {
                        i = -1;
                    }
                    i4 += i;
                }
            }
        } catch (ParseException unused) {
        }
        OooOO0O.append("GMT" + str + OooOO0o(i4) + ":" + OooOO0o(i5));
        return OooOO0O.toString();
    }

    public final boolean OooOOOo() {
        int i = 0;
        while (true) {
            byte[] bArr = this.o0000OO0;
            if (i == bArr.length) {
                return false;
            }
            if (bArr[i] == 46 && i == 14) {
                return true;
            }
            i++;
        }
    }

    public final boolean OooOOo() {
        return OooOo00(12) && OooOo00(13);
    }

    public final boolean OooOOo0() {
        return OooOo00(10) && OooOo00(11);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0005, code lost:
        r3 = r0[r3];
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean OooOo00(int r3) {
        /*
            r2 = this;
            byte[] r0 = r2.o0000OO0
            int r1 = r0.length
            if (r1 <= r3) goto L_0x0011
            byte r3 = r0[r3]
            r0 = 48
            if (r3 < r0) goto L_0x0011
            r0 = 57
            if (r3 > r0) goto L_0x0011
            r3 = 1
            goto L_0x0012
        L_0x0011:
            r3 = 0
        L_0x0012:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0oooOo.C8813OooO00o.OooOo00(int):boolean");
    }

    public final int hashCode() {
        return C3607eyd3OXAZgV.OooOoO(this.o0000OO0);
    }
}
