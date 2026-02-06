package io.reactivex.internal.operators.maybe;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.oO0Oo0o.C7918OooO0o0;

final class MaybeMergeArray$ClqSimpleQueue<T> extends ConcurrentLinkedQueue<T> implements C7918OooO0o0 {
    private static final long serialVersionUID = -4025173261791142821L;
    int consumerIndex;
    final AtomicInteger producerIndex = new AtomicInteger();

    public int consumerIndex() {
        return this.consumerIndex;
    }

    public void drop() {
        poll();
    }

    public boolean offer(T t, T t2) {
        throw new UnsupportedOperationException();
    }

    public T poll() {
        T poll = super.poll();
        if (poll != null) {
            this.consumerIndex++;
        }
        return poll;
    }

    public int producerIndex() {
        return this.producerIndex.get();
    }

    public boolean offer(T t) {
        this.producerIndex.getAndIncrement();
        return super.offer(t);
    }
}
