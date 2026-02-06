package io.reactivex.internal.operators.flowable;

import oOOO0O0O.oO0OOO0.C7778BsUTWEAMAI;
import oOOO0O0O.oO0Oo0o0.HISPj7KHQ7;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

/* renamed from: io.reactivex.internal.operators.flowable.OooO0Oo  reason: case insensitive filesystem */
public final class C7016OooO0Oo extends HISPj7KHQ7 {
    public final /* synthetic */ int o0000OOO;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7016OooO0Oo(C7778BsUTWEAMAI bsUTWEAMAI, int i) {
        super(bsUTWEAMAI);
        this.o0000OOO = i;
    }

    public final void DxDJysLV5r(eyd3OXAZgV eyd3oxazgv) {
        switch (this.o0000OOO) {
            case 0:
                this.o0000OO.eyd3OXAZgV(new FlowableOnBackpressureError$BackpressureErrorSubscriber(eyd3oxazgv));
                return;
            default:
                this.o0000OO.eyd3OXAZgV(new FlowableOnBackpressureLatest$BackpressureLatestSubscriber(eyd3oxazgv));
                return;
        }
    }
}
