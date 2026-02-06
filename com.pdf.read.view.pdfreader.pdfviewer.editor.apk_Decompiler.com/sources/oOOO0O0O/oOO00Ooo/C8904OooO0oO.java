package oOOO0O0O.oOO00OOO;

import oOOO0O0O.oO0oooOo.C8817OooO0o;
import oOOO0O0O.oO0oooOo.C8825OooOOO0;
import oOOO0O0O.oO0oooOo.C8827OooOOOo;
import oOOO0O0O.oO0oooOo.C8833OooOo00;
import oOOO0O0O.oO0oooOo.C8862OoooOoO;
import oOOO0O0O.oO0oooOo.C8875SJowARcXwM;
import oOOO0O0O.oO0oooOo.C8876Wja3o2vx62;
import oOOO0O0O.oOO000oo.C8900eyd3OXAZgV;

/* renamed from: oOOO0O0O.oOO00OOO.OooO0oO  reason: case insensitive filesystem */
public final class C8904OooO0oO extends C8817OooO0o {
    public OooO0o o0000OO;
    public C8905OooO0oo o0000OO0;
    public OooOO0O o0000OOO;
    private int version;

    /* JADX WARNING: type inference failed for: r0v2, types: [oOOO0O0O.oOO00OOO.OooO0oO, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r0v4, types: [oOOO0O0O.oOO00OOO.OooO0oO, java.lang.Object] */
    public static C8904OooO0oO OooO00o(Object obj) {
        if (obj instanceof C8904OooO0oO) {
            return (C8904OooO0oO) obj;
        }
        boolean z = obj instanceof C8833OooOo00;
        C8876Wja3o2vx62 wja3o2vx62 = C8827OooOOOo.o0000OO;
        if (z) {
            C8833OooOo00 OooOOO0 = C8833OooOo00.OooOOO0(obj);
            ? obj2 = new Object();
            obj2.version = 1;
            int i = OooOOO0.o0000OOO;
            if (i == 0) {
                obj2.o0000OO0 = C8905OooO0oo.OooO00o(OooOOO0, true);
            } else if (i == 1) {
                obj2.o0000OO = new OooO0o((C8827OooOOOo) wja3o2vx62.OooO0oo(OooOOO0, true));
            } else {
                throw new IllegalArgumentException("unknown tag in Holder");
            }
            obj2.version = 0;
            return obj2;
        } else if (obj == null) {
            return null;
        } else {
            C8827OooOOOo OooOOO02 = C8827OooOOOo.OooOOO0(obj);
            ? obj3 = new Object();
            obj3.version = 1;
            if (OooOOO02.size() <= 3) {
                for (int i2 = 0; i2 != OooOOO02.size(); i2++) {
                    C8833OooOo00 OooOOO03 = C8833OooOo00.OooOOO0(OooOOO02.OooOOOO(i2));
                    int i3 = OooOOO03.o0000OOO;
                    if (i3 == 0) {
                        obj3.o0000OO0 = C8905OooO0oo.OooO00o(OooOOO03, false);
                    } else if (i3 == 1) {
                        obj3.o0000OO = new OooO0o((C8827OooOOOo) wja3o2vx62.OooO0oo(OooOOO03, false));
                    } else if (i3 == 2) {
                        obj3.o0000OOO = OooOO0O.OooO00o(OooOOO03);
                    } else {
                        throw new IllegalArgumentException("unknown tag in Holder");
                    }
                }
                obj3.version = 1;
                return obj3;
            }
            throw new IllegalArgumentException(C8900eyd3OXAZgV.DxDJysLV5r(OooOOO02, new StringBuilder("Bad sequence size: ")));
        }
    }

    public final C8825OooOOO0 BsUTWEAMAI() {
        C8833OooOo00 oooOo00;
        int i = this.version;
        OooO0o oooO0o = this.o0000OO;
        C8905OooO0oo oooO0oo = this.o0000OO0;
        if (i == 1) {
            C8875SJowARcXwM sJowARcXwM = new C8875SJowARcXwM(3);
            if (oooO0oo != null) {
                sJowARcXwM.HISPj7KHQ7(new C8833OooOo00(false, 0, oooO0oo));
            }
            if (oooO0o != null) {
                sJowARcXwM.HISPj7KHQ7(new C8833OooOo00(false, 1, oooO0o));
            }
            OooOO0O oooOO0O = this.o0000OOO;
            if (oooOO0O != null) {
                sJowARcXwM.HISPj7KHQ7(new C8833OooOo00(false, 2, oooOO0O));
            }
            return new C8862OoooOoO(sJowARcXwM);
        } else if (oooO0o != null) {
            return oooOo00;
        } else {
            oooOo00 = new C8833OooOo00(true, 0, oooO0oo);
            return oooOo00;
        }
    }
}
