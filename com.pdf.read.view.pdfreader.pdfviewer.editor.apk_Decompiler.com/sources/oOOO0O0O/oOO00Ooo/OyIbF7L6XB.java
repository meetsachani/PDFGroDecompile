package oOOO0O0O.oOO00OOO;

import oOOO0O0O.oO0oooOo.C8813OooO00o;
import oOOO0O0O.oO0oooOo.C8816OooO0Oo;
import oOOO0O0O.oO0oooOo.C8817OooO0o;
import oOOO0O0O.oO0oooOo.C8825OooOOO0;
import oOOO0O0O.oO0oooOo.C8827OooOOOo;
import oOOO0O0O.oO0oooOo.C8832OooOo0;
import oOOO0O0O.oO0oooOo.C8833OooOo00;
import oOOO0O0O.oO0oooOo.C8850Oooo0o;
import oOOO0O0O.oO0oooOo.C8862OoooOoO;
import oOOO0O0O.oO0oooOo.C8875SJowARcXwM;
import oOOO0O0O.oO0oooOo.C8877cWbN6pumKk;
import oOOO0O0O.oOO000oo.C8900eyd3OXAZgV;
import oOOO0O0O.oOO00OO0.eyd3OXAZgV;

public final class OyIbF7L6XB extends C8817OooO0o {
    public HISPj7KHQ7 o0000OO;
    public C8908OooOOo o0000OO0;
    public C8850Oooo0o o0000OOO;
    public boolean o0000OOo;
    public int o0000Oo0;

    /* JADX WARNING: type inference failed for: r1v0, types: [oOOO0O0O.oOO00OOO.OyIbF7L6XB, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r5v1, types: [java.lang.Object, oOOO0O0O.oOO00OOO.OooOOo] */
    public static OyIbF7L6XB OooO00o(Object obj) {
        if (obj instanceof OyIbF7L6XB) {
            return (OyIbF7L6XB) obj;
        }
        C8908OooOOo oooOOo = null;
        if (obj == null) {
            return null;
        }
        C8827OooOOOo OooOOO0 = C8827OooOOOo.OooOOO0(obj);
        ? obj2 = new Object();
        int i = 0;
        obj2.o0000OOo = false;
        if (OooOOO0.size() == 3) {
            C8877cWbN6pumKk OooOOOO = OooOOO0.OooOOOO(0);
            if (OooOOOO instanceof C8908OooOOo) {
                oooOOo = (C8908OooOOo) OooOOOO;
            } else if (OooOOOO != null) {
                C8827OooOOOo OooOOO02 = C8827OooOOOo.OooOOO0(OooOOOO);
                ? obj3 = new Object();
                if (OooOOO02.size() < 3 || OooOOO02.size() > 7) {
                    throw new IllegalArgumentException(C8900eyd3OXAZgV.DxDJysLV5r(OooOOO02, new StringBuilder("Bad sequence size: ")));
                }
                if (OooOOO02.OooOOOO(0) instanceof C8816OooO0Oo) {
                    obj3.o0000OO0 = C8816OooO0Oo.OooOO0O(OooOOO02.OooOOOO(0));
                    i = 1;
                } else {
                    obj3.o0000OO0 = null;
                }
                obj3.o0000OO = HISPj7KHQ7.OooO0O0(OooOOO02.OooOOOO(i));
                obj3.o0000OOO = eyd3OXAZgV.OooO00o(OooOOO02.OooOOOO(i + 1));
                int i2 = i + 3;
                obj3.o0000OOo = OooOo00.OooO0O0(OooOOO02.OooOOOO(i + 2));
                if (i2 < OooOOO02.size() && ((OooOOO02.OooOOOO(i2) instanceof C8832OooOo0) || (OooOOO02.OooOOOO(i2) instanceof C8813OooO00o) || (OooOOO02.OooOOOO(i2) instanceof OooOo00))) {
                    obj3.o0000Oo0 = OooOo00.OooO0O0(OooOOO02.OooOOOO(i2));
                    i2 = i + 4;
                }
                if (i2 < OooOOO02.size() && !(OooOOO02.OooOOOO(i2) instanceof C8833OooOo00)) {
                    obj3.o0000Oo = C8827OooOOOo.OooOOO0(OooOOO02.OooOOOO(i2));
                    i2++;
                }
                if (i2 < OooOOO02.size() && (OooOOO02.OooOOOO(i2) instanceof C8833OooOo00)) {
                    obj3.o0000OoO = C8902OooO0Oo.OooO0Oo(C8827OooOOOo.OooOOO((C8833OooOo00) OooOOO02.OooOOOO(i2), true));
                }
                oooOOo = obj3;
            }
            obj2.o0000OO0 = oooOOo;
            obj2.o0000OO = HISPj7KHQ7.OooO0O0(OooOOO0.OooOOOO(1));
            obj2.o0000OOO = C8850Oooo0o.OooOOOO(OooOOO0.OooOOOO(2));
            return obj2;
        }
        throw new IllegalArgumentException("sequence wrong size for CertificateList");
    }

    public final C8825OooOOO0 BsUTWEAMAI() {
        C8875SJowARcXwM sJowARcXwM = new C8875SJowARcXwM(3);
        sJowARcXwM.HISPj7KHQ7(this.o0000OO0);
        sJowARcXwM.HISPj7KHQ7(this.o0000OO);
        sJowARcXwM.HISPj7KHQ7(this.o0000OOO);
        return new C8862OoooOoO(sJowARcXwM);
    }

    public final int hashCode() {
        if (!this.o0000OOo) {
            this.o0000Oo0 = super.hashCode();
            this.o0000OOo = true;
        }
        return this.o0000Oo0;
    }
}
