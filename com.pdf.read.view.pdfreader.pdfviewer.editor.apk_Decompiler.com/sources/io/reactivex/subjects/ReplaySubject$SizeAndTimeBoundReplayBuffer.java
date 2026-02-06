package io.reactivex.subjects;

import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import io.reactivex.internal.util.NotificationLite;
import java.lang.reflect.Array;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0OOO0.C7781OooO;
import oOOO0O0O.oO0OOO0.C7793OooOOO;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;

final class ReplaySubject$SizeAndTimeBoundReplayBuffer<T> extends AtomicReference<Object> {
    private static final long serialVersionUID = -8056260896137901749L;
    volatile boolean done;
    volatile ReplaySubject$TimedNode<Object> head;
    final long maxAge;
    final int maxSize;
    final C7793OooOOO scheduler;
    int size;
    ReplaySubject$TimedNode<Object> tail;
    final TimeUnit unit;

    public ReplaySubject$SizeAndTimeBoundReplayBuffer(int i, long j, TimeUnit timeUnit, C7793OooOOO oooOOO) {
        C7880Wja3o2vx62.eyd3OXAZgV(i, SDKConstants.PARAM_CONTEXT_MAX_SIZE);
        this.maxSize = i;
        if (j > 0) {
            this.maxAge = j;
            C7880Wja3o2vx62.Wja3o2vx62(timeUnit, "unit is null");
            this.unit = timeUnit;
            C7880Wja3o2vx62.Wja3o2vx62(oooOOO, "scheduler is null");
            this.scheduler = oooOOO;
            ReplaySubject$TimedNode<Object> replaySubject$TimedNode = new ReplaySubject$TimedNode<>(null, 0);
            this.tail = replaySubject$TimedNode;
            this.head = replaySubject$TimedNode;
            return;
        }
        throw new IllegalArgumentException(OooOOO0.BsUTWEAMAI(j, "maxAge > 0 required but it was "));
    }

    public void add(T t) {
        C7793OooOOO oooOOO = this.scheduler;
        TimeUnit timeUnit = this.unit;
        oooOOO.getClass();
        ReplaySubject$TimedNode<Object> replaySubject$TimedNode = new ReplaySubject$TimedNode<>(t, C7793OooOOO.HISPj7KHQ7(timeUnit));
        ReplaySubject$TimedNode<Object> replaySubject$TimedNode2 = this.tail;
        this.tail = replaySubject$TimedNode;
        this.size++;
        replaySubject$TimedNode2.set(replaySubject$TimedNode);
        trim();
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
        ReplaySubject$TimedNode<Object> replaySubject$TimedNode;
        ReplaySubject$TimedNode<Object> replaySubject$TimedNode2 = this.head;
        C7793OooOOO oooOOO = this.scheduler;
        TimeUnit timeUnit = this.unit;
        oooOOO.getClass();
        long HISPj7KHQ7 = C7793OooOOO.HISPj7KHQ7(timeUnit) - this.maxAge;
        Object obj = replaySubject$TimedNode2.get();
        while (true) {
            ReplaySubject$TimedNode<Object> replaySubject$TimedNode3 = (ReplaySubject$TimedNode) obj;
            replaySubject$TimedNode = replaySubject$TimedNode2;
            replaySubject$TimedNode2 = replaySubject$TimedNode3;
            if (replaySubject$TimedNode2 == null || replaySubject$TimedNode2.time > HISPj7KHQ7) {
                return replaySubject$TimedNode;
            }
            obj = replaySubject$TimedNode2.get();
        }
        return replaySubject$TimedNode;
    }

