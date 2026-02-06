package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOO0.C7781OooO;
import oOOO0O0O.oO0OOO0.C7789OooO0oo;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OOo0.C7867SJowARcXwM;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;

final class ObservableZip$ZipCoordinator<T, R> extends AtomicInteger implements Wja3o2vx62 {
    private static final long serialVersionUID = 2983708048395377667L;
    volatile boolean cancelled;
    final boolean delayError;
    final C7781OooO downstream;
    final OooO0O0[] observers;
    final T[] row;
    final C7867SJowARcXwM zipper;

    public ObservableZip$ZipCoordinator(C7781OooO oooO, C7867SJowARcXwM sJowARcXwM, int i, boolean z) {
        this.downstream = oooO;
        this.zipper = sJowARcXwM;
        this.observers = new OooO0O0[i];
        this.row = new Object[i];
        this.delayError = z;
    }

    public void cancel() {
        clear();
        cancelSources();
    }

    public void cancelSources() {
        for (OooO0O0 oooO0O0 : this.observers) {
            DisposableHelper.dispose(oooO0O0.o0000Oo0);
        }
    }

    public boolean checkTerminated(boolean z, boolean z2, C7781OooO oooO, boolean z3, OooO0O0 oooO0O0) {
        if (this.cancelled) {
            cancel();
            return true;
        } else if (!z) {
            return false;
        } else {
            if (!z3) {
                Throwable th = oooO0O0.o0000OOo;
                if (th != null) {
                    this.cancelled = true;
                    cancel();
                    oooO.onError(th);
                    return true;
                } else if (!z2) {
                    return false;
                } else {
                    this.cancelled = true;
                    cancel();
                    oooO.onComplete();
                    return true;
                }
            } else if (!z2) {
                return false;
            } else {
                Throwable th2 = oooO0O0.o0000OOo;
                this.cancelled = true;
                cancel();
                if (th2 != null) {
                    oooO.onError(th2);
                } else {
                    oooO.onComplete();
                }
                return true;
            }
        }
    }

    public void clear() {
        for (OooO0O0 oooO0O0 : this.observers) {
            oooO0O0.o0000OO.clear();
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
            OooO0O0[] oooO0O0Arr = this.observers;
            C7781OooO oooO = this.downstream;
            T[] tArr = this.row;
            boolean z = this.delayError;
            int i = 1;
            while (true) {
                int i2 = 0;
                int i3 = 0;
                for (OooO0O0 oooO0O0 : oooO0O0Arr) {
                    if (tArr[i3] == null) {
                        boolean z2 = oooO0O0.o0000OOO;
                        T poll = oooO0O0.o0000OO.poll();
                        boolean z3 = poll == null;
                        if (!checkTerminated(z2, z3, oooO, z, oooO0O0)) {
                            if (!z3) {
                                tArr[i3] = poll;
                            } else {
                                i2++;
                            }
                        } else {
                            return;
                        }
                    } else if (oooO0O0.o0000OOO && !z && (th = oooO0O0.o0000OOo) != null) {
                        this.cancelled = true;
                        cancel();
                        oooO.onError(th);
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
                        C7880Wja3o2vx62.Wja3o2vx62(apply, "The zipper returned a null value");
                        oooO.onNext(apply);
                        Arrays.fill(tArr, (Object) null);
                    } catch (Throwable th2) {
                        DxDJysLV5r.OooOoo0(th2);
                        cancel();
                        oooO.onError(th2);
                        return;
                    }
                }
            }
        }
    }

    public boolean isDisposed() {
        return this.cancelled;
    }

    public void subscribe(C7789OooO0oo[] oooO0ooArr, int i) {
        OooO0O0[] oooO0O0Arr = this.observers;
        int length = oooO0O0Arr.length;
        for (int i2 = 0; i2 < length; i2++) {
            oooO0O0Arr[i2] = new OooO0O0(this, i);
        }
        lazySet(0);
        this.downstream.onSubscribe(this);
        for (int i3 = 0; i3 < length && !this.cancelled; i3++) {
            oooO0ooArr[i3].subscribe(oooO0O0Arr[i3]);
        }
    }
}
