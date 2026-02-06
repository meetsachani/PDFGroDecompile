package io.reactivex.rxjava3.subjects;

import io.reactivex.rxjava3.internal.util.NotificationLite;
import java.lang.reflect.Array;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0o000O.C8081OooO0Oo;
import oOOO0O0O.oO0o000O.OooO0o;

final class ReplaySubject$SizeAndTimeBoundReplayBuffer<T> extends AtomicReference<Object> {
    private static final long serialVersionUID = -8056260896137901749L;
    volatile boolean done;
    volatile ReplaySubject$TimedNode<Object> head;
    final long maxAge;
    final int maxSize;
    final OooO0o scheduler;
    int size;
    ReplaySubject$TimedNode<Object> tail;
    final TimeUnit unit;

    public ReplaySubject$SizeAndTimeBoundReplayBuffer(int i, long j, TimeUnit timeUnit, OooO0o oooO0o) {
        this.maxSize = i;
        this.maxAge = j;
        this.unit = timeUnit;
        ReplaySubject$TimedNode<Object> replaySubject$TimedNode = new ReplaySubject$TimedNode<>(null, 0);
        this.tail = replaySubject$TimedNode;
        this.head = replaySubject$TimedNode;
    }

    public void add(T t) {
        throw null;
    }

    public void addFinal(Object obj) {
        ReplaySubject$TimedNode<Object> replaySubject$TimedNode = new ReplaySubject$TimedNode<>(obj, Long.MAX_VALUE);
        ReplaySubject$TimedNode<Object> replaySubject$TimedNode2 = this.tail;
        this.tail = replaySubject$TimedNode;
        this.size++;
        replaySubject$TimedNode2.lazySet(replaySubject$TimedNode);
        trimFinal();
        this.done = true;
    }

    public ReplaySubject$TimedNode<Object> getHead() {
        throw null;
    }

    public T getValue() {
        ReplaySubject$TimedNode<Object> replaySubject$TimedNode = this.head;
        while (true) {
            replaySubject$TimedNode = (ReplaySubject$TimedNode) replaySubject$TimedNode.get();
            replaySubject$TimedNode.getClass();
        }
    }

    public T[] getValues(T[] tArr) {
        ReplaySubject$TimedNode<Object> head2 = getHead();
        int size2 = size(head2);
        if (size2 != 0) {
            if (tArr.length < size2) {
                tArr = (Object[]) Array.newInstance(tArr.getClass().getComponentType(), size2);
            }
            for (int i = 0; i != size2; i++) {
                head2 = (ReplaySubject$TimedNode) head2.get();
                tArr[i] = head2.value;
            }
            if (tArr.length > size2) {
                tArr[size2] = null;
            }
        } else if (tArr.length != 0) {
            tArr[0] = null;
        }
        return tArr;
    }

    public void replay(ReplaySubject$ReplayDisposable<T> replaySubject$ReplayDisposable) {
        if (replaySubject$ReplayDisposable.getAndIncrement() == 0) {
            C8081OooO0Oo oooO0Oo = replaySubject$ReplayDisposable.downstream;
            ReplaySubject$TimedNode<Object> replaySubject$TimedNode = (ReplaySubject$TimedNode) replaySubject$ReplayDisposable.index;
            if (replaySubject$TimedNode == null) {
                replaySubject$TimedNode = getHead();
            }
            int i = 1;
            while (!replaySubject$ReplayDisposable.cancelled) {
                ReplaySubject$TimedNode<Object> replaySubject$TimedNode2 = (ReplaySubject$TimedNode) replaySubject$TimedNode.get();
                if (replaySubject$TimedNode2 == null) {
                    replaySubject$ReplayDisposable.index = replaySubject$TimedNode;
                    i = replaySubject$ReplayDisposable.addAndGet(-i);
                    if (i == 0) {
                        return;
                    }
                } else {
                    T t = replaySubject$TimedNode2.value;
                    if (!this.done || replaySubject$TimedNode2.get() != null) {
                        oooO0Oo.onNext(t);
                        replaySubject$TimedNode = replaySubject$TimedNode2;
                    } else {
                        if (NotificationLite.isComplete(t)) {
                            oooO0Oo.onComplete();
                        } else {
                            oooO0Oo.onError(NotificationLite.getError(t));
                        }
                        replaySubject$ReplayDisposable.index = null;
                        replaySubject$ReplayDisposable.cancelled = true;
                        return;
                    }
                }
            }
            replaySubject$ReplayDisposable.index = null;
        }
    }

    public int size() {
        return size(getHead());
    }

    public void trim() {
        int i = this.size;
        if (i > this.maxSize) {
            this.size = i - 1;
            this.head = (ReplaySubject$TimedNode) this.head.get();
        }
        throw null;
    }

    public void trimFinal() {
        throw null;
    }

    public void trimHead() {
        ReplaySubject$TimedNode<Object> replaySubject$TimedNode = this.head;
        if (replaySubject$TimedNode.value != null) {
            ReplaySubject$TimedNode<Object> replaySubject$TimedNode2 = new ReplaySubject$TimedNode<>(null, 0);
            replaySubject$TimedNode2.lazySet(replaySubject$TimedNode.get());
            this.head = replaySubject$TimedNode2;
        }
    }

    public int size(ReplaySubject$TimedNode<Object> replaySubject$TimedNode) {
        int i = 0;
        while (i != Integer.MAX_VALUE) {
            ReplaySubject$TimedNode<Object> replaySubject$TimedNode2 = (ReplaySubject$TimedNode) replaySubject$TimedNode.get();
            if (replaySubject$TimedNode2 == null) {
                T t = replaySubject$TimedNode.value;
                return (NotificationLite.isComplete(t) || NotificationLite.isError(t)) ? i - 1 : i;
            }
            i++;
            replaySubject$TimedNode = replaySubject$TimedNode2;
        }
        return i;
    }
}
