package io.reactivex.internal.disposables;

import io.reactivex.exceptions.ProtocolViolationException;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;

public enum DisposableHelper implements Wja3o2vx62 {
    DISPOSED;

    public static boolean replace(AtomicReference<Wja3o2vx62> atomicReference, Wja3o2vx62 wja3o2vx62) {
        while (true) {
            Wja3o2vx62 wja3o2vx622 = atomicReference.get();
            if (wja3o2vx622 != DISPOSED) {
                while (true) {
                    if (atomicReference.compareAndSet(wja3o2vx622, wja3o2vx62)) {
                        return true;
                    }
                    if (atomicReference.get() != wja3o2vx622) {
                    }
                }
            } else if (wja3o2vx62 == null) {
                return false;
            } else {
                wja3o2vx62.dispose();
                return false;
            }
        }
    }

    public static void reportDisposableSet() {
        DxDJysLV5r.OooOOo(new ProtocolViolationException("Disposable already set!"));
    }

    public static boolean set(AtomicReference<Wja3o2vx62> atomicReference, Wja3o2vx62 wja3o2vx62) {
        while (true) {
            Wja3o2vx62 wja3o2vx622 = atomicReference.get();
            if (wja3o2vx622 != DISPOSED) {
                while (true) {
                    if (atomicReference.compareAndSet(wja3o2vx622, wja3o2vx62)) {
                        if (wja3o2vx622 == null) {
                            return true;
                        }
                        wja3o2vx622.dispose();
                        return true;
                    } else if (atomicReference.get() != wja3o2vx622) {
                    }
                }
            } else if (wja3o2vx62 == null) {
                return false;
            } else {
                wja3o2vx62.dispose();
                return false;
            }
        }
    }

    public static boolean setOnce(AtomicReference<Wja3o2vx62> atomicReference, Wja3o2vx62 wja3o2vx62) {
        C7880Wja3o2vx62.Wja3o2vx62(wja3o2vx62, "d is null");
        while (!atomicReference.compareAndSet((Object) null, wja3o2vx62)) {
            if (atomicReference.get() != null) {
                wja3o2vx62.dispose();
                if (atomicReference.get() == DISPOSED) {
                    return false;
                }
                reportDisposableSet();
                return false;
            }
        }
        return true;
    }

    public static boolean trySet(AtomicReference<Wja3o2vx62> atomicReference, Wja3o2vx62 wja3o2vx62) {
        while (!atomicReference.compareAndSet((Object) null, wja3o2vx62)) {
            if (atomicReference.get() != null) {
                if (atomicReference.get() != DISPOSED) {
                    return false;
                }
                wja3o2vx62.dispose();
                return false;
            }
        }
        return true;
    }

    public static boolean validate(Wja3o2vx62 wja3o2vx62, Wja3o2vx62 wja3o2vx622) {
        if (wja3o2vx622 == null) {
            DxDJysLV5r.OooOOo(new NullPointerException("next is null"));
            return false;
        } else if (wja3o2vx62 == null) {
            return true;
        } else {
            wja3o2vx622.dispose();
            reportDisposableSet();
            return false;
        }
    }

    public void dispose() {
    }

    public boolean isDisposed() {
        return true;
    }

    public static boolean dispose(AtomicReference<Wja3o2vx62> atomicReference) {
        Wja3o2vx62 andSet;
        Wja3o2vx62 wja3o2vx62 = atomicReference.get();
        DisposableHelper disposableHelper = DISPOSED;
        if (wja3o2vx62 == disposableHelper || (andSet = atomicReference.getAndSet(disposableHelper)) == disposableHelper) {
            return false;
        }
        if (andSet == null) {
            return true;
        }
        andSet.dispose();
        return true;
    }

    public static boolean isDisposed(Wja3o2vx62 wja3o2vx62) {
        return wja3o2vx62 == DISPOSED;
    }
}
