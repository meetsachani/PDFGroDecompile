package io.reactivex.subjects;

import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.observers.BasicIntQueueDisposable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOO0.C7781OooO;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;
import oOOO0O0O.oO0OoOO.C7960HISPj7KHQ7;
import oOOO0O0O.oO0o0ooO.C8166OyIbF7L6XB;

public final class HISPj7KHQ7 extends C8166OyIbF7L6XB {
    public final AtomicReference o0000OO;
    public final C7960HISPj7KHQ7 o0000OO0;
    public final AtomicReference o0000OOO;
    public final boolean o0000OOo;
    public volatile boolean o0000Oo;
    public volatile boolean o0000Oo0;
    public Throwable o0000OoO;
    public final AtomicBoolean o0000o0;
    public final BasicIntQueueDisposable o0000o0O;
    public boolean o0000o0o;

    public HISPj7KHQ7(int i) {
        C7880Wja3o2vx62.eyd3OXAZgV(i, "capacityHint");
        this.o0000OO0 = new C7960HISPj7KHQ7(i);
        this.o0000OOO = new AtomicReference();
        this.o0000OOo = true;
        this.o0000OO = new AtomicReference();
        this.o0000o0 = new AtomicBoolean();
        this.o0000o0O = new UnicastSubject$UnicastQueueDisposable(this);
    }

    public final void HISPj7KHQ7(C7781OooO oooO) {
        if (this.o0000o0.get() || !this.o0000o0.compareAndSet(false, true)) {
            EmptyDisposable.error((Throwable) new IllegalStateException("Only a single observer allowed."), oooO);
            return;
        }
        oooO.onSubscribe(this.o0000o0O);
        this.o0000OO.lazySet(oooO);
        if (this.o0000Oo0) {
            this.o0000OO.lazySet((Object) null);
        } else {
            eyd3OXAZgV();
        }
    }

    public final void Wja3o2vx62() {
        AtomicReference atomicReference = this.o0000OOO;
        Runnable runnable = (Runnable) atomicReference.get();
        if (runnable != null) {
            while (!atomicReference.compareAndSet(runnable, (Object) null)) {
                if (atomicReference.get() != runnable) {
                    return;
                }
            }
            runnable.run();
        }
    }

    public final void eyd3OXAZgV() {
        Throwable th;
        if (this.o0000o0O.getAndIncrement() == 0) {
            C7781OooO oooO = (C7781OooO) this.o0000OO.get();
            int i = 1;
            int i2 = 1;
            while (oooO == null) {
                i2 = this.o0000o0O.addAndGet(-i2);
                if (i2 != 0) {
                    oooO = (C7781OooO) this.o0000OO.get();
                } else {
                    return;
                }
            }
            if (this.o0000o0o) {
                C7960HISPj7KHQ7 hISPj7KHQ7 = this.o0000OO0;
                boolean z = !this.o0000OOo;
                while (!this.o0000Oo0) {
                    boolean z2 = this.o0000Oo;
                    if (!z || !z2 || (th = this.o0000OoO) == null) {
                        oooO.onNext((Object) null);
                        if (z2) {
                            this.o0000OO.lazySet((Object) null);
                            Throwable th2 = this.o0000OoO;
                            if (th2 != null) {
                                oooO.onError(th2);
                                return;
                            } else {
                                oooO.onComplete();
                                return;
                            }
                        } else {
                            i = this.o0000o0O.addAndGet(-i);
                            if (i == 0) {
                                return;
                            }
                        }
                    } else {
                        this.o0000OO.lazySet((Object) null);
                        hISPj7KHQ7.clear();
                        oooO.onError(th);
                        return;
                    }
                }
                this.o0000OO.lazySet((Object) null);
                return;
            }
            C7960HISPj7KHQ7 hISPj7KHQ72 = this.o0000OO0;
            boolean z3 = !this.o0000OOo;
            boolean z4 = true;
            int i3 = 1;
            while (!this.o0000Oo0) {
                boolean z5 = this.o0000Oo;
                Object poll = this.o0000OO0.poll();
                boolean z6 = poll == null;
                if (z5) {
                    if (z3 && z4) {
                        Throwable th3 = this.o0000OoO;
                        if (th3 != null) {
                            this.o0000OO.lazySet((Object) null);
                            hISPj7KHQ72.clear();
                            oooO.onError(th3);
                            return;
                        }
                        z4 = false;
                    }
                    if (z6) {
                        this.o0000OO.lazySet((Object) null);
                        Throwable th4 = this.o0000OoO;
                        if (th4 != null) {
                            oooO.onError(th4);
                            return;
                        } else {
                            oooO.onComplete();
                            return;
                        }
                    }
                }
                if (z6) {
                    i3 = this.o0000o0O.addAndGet(-i3);
                    if (i3 == 0) {
                        return;
                    }
                } else {
                    oooO.onNext(poll);
                }
            }
            this.o0000OO.lazySet((Object) null);
            hISPj7KHQ72.clear();
        }
    }

    public final void onComplete() {
        if (!this.o0000Oo && !this.o0000Oo0) {
            this.o0000Oo = true;
            Wja3o2vx62();
            eyd3OXAZgV();
        }
    }

    public final void onError(Throwable th) {
        C7880Wja3o2vx62.Wja3o2vx62(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.o0000Oo || this.o0000Oo0) {
            DxDJysLV5r.OooOOo(th);
            return;
        }
        this.o0000OoO = th;
        this.o0000Oo = true;
        Wja3o2vx62();
        eyd3OXAZgV();
    }

    public final void onNext(Object obj) {
        C7880Wja3o2vx62.Wja3o2vx62(obj, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (!this.o0000Oo && !this.o0000Oo0) {
            this.o0000OO0.offer(obj);
            eyd3OXAZgV();
        }
    }

    public final void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        if (this.o0000Oo || this.o0000Oo0) {
            wja3o2vx62.dispose();
        }
    }

    public HISPj7KHQ7(int i, Runnable runnable) {
        C7880Wja3o2vx62.eyd3OXAZgV(i, "capacityHint");
        this.o0000OO0 = new C7960HISPj7KHQ7(i);
        C7880Wja3o2vx62.Wja3o2vx62(runnable, "onTerminate");
        this.o0000OOO = new AtomicReference(runnable);
        this.o0000OOo = true;
        this.o0000OO = new AtomicReference();
        this.o0000o0 = new AtomicBoolean();
        this.o0000o0O = new UnicastSubject$UnicastQueueDisposable(this);
    }
}
