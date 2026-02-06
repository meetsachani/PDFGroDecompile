package oOOO0O0O.oO0Ooo;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import oOOO0O0O.oO0OOO0.C7800SJowARcXwM;
import oOOO0O0O.oO0Oo00.C7895DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

/* renamed from: oOOO0O0O.oO0Ooo.Wja3o2vx62  reason: case insensitive filesystem */
public abstract class C7985Wja3o2vx62 implements C7800SJowARcXwM, C7895DxDJysLV5r {
    public DxDJysLV5r o0000OO;
    public final eyd3OXAZgV o0000OO0;
    public C7895DxDJysLV5r o0000OOO;
    public boolean o0000OOo;
    public int o0000Oo0;

    public C7985Wja3o2vx62(eyd3OXAZgV eyd3oxazgv) {
        this.o0000OO0 = eyd3oxazgv;
    }

    public final int HISPj7KHQ7(int i) {
        C7895DxDJysLV5r dxDJysLV5r = this.o0000OOO;
        if (dxDJysLV5r == null || (i & 4) != 0) {
            return 0;
        }
        int requestFusion = dxDJysLV5r.requestFusion(i);
        if (requestFusion != 0) {
            this.o0000Oo0 = requestFusion;
        }
        return requestFusion;
    }

    public final void cancel() {
        this.o0000OO.cancel();
    }

    public final void clear() {
        this.o0000OOO.clear();
    }

    public final boolean isEmpty() {
        return this.o0000OOO.isEmpty();
    }

    public final boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    public void onComplete() {
        if (!this.o0000OOo) {
            this.o0000OOo = true;
            this.o0000OO0.onComplete();
        }
    }

    public void onError(Throwable th) {
        if (this.o0000OOo) {
            oOOO0O0O.o0000O0.DxDJysLV5r.OooOOo(th);
            return;
        }
        this.o0000OOo = true;
        this.o0000OO0.onError(th);
    }

    public final void onSubscribe(DxDJysLV5r dxDJysLV5r) {
        if (SubscriptionHelper.validate(this.o0000OO, dxDJysLV5r)) {
            this.o0000OO = dxDJysLV5r;
            if (dxDJysLV5r instanceof C7895DxDJysLV5r) {
                this.o0000OOO = (C7895DxDJysLV5r) dxDJysLV5r;
            }
            this.o0000OO0.onSubscribe(this);
        }
    }

    public final void request(long j) {
        this.o0000OO.request(j);
    }

    public int requestFusion(int i) {
        return HISPj7KHQ7(i);
    }
}
