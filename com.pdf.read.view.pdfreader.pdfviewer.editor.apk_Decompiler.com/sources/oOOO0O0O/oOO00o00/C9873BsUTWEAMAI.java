package oOOO0O0O.oOo00o00;

import oOOO0O0O.oO0oooOo.C8816OooO0Oo;
import oOOO0O0O.oO0oooOo.C8817OooO0o;
import oOOO0O0O.oO0oooOo.C8825OooOOO0;
import oOOO0O0O.oO0oooOo.C8827OooOOOo;
import oOOO0O0O.oO0oooOo.C8862OoooOoO;
import oOOO0O0O.oO0oooOo.C8875SJowARcXwM;
import oOOO0O0O.oOO00OO0.eyd3OXAZgV;
import oOOO0O0O.oOO00OOO.C8910OooOOoo;
import oOOO0O0O.oOO00OOO.SJowARcXwM;

/* renamed from: oOOO0O0O.oOo00o00.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C9873BsUTWEAMAI extends C8817OooO0o {
    private eyd3OXAZgV name;
    private C8816OooO0Oo serialNumber;

    public C9873BsUTWEAMAI(SJowARcXwM sJowARcXwM) {
        C8910OooOOoo oooOOoo = sJowARcXwM.o0000OO;
        this.name = oooOOoo.o0000Oo0;
        this.serialNumber = oooOOoo.o0000OOO;
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [java.lang.Object, oOOO0O0O.oOo00o00.BsUTWEAMAI] */
    public static C9873BsUTWEAMAI OooO00o(Object obj) {
        if (obj instanceof C9873BsUTWEAMAI) {
            return (C9873BsUTWEAMAI) obj;
        }
        if (obj == null) {
            return null;
        }
        C8827OooOOOo OooOOO0 = C8827OooOOOo.OooOOO0(obj);
        ? obj2 = new Object();
        obj2.name = eyd3OXAZgV.OooO00o(OooOOO0.OooOOOO(0));
        obj2.serialNumber = (C8816OooO0Oo) OooOOO0.OooOOOO(1);
        return obj2;
    }

    public final C8825OooOOO0 BsUTWEAMAI() {
        C8875SJowARcXwM sJowARcXwM = new C8875SJowARcXwM(2);
        sJowARcXwM.HISPj7KHQ7(this.name);
        sJowARcXwM.HISPj7KHQ7(this.serialNumber);
        return new C8862OoooOoO(sJowARcXwM);
    }

    public final eyd3OXAZgV OooO0O0() {
        return this.name;
    }

    public final C8816OooO0Oo OooO0OO() {
        return this.serialNumber;
    }
}
