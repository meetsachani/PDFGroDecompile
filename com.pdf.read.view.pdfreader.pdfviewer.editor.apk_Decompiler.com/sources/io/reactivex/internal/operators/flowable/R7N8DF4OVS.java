package io.reactivex.internal.operators.flowable;

import oOOO0O0O.oO0OOO0.C7778BsUTWEAMAI;
import oOOO0O0O.oO0OOO0.C7793OooOOO;
import oOOO0O0O.oO0OOO0.C7794OooOOO0;
import oOOO0O0O.oO0OOo0.C7867SJowARcXwM;
import oOOO0O0O.oO0Oo00.C7896HISPj7KHQ7;
import oOOO0O0O.oO0Oo0o0.HISPj7KHQ7;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

public final class R7N8DF4OVS extends HISPj7KHQ7 {
    public final /* synthetic */ int o0000OOO = 1;
    public final boolean o0000OOo;
    public final Object o0000Oo;
    public final int o0000Oo0;

    public R7N8DF4OVS(C7778BsUTWEAMAI bsUTWEAMAI, C7793OooOOO oooOOO, int i) {
        super(bsUTWEAMAI);
        this.o0000Oo = oooOOO;
        this.o0000OOo = false;
        this.o0000Oo0 = i;
    }

    public final void DxDJysLV5r(eyd3OXAZgV eyd3oxazgv) {
        switch (this.o0000OOO) {
            case 0:
                this.o0000OO.eyd3OXAZgV(new FlowableFlatMapMaybe$FlatMapMaybeSubscriber(eyd3oxazgv, (C7867SJowARcXwM) this.o0000Oo, this.o0000OOo, this.o0000Oo0));
                return;
            default:
                C7794OooOOO0 Wja3o2vx62 = ((C7793OooOOO) this.o0000Oo).Wja3o2vx62();
                boolean z = eyd3oxazgv instanceof C7896HISPj7KHQ7;
                int i = this.o0000Oo0;
                boolean z2 = this.o0000OOo;
                C7778BsUTWEAMAI bsUTWEAMAI = this.o0000OO;
                if (z) {
                    bsUTWEAMAI.eyd3OXAZgV(new FlowableObserveOn$ObserveOnConditionalSubscriber((C7896HISPj7KHQ7) eyd3oxazgv, Wja3o2vx62, z2, i));
                    return;
                } else {
                    bsUTWEAMAI.eyd3OXAZgV(new FlowableObserveOn$ObserveOnSubscriber(eyd3oxazgv, Wja3o2vx62, z2, i));
                    return;
                }
        }
    }

    public R7N8DF4OVS(C7778BsUTWEAMAI bsUTWEAMAI, C7867SJowARcXwM sJowARcXwM) {
        super(bsUTWEAMAI);
        this.o0000Oo = sJowARcXwM;
        this.o0000OOo = false;
        this.o0000Oo0 = Integer.MAX_VALUE;
    }
}
