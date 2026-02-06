package io.reactivex.rxjava3.processors;

import java.util.concurrent.atomic.AtomicReference;

final class ReplayProcessor$TimedNode<T> extends AtomicReference<ReplayProcessor$TimedNode<T>> {
    private static final long serialVersionUID = 6404226426336033100L;
    final long time;
    final T value;

    public ReplayProcessor$TimedNode(T t, long j) {
        this.value = t;
        this.time = j;
    }
}
