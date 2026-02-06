package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import io.reactivex.rxjava3.internal.util.HISPj7KHQ7;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0o000O.R7N8DF4OVS;
import oOOO0O0O.oO0o0O00.SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

public final class FlowableGroupBy$GroupBySubscriber<T, K, V> extends AtomicLong implements R7N8DF4OVS, DxDJysLV5r {
    static final Object NULL_KEY = new Object();
    private static final long serialVersionUID = -3688291656102519502L;
    final int bufferSize;
    final AtomicBoolean cancelled = new AtomicBoolean();
    final boolean delayError;
    boolean done;
    final eyd3OXAZgV downstream;
    long emittedGroups;
    final Queue<Wja3o2vx62> evictedGroups;
    final AtomicLong groupConsumed = new AtomicLong();
    final AtomicInteger groupCount = new AtomicInteger(1);
    final Map<Object, Wja3o2vx62> groups;
    final SJowARcXwM keySelector;
    final int limit;
    DxDJysLV5r upstream;
    final SJowARcXwM valueSelector;

    public FlowableGroupBy$GroupBySubscriber(eyd3OXAZgV eyd3oxazgv, SJowARcXwM sJowARcXwM, SJowARcXwM sJowARcXwM2, int i, boolean z, Map<Object, Wja3o2vx62> map, Queue<Wja3o2vx62> queue) {
        this.downstream = eyd3oxazgv;
        this.keySelector = sJowARcXwM;
        this.valueSelector = sJowARcXwM2;
        this.bufferSize = i;
        this.limit = i - (i >> 2);
        this.delayError = z;
        this.groups = map;
        this.evictedGroups = queue;
    }

    private void completeEvictions() {
        if (this.evictedGroups != null) {
            int i = 0;
            while (true) {
                Wja3o2vx62 poll = this.evictedGroups.poll();
                if (poll == null) {
                    break;
                } else if (poll.o0000OOO.tryComplete()) {
                    i++;
                }
            }
            if (i != 0) {
                this.groupCount.addAndGet(-i);
            }
        }
    }

    public static String groupHangWarning(long j) {
        return C0810OooO0o.OooO0oO("Unable to emit a new group (#", ") due to lack of requests. Please make sure the downstream can always accept a new group as well as each group is consumed in order for the whole operator to be able to proceed.", j);
    }

    public void cancel() {
        if (this.cancelled.compareAndSet(false, true)) {
            completeEvictions();
            if (this.groupCount.decrementAndGet() == 0) {
                this.upstream.cancel();
            }
        }
    }

    public void onComplete() {
        if (!this.done) {
            for (Wja3o2vx62 wja3o2vx62 : this.groups.values()) {
                wja3o2vx62.o0000OOO.onComplete();
            }
            this.groups.clear();
            completeEvictions();
            this.done = true;
            this.downstream.onComplete();
        }
    }

    public void onError(Throwable th) {
        if (this.done) {
            C8252OooO0OO.OooOo00(th);
            return;
        }
        this.done = true;
        for (Wja3o2vx62 wja3o2vx62 : this.groups.values()) {
            wja3o2vx62.o0000OOO.onError(th);
        }
        this.groups.clear();
        completeEvictions();
        this.downstream.onError(th);
    }

    public void onNext(T t) {
        boolean z;
        if (!this.done) {
            try {
                Object apply = this.keySelector.apply(t);
                Object obj = apply != null ? apply : NULL_KEY;
                Wja3o2vx62 wja3o2vx62 = this.groups.get(obj);
                if (wja3o2vx62 != null) {
                    z = false;
                } else if (!this.cancelled.get()) {
                    int i = this.bufferSize;
                    boolean z2 = this.delayError;
                    int i2 = Wja3o2vx62.o0000OOo;
                    wja3o2vx62 = new Wja3o2vx62(apply, new FlowableGroupBy$State(i, this, apply, z2));
                    this.groups.put(obj, wja3o2vx62);
                    this.groupCount.getAndIncrement();
                    z = true;
                } else {
                    return;
                }
                try {
                    FlowableGroupBy$State flowableGroupBy$State = wja3o2vx62.o0000OOO;
                    Object apply2 = this.valueSelector.apply(t);
                    if (apply2 != null) {
                        Throwable th = HISPj7KHQ7.HISPj7KHQ7;
                        flowableGroupBy$State.onNext(apply2);
                        completeEvictions();
                        if (!z) {
                            return;
                        }
                        if (this.emittedGroups != get()) {
                            this.emittedGroups++;
                            this.downstream.onNext(wja3o2vx62);
                            if (flowableGroupBy$State.tryAbandon()) {
                                cancel(apply);
                                flowableGroupBy$State.onComplete();
                                requestGroup(1);
                                return;
                            }
                            return;
                        }
                        this.upstream.cancel();
                        onError(new MissingBackpressureException(groupHangWarning(this.emittedGroups)));
                        return;
                    }
                    throw HISPj7KHQ7.Wja3o2vx62("The valueSelector returned a null value.");
                } catch (Throwable th2) {
                    C3607eyd3OXAZgV.Oooo0OO(th2);
                    this.upstream.cancel();
                    if (z) {
                        if (this.emittedGroups != get()) {
                            this.downstream.onNext(wja3o2vx62);
                        } else {
                            MissingBackpressureException missingBackpressureException = new MissingBackpressureException(groupHangWarning(this.emittedGroups));
                            missingBackpressureException.initCause(th2);
                            onError(missingBackpressureException);
                            return;
                        }
                    }
                    onError(th2);
                }
            } catch (Throwable th3) {
                C3607eyd3OXAZgV.Oooo0OO(th3);
                this.upstream.cancel();
                onError(th3);
            }
        }
    }

    public void onSubscribe(DxDJysLV5r dxDJysLV5r) {
        if (SubscriptionHelper.validate(this.upstream, dxDJysLV5r)) {
            this.upstream = dxDJysLV5r;
            this.downstream.onSubscribe(this);
            dxDJysLV5r.request((long) this.bufferSize);
        }
    }

    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            C3595DxDJysLV5r.OooO0OO(this, j);
        }
    }

    public void requestGroup(long j) {
        long j2;
        long OooO0o0;
        AtomicLong atomicLong = this.groupConsumed;
        int i = this.limit;
        do {
            j2 = atomicLong.get();
            OooO0o0 = C3595DxDJysLV5r.OooO0o0(j2, j);
        } while (!atomicLong.compareAndSet(j2, OooO0o0));
        while (true) {
            long j3 = (long) i;
            if (OooO0o0 >= j3) {
                if (atomicLong.compareAndSet(OooO0o0, OooO0o0 - j3)) {
                    this.upstream.request(j3);
                }
                OooO0o0 = atomicLong.get();
            } else {
                return;
            }
        }
    }

    public void cancel(K k) {
        if (k == null) {
            k = NULL_KEY;
        }
        if (this.groups.remove(k) != null && this.groupCount.decrementAndGet() == 0) {
            this.upstream.cancel();
        }
    }
}
