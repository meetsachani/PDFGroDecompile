package io.reactivex.internal.operators.flowable;

import io.reactivex.BackpressureStrategy;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOO0.C7778BsUTWEAMAI;
import oOOO0O0O.oO0OOO0.C7802cWbN6pumKk;
import oOOO0O0O.oO0Oo0o0.cWbN6pumKk;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

public final class Wja3o2vx62 extends C7778BsUTWEAMAI {
    public final C7802cWbN6pumKk o0000OO;
    public final BackpressureStrategy o0000OOO;

    public Wja3o2vx62(C7802cWbN6pumKk cwbn6pumkk, BackpressureStrategy backpressureStrategy) {
        this.o0000OO = cwbn6pumkk;
        this.o0000OOO = backpressureStrategy;
    }

    public final void DxDJysLV5r(eyd3OXAZgV eyd3oxazgv) {
        int i = cWbN6pumKk.HISPj7KHQ7[this.o0000OOO.ordinal()];
        FlowableCreate$BaseEmitter flowableCreate$BufferAsyncEmitter = i != 1 ? i != 2 ? i != 3 ? i != 4 ? new FlowableCreate$BufferAsyncEmitter(eyd3oxazgv, C7778BsUTWEAMAI.o0000OO0) : new FlowableCreate$LatestAsyncEmitter(eyd3oxazgv) : new FlowableCreate$DropAsyncEmitter(eyd3oxazgv) : new FlowableCreate$ErrorAsyncEmitter(eyd3oxazgv) : new FlowableCreate$MissingEmitter(eyd3oxazgv);
        eyd3oxazgv.onSubscribe(flowableCreate$BufferAsyncEmitter);
        try {
            this.o0000OO.subscribe(flowableCreate$BufferAsyncEmitter);
        } catch (Throwable th) {
            DxDJysLV5r.OooOoo0(th);
            flowableCreate$BufferAsyncEmitter.onError(th);
        }
    }
}
