package io.reactivex.internal.operators.single;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.BasicIntQueueDisposable;
import java.util.Iterator;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOO0.C7781OooO;
import oOOO0O0O.oO0OOO0.C7796OooOOOo;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OOo0.C7867SJowARcXwM;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;

final class SingleFlatMapIterableObservable$FlatMapIterableObserver<T, R> extends BasicIntQueueDisposable<R> implements C7796OooOOOo {
    private static final long serialVersionUID = -8938804753851907758L;
    volatile boolean cancelled;
    final C7781OooO downstream;

    /* renamed from: it  reason: collision with root package name */
    volatile Iterator<? extends R> f6914it;
    final C7867SJowARcXwM mapper;
    boolean outputFused;
    Wja3o2vx62 upstream;

    public SingleFlatMapIterableObservable$FlatMapIterableObserver(C7781OooO oooO, C7867SJowARcXwM sJowARcXwM) {
        this.downstream = oooO;
        this.mapper = sJowARcXwM;
    }

    public void clear() {
        this.f6914it = null;
    }

    public void dispose() {
        this.cancelled = true;
        this.upstream.dispose();
        this.upstream = DisposableHelper.DISPOSED;
    }

    public boolean isDisposed() {
        return this.cancelled;
    }

    public boolean isEmpty() {
        return this.f6914it == null;
    }

    public void onError(Throwable th) {
        this.upstream = DisposableHelper.DISPOSED;
        this.downstream.onError(th);
    }

    public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        if (DisposableHelper.validate(this.upstream, wja3o2vx62)) {
            this.upstream = wja3o2vx62;
            this.downstream.onSubscribe(this);
        }
    }

    public void onSuccess(T t) {
        C7781OooO oooO = this.downstream;
        try {
            Iterator<? extends R> it2 = ((Iterable) this.mapper.apply(t)).iterator();
            if (!it2.hasNext()) {
                oooO.onComplete();
            } else if (this.outputFused) {
                this.f6914it = it2;
                oooO.onNext((Object) null);
                oooO.onComplete();
            } else {
                while (!this.cancelled) {
                    try {
                        oooO.onNext(it2.next());
                        if (!this.cancelled) {
                            try {
                                if (!it2.hasNext()) {
                                    oooO.onComplete();
                                    return;
                                }
                            } catch (Throwable th) {
                                DxDJysLV5r.OooOoo0(th);
                                oooO.onError(th);
                                return;
                            }
                        } else {
                            return;
                        }
                    } catch (Throwable th2) {
                        DxDJysLV5r.OooOoo0(th2);
                        oooO.onError(th2);
                        return;
                    }
                }
            }
        } catch (Throwable th3) {
            DxDJysLV5r.OooOoo0(th3);
            this.downstream.onError(th3);
        }
    }

    public R poll() throws Exception {
        Iterator<? extends R> it2 = this.f6914it;
        if (it2 == null) {
            return null;
        }
        R next = it2.next();
        C7880Wja3o2vx62.Wja3o2vx62(next, "The iterator returned a null value");
        if (!it2.hasNext()) {
            this.f6914it = null;
        }
        return next;
    }

    public int requestFusion(int i) {
        if ((i & 2) == 0) {
            return 0;
        }
        this.outputFused = true;
        return 2;
    }
}
