package oOOO0O0O.oO0OoO0;

import io.reactivex.internal.disposables.DisposableHelper;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOO0.C7781OooO;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OOo0.C7865OyIbF7L6XB;
import oOOO0O0O.oO0OOo0.C7867SJowARcXwM;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;
import oOOO0O0O.oO0Oo00.C7898Wja3o2vx62;

/* renamed from: oOOO0O0O.oO0OoO0.cWbN6pumKk  reason: case insensitive filesystem */
public final class C7957cWbN6pumKk implements C7781OooO, C7898Wja3o2vx62 {
    public Wja3o2vx62 o0000OO;
    public final C7781OooO o0000OO0;
    public C7898Wja3o2vx62 o0000OOO;
    public boolean o0000OOo;
    public final /* synthetic */ int o0000Oo;
    public int o0000Oo0;
    public final Object o0000OoO;

    public C7957cWbN6pumKk(C7781OooO oooO, Object obj, int i) {
        this.o0000Oo = i;
        this.o0000OO0 = oooO;
        this.o0000OoO = obj;
    }

    public final int HISPj7KHQ7(int i) {
        C7898Wja3o2vx62 wja3o2vx62 = this.o0000OOO;
        if (wja3o2vx62 == null || (i & 4) != 0) {
            return 0;
        }
        int requestFusion = wja3o2vx62.requestFusion(i);
        if (requestFusion != 0) {
            this.o0000Oo0 = requestFusion;
        }
        return requestFusion;
    }

    public final void clear() {
        this.o0000OOO.clear();
    }

    public final void dispose() {
        this.o0000OO.dispose();
    }

    public final boolean isDisposed() {
        return this.o0000OO.isDisposed();
    }

    public final boolean isEmpty() {
        return this.o0000OOO.isEmpty();
    }

    public final boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    public final void onComplete() {
        if (!this.o0000OOo) {
            this.o0000OOo = true;
            this.o0000OO0.onComplete();
        }
    }

    public final void onError(Throwable th) {
        if (this.o0000OOo) {
            DxDJysLV5r.OooOOo(th);
            return;
        }
        this.o0000OOo = true;
        this.o0000OO0.onError(th);
    }

    public final void onNext(Object obj) {
        switch (this.o0000Oo) {
            case 0:
                int i = this.o0000Oo0;
                C7781OooO oooO = this.o0000OO0;
                if (i == 0) {
                    try {
                        if (((C7865OyIbF7L6XB) this.o0000OoO).test(obj)) {
                            oooO.onNext(obj);
                            return;
                        }
                        return;
                    } catch (Throwable th) {
                        DxDJysLV5r.OooOoo0(th);
                        this.o0000OO.dispose();
                        onError(th);
                        return;
                    }
                } else {
                    oooO.onNext((Object) null);
                    return;
                }
            default:
                if (!this.o0000OOo) {
                    int i2 = this.o0000Oo0;
                    C7781OooO oooO2 = this.o0000OO0;
                    if (i2 != 0) {
                        oooO2.onNext((Object) null);
                        return;
                    }
                    try {
                        Object apply = ((C7867SJowARcXwM) this.o0000OoO).apply(obj);
                        C7880Wja3o2vx62.Wja3o2vx62(apply, "The mapper function returned a null value.");
                        oooO2.onNext(apply);
                        return;
                    } catch (Throwable th2) {
                        DxDJysLV5r.OooOoo0(th2);
                        this.o0000OO.dispose();
                        onError(th2);
                        return;
                    }
                } else {
                    return;
                }
        }
    }

    public final void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        if (DisposableHelper.validate(this.o0000OO, wja3o2vx62)) {
            this.o0000OO = wja3o2vx62;
            if (wja3o2vx62 instanceof C7898Wja3o2vx62) {
                this.o0000OOO = (C7898Wja3o2vx62) wja3o2vx62;
            }
            this.o0000OO0.onSubscribe(this);
        }
    }

    public final Object poll() {
        Object poll;
        switch (this.o0000Oo) {
            case 0:
                break;
            default:
                Object poll2 = this.o0000OOO.poll();
                if (poll2 == null) {
                    return null;
                }
                Object apply = ((C7867SJowARcXwM) this.o0000OoO).apply(poll2);
                C7880Wja3o2vx62.Wja3o2vx62(apply, "The mapper function returned a null value.");
                return apply;
        }
        do {
            poll = this.o0000OOO.poll();
            if (poll == null || ((C7865OyIbF7L6XB) this.o0000OoO).test(poll)) {
                return poll;
            }
            poll = this.o0000OOO.poll();
            return poll;
        } while (((C7865OyIbF7L6XB) this.o0000OoO).test(poll));
        return poll;
    }

    public int requestFusion(int i) {
        return HISPj7KHQ7(i);
    }
}
