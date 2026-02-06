package oOOO0O0O.oO0Oo0o0;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import oOOO0O0O.oO0OOO0.C7783OooO0O0;
import oOOO0O0O.oO0OOO0.C7800SJowARcXwM;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;

public final class OooO0O0 implements C7800SJowARcXwM, Wja3o2vx62 {
    public final long o0000OO;
    public final C7783OooO0O0 o0000OO0;
    public DxDJysLV5r o0000OOO;
    public long o0000OOo;
    public boolean o0000Oo0;

    public OooO0O0(C7783OooO0O0 oooO0O0, long j) {
        this.o0000OO0 = oooO0O0;
        this.o0000OO = j;
    }

    public final void dispose() {
        this.o0000OOO.cancel();
        this.o0000OOO = SubscriptionHelper.CANCELLED;
    }

    public final boolean isDisposed() {
        return this.o0000OOO == SubscriptionHelper.CANCELLED;
    }

    public final void onComplete() {
        this.o0000OOO = SubscriptionHelper.CANCELLED;
        if (!this.o0000Oo0) {
            this.o0000Oo0 = true;
            this.o0000OO0.onComplete();
        }
    }

    public final void onError(Throwable th) {
        if (this.o0000Oo0) {
            oOOO0O0O.o0000O0.DxDJysLV5r.OooOOo(th);
            return;
        }
        this.o0000Oo0 = true;
        this.o0000OOO = SubscriptionHelper.CANCELLED;
        this.o0000OO0.onError(th);
    }

    public final void onNext(Object obj) {
        if (!this.o0000Oo0) {
            long j = this.o0000OOo;
            if (j == this.o0000OO) {
                this.o0000Oo0 = true;
                this.o0000OOO.cancel();
                this.o0000OOO = SubscriptionHelper.CANCELLED;
                this.o0000OO0.onSuccess(obj);
                return;
            }
            this.o0000OOo = j + 1;
        }
    }

    public final void onSubscribe(DxDJysLV5r dxDJysLV5r) {
        if (SubscriptionHelper.validate(this.o0000OOO, dxDJysLV5r)) {
            this.o0000OOO = dxDJysLV5r;
            this.o0000OO0.onSubscribe(this);
            dxDJysLV5r.request(Long.MAX_VALUE);
        }
    }
}
