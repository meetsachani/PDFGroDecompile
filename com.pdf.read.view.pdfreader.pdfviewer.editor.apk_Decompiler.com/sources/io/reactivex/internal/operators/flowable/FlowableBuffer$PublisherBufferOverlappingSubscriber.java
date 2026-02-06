package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oO0OOO0.C7800SJowARcXwM;
import oOOO0O0O.oO0OOo0.C7862BsUTWEAMAI;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableBuffer$PublisherBufferOverlappingSubscriber<T, C extends Collection<? super T>> extends AtomicLong implements C7800SJowARcXwM, DxDJysLV5r, C7862BsUTWEAMAI {
    private static final long serialVersionUID = -7370244972039324525L;
    final Callable<C> bufferSupplier;
    final ArrayDeque<C> buffers = new ArrayDeque<>();
    volatile boolean cancelled;
    boolean done;
    final eyd3OXAZgV downstream;
    int index;
    final AtomicBoolean once = new AtomicBoolean();
    long produced;
    final int size;
    final int skip;
    DxDJysLV5r upstream;

    public FlowableBuffer$PublisherBufferOverlappingSubscriber(eyd3OXAZgV eyd3oxazgv, int i, int i2, Callable<C> callable) {
        this.downstream = eyd3oxazgv;
        this.size = i;
        this.skip = i2;
        this.bufferSupplier = callable;
    }

    public void cancel() {
        this.cancelled = true;
        this.upstream.cancel();
    }

    public boolean getAsBoolean() {
        return this.cancelled;
    }

    public void onComplete() {
        long j;
        long j2;
        if (!this.done) {
            this.done = true;
            long j3 = this.produced;
            if (j3 != 0) {
                C4651Wja3o2vx62.OoooO(this, j3);
            }
            eyd3OXAZgV eyd3oxazgv = this.downstream;
            ArrayDeque<C> arrayDeque = this.buffers;
            if (arrayDeque.isEmpty()) {
                eyd3oxazgv.onComplete();
            } else if (!C8252OooO0OO.OooOo0o(get(), eyd3oxazgv, arrayDeque, this, this)) {
                do {
                    j = get();
                    if ((j & Long.MIN_VALUE) == 0) {
                        j2 = Long.MIN_VALUE | j;
                    } else {
                        return;
                    }
                } while (!compareAndSet(j, j2));
                if (j != 0) {
                    C8252OooO0OO.OooOo0o(j2, eyd3oxazgv, arrayDeque, this, this);
                }
            }
        }
    }

    public void onError(Throwable th) {
        if (this.done) {
            oOOO0O0O.o0000O0.DxDJysLV5r.OooOOo(th);
            return;
        }
        this.done = true;
        this.buffers.clear();
        this.downstream.onError(th);
    }

    public void onNext(T t) {
        if (!this.done) {
            ArrayDeque<C> arrayDeque = this.buffers;
            int i = this.index;
            int i2 = i + 1;
            if (i == 0) {
                try {
                    C call = this.bufferSupplier.call();
                    C7880Wja3o2vx62.Wja3o2vx62(call, "The bufferSupplier returned a null buffer");
                    arrayDeque.offer((Collection) call);
                } catch (Throwable th) {
                    oOOO0O0O.o0000O0.DxDJysLV5r.OooOoo0(th);
                    cancel();
                    onError(th);
                    return;
                }
            }
            Collection collection = (Collection) arrayDeque.peek();
            if (collection != null && collection.size() + 1 == this.size) {
                arrayDeque.poll();
                collection.add(t);
                this.produced++;
                this.downstream.onNext(collection);
            }
            Iterator<C> it2 = arrayDeque.iterator();
            while (it2.hasNext()) {
                ((Collection) it2.next()).add(t);
            }
            if (i2 == this.skip) {
                i2 = 0;
            }
            this.index = i2;
        }
    }

    public void onSubscribe(DxDJysLV5r dxDJysLV5r) {
        if (SubscriptionHelper.validate(this.upstream, dxDJysLV5r)) {
            this.upstream = dxDJysLV5r;
            this.downstream.onSubscribe(this);
        }
    }

    public void request(long j) {
        long j2;
        if (SubscriptionHelper.validate(j)) {
            eyd3OXAZgV eyd3oxazgv = this.downstream;
            ArrayDeque<C> arrayDeque = this.buffers;
            do {
                j2 = get();
            } while (!compareAndSet(j2, C4651Wja3o2vx62.OooO00o(Long.MAX_VALUE & j2, j) | (j2 & Long.MIN_VALUE)));
            if (j2 == Long.MIN_VALUE) {
                C8252OooO0OO.OooOo0o(j | Long.MIN_VALUE, eyd3oxazgv, arrayDeque, this, this);
            } else if (this.once.get() || !this.once.compareAndSet(false, true)) {
                this.upstream.request(C4651Wja3o2vx62.Oooo0oO((long) this.skip, j));
            } else {
                this.upstream.request(C4651Wja3o2vx62.OooO00o((long) this.size, C4651Wja3o2vx62.Oooo0oO((long) this.skip, j - 1)));
            }
        }
    }
}