    public T getValue() {
        T t;
        ReplaySubject$TimedNode<Object> replaySubject$TimedNode = this.head;
        ReplaySubject$TimedNode<Object> replaySubject$TimedNode2 = null;
        while (true) {
            ReplaySubject$TimedNode<Object> replaySubject$TimedNode3 = (ReplaySubject$TimedNode) replaySubject$TimedNode.get();
            if (replaySubject$TimedNode3 == null) {
                break;
            }
            replaySubject$TimedNode2 = replaySubject$TimedNode;
            replaySubject$TimedNode = replaySubject$TimedNode3;
        }
        C7793OooOOO oooOOO = this.scheduler;
        TimeUnit timeUnit = this.unit;
        oooOOO.getClass();
        if (replaySubject$TimedNode.time >= C7793OooOOO.HISPj7KHQ7(timeUnit) - this.maxAge && (t = replaySubject$TimedNode.value) != null) {
            return (NotificationLite.isComplete(t) || NotificationLite.isError(t)) ? replaySubject$TimedNode2.value : t;
        }
        return null;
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
            C7781OooO oooO = replaySubject$ReplayDisposable.downstream;
            ReplaySubject$TimedNode<Object> replaySubject$TimedNode = (ReplaySubject$TimedNode) replaySubject$ReplayDisposable.index;
            if (replaySubject$TimedNode == null) {
                replaySubject$TimedNode = getHead();
            }
            int i = 1;
            while (!replaySubject$ReplayDisposable.cancelled) {
                while (!replaySubject$ReplayDisposable.cancelled) {
                    ReplaySubject$TimedNode<Object> replaySubject$TimedNode2 = (ReplaySubject$TimedNode) replaySubject$TimedNode.get();
                    if (replaySubject$TimedNode2 != null) {
                        T t = replaySubject$TimedNode2.value;
                        if (!this.done || replaySubject$TimedNode2.get() != null) {
                            oooO.onNext(t);
                            replaySubject$TimedNode = replaySubject$TimedNode2;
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
                    } else if (replaySubject$TimedNode.get() == null) {
                        replaySubject$ReplayDisposable.index = replaySubject$TimedNode;
                        i = replaySubject$ReplayDisposable.addAndGet(-i);
                        if (i == 0) {
                            return;
                        }
                    }
                }
                replaySubject$ReplayDisposable.index = null;
                return;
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
        C7793OooOOO oooOOO = this.scheduler;
        TimeUnit timeUnit = this.unit;
        oooOOO.getClass();
        long HISPj7KHQ7 = C7793OooOOO.HISPj7KHQ7(timeUnit) - this.maxAge;
        ReplaySubject$TimedNode<Object> replaySubject$TimedNode = this.head;
        while (this.size > 1) {
            ReplaySubject$TimedNode<Object> replaySubject$TimedNode2 = (ReplaySubject$TimedNode) replaySubject$TimedNode.get();
            if (replaySubject$TimedNode2 == null) {
                this.head = replaySubject$TimedNode;
                return;
            } else if (replaySubject$TimedNode2.time > HISPj7KHQ7) {
                this.head = replaySubject$TimedNode;
                return;
            } else {
                this.size--;
                replaySubject$TimedNode = replaySubject$TimedNode2;
            }
        }
        this.head = replaySubject$TimedNode;
    }

    public void trimFinal() {
        C7793OooOOO oooOOO = this.scheduler;
        TimeUnit timeUnit = this.unit;
        oooOOO.getClass();
        long HISPj7KHQ7 = C7793OooOOO.HISPj7KHQ7(timeUnit) - this.maxAge;
        ReplaySubject$TimedNode<Object> replaySubject$TimedNode = this.head;
        while (true) {
            ReplaySubject$TimedNode<Object> replaySubject$TimedNode2 = (ReplaySubject$TimedNode) replaySubject$TimedNode.get();
            if (replaySubject$TimedNode2.get() == null) {
                if (replaySubject$TimedNode.value != null) {
                    ReplaySubject$TimedNode<Object> replaySubject$TimedNode3 = new ReplaySubject$TimedNode<>(null, 0);
                    replaySubject$TimedNode3.lazySet(replaySubject$TimedNode.get());
                    this.head = replaySubject$TimedNode3;
                    return;
                }
                this.head = replaySubject$TimedNode;
                return;
            } else if (replaySubject$TimedNode2.time <= HISPj7KHQ7) {
                replaySubject$TimedNode = replaySubject$TimedNode2;
            } else if (replaySubject$TimedNode.value != null) {
                ReplaySubject$TimedNode<Object> replaySubject$TimedNode4 = new ReplaySubject$TimedNode<>(null, 0);
                replaySubject$TimedNode4.lazySet(replaySubject$TimedNode.get());
                this.head = replaySubject$TimedNode4;
                return;
            } else {
                this.head = replaySubject$TimedNode;
                return;
            }
        }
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
