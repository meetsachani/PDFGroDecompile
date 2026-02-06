package io.reactivex.internal.disposables;

import java.util.concurrent.atomic.AtomicReferenceArray;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;

public final class ArrayCompositeDisposable extends AtomicReferenceArray<Wja3o2vx62> implements Wja3o2vx62 {
    private static final long serialVersionUID = 2746389416410565408L;

    public ArrayCompositeDisposable(int i) {
        super(i);
    }

    public void dispose() {
        Wja3o2vx62 wja3o2vx62;
        if (get(0) != DisposableHelper.DISPOSED) {
            int length = length();
            for (int i = 0; i < length; i++) {
                Wja3o2vx62 wja3o2vx622 = (Wja3o2vx62) get(i);
                DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
                if (!(wja3o2vx622 == disposableHelper || (wja3o2vx62 = (Wja3o2vx62) getAndSet(i, disposableHelper)) == disposableHelper || wja3o2vx62 == null)) {
                    wja3o2vx62.dispose();
                }
            }
        }
    }

    public boolean isDisposed() {
        return get(0) == DisposableHelper.DISPOSED;
    }

    public Wja3o2vx62 replaceResource(int i, Wja3o2vx62 wja3o2vx62) {
        Wja3o2vx62 wja3o2vx622;
        do {
            wja3o2vx622 = (Wja3o2vx62) get(i);
            if (wja3o2vx622 == DisposableHelper.DISPOSED) {
                wja3o2vx62.dispose();
                return null;
            }
        } while (!compareAndSet(i, wja3o2vx622, wja3o2vx62));
        return wja3o2vx622;
    }

    public boolean setResource(int i, Wja3o2vx62 wja3o2vx62) {
        Wja3o2vx62 wja3o2vx622;
        do {
            wja3o2vx622 = (Wja3o2vx62) get(i);
            if (wja3o2vx622 == DisposableHelper.DISPOSED) {
                wja3o2vx62.dispose();
                return false;
            }
        } while (!compareAndSet(i, wja3o2vx622, wja3o2vx62));
        if (wja3o2vx622 == null) {
            return true;
        }
        wja3o2vx622.dispose();
        return true;
    }
}
