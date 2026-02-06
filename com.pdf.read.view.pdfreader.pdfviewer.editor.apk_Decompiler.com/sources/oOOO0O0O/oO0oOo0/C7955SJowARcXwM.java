package oOOO0O0O.oO0OoO0;

import oOOO0O0O.oO0OOO0.C7781OooO;
import oOOO0O0O.oO0OOO0.C7789OooO0oo;
import oOOO0O0O.oO0OOo0.C7865OyIbF7L6XB;
import oOOO0O0O.oO0OOo0.C7867SJowARcXwM;

/* renamed from: oOOO0O0O.oO0OoO0.SJowARcXwM  reason: case insensitive filesystem */
public final class C7955SJowARcXwM extends C7944HISPj7KHQ7 {
    public final /* synthetic */ int o0000OO;
    public final Object o0000OOO;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7955SJowARcXwM(C7789OooO0oo oooO0oo, Object obj, int i) {
        super(oooO0oo);
        this.o0000OO = i;
        this.o0000OOO = obj;
    }

    public final void HISPj7KHQ7(C7781OooO oooO) {
        switch (this.o0000OO) {
            case 0:
                this.o0000OO0.subscribe(new C7957cWbN6pumKk(oooO, (C7865OyIbF7L6XB) this.o0000OOO, 0));
                return;
            case 1:
                this.o0000OO0.subscribe(new C7957cWbN6pumKk(oooO, (C7867SJowARcXwM) this.o0000OOO, 1));
                return;
            default:
                C7950OooO0o0 oooO0o0 = new C7950OooO0o0(oooO, (C7789OooO0oo) this.o0000OOO);
                oooO.onSubscribe(oooO0o0.o0000OOO);
                this.o0000OO0.subscribe(oooO0o0);
                return;
        }
    }
}
