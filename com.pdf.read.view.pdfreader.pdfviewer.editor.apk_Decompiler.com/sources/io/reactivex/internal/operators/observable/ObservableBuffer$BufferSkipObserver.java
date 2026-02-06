package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.oO0OOO0.C7781OooO;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;

final class ObservableBuffer$BufferSkipObserver<T, U extends Collection<? super T>> extends AtomicBoolean implements C7781OooO, Wja3o2vx62 {
    private static final long serialVersionUID = -8223395059921494546L;
    final Callable<U> bufferSupplier;
    final ArrayDeque<U> buffers = new ArrayDeque<>();
    final int count;
    final C7781OooO downstream;
    long index;
    final int skip;
    Wja3o2vx62 upstream;

    public ObservableBuffer$BufferSkipObserver(C7781OooO oooO, int i, int i2, Callable<U> callable) {
        this.downstream = oooO;
        this.count = i;
        this.skip = i2;
        this.bufferSupplier = callable;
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
                U call = this.bufferSupplier.call();
                C7880Wja3o2vx62.Wja3o2vx62(call, "The bufferSupplier returned a null collection. Null values are generally not allowed in 2.x operators and sources.");
                this.buffers.offer((Collection) call);
            } catch (Throwable th) {
                this.buffers.clear();
                this.upstream.dispose();
                this.downstream.onError(th);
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

    public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        if (DisposableHelper.validate(this.upstream, wja3o2vx62)) {
            this.upstream = wja3o2vx62;
            this.downstream.onSubscribe(this);
        }
    }
}
