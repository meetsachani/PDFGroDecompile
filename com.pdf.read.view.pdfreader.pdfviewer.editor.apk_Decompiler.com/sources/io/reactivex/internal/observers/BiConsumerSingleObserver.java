package io.reactivex.internal.observers;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOO0.C7796OooOOOo;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OOo0.C7868Wja3o2vx62;

public final class BiConsumerSingleObserver<T> extends AtomicReference<Wja3o2vx62> implements C7796OooOOOo, Wja3o2vx62 {
    private static final long serialVersionUID = 4943102778943297569L;
    final C7868Wja3o2vx62 onCallback;

    public BiConsumerSingleObserver(C7868Wja3o2vx62 wja3o2vx62) {
    }

    public void dispose() {
        DisposableHelper.dispose(this);
    }

    public boolean isDisposed() {
        return get() == DisposableHelper.DISPOSED;
    }

    public void onError(Throwable th) {
        try {
            lazySet(DisposableHelper.DISPOSED);
            throw null;
        } catch (Throwable th2) {
            DxDJysLV5r.OooOoo0(th2);
            DxDJysLV5r.OooOOo(new CompositeException(th, th2));
        }
    }

    public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        DisposableHelper.setOnce(this, wja3o2vx62);
    }

    public void onSuccess(T t) {
        try {
            lazySet(DisposableHelper.DISPOSED);
            throw null;
        } catch (Throwable th) {
            DxDJysLV5r.OooOoo0(th);
            DxDJysLV5r.OooOOo(th);
        }
    }
}
