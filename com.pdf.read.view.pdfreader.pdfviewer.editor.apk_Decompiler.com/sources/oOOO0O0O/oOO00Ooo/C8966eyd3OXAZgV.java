package oOOO0O0O.oOO00oOo;

import java.io.IOException;
import java.util.HashSet;
import java.util.Set;
import oOOO0O0O.oO.HISPj7KHQ7;
import oOOO0O0O.oO0oooOo.C8821OooOO0;
import oOOO0O0O.oO0oooOo.C8829OooOOo0;
import oOOO0O0O.oO0oooOo.C8854OoooO;
import oOOO0O0O.oOO000oo.BsUTWEAMAI;
import oOOO0O0O.oOO000oo.DxDJysLV5r;
import oOOO0O0O.oOO000oo.R7N8DF4OVS;
import oOOO0O0O.ooooOOo0.C10032HISPj7KHQ7;
import oOOO0O0O.ooooOOo0.C10041OooO0oo;
import oOOO0O0O.ooooOOo0.C10042OooOO0;
import oOOO0O0O.ooooOOo0.C10052OooOo0;
import oOOO0O0O.ooooOOo0.C10053OooOo0O;
import oOOO0O0O.ooooOOo0.C10054OooOo0o;
import oOOO0O0O.ooooOOo0.C10056OooOoO0;

/* renamed from: oOOO0O0O.oOO00oOo.eyd3OXAZgV  reason: case insensitive filesystem */
public abstract class C8966eyd3OXAZgV {
    private static Set cryptoProOids;

    static {
        HashSet hashSet = new HashSet(5);
        cryptoProOids = hashSet;
        hashSet.add(HISPj7KHQ7.OooO0oo);
        cryptoProOids.add(HISPj7KHQ7.OooO);
        cryptoProOids.add(HISPj7KHQ7.OooOO0);
        cryptoProOids.add(HISPj7KHQ7.OooOO0O);
        cryptoProOids.add(HISPj7KHQ7.OooOO0o);
    }

    public static BsUTWEAMAI HISPj7KHQ7(C10032HISPj7KHQ7 hISPj7KHQ7, C8829OooOOo0 oooOOo0) {
        if (hISPj7KHQ7 instanceof C10052OooOo0) {
            C10053OooOo0O oooOo0O = (C10053OooOo0O) hISPj7KHQ7;
            return new BsUTWEAMAI(new oOOO0O0O.oOO00OOO.HISPj7KHQ7(DxDJysLV5r.OooOo, C8854OoooO.o0000OO0), new R7N8DF4OVS(oooOo0O.Wja3o2vx62(), oooOo0O.R7N8DF4OVS(), oooOo0O.HISPj7KHQ7(), oooOo0O.BsUTWEAMAI(), oooOo0O.cWbN6pumKk(), oooOo0O.eyd3OXAZgV(), oooOo0O.DxDJysLV5r(), oooOo0O.SJowARcXwM()), oooOOo0, (byte[]) null);
        } else if (hISPj7KHQ7 instanceof C10056OooOoO0) {
            C10056OooOoO0 oooOoO0 = (C10056OooOoO0) hISPj7KHQ7;
            return new BsUTWEAMAI(new oOOO0O0O.oOO00OOO.HISPj7KHQ7(oOOO0O0O.oOO0000.HISPj7KHQ7.Wja3o2vx62), new C8821OooOO0(oooOoO0.getEncoded()), oooOOo0, oooOoO0.HISPj7KHQ7().getEncoded());
        } else if (hISPj7KHQ7 instanceof C10054OooOo0o) {
            C10054OooOo0o oooOo0o = (C10054OooOo0o) hISPj7KHQ7;
            return new BsUTWEAMAI(new oOOO0O0O.oOO00OOO.HISPj7KHQ7(oOOO0O0O.oOO0000.HISPj7KHQ7.HISPj7KHQ7), new C8821OooOO0(oooOo0o.getEncoded()), oooOOo0, oooOo0o.HISPj7KHQ7().getEncoded());
        } else if (hISPj7KHQ7 instanceof C10042OooOO0) {
            C10042OooOO0 oooOO0 = (C10042OooOO0) hISPj7KHQ7;
            return new BsUTWEAMAI(new oOOO0O0O.oOO00OOO.HISPj7KHQ7(oOOO0O0O.oOO0000.HISPj7KHQ7.DxDJysLV5r), new C8821OooOO0(oooOO0.getEncoded()), oooOOo0, oooOO0.HISPj7KHQ7().getEncoded());
        } else if (hISPj7KHQ7 instanceof C10041OooO0oo) {
            C10041OooO0oo oooO0oo = (C10041OooO0oo) hISPj7KHQ7;
            return new BsUTWEAMAI(new oOOO0O0O.oOO00OOO.HISPj7KHQ7(oOOO0O0O.oOO0000.HISPj7KHQ7.eyd3OXAZgV), new C8821OooOO0(oooO0oo.getEncoded()), oooOOo0, oooO0oo.HISPj7KHQ7().getEncoded());
        } else {
            throw new IOException("key parameters not recognized");
        }
    }
}
