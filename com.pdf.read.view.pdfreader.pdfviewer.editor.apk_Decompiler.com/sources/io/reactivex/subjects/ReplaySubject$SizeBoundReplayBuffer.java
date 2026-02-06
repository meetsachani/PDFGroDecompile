package io.reactivex.subjects;

import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import io.reactivex.internal.util.NotificationLite;
import java.lang.reflect.Array;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0OOO0.C7781OooO;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;

final class ReplaySubject$SizeBoundReplayBuffer<T> extends AtomicReference<Object> {
    private static final long serialVersionUID = 1107649250281456395L;
    volatile boolean done;
    volatile ReplaySubject$Node<Object> head;
    final int maxSize;
    int size;
    ReplaySubject$Node<Object> tail;

    public ReplaySubject$SizeBoundReplayBuffer(int i) {
        C7880Wja3o2vx62.eyd3OXAZgV(i, SDKConstants.PARAM_CONTEXT_MAX_SIZE);
        this.maxSize = i;
        ReplaySubject$Node<Object> replaySubject$Node = new ReplaySubject$Node<>(null);
        this.tail = replaySubject$Node;
        this.head = replaySubject$Node;
    }

    public void add(T t) {
        ReplaySubject$Node<Object> replaySubject$Node = new ReplaySubject$Node<>(t);
        ReplaySubject$Node<Object> replaySubject$Node2 = this.tail;
        this.tail = replaySubject$Node;
        this.size++;
        replaySubject$Node2.set(replaySubject$Node);
        trim();
    }

    public void addFinal(Object obj) {
        ReplaySubject$Node<Object> replaySubject$Node = new ReplaySubject$Node<>(obj);
        ReplaySubject$Node<Object> replaySubject$Node2 = this.tail;
        this.tail = replaySubject$Node;
        this.size++;
        replaySubject$Node2.lazySet(replaySubject$Node);
        trimHead();
        this.done = true;
    }

    public T getValue() {
        ReplaySubject$Node<Object> replaySubject$Node = this.head;
        ReplaySubject$Node<Object> replaySubject$Node2 = null;
        while (true) {
            ReplaySubject$Node<Object> replaySubject$Node3 = (ReplaySubject$Node) replaySubject$Node.get();
            if (replaySubject$Node3 == null) {
                break;
            }
            replaySubject$Node2 = replaySubject$Node;
            replaySubject$Node = replaySubject$Node3;
        }
        T t = replaySubject$Node.value;
        if (t == null) {
            return null;
        }
        return (NotificationLite.isComplete(t) || NotificationLite.isError(t)) ? replaySubject$Node2.value : t;
    }

    public T[] getValues(T[] tArr) {
        ReplaySubject$Node<Object> replaySubject$Node = this.head;
        int size2 = size();
        if (size2 != 0) {
            if (tArr.length < size2) {
                tArr = (Object[]) Array.newInstance(tArr.getClass().getComponentType(), size2);
            }
            for (int i = 0; i != size2; i++) {
                replaySubject$Node = (ReplaySubject$Node) replaySubject$Node.get();
                tArr[i] = replaySubject$Node.value;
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
            C7781OooO oooO = replaySubject$ReplayDisposable.downstream;
            ReplaySubject$Node<Object> replaySubject$Node = (ReplaySubject$Node) replaySubject$ReplayDisposable.index;
            if (replaySubject$Node == null) {
                replaySubject$Node = this.head;
            }
            int i = 1;
            while (!replaySubject$ReplayDisposable.cancelled) {
                ReplaySubject$Node<Object> replaySubject$Node2 = (ReplaySubject$Node) replaySubject$Node.get();
                if (replaySubject$Node2 != null) {
                    T t = replaySubject$Node2.value;
                    if (!this.done || replaySubject$Node2.get() != null) {
                        oooO.onNext(t);
                        replaySubject$Node = replaySubject$Node2;
                    } else {
                        if (NotificationLite.isComplete(t)) {
                            oooO.onComplete();
                        } else {
                            oooO.onError(NotificationLite.getError(t));
                        }
                        replaySubject$ReplayDisposable.index = null;
                        replaySubject$ReplayDisposable.cancelled = true;
                        return;
                    }
                } else if (replaySubject$Node.get() != null) {
                    continue;
                } else {
                    replaySubject$ReplayDisposable.index = replaySubject$Node;
                    i = replaySubject$ReplayDisposable.addAndGet(-i);
                    if (i == 0) {
                        return;
                    }
                }
            }
            replaySubject$ReplayDisposable.index = null;
        }
    }

    public int size() {
        ReplaySubject$Node<Object> replaySubject$Node = this.head;
        int i = 0;
        while (i != Integer.MAX_VALUE) {
            ReplaySubject$Node<Object> replaySubject$Node2 = (ReplaySubject$Node) replaySubject$Node.get();
            if (replaySubject$Node2 == null) {
                T t = replaySubject$Node.value;
                return (NotificationLite.isComplete(t) || NotificationLite.isError(t)) ? i - 1 : i;
            }
            i++;
            replaySubject$Node = replaySubject$Node2;
        }
        return i;
    }

    public void trim() {
        int i = this.size;
        if (i > this.maxSize) {
            this.size = i - 1;
            this.head = (ReplaySubject$Node) this.head.get();
        }
    }

    public void trimHead() {
        ReplaySubject$Node<Object> replaySubject$Node = this.head;
        if (replaySubject$Node.value != null) {
            ReplaySubject$Node<Object> replaySubject$Node2 = new ReplaySubject$Node<>(null);
            replaySubject$Node2.lazySet(replaySubject$Node.get());
            this.head = replaySubject$Node2;
        }
    }
}
