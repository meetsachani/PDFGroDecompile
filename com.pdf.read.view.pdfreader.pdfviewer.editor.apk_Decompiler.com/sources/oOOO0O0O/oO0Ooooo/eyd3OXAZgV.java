package oOOO0O0O.oO0OOoOO;

import java.io.IOException;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.oO00Ooo.C7382OooO0O0;
import oOOO0O0O.oO00OooO.C7395SJowARcXwM;
import oOOO0O0O.oO00OooO.C7398eyd3OXAZgV;
import oOOO0O0O.oO00o0.HISPj7KHQ7;
import oOOO0O0O.oOOoOOO0.C9556DxDJysLV5r;
import oOOO0O0O.oOOoOOO0.C9559OooO00o;
import oOOO0O0O.oOOoOOO0.C9566OooO0oo;
import oOOO0O0O.oOOoOOO0.C9574Wja3o2vx62;
import oOOO0O0O.ooOOo0.C9973HISPj7KHQ7;

public abstract class eyd3OXAZgV implements C7398eyd3OXAZgV {
    private final C7395SJowARcXwM stream;

    public eyd3OXAZgV(C9566OooO0oo oooO0oo, C9559OooO00o oooO00o) {
        this.stream = new C7395SJowARcXwM(oooO0oo);
        oooO0oo.o0000OO0(C9559OooO00o.o00OO0, C9559OooO00o.oo0O.OooOOOo());
        oooO0oo.o0000OO0(C9559OooO00o.o00O, oooO00o.OooOOOo());
    }

    public static eyd3OXAZgV HISPj7KHQ7(C9556DxDJysLV5r dxDJysLV5r) {
        if (dxDJysLV5r == null) {
            return null;
        }
        if (dxDJysLV5r instanceof C9566OooO0oo) {
            C9566OooO0oo oooO0oo = (C9566OooO0oo) dxDJysLV5r;
            String o000000 = oooO0oo.o000000(C9559OooO00o.o00O);
            if (C9559OooO00o.o000oOoo.OooOOOo().equals(o000000)) {
                return new HISPj7KHQ7(new C7395SJowARcXwM(oooO0oo));
            }
            if (C9559OooO00o.o000o0O.OooOOOo().equals(o000000)) {
                C9556DxDJysLV5r Oooo00O = oooO0oo.Oooo00O(C9559OooO00o.o000o0OO);
                return (Oooo00O == null || !C9559OooO00o.o00OO00o.equals(Oooo00O.Oooo0o0(C9559OooO00o.o00O0o0o))) ? new C9973HISPj7KHQ7(oooO0oo, (C7382OooO0O0) null) : new C9973HISPj7KHQ7(oooO0oo, (C7382OooO0O0) null);
            }
            C9559OooO00o oooO00o = C9559OooO00o.o00O0Oo0;
            if (oooO00o.OooOOOo().equals(o000000)) {
                return new eyd3OXAZgV(oooO0oo, oooO00o);
            }
            throw new IOException(C0810OooO0o.OooO0o("Invalid XObject Subtype: ", o000000));
        }
        throw new IOException("Unexpected object type: ".concat(dxDJysLV5r.getClass().getName()));
    }

    public final C9574Wja3o2vx62 DxDJysLV5r() {
        return this.stream.eyd3OXAZgV();
    }

    public final C9566OooO0oo Wja3o2vx62() {
        return this.stream.eyd3OXAZgV();
    }

    public eyd3OXAZgV(C7395SJowARcXwM sJowARcXwM, C9559OooO00o oooO00o) {
        this.stream = sJowARcXwM;
        sJowARcXwM.eyd3OXAZgV().o0000OO0(C9559OooO00o.o00OO0, C9559OooO00o.oo0O.OooOOOo());
        sJowARcXwM.eyd3OXAZgV().o0000OO0(C9559OooO00o.o00O, oooO00o.OooOOOo());
    }
}
