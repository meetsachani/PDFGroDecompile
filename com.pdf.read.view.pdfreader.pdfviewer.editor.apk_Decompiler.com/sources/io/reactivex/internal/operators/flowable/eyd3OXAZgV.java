package io.reactivex.internal.operators.flowable;

import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0o0ooo.C8172HISPj7KHQ7;

public final class eyd3OXAZgV extends C8172HISPj7KHQ7 {
    public final FlowableDebounce$DebounceSubscriber o0000OO;
    public final long o0000OOO;
    public final Object o0000OOo;
    public final AtomicBoolean o0000Oo = new AtomicBoolean();
    public boolean o0000Oo0;

    public eyd3OXAZgV(FlowableDebounce$DebounceSubscriber flowableDebounce$DebounceSubscriber, long j, Object obj) {
        this.o0000OO = flowableDebounce$DebounceSubscriber;
        this.o0000OOO = j;
        this.o0000OOo = obj;
    }

    public final void HISPj7KHQ7() {
        if (this.o0000Oo.compareAndSet(false, true)) {
            this.o0000OO.emit(this.o0000OOO, this.o0000OOo);
        }
    }

    public final void onComplete() {
        if (!this.o0000Oo0) {
            this.o0000Oo0 = true;
            HISPj7KHQ7();
        }
    }

    public final void onError(Throwable th) {
        if (this.o0000Oo0) {
            DxDJysLV5r.OooOOo(th);
            return;
        }
        this.o0000Oo0 = true;
        this.o0000OO.onError(th);
    }

    public final void onNext(Object obj) {
        if (!this.o0000Oo0) {
            this.o0000Oo0 = true;
            dispose();
            HISPj7KHQ7();
        }
    }
}
