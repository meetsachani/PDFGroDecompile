package io.reactivex.internal.operators.maybe;

import oOOO0O0O.oO0OOO0.C7783OooO0O0;
import oOOO0O0O.oO0OOO0.C7784OooO0OO;
import oOOO0O0O.oO0OOO0.C7798OyIbF7L6XB;
import oOOO0O0O.oO0OOo0.C7867SJowARcXwM;
import oOOO0O0O.oO0Oo0o.C7912HISPj7KHQ7;

public final class DxDJysLV5r extends C7912HISPj7KHQ7 {
    public final /* synthetic */ int o0000OO;
    public final Object o0000OOO;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ DxDJysLV5r(C7784OooO0OO oooO0OO, Object obj, int i) {
        super(oooO0OO);
        this.o0000OO = i;
        this.o0000OOO = obj;
    }

    public final void eyd3OXAZgV(C7783OooO0O0 oooO0O0) {
        switch (this.o0000OO) {
            case 0:
                ((C7798OyIbF7L6XB) this.o0000OO0).Wja3o2vx62(new MaybeFlatten$FlatMapMaybeObserver(oooO0O0, (C7867SJowARcXwM) this.o0000OOO));
                return;
            case 1:
                ((C7798OyIbF7L6XB) this.o0000OO0).Wja3o2vx62(new MaybeOnErrorNext$OnErrorNextMaybeObserver(oooO0O0, (C7867SJowARcXwM) this.o0000OOO, true));
                return;
            default:
                ((C7798OyIbF7L6XB) this.o0000OO0).Wja3o2vx62(new MaybeSwitchIfEmpty$SwitchIfEmptyMaybeObserver(oooO0O0, (C7784OooO0OO) this.o0000OOO));
                return;
        }
    }
}
