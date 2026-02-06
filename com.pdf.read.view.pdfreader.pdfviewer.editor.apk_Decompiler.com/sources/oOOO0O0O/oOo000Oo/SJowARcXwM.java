package oOOO0O0O.oOO000oo;

import oOOO0O0O.oO0oooOo.C8816OooO0Oo;
import oOOO0O0O.oO0oooOo.C8817OooO0o;
import oOOO0O0O.oO0oooOo.C8825OooOOO0;
import oOOO0O0O.oO0oooOo.C8827OooOOOo;
import oOOO0O0O.oO0oooOo.C8833OooOo00;
import oOOO0O0O.oO0oooOo.C8854OoooO;
import oOOO0O0O.oO0oooOo.C8862OoooOoO;
import oOOO0O0O.oO0oooOo.C8875SJowARcXwM;
import oOOO0O0O.oO0oooOo.C8876Wja3o2vx62;
import oOOO0O0O.oO0oooOo.C8877cWbN6pumKk;
import oOOO0O0O.oOO000oO.C8897Wja3o2vx62;
import oOOO0O0O.oOO00OOO.HISPj7KHQ7;

public final class SJowARcXwM extends C8817OooO0o {
    public static final HISPj7KHQ7 o0000OO;
    public static final HISPj7KHQ7 o0000OO0;
    public static final C8816OooO0Oo o0000OOO = new C8816OooO0Oo(20);
    public static final C8816OooO0Oo o0000OOo = new C8816OooO0Oo(1);
    private HISPj7KHQ7 hashAlgorithm;
    private HISPj7KHQ7 maskGenAlgorithm;
    private C8816OooO0Oo saltLength;
    private C8816OooO0Oo trailerField;

    static {
        HISPj7KHQ7 hISPj7KHQ7 = new HISPj7KHQ7(C8897Wja3o2vx62.R7N8DF4OVS, C8854OoooO.o0000OO0);
        o0000OO0 = hISPj7KHQ7;
        o0000OO = new HISPj7KHQ7(DxDJysLV5r.OooOoO0, hISPj7KHQ7);
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [java.lang.Object, oOOO0O0O.oOO000oo.SJowARcXwM] */
    public static SJowARcXwM OooO0O0(C8877cWbN6pumKk cwbn6pumkk) {
        if (cwbn6pumkk instanceof SJowARcXwM) {
            return (SJowARcXwM) cwbn6pumkk;
        }
        C8827OooOOOo OooOOO0 = C8827OooOOOo.OooOOO0(cwbn6pumkk);
        ? obj = new Object();
        obj.hashAlgorithm = o0000OO0;
        obj.maskGenAlgorithm = o0000OO;
        obj.saltLength = o0000OOO;
        obj.trailerField = o0000OOo;
        for (int i = 0; i != OooOOO0.size(); i++) {
            C8833OooOo00 oooOo00 = (C8833OooOo00) OooOOO0.OooOOOO(i);
            int i2 = oooOo00.o0000OOO;
            C8876Wja3o2vx62 wja3o2vx62 = C8827OooOOOo.o0000OO;
            if (i2 == 0) {
                obj.hashAlgorithm = HISPj7KHQ7.OooO0O0((C8827OooOOOo) wja3o2vx62.OooO0oo(oooOo00, true));
            } else if (i2 != 1) {
                C8876Wja3o2vx62 wja3o2vx622 = C8816OooO0Oo.o0000OO0;
                if (i2 == 2) {
                    obj.saltLength = (C8816OooO0Oo) wja3o2vx622.OooO0oo(oooOo00, true);
                } else if (i2 == 3) {
                    obj.trailerField = (C8816OooO0Oo) wja3o2vx622.OooO0oo(oooOo00, true);
                } else {
                    throw new IllegalArgumentException("unknown tag");
                }
            } else {
                obj.maskGenAlgorithm = HISPj7KHQ7.OooO0O0((C8827OooOOOo) wja3o2vx62.OooO0oo(oooOo00, true));
            }
        }
        return obj;
    }

    public final C8825OooOOO0 BsUTWEAMAI() {
        C8875SJowARcXwM sJowARcXwM = new C8875SJowARcXwM(4);
        if (!this.hashAlgorithm.equals(o0000OO0)) {
            sJowARcXwM.HISPj7KHQ7(new C8833OooOo00(true, 0, this.hashAlgorithm));
        }
        if (!this.maskGenAlgorithm.equals(o0000OO)) {
            sJowARcXwM.HISPj7KHQ7(new C8833OooOo00(true, 1, this.maskGenAlgorithm));
        }
        if (!this.saltLength.OooO0oO(o0000OOO)) {
            sJowARcXwM.HISPj7KHQ7(new C8833OooOo00(true, 2, this.saltLength));
        }
        if (!this.trailerField.OooO0oO(o0000OOo)) {
            sJowARcXwM.HISPj7KHQ7(new C8833OooOo00(true, 3, this.trailerField));
        }
        return new C8862OoooOoO(sJowARcXwM);
    }

    public final HISPj7KHQ7 OooO00o() {
        return this.hashAlgorithm;
    }
}
