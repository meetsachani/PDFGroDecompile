package io.reactivex.rxjava3.subjects;

import java.util.concurrent.atomic.AtomicReference;

final class ReplaySubject$TimedNode<T> extends AtomicReference<ReplaySubject$TimedNode<T>> {
    private static final long serialVersionUID = 6404226426336033100L;
    final long time;
    final T value;

    public ReplaySubject$TimedNode(T t, long j) {
        this.value = t;
        this.time = j;
    }
}
