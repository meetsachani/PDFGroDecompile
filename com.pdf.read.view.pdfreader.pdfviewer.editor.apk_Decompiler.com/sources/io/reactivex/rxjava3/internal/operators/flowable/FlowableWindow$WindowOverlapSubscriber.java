package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import io.reactivex.rxjava3.processors.HISPj7KHQ7;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.oO0o000O.R7N8DF4OVS;
import oOOO0O0O.oO0o0o0.C8140cWbN6pumKk;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableWindow$WindowOverlapSubscriber<T> extends AtomicInteger implements R7N8DF4OVS, DxDJysLV5r, Runnable {
    private static final long serialVersionUID = 2428527070996323976L;
    final int bufferSize;
    volatile boolean cancelled;
    volatile boolean done;
    final eyd3OXAZgV downstream;
    Throwable error;
    final AtomicBoolean firstRequest = new AtomicBoolean();
    long index;
    final AtomicBoolean once = new AtomicBoolean();
    long produced;
    final C8140cWbN6pumKk queue;
    final AtomicLong requested = new AtomicLong();
    final long size;
    final long skip;
    DxDJysLV5r upstream;
    final ArrayDeque<HISPj7KHQ7> windows = new ArrayDeque<>();
    final AtomicInteger wip = new AtomicInteger();

    public FlowableWindow$WindowOverlapSubscriber(eyd3OXAZgV eyd3oxazgv, long j, long j2, int i) {
        super(1);
        this.downstream = eyd3oxazgv;
        this.size = j;
        this.skip = j2;
        this.queue = new C8140cWbN6pumKk(i);
        this.bufferSize = i;
    }

    public void cancel() {
        this.cancelled = true;
        if (this.once.compareAndSet(false, true)) {
            run();
        }
        drain();
    }

    public boolean checkTerminated(boolean z, boolean z2, eyd3OXAZgV eyd3oxazgv, C8140cWbN6pumKk cwbn6pumkk) {
        if (!z) {
            return false;
        }
        Throwable th = this.error;
        if (th != null) {
            cwbn6pumkk.clear();
            eyd3oxazgv.onError(th);
            return true;
        } else if (!z2) {
            return false;
        } else {
            eyd3oxazgv.onComplete();
            return true;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:26:0x005d, code lost:
        if (r10 != 0) goto L_0x0071;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0061, code lost:
        if (r15.cancelled == false) goto L_0x0064;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x006e, code lost:
        if (checkTerminated(r15.done, r1.isEmpty(), r0, r1) == false) goto L_0x0071;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0070, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x0073, code lost:
        if (r8 == 0) goto L_0x0084;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x007c, code lost:
        if (r4 == Long.MAX_VALUE) goto L_0x0084;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x007e, code lost:
        r15.requested.addAndGet(-r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x000f, code lost:
        continue;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void drain() {
        /*
            r15 = this;
            java.util.concurrent.atomic.AtomicInteger r0 = r15.wip
            int r0 = r0.getAndIncrement()
            if (r0 == 0) goto L_0x0009
            return
        L_0x0009:
            oOOO0O0O.oOOOOOoo.eyd3OXAZgV r0 = r15.downstream
            oOOO0O0O.oO0o0o0.cWbN6pumKk r1 = r15.queue
            r2 = 1
            r3 = r2
        L_0x000f:
            boolean r4 = r15.cancelled
            if (r4 == 0) goto L_0x001f
        L_0x0013:
            java.lang.Object r4 = r1.poll()
            io.reactivex.rxjava3.processors.HISPj7KHQ7 r4 = (io.reactivex.rxjava3.processors.HISPj7KHQ7) r4
            if (r4 == 0) goto L_0x0084
            r4.onComplete()
            goto L_0x0013
        L_0x001f:
            java.util.concurrent.atomic.AtomicLong r4 = r15.requested
            long r4 = r4.get()
            r6 = 0
            r8 = r6
        L_0x0028:
            int r10 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r10 == 0) goto L_0x005d
            boolean r11 = r15.done
            java.lang.Object r12 = r1.poll()
            io.reactivex.rxjava3.processors.HISPj7KHQ7 r12 = (io.reactivex.rxjava3.processors.HISPj7KHQ7) r12
            if (r12 != 0) goto L_0x0038
            r13 = r2
            goto L_0x0039
        L_0x0038:
            r13 = 0
        L_0x0039:
            boolean r14 = r15.cancelled
            if (r14 == 0) goto L_0x003e
            goto L_0x000f
        L_0x003e:
            boolean r11 = r15.checkTerminated(r11, r13, r0, r1)
            if (r11 == 0) goto L_0x0045
            return
        L_0x0045:
            if (r13 == 0) goto L_0x0048
            goto L_0x005d
        L_0x0048:
            oOOO0O0O.oO0o0OO0.OooO0Oo r10 = new oOOO0O0O.oO0o0OO0.OooO0Oo
            r10.<init>(r12)
            r0.onNext(r10)
            boolean r10 = r10.eyd3OXAZgV()
            if (r10 == 0) goto L_0x0059
            r12.onComplete()
        L_0x0059:
            r10 = 1
            long r8 = r8 + r10
            goto L_0x0028
        L_0x005d:
            if (r10 != 0) goto L_0x0071
            boolean r10 = r15.cancelled
            if (r10 == 0) goto L_0x0064
            goto L_0x000f
        L_0x0064:
            boolean r10 = r15.done
            boolean r11 = r1.isEmpty()
            boolean r10 = r15.checkTerminated(r10, r11, r0, r1)
            if (r10 == 0) goto L_0x0071
            return
        L_0x0071:
            int r6 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r6 == 0) goto L_0x0084
            r6 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 == 0) goto L_0x0084
            java.util.concurrent.atomic.AtomicLong r4 = r15.requested
            long r5 = -r8
            r4.addAndGet(r5)
        L_0x0084:
            java.util.concurrent.atomic.AtomicInteger r4 = r15.wip
            int r3 = -r3
            int r3 = r4.addAndGet(r3)
            if (r3 != 0) goto L_0x000f
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.rxjava3.internal.operators.flowable.FlowableWindow$WindowOverlapSubscriber.drain():void");
    }

    public void onComplete() {
        Iterator<HISPj7KHQ7> it2 = this.windows.iterator();
        while (it2.hasNext()) {
            it2.next().onComplete();
        }
        this.windows.clear();
        this.done = true;
        drain();
    }

    public void onError(Throwable th) {
        Iterator<HISPj7KHQ7> it2 = this.windows.iterator();
        while (it2.hasNext()) {
            it2.next().onError(th);
        }
        this.windows.clear();
        this.error = th;
        this.done = true;
        drain();
    }

    public void onNext(T t) {
        HISPj7KHQ7 hISPj7KHQ7;
        long j = this.index;
        if (j != 0 || this.cancelled) {
            hISPj7KHQ7 = null;
        } else {
            getAndIncrement();
            hISPj7KHQ7 = HISPj7KHQ7.DxDJysLV5r(this.bufferSize, this);
            this.windows.offer(hISPj7KHQ7);
        }
        long j2 = j + 1;
        Iterator<HISPj7KHQ7> it2 = this.windows.iterator();
        while (it2.hasNext()) {
            it2.next().onNext(t);
        }
        if (hISPj7KHQ7 != null) {
            this.queue.offer(hISPj7KHQ7);
            drain();
        }
        long j3 = this.produced + 1;
        if (j3 == this.size) {
            this.produced = j3 - this.skip;
            oOOO0O0O.oOOOOOoo.HISPj7KHQ7 poll = this.windows.poll();
            if (poll != null) {
                poll.onComplete();
            }
        } else {
            this.produced = j3;
        }
        if (j2 == this.skip) {
            this.index = 0;
        } else {
            this.index = j2;
        }
    }

    public void onSubscribe(DxDJysLV5r dxDJysLV5r) {
        if (SubscriptionHelper.validate(this.upstream, dxDJysLV5r)) {
            this.upstream = dxDJysLV5r;
            this.downstream.onSubscribe(this);
        }
    }

    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            C3595DxDJysLV5r.OooO0OO(this.requested, j);
            if (this.firstRequest.get() || !this.firstRequest.compareAndSet(false, true)) {
                this.upstream.request(C3595DxDJysLV5r.Oooo0OO(this.skip, j));
            } else {
                this.upstream.request(C3595DxDJysLV5r.OooO0o0(this.size, C3595DxDJysLV5r.Oooo0OO(this.skip, j - 1)));
            }
            drain();
        }
    }

    public void run() {
        if (decrementAndGet() == 0) {
            this.upstream.cancel();
        }
    }
}
