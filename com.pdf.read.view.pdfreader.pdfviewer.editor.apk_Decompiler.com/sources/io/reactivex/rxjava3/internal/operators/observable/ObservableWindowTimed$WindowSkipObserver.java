package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.subjects.HISPj7KHQ7;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.oO0o000O.C8081OooO0Oo;
import oOOO0O0O.oO0o000O.C8082OooO0o0;
import oOOO0O0O.oO0o0OOo.C8121OooO00o;
import oOOO0O0O.oO0o0o0.C8135BsUTWEAMAI;

final class ObservableWindowTimed$WindowSkipObserver<T> extends ObservableWindowTimed$AbstractWindowObserver<T> implements Runnable {
    static final Object WINDOW_CLOSE = new Object();
    static final Object WINDOW_OPEN = new Object();
    private static final long serialVersionUID = -7852870764194095894L;
    final long timeskip;
    final List<HISPj7KHQ7> windows = new LinkedList();
    final C8082OooO0o0 worker;

    public ObservableWindowTimed$WindowSkipObserver(C8081OooO0Oo oooO0Oo, long j, long j2, TimeUnit timeUnit, C8082OooO0o0 oooO0o0, int i) {
        super(oooO0Oo, j, timeUnit, i);
        this.timeskip = j2;
    }

    public void boundary(boolean z) {
        this.queue.offer(z ? WINDOW_OPEN : WINDOW_CLOSE);
        drain();
    }

    public void cleanupResources() {
        throw null;
    }

    public void createFirstWindow() {
        if (!this.downstreamCancelled.get()) {
            this.emitted = 1;
            this.windowCount.getAndIncrement();
            HISPj7KHQ7 Wja3o2vx62 = HISPj7KHQ7.Wja3o2vx62(this.bufferSize, this);
            this.windows.add(Wja3o2vx62);
            this.downstream.onNext(new C8121OooO00o(Wja3o2vx62));
            throw null;
        }
    }

    public void drain() {
        if (getAndIncrement() == 0) {
            C8135BsUTWEAMAI bsUTWEAMAI = this.queue;
            C8081OooO0Oo oooO0Oo = this.downstream;
            List<HISPj7KHQ7> list = this.windows;
            int i = 1;
            while (true) {
                if (this.upstreamCancelled) {
                    bsUTWEAMAI.clear();
                    list.clear();
                } else {
                    boolean z = this.done;
                    Object poll = bsUTWEAMAI.poll();
                    boolean z2 = poll == null;
                    if (z && z2) {
                        Throwable th = this.error;
                        if (th != null) {
                            for (HISPj7KHQ7 onError : list) {
                                onError.onError(th);
                            }
                            oooO0Oo.onError(th);
                        } else {
                            for (HISPj7KHQ7 onComplete : list) {
                                onComplete.onComplete();
                            }
                            oooO0Oo.onComplete();
                        }
                        cleanupResources();
                        this.upstreamCancelled = true;
                    } else if (!z2) {
                        if (poll == WINDOW_OPEN) {
                            if (!this.downstreamCancelled.get()) {
                                this.emitted++;
                                this.windowCount.getAndIncrement();
                                HISPj7KHQ7 Wja3o2vx62 = HISPj7KHQ7.Wja3o2vx62(this.bufferSize, this);
                                list.add(Wja3o2vx62);
                                oooO0Oo.onNext(new C8121OooO00o(Wja3o2vx62));
                                throw null;
                            }
                        } else if (poll != WINDOW_CLOSE) {
                            for (HISPj7KHQ7 onNext : list) {
                                onNext.onNext(poll);
                            }
                        } else if (!list.isEmpty()) {
                            list.remove(0).onComplete();
                        }
                    }
                }
                i = addAndGet(-i);
                if (i == 0) {
                    return;
                }
            }
        }
    }

    public void run() {
        windowDone();
    }
}
