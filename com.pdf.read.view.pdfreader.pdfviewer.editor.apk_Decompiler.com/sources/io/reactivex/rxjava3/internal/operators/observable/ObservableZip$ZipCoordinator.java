package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0o000O.C8081OooO0Oo;
import oOOO0O0O.oO0o000O.OooO0OO;
import oOOO0O0O.oO0o0O00.SJowARcXwM;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class ObservableZip$ZipCoordinator<T, R> extends AtomicInteger implements C9997Wja3o2vx62 {
    private static final long serialVersionUID = 2983708048395377667L;
    volatile boolean cancelled;
    final boolean delayError;
    final C8081OooO0Oo downstream;
    final OooO00o[] observers;
    final T[] row;
    final SJowARcXwM zipper;

    public ObservableZip$ZipCoordinator(C8081OooO0Oo oooO0Oo, SJowARcXwM sJowARcXwM, int i, boolean z) {
        this.downstream = oooO0Oo;
        this.zipper = sJowARcXwM;
        this.observers = new OooO00o[i];
        this.row = new Object[i];
        this.delayError = z;
    }

    public void cancel() {
        clear();
        cancelSources();
    }

    public void cancelSources() {
        for (OooO00o oooO00o : this.observers) {
            DisposableHelper.dispose(oooO00o.o0000Oo0);
        }
    }

    public boolean checkTerminated(boolean z, boolean z2, C8081OooO0Oo oooO0Oo, boolean z3, OooO00o oooO00o) {
        if (this.cancelled) {
            cancel();
            return true;
        } else if (!z) {
            return false;
        } else {
            if (!z3) {
                Throwable th = oooO00o.o0000OOo;
                if (th != null) {
                    this.cancelled = true;
                    cancel();
                    oooO0Oo.onError(th);
                    return true;
                } else if (!z2) {
                    return false;
                } else {
                    this.cancelled = true;
                    cancel();
                    oooO0Oo.onComplete();
                    return true;
                }
            } else if (!z2) {
                return false;
            } else {
                Throwable th2 = oooO00o.o0000OOo;
                this.cancelled = true;
                cancel();
                if (th2 != null) {
                    oooO0Oo.onError(th2);
                } else {
                    oooO0Oo.onComplete();
                }
                return true;
            }
        }
    }

    public void clear() {
        for (OooO00o oooO00o : this.observers) {
            oooO00o.o0000OO.clear();
        }
    }

    public void dispose() {
        if (!this.cancelled) {
            this.cancelled = true;
            cancelSources();
            if (getAndIncrement() == 0) {
                clear();
            }
        }
    }

    public void drain() {
        Throwable th;
        if (getAndIncrement() == 0) {
            OooO00o[] oooO00oArr = this.observers;
            C8081OooO0Oo oooO0Oo = this.downstream;
            T[] tArr = this.row;
            boolean z = this.delayError;
            int i = 1;
            while (true) {
                int i2 = 0;
                int i3 = 0;
                for (OooO00o oooO00o : oooO00oArr) {
                    if (tArr[i3] == null) {
                        boolean z2 = oooO00o.o0000OOO;
                        T poll = oooO00o.o0000OO.poll();
                        boolean z3 = poll == null;
                        if (!checkTerminated(z2, z3, oooO0Oo, z, oooO00o)) {
                            if (!z3) {
                                tArr[i3] = poll;
                            } else {
                                i2++;
                            }
                        } else {
                            return;
                        }
                    } else if (oooO00o.o0000OOO && !z && (th = oooO00o.o0000OOo) != null) {
                        this.cancelled = true;
                        cancel();
                        oooO0Oo.onError(th);
                        return;
                    }
                    i3++;
                }
                if (i2 != 0) {
                    i = addAndGet(-i);
                    if (i == 0) {
                        return;
                    }
                } else {
                    try {
                        Object apply = this.zipper.apply(tArr.clone());
                        Objects.requireNonNull(apply, "The zipper returned a null value");
                        oooO0Oo.onNext(apply);
                        Arrays.fill(tArr, (Object) null);
                    } catch (Throwable th2) {
                        C3607eyd3OXAZgV.Oooo0OO(th2);
                        cancel();
                        oooO0Oo.onError(th2);
                        return;
                    }
                }
            }
        }
    }

    public boolean isDisposed() {
        return this.cancelled;
    }

    public void subscribe(OooO0OO[] oooO0OOArr, int i) {
        OooO00o[] oooO00oArr = this.observers;
        int length = oooO00oArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            oooO00oArr[i2] = new OooO00o(this, i);
        }
        lazySet(0);
        this.downstream.onSubscribe(this);
        for (int i3 = 0; i3 < length && !this.cancelled; i3++) {
            oooO0OOArr[i3].subscribe(oooO00oArr[i3]);
        }
    }
}
