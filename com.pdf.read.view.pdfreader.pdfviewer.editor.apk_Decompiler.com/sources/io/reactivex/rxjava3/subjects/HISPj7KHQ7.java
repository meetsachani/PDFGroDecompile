package io.reactivex.rxjava3.subjects;

import io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import io.reactivex.rxjava3.internal.observers.BasicIntQueueDisposable;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0o000O.C8081OooO0Oo;
import oOOO0O0O.oO0o0o0.C8140cWbN6pumKk;
import oOOO0O0O.oO0o0oO.cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

public final class HISPj7KHQ7 extends cWbN6pumKk {
    public final AtomicReference o0000OO = new AtomicReference();
    public final C8140cWbN6pumKk o0000OO0;
    public final AtomicReference o0000OOO;
    public final boolean o0000OOo = true;
    public volatile boolean o0000Oo;
    public volatile boolean o0000Oo0;
    public Throwable o0000OoO;
    public final AtomicBoolean o0000o0 = new AtomicBoolean();
    public final BasicIntQueueDisposable o0000o0O = new UnicastSubject$UnicastQueueDisposable(this);
    public boolean o0000o0o;

    public HISPj7KHQ7(int i, Runnable runnable) {
        this.o0000OO0 = new C8140cWbN6pumKk(i);
        this.o0000OOO = new AtomicReference(runnable);
    }

    public static HISPj7KHQ7 Wja3o2vx62(int i, Runnable runnable) {
        if (i > 0) {
            Objects.requireNonNull(runnable, "onTerminate");
            return new HISPj7KHQ7(i, runnable);
        }
        throw new IllegalArgumentException(C2371HISPj7KHQ7.cWbN6pumKk(i, "capacityHint > 0 required but it was "));
    }

    public final void DxDJysLV5r() {
        Throwable th;
        if (this.o0000o0O.getAndIncrement() == 0) {
            C8081OooO0Oo oooO0Oo = (C8081OooO0Oo) this.o0000OO.get();
            int i = 1;
            int i2 = 1;
            while (oooO0Oo == null) {
                i2 = this.o0000o0O.addAndGet(-i2);
                if (i2 != 0) {
                    oooO0Oo = (C8081OooO0Oo) this.o0000OO.get();
                } else {
                    return;
                }
            }
            if (this.o0000o0o) {
                C8140cWbN6pumKk cwbn6pumkk = this.o0000OO0;
                boolean z = !this.o0000OOo;
                while (!this.o0000Oo0) {
                    boolean z2 = this.o0000Oo;
                    if (!z || !z2 || (th = this.o0000OoO) == null) {
                        oooO0Oo.onNext((Object) null);
                        if (z2) {
                            this.o0000OO.lazySet((Object) null);
                            Throwable th2 = this.o0000OoO;
                            if (th2 != null) {
                                oooO0Oo.onError(th2);
                                return;
                            } else {
                                oooO0Oo.onComplete();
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
                        cwbn6pumkk.clear();
                        oooO0Oo.onError(th);
                        return;
                    }
                }
                this.o0000OO.lazySet((Object) null);
                return;
            }
            C8140cWbN6pumKk cwbn6pumkk2 = this.o0000OO0;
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
                            cwbn6pumkk2.clear();
                            oooO0Oo.onError(th3);
                            return;
                        }
                        z4 = false;
                    }
                    if (z6) {
                        this.o0000OO.lazySet((Object) null);
                        Throwable th4 = this.o0000OoO;
                        if (th4 != null) {
                            oooO0Oo.onError(th4);
                            return;
                        } else {
                            oooO0Oo.onComplete();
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
                    oooO0Oo.onNext(poll);
                }
            }
            this.o0000OO.lazySet((Object) null);
            cwbn6pumkk2.clear();
        }
    }

    public final void HISPj7KHQ7(C8081OooO0Oo oooO0Oo) {
        if (this.o0000o0.get() || !this.o0000o0.compareAndSet(false, true)) {
            EmptyDisposable.error((Throwable) new IllegalStateException("Only a single observer allowed."), oooO0Oo);
            return;
        }
        oooO0Oo.onSubscribe(this.o0000o0O);
        this.o0000OO.lazySet(oooO0Oo);
        if (this.o0000Oo0) {
            this.o0000OO.lazySet((Object) null);
        } else {
            DxDJysLV5r();
        }
    }

    public final void eyd3OXAZgV() {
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

    public final void onComplete() {
        if (!this.o0000Oo && !this.o0000Oo0) {
            this.o0000Oo = true;
            eyd3OXAZgV();
            DxDJysLV5r();
        }
    }

    public final void onError(Throwable th) {
        if (th != null) {
            Throwable th2 = io.reactivex.rxjava3.internal.util.HISPj7KHQ7.HISPj7KHQ7;
            if (this.o0000Oo || this.o0000Oo0) {
                C8252OooO0OO.OooOo00(th);
                return;
            }
            this.o0000OoO = th;
            this.o0000Oo = true;
            eyd3OXAZgV();
            DxDJysLV5r();
            return;
        }
        throw io.reactivex.rxjava3.internal.util.HISPj7KHQ7.Wja3o2vx62("onError called with a null Throwable.");
    }

    public final void onNext(Object obj) {
        if (obj != null) {
            Throwable th = io.reactivex.rxjava3.internal.util.HISPj7KHQ7.HISPj7KHQ7;
            if (!this.o0000Oo && !this.o0000Oo0) {
                this.o0000OO0.offer(obj);
                DxDJysLV5r();
                return;
            }
            return;
        }
        throw io.reactivex.rxjava3.internal.util.HISPj7KHQ7.Wja3o2vx62("onNext called with a null value.");
    }

    public final void onSubscribe(C9997Wja3o2vx62 wja3o2vx62) {
        if (this.o0000Oo || this.o0000Oo0) {
            wja3o2vx62.dispose();
        }
    }
}
