package io.reactivex.internal.disposables;

import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;

public final class SequentialDisposable extends AtomicReference<Wja3o2vx62> implements Wja3o2vx62 {
    private static final long serialVersionUID = -754898800686245608L;

    public SequentialDisposable() {
    }

    public void dispose() {
        DisposableHelper.dispose(this);
    }

    public boolean isDisposed() {
        return DisposableHelper.isDisposed((Wja3o2vx62) get());
    }

    public boolean replace(Wja3o2vx62 wja3o2vx62) {
        return DisposableHelper.replace(this, wja3o2vx62);
    }

    public boolean update(Wja3o2vx62 wja3o2vx62) {
        return DisposableHelper.set(this, wja3o2vx62);
    }

    public SequentialDisposable(Wja3o2vx62 wja3o2vx62) {
        lazySet(wja3o2vx62);
    }
}
