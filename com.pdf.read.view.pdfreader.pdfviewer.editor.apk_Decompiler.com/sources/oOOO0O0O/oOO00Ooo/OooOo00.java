package oOOO0O0O.oOO00OOO;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.SimpleTimeZone;
import oOOO0O0O.oO0oooOo.C8813OooO00o;
import oOOO0O0O.oO0oooOo.C8817OooO0o;
import oOOO0O0O.oO0oooOo.C8825OooOOO0;
import oOOO0O0O.oO0oooOo.C8832OooOo0;
import oOOO0O0O.oO0oooOo.C8874R7N8DF4OVS;
import oOOO0O0O.oO0oooOo.C8877cWbN6pumKk;
import oOOO0O0O.oO0oooOo.C8880o00oO0o;

public final class OooOo00 extends C8817OooO0o implements C8874R7N8DF4OVS {
    public final C8825OooOOO0 o0000OO0;

    public OooOo00(C8825OooOOO0 oooOOO0) {
        if ((oooOOO0 instanceof C8832OooOo0) || (oooOOO0 instanceof C8813OooO00o)) {
            this.o0000OO0 = oooOOO0;
            return;
        }
        throw new IllegalArgumentException("unknown object passed to Time");
    }

    public static OooOo00 OooO0O0(C8877cWbN6pumKk cwbn6pumkk) {
        if (cwbn6pumkk == null || (cwbn6pumkk instanceof OooOo00)) {
            return (OooOo00) cwbn6pumkk;
        }
        if (cwbn6pumkk instanceof C8832OooOo0) {
            return new OooOo00((C8832OooOo0) cwbn6pumkk);
        }
        if (cwbn6pumkk instanceof C8813OooO00o) {
            return new OooOo00((C8813OooO00o) cwbn6pumkk);
        }
        throw new IllegalArgumentException("unknown object in factory: ".concat(cwbn6pumkk.getClass().getName()));
    }

    public final C8825OooOOO0 BsUTWEAMAI() {
        return this.o0000OO0;
    }

    public final Date OooO00o() {
        try {
            C8825OooOOO0 oooOOO0 = this.o0000OO0;
            if (!(oooOOO0 instanceof C8832OooOo0)) {
                return ((C8813OooO00o) oooOOO0).OooOOO0();
            }
            C8832OooOo0 oooOo0 = (C8832OooOo0) oooOOO0;
            oooOo0.getClass();
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMddHHmmssz");
            simpleDateFormat.setTimeZone(new SimpleTimeZone(0, "Z"));
            String OooOO0O = oooOo0.OooOO0O();
            return C8880o00oO0o.HISPj7KHQ7(simpleDateFormat.parse((OooOO0O.charAt(0) < '5' ? "20" : "19").concat(OooOO0O)));
        } catch (ParseException e) {
            throw new IllegalStateException("invalid date string: " + e.getMessage());
        }
    }

    public final String OooO0OO() {
        C8825OooOOO0 oooOOO0 = this.o0000OO0;
        if (!(oooOOO0 instanceof C8832OooOo0)) {
            return ((C8813OooO00o) oooOOO0).OooOOOO();
        }
        String OooOO0O = ((C8832OooOo0) oooOOO0).OooOO0O();
        return (OooOO0O.charAt(0) < '5' ? "20" : "19").concat(OooOO0O);
    }

    public final String toString() {
        return OooO0OO();
    }
}
