package oOOO0O0O.oOO000oo;

import oOOO0O0O.oO0oooOo.C8812OooO;
import oOOO0O0O.oO0oooOo.C8817OooO0o;
import oOOO0O0O.oO0oooOo.C8825OooOOO0;
import oOOO0O0O.oO0oooOo.C8827OooOOOo;
import oOOO0O0O.oO0oooOo.C8833OooOo00;
import oOOO0O0O.oO0oooOo.C8875SJowARcXwM;
import oOOO0O0O.oO0oooOo.C8877cWbN6pumKk;
import oOOO0O0O.oO0oooOo.o00O0O;

/* renamed from: oOOO0O0O.oOO000oo.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C8898HISPj7KHQ7 extends C8817OooO0o implements DxDJysLV5r {
    private C8877cWbN6pumKk content;
    private C8812OooO contentType;
    private boolean isBer = true;

    public C8898HISPj7KHQ7(C8812OooO oooO, OyIbF7L6XB oyIbF7L6XB) {
        this.contentType = oooO;
        this.content = oyIbF7L6XB;
    }

    public final C8825OooOOO0 BsUTWEAMAI() {
        C8875SJowARcXwM sJowARcXwM = new C8875SJowARcXwM(2);
        sJowARcXwM.HISPj7KHQ7(this.contentType);
        C8877cWbN6pumKk cwbn6pumkk = this.content;
        if (cwbn6pumkk != null) {
            sJowARcXwM.HISPj7KHQ7(new C8833OooOo00(true, 0, cwbn6pumkk));
        }
        return this.isBer ? new C8827OooOOOo(sJowARcXwM) : new o00O0O(sJowARcXwM);
    }
}
