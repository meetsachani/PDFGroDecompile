package io.reactivex.internal.operators.single;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOO0.C7796OooOOOo;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OOo0.C7864HISPj7KHQ7;

final class SingleDoOnDispose$DoOnDisposeObserver<T> extends AtomicReference<C7864HISPj7KHQ7> implements C7796OooOOOo, Wja3o2vx62 {
    private static final long serialVersionUID = -8583764624474935784L;
    final C7796OooOOOo downstream;
    Wja3o2vx62 upstream;

    public SingleDoOnDispose$DoOnDisposeObserver(C7796OooOOOo oooOOOo, C7864HISPj7KHQ7 hISPj7KHQ7) {
        this.downstream = oooOOOo;
        lazySet(hISPj7KHQ7);
    }

    public void dispose() {
        C7864HISPj7KHQ7 hISPj7KHQ7 = (C7864HISPj7KHQ7) getAndSet((Object) null);
        if (hISPj7KHQ7 != null) {
            try {
                hISPj7KHQ7.run();
            } catch (Throwable th) {
                DxDJysLV5r.OooOoo0(th);
                DxDJysLV5r.OooOOo(th);
            }
            this.upstream.dispose();
        }
    }

    public boolean isDisposed() {
        return this.upstream.isDisposed();
    }

    public void onError(Throwable th) {
        this.downstream.onError(th);
    }

    public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        if (DisposableHelper.validate(this.upstream, wja3o2vx62)) {
            this.upstream = wja3o2vx62;
            this.downstream.onSubscribe(this);
        }
    }

    public void onSuccess(T t) {
        this.downstream.onSuccess(t);
    }
}
