package oOOO0O0O.o0O0oO;

import java.util.Arrays;
import java.util.Date;
import oOOO0O0O.o00O0O.SJowARcXwM;

/* renamed from: oOOO0O0O.o0O0oO.OoooO0  reason: case insensitive filesystem */
public class C3907OoooO0 {
    public final OooOo HISPj7KHQ7;
    public final Oooo0 Wja3o2vx62;
    public final Date eyd3OXAZgV;

    public C3907OoooO0(OooOo oooOo, Oooo0 oooo0, Date date) {
        this.HISPj7KHQ7 = oooOo;
        this.Wja3o2vx62 = oooo0;
        this.eyd3OXAZgV = SJowARcXwM.cWbN6pumKk(date);
    }

    public String HISPj7KHQ7() {
        return C3874HISPj7KHQ7.OooOOo0.eyd3OXAZgV(this, true);
    }

    public boolean equals(Object obj) {
        Oooo0 oooo0;
        Oooo0 oooo02;
        if (obj == this) {
            return true;
        }
        if (obj == null || !obj.getClass().equals(getClass())) {
            return false;
        }
        C3907OoooO0 ooooO0 = (C3907OoooO0) obj;
        OooOo oooOo = this.HISPj7KHQ7;
        OooOo oooOo2 = ooooO0.HISPj7KHQ7;
        if ((oooOo == oooOo2 || (oooOo != null && oooOo.equals(oooOo2))) && ((oooo0 = this.Wja3o2vx62) == (oooo02 = ooooO0.Wja3o2vx62) || (oooo0 != null && oooo0.equals(oooo02)))) {
            Date date = this.eyd3OXAZgV;
            Date date2 = ooooO0.eyd3OXAZgV;
            if (date == date2) {
                return true;
            }
            if (date != null && date.equals(date2)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.HISPj7KHQ7, this.Wja3o2vx62, this.eyd3OXAZgV});
    }

    public String toString() {
        return C3874HISPj7KHQ7.OooOOo0.eyd3OXAZgV(this, false);
    }
}
