package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.util.HISPj7KHQ7;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0o000O.C8081OooO0Oo;
import oOOO0O0O.oO0o0O00.OooO00o;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class ObservableBuffer$BufferSkipObserver<T, U extends Collection<? super T>> extends AtomicBoolean implements C8081OooO0Oo, C9997Wja3o2vx62 {
    private static final long serialVersionUID = -8223395059921494546L;
    final OooO00o bufferSupplier;
    final ArrayDeque<U> buffers = new ArrayDeque<>();
    final int count;
    final C8081OooO0Oo downstream;
    long index;
    final int skip;
    C9997Wja3o2vx62 upstream;

    public ObservableBuffer$BufferSkipObserver(C8081OooO0Oo oooO0Oo, int i, int i2, OooO00o oooO00o) {
        this.downstream = oooO0Oo;
        this.count = i;
        this.skip = i2;
        this.bufferSupplier = oooO00o;
    }

    public void dispose() {
        this.upstream.dispose();
    }

    public boolean isDisposed() {
        return this.upstream.isDisposed();
    }

    public void onComplete() {
        while (!this.buffers.isEmpty()) {
            this.downstream.onNext(this.buffers.poll());
        }
        this.downstream.onComplete();
    }

    public void onError(Throwable th) {
        this.buffers.clear();
        this.downstream.onError(th);
    }

    public void onNext(T t) {
        long j = this.index;
        this.index = 1 + j;
        if (j % ((long) this.skip) == 0) {
            try {
                Object obj = this.bufferSupplier.get();
                if (obj != null) {
                    Throwable th = HISPj7KHQ7.HISPj7KHQ7;
                    this.buffers.offer((Collection) obj);
                } else {
                    throw HISPj7KHQ7.Wja3o2vx62("The bufferSupplier returned a null Collection.");
                }
            } catch (Throwable th2) {
                C3607eyd3OXAZgV.Oooo0OO(th2);
                this.buffers.clear();
                this.upstream.dispose();
                this.downstream.onError(th2);
                return;
            }
        }
        Iterator<U> it2 = this.buffers.iterator();
        while (it2.hasNext()) {
            Collection collection = (Collection) it2.next();
            collection.add(t);
            if (this.count <= collection.size()) {
                it2.remove();
                this.downstream.onNext(collection);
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
