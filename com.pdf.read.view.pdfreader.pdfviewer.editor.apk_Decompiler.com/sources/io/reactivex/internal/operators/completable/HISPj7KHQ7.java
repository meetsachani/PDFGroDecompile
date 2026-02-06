package io.reactivex.internal.operators.completable;

import oOOO0O0O.oO0OOO0.C7780HISPj7KHQ7;
import oOOO0O0O.oO0OOO0.C7801Wja3o2vx62;
import oOOO0O0O.oO0OOO0.C7803eyd3OXAZgV;
import oOOO0O0O.oO0OOo0.C7867SJowARcXwM;

public final class HISPj7KHQ7 extends C7780HISPj7KHQ7 {
    public final C7803eyd3OXAZgV o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final Object o0000OOO;

    public /* synthetic */ HISPj7KHQ7(C7803eyd3OXAZgV eyd3oxazgv, Object obj, int i) {
        this.o0000OO0 = i;
        this.o0000OO = eyd3oxazgv;
        this.o0000OOO = obj;
    }

    public final void DxDJysLV5r(C7801Wja3o2vx62 wja3o2vx62) {
        switch (this.o0000OO0) {
            case 0:
                ((C7780HISPj7KHQ7) this.o0000OO).eyd3OXAZgV(new CompletableAndThenCompletable$SourceObserver(wja3o2vx62, (C7803eyd3OXAZgV) this.o0000OOO));
                return;
            default:
                CompletableResumeNext$ResumeNextObserver completableResumeNext$ResumeNextObserver = new CompletableResumeNext$ResumeNextObserver(wja3o2vx62, (C7867SJowARcXwM) this.o0000OOO);
                wja3o2vx62.onSubscribe(completableResumeNext$ResumeNextObserver);
                ((C7780HISPj7KHQ7) this.o0000OO).eyd3OXAZgV(completableResumeNext$ResumeNextObserver);
                return;
        }
    }
}
