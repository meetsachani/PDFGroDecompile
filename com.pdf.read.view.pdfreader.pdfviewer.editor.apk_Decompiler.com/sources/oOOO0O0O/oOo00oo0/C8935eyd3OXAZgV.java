package oOOO0O0O.oOO00Oo0;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import oOOO0O0O.oO0oooOo.C8813OooO00o;
import oOOO0O0O.oO0oooOo.C8854OoooO;
import oOOO0O0O.oO0oooOo.C8877cWbN6pumKk;
import oOOO0O0O.oOO00OOO.C8902OooO0Oo;
import oOOO0O0O.oOO00OOO.HISPj7KHQ7;
import oOOO0O0O.oOOO00oO.cWbN6pumKk;

/* renamed from: oOOO0O0O.oOO00Oo0.eyd3OXAZgV  reason: case insensitive filesystem */
public abstract class C8935eyd3OXAZgV {
    private static List EMPTY_LIST = Collections.unmodifiableList(new ArrayList());
    private static Set EMPTY_SET = Collections.unmodifiableSet(new HashSet());
    public static final /* synthetic */ int HISPj7KHQ7 = 0;

    public static Date BsUTWEAMAI(C8813OooO00o oooO00o) {
        try {
            return oooO00o.OooOOO0();
        } catch (ParseException e) {
            throw new IllegalStateException("unable to recover date: " + e.getMessage());
        }
    }

    public static boolean DxDJysLV5r(HISPj7KHQ7 hISPj7KHQ7, HISPj7KHQ7 hISPj7KHQ72) {
        if (!hISPj7KHQ7.OooO00o().OooO0oO(hISPj7KHQ72.OooO00o())) {
            return false;
        }
        if (cWbN6pumKk.Wja3o2vx62("org.bouncycastle.x509.allow_absent_equiv_NULL")) {
            C8877cWbN6pumKk OooO0OO = hISPj7KHQ7.OooO0OO();
            C8854OoooO ooooO = C8854OoooO.o0000OO0;
            if (OooO0OO == null) {
                return hISPj7KHQ72.OooO0OO() == null || hISPj7KHQ72.OooO0OO().equals(ooooO);
            }
            if (hISPj7KHQ72.OooO0OO() == null) {
                return hISPj7KHQ7.OooO0OO() == null || hISPj7KHQ7.OooO0OO().equals(ooooO);
            }
        }
        if (hISPj7KHQ7.OooO0OO() != null) {
            return hISPj7KHQ7.OooO0OO().equals(hISPj7KHQ72.OooO0OO());
        }
        if (hISPj7KHQ72.OooO0OO() != null) {
            return hISPj7KHQ72.OooO0OO().equals(hISPj7KHQ7.OooO0OO());
        }
        return true;
    }

    public static Set HISPj7KHQ7(C8902OooO0Oo oooO0Oo) {
        return oooO0Oo == null ? EMPTY_SET : Collections.unmodifiableSet(new HashSet(Arrays.asList(oooO0Oo.OooO0OO(true))));
    }

    public static List Wja3o2vx62(C8902OooO0Oo oooO0Oo) {
        return oooO0Oo == null ? EMPTY_LIST : Collections.unmodifiableList(Arrays.asList(oooO0Oo.OooO0O0()));
    }

    public static Set eyd3OXAZgV(C8902OooO0Oo oooO0Oo) {
        return oooO0Oo == null ? EMPTY_SET : Collections.unmodifiableSet(new HashSet(Arrays.asList(oooO0Oo.OooO0OO(false))));
    }
}
