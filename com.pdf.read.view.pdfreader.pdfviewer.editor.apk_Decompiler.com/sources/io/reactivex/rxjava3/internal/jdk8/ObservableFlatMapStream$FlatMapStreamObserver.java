package io.reactivex.rxjava3.internal.jdk8;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Stream;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0o000O.C8081OooO0Oo;
import oOOO0O0O.oO0o0O00.SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class ObservableFlatMapStream$FlatMapStreamObserver<T, R> extends AtomicInteger implements C8081OooO0Oo, C9997Wja3o2vx62 {
    private static final long serialVersionUID = -5127032662980523968L;
    volatile boolean disposed;
    boolean done;
    final C8081OooO0Oo downstream;
    final SJowARcXwM mapper;
    C9997Wja3o2vx62 upstream;

    public ObservableFlatMapStream$FlatMapStreamObserver(C8081OooO0Oo oooO0Oo, SJowARcXwM sJowARcXwM) {
        this.downstream = oooO0Oo;
        this.mapper = sJowARcXwM;
    }

    public void dispose() {
        this.disposed = true;
        this.upstream.dispose();
    }

    public boolean isDisposed() {
        return this.disposed;
    }

    public void onComplete() {
        if (!this.done) {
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
        this.downstream.onError(th);
    }

    public void onNext(T t) {
        if (!this.done) {
            try {
                Object apply = this.mapper.apply(t);
                Objects.requireNonNull(apply, "The mapper returned a null Stream");
                Stream stream = (Stream) apply;
                try {
                    Iterator it2 = stream.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (!this.disposed) {
                                Object next = it2.next();
                                Objects.requireNonNull(next, "The Stream's Iterator.next returned a null value");
                                if (!this.disposed) {
                                    this.downstream.onNext(next);
                                    if (this.disposed) {
                                        this.done = true;
                                        break;
                                    }
                                } else {
                                    this.done = true;
                                    break;
                                }
                            } else {
                                this.done = true;
                                break;
                            }
                        }
                    }
                    stream.close();
                } catch (Throwable th) {
                    stream.close();
                    throw th;
                }
            } catch (Throwable th2) {
                C3607eyd3OXAZgV.Oooo0OO(th2);
                this.upstream.dispose();
                onError(th2);
            }
        }
    }

    public void onSubscribe(C9997Wja3o2vx62 wja3o2vx62) {
        if (DisposableHelper.validate(this.upstream, wja3o2vx62)) {
            this.upstream = wja3o2vx62;
            this.downstream.onSubscribe(this);
        }
    }
}
