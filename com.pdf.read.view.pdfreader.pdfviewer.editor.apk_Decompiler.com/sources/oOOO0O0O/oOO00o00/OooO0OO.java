package oOOO0O0O.oOo00o00;

import oOOO0O0O.oO0oooOo.C8817OooO0o;
import oOOO0O0O.oO0oooOo.C8825OooOOO0;
import oOOO0O0O.oO0oooOo.C8827OooOOOo;
import oOOO0O0O.oO0oooOo.C8829OooOOo0;
import oOOO0O0O.oO0oooOo.C8833OooOo00;
import oOOO0O0O.oO0oooOo.C8862OoooOoO;
import oOOO0O0O.oO0oooOo.C8875SJowARcXwM;
import oOOO0O0O.oO0oooOo.C8876Wja3o2vx62;

public final class OooO0OO extends C8817OooO0o {
    private C8829OooOOo0 certs;
    private C8829OooOOo0 crls;

    /* JADX WARNING: type inference failed for: r1v1, types: [oOOO0O0O.oOo00o00.OooO0OO, java.lang.Object] */
    public static OooO0OO OooO00o(C8833OooOo00 oooOo00) {
        C8829OooOOo0 oooOOo0;
        C8827OooOOOo OooOOO = C8827OooOOOo.OooOOO(oooOo00, false);
        if (OooOOO == null) {
            return null;
        }
        C8827OooOOOo OooOOO0 = C8827OooOOOo.OooOOO0(OooOOO);
        ? obj = new Object();
        int size = OooOOO0.size();
        if (size == 0) {
            return obj;
        }
        C8876Wja3o2vx62 wja3o2vx62 = C8829OooOOo0.o0000OOO;
        if (size == 1) {
            C8833OooOo00 oooOo002 = (C8833OooOo00) OooOOO0.OooOOOO(0);
            int i = oooOo002.o0000OOO;
            if (i == 0) {
                obj.certs = (C8829OooOOo0) wja3o2vx62.OooO0oo(oooOo002, false);
                return obj;
            } else if (i == 1) {
                oooOOo0 = (C8829OooOOo0) wja3o2vx62.OooO0oo(oooOo002, false);
            } else {
                throw new IllegalArgumentException("Bad tag in OriginatorInfo: " + oooOo002.o0000OOO);
            }
        } else if (size == 2) {
            obj.certs = (C8829OooOOo0) wja3o2vx62.OooO0oo((C8833OooOo00) OooOOO0.OooOOOO(0), false);
            oooOOo0 = (C8829OooOOo0) wja3o2vx62.OooO0oo((C8833OooOo00) OooOOO0.OooOOOO(1), false);
        } else {
            throw new IllegalArgumentException("OriginatorInfo too big");
        }
        obj.crls = oooOOo0;
        return obj;
    }

    public final C8825OooOOO0 BsUTWEAMAI() {
        C8875SJowARcXwM sJowARcXwM = new C8875SJowARcXwM(2);
        C8829OooOOo0 oooOOo0 = this.certs;
        if (oooOOo0 != null) {
            sJowARcXwM.HISPj7KHQ7(new C8833OooOo00(false, 0, oooOOo0));
        }
        C8829OooOOo0 oooOOo02 = this.crls;
        if (oooOOo02 != null) {
            sJowARcXwM.HISPj7KHQ7(new C8833OooOo00(false, 1, oooOOo02));
        }
        return new C8862OoooOoO(sJowARcXwM);
    }
}
