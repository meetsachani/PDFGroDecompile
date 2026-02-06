package io.reactivex.rxjava3.internal.operators.single;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0o000O.C8083OooO0oO;
import oOOO0O0O.oO0o0O00.C8092HISPj7KHQ7;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class SingleDoOnDispose$DoOnDisposeObserver<T> extends AtomicReference<C8092HISPj7KHQ7> implements C8083OooO0oO, C9997Wja3o2vx62 {
    private static final long serialVersionUID = -8583764624474935784L;
    final C8083OooO0oO downstream;
    C9997Wja3o2vx62 upstream;

    public SingleDoOnDispose$DoOnDisposeObserver(C8083OooO0oO oooO0oO, C8092HISPj7KHQ7 hISPj7KHQ7) {
        this.downstream = oooO0oO;
        lazySet(hISPj7KHQ7);
    }

    public void dispose() {
        if (((C8092HISPj7KHQ7) getAndSet((Object) null)) != null) {
            this.upstream.dispose();
        }
    }

    public boolean isDisposed() {
        return this.upstream.isDisposed();
    }

    public void onError(Throwable th) {
        this.downstream.onError(th);
    }

    public void onSubscribe(C9997Wja3o2vx62 wja3o2vx62) {
        if (DisposableHelper.validate(this.upstream, wja3o2vx62)) {
            this.upstream = wja3o2vx62;
            this.downstream.onSubscribe(this);
        }
    }

    public void onSuccess(T t) {
        this.downstream.onSuccess(t);
    }
}
