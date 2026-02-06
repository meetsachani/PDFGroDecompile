package oOOO0O0O.oOo00o00;

import oOOO0O0O.oO0oooOo.C8817OooO0o;
import oOOO0O0O.oO0oooOo.C8825OooOOO0;
import oOOO0O0O.oO0oooOo.C8827OooOOOo;
import oOOO0O0O.oO0oooOo.C8833OooOo00;
import oOOO0O0O.oO0oooOo.C8874R7N8DF4OVS;
import oOOO0O0O.oO0oooOo.C8877cWbN6pumKk;
import oOOO0O0O.oOO00OOO.OooOOO0;

public final class OooO0O0 extends C8817OooO0o implements C8874R7N8DF4OVS {
    private C8877cWbN6pumKk id;

    /* JADX WARNING: type inference failed for: r5v5, types: [oOOO0O0O.oOo00o00.OooO0O0, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r5v7, types: [oOOO0O0O.oOo00o00.OooO0O0, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r0v10, types: [oOOO0O0O.oOo00o00.OooO0O0, java.lang.Object] */
    public static OooO0O0 OooO00o(C8833OooOo00 oooOo00) {
        OooO0O0 oooO0O0;
        C8825OooOOO0 OooOOO = oooOo00.OooOOO();
        if (OooOOO == null) {
            return (OooO0O0) OooOOO;
        }
        if (OooOOO instanceof C8827OooOOOo) {
            C9873BsUTWEAMAI OooO00o = C9873BsUTWEAMAI.OooO00o(OooOOO);
            ? obj = new Object();
            obj.id = OooO00o;
            return obj;
        }
        if (OooOOO instanceof C8833OooOo00) {
            C8833OooOo00 oooOo002 = (C8833OooOo00) OooOOO;
            int i = oooOo002.o0000OOO;
            if (i == 0) {
                OooOOO0 OooO00o2 = OooOOO0.OooO00o(oooOo002);
                ? obj2 = new Object();
                obj2.id = new C8833OooOo00(2, 128, 0, OooO00o2);
                oooO0O0 = obj2;
            } else if (i == 1) {
                C9876OooO0Oo OooO00o3 = C9876OooO0Oo.OooO00o(oooOo002);
                ? obj3 = new Object();
                obj3.id = new C8833OooOo00(2, 128, 1, OooO00o3);
                oooO0O0 = obj3;
            }
            return oooO0O0;
        }
        throw new IllegalArgumentException("Invalid OriginatorIdentifierOrKey: ".concat(OooOOO.getClass().getName()));
    }

    public final C8825OooOOO0 BsUTWEAMAI() {
        return this.id.BsUTWEAMAI();
    }
}
