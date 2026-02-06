package oOOO0O0O.oOo00o00;

import oOOO0O0O.oO0oooOo.C8817OooO0o;
import oOOO0O0O.oO0oooOo.C8821OooOO0;
import oOOO0O0O.oO0oooOo.C8825OooOOO0;
import oOOO0O0O.oO0oooOo.C8827OooOOOo;
import oOOO0O0O.oO0oooOo.C8862OoooOoO;
import oOOO0O0O.oO0oooOo.C8875SJowARcXwM;
import oOOO0O0O.oO0oooOo.C8877cWbN6pumKk;

/* renamed from: oOOO0O0O.oOo00o00.OooO0oo  reason: case insensitive filesystem */
public final class C9879OooO0oo extends C8817OooO0o {
    private C8821OooOO0 encryptedKey;
    private SJowARcXwM identifier;

    /* JADX WARNING: type inference failed for: r0v1, types: [oOOO0O0O.oOo00o00.OooO0oo, java.lang.Object] */
    public static C9879OooO0oo OooO0OO(C8877cWbN6pumKk cwbn6pumkk) {
        if (cwbn6pumkk instanceof C9879OooO0oo) {
            return (C9879OooO0oo) cwbn6pumkk;
        }
        if (cwbn6pumkk == null) {
            return null;
        }
        C8827OooOOOo OooOOO0 = C8827OooOOOo.OooOOO0(cwbn6pumkk);
        ? obj = new Object();
        obj.identifier = SJowARcXwM.OooO00o(OooOOO0.OooOOOO(0));
        obj.encryptedKey = (C8821OooOO0) OooOOO0.OooOOOO(1);
        return obj;
    }

    public final C8825OooOOO0 BsUTWEAMAI() {
        C8875SJowARcXwM sJowARcXwM = new C8875SJowARcXwM(2);
        sJowARcXwM.HISPj7KHQ7(this.identifier);
        sJowARcXwM.HISPj7KHQ7(this.encryptedKey);
        return new C8862OoooOoO(sJowARcXwM);
    }

    public final C8821OooOO0 OooO00o() {
        return this.encryptedKey;
    }

    public final SJowARcXwM OooO0O0() {
        return this.identifier;
    }
}
