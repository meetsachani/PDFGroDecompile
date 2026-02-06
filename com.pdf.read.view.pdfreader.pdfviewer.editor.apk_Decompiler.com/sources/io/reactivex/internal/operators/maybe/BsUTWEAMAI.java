package io.reactivex.internal.operators.maybe;

import oOOO0O0O.o0oO0Ooo.C4815DxDJysLV5r;
import oOOO0O0O.oO0OOO0.C7783OooO0O0;
import oOOO0O0O.oO0OOO0.C7793OooOOO;
import oOOO0O0O.oO0OOO0.C7798OyIbF7L6XB;
import oOOO0O0O.oO0Oo0o.C7912HISPj7KHQ7;

public final class BsUTWEAMAI extends C7912HISPj7KHQ7 {
    public final /* synthetic */ int o0000OO;
    public final C7793OooOOO o0000OOO;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ BsUTWEAMAI(C7798OyIbF7L6XB oyIbF7L6XB, C7793OooOOO oooOOO, int i) {
        super(oyIbF7L6XB);
        this.o0000OO = i;
        this.o0000OOO = oooOOO;
    }

    public final void eyd3OXAZgV(C7783OooO0O0 oooO0O0) {
        switch (this.o0000OO) {
            case 0:
                ((C7798OyIbF7L6XB) this.o0000OO0).Wja3o2vx62(new MaybeObserveOn$ObserveOnMaybeObserver(oooO0O0, this.o0000OOO));
                return;
            default:
                MaybeSubscribeOn$SubscribeOnMaybeObserver maybeSubscribeOn$SubscribeOnMaybeObserver = new MaybeSubscribeOn$SubscribeOnMaybeObserver(oooO0O0);
                oooO0O0.onSubscribe(maybeSubscribeOn$SubscribeOnMaybeObserver);
                maybeSubscribeOn$SubscribeOnMaybeObserver.task.replace(this.o0000OOO.eyd3OXAZgV(new C4815DxDJysLV5r(maybeSubscribeOn$SubscribeOnMaybeObserver, 5, this.o0000OO0, false)));
                return;
        }
    }
}
