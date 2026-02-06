package oOOO0O0O.oOo00o00;

import oOOO0O0O.oO0oooOo.C8812OooO;
import oOOO0O0O.oO0oooOo.C8817OooO0o;
import oOOO0O0O.oO0oooOo.C8825OooOOO0;
import oOOO0O0O.oO0oooOo.C8827OooOOOo;
import oOOO0O0O.oO0oooOo.C8833OooOo00;
import oOOO0O0O.oO0oooOo.C8841OooOooO;
import oOOO0O0O.oO0oooOo.C8875SJowARcXwM;
import oOOO0O0O.oO0oooOo.C8877cWbN6pumKk;
import oOOO0O0O.oO0oooOo.o00O0O;
import oOOO0O0O.oOO000oo.C8900eyd3OXAZgV;

/* renamed from: oOOO0O0O.oOo00o00.Wja3o2vx62  reason: case insensitive filesystem */
public final class C9880Wja3o2vx62 extends C8817OooO0o implements C9875HISPj7KHQ7 {
    private final C8877cWbN6pumKk content;
    private final C8812OooO contentType;
    private final boolean isDefiniteLength;

    public C9880Wja3o2vx62(C8827OooOOOo oooOOOo) {
        C8825OooOOO0 oooOOO0;
        if (oooOOOo.size() < 1 || oooOOOo.size() > 2) {
            throw new IllegalArgumentException(C8900eyd3OXAZgV.DxDJysLV5r(oooOOOo, new StringBuilder("Bad sequence size: ")));
        }
        this.contentType = (C8812OooO) oooOOOo.OooOOOO(0);
        if (oooOOOo.size() > 1) {
            C8833OooOo00 oooOo00 = (C8833OooOo00) oooOOOo.OooOOOO(1);
            if (!oooOo00.OooOOOo() || oooOo00.o0000OOO != 0) {
                throw new IllegalArgumentException("Bad tag for 'content'");
            }
            oooOOO0 = oooOo00.OooOOO();
        } else {
            oooOOO0 = null;
        }
        this.content = oooOOO0;
        this.isDefiniteLength = !(oooOOOo instanceof C8841OooOooO);
    }

    public static C9880Wja3o2vx62 OooO0O0(C8825OooOOO0 oooOOO0) {
        if (oooOOO0 != null) {
            return new C9880Wja3o2vx62(C8827OooOOOo.OooOOO0(oooOOO0));
        }
        return null;
    }

    public final C8825OooOOO0 BsUTWEAMAI() {
        C8875SJowARcXwM sJowARcXwM = new C8875SJowARcXwM(2);
        sJowARcXwM.HISPj7KHQ7(this.contentType);
        C8877cWbN6pumKk cwbn6pumkk = this.content;
        if (cwbn6pumkk != null) {
            sJowARcXwM.HISPj7KHQ7(this.isDefiniteLength ? new C8833OooOo00(true, 0, cwbn6pumkk) : new C8833OooOo00(true, 0, cwbn6pumkk));
        }
        return this.isDefiniteLength ? new o00O0O(sJowARcXwM) : new C8827OooOOOo(sJowARcXwM);
    }

    public final C8877cWbN6pumKk OooO00o() {
        return this.content;
    }
}
