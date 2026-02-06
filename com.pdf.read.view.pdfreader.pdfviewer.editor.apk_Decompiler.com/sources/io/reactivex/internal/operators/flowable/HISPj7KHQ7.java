package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.util.ErrorMode;
import oOOO0O0O.o0o00OOO.C4777OooO0O0;
import oOOO0O0O.oO0OOO0.C7778BsUTWEAMAI;
import oOOO0O0O.oO0OOo0.C7867SJowARcXwM;
import oOOO0O0O.oO0Oo0o0.BsUTWEAMAI;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

public final class HISPj7KHQ7 extends oOOO0O0O.oO0Oo0o0.HISPj7KHQ7 {
    public final C7867SJowARcXwM o0000OOO;
    public final int o0000OOo = 2;
    public final ErrorMode o0000Oo0;

    public HISPj7KHQ7(R7N8DF4OVS r7n8df4ovs, C4777OooO0O0 oooO0O0, ErrorMode errorMode) {
        super(r7n8df4ovs);
        this.o0000OOO = oooO0O0;
        this.o0000Oo0 = errorMode;
    }

    public final void DxDJysLV5r(eyd3OXAZgV eyd3oxazgv) {
        C7778BsUTWEAMAI bsUTWEAMAI = this.o0000OO;
        C7867SJowARcXwM sJowARcXwM = this.o0000OOO;
        if (!oOOO0O0O.o00O00O.HISPj7KHQ7.OooOoo0(eyd3oxazgv, sJowARcXwM, bsUTWEAMAI)) {
            int i = BsUTWEAMAI.HISPj7KHQ7[this.o0000Oo0.ordinal()];
            int i2 = this.o0000OOo;
            bsUTWEAMAI.subscribe(i != 1 ? i != 2 ? new FlowableConcatMap$ConcatMapImmediate(eyd3oxazgv, sJowARcXwM, i2) : new FlowableConcatMap$ConcatMapDelayed(eyd3oxazgv, sJowARcXwM, i2, true) : new FlowableConcatMap$ConcatMapDelayed(eyd3oxazgv, sJowARcXwM, i2, false));
        }
    }
}
