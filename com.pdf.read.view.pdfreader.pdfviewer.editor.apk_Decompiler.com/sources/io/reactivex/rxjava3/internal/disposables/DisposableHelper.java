package io.reactivex.rxjava3.internal.disposables;

import io.reactivex.rxjava3.exceptions.ProtocolViolationException;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

public enum DisposableHelper implements C9997Wja3o2vx62 {
    DISPOSED;

    public static boolean replace(AtomicReference<C9997Wja3o2vx62> atomicReference, C9997Wja3o2vx62 wja3o2vx62) {
        while (true) {
            C9997Wja3o2vx62 wja3o2vx622 = atomicReference.get();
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
        C8252OooO0OO.OooOo00(new ProtocolViolationException("Disposable already set!"));
    }

    public static boolean set(AtomicReference<C9997Wja3o2vx62> atomicReference, C9997Wja3o2vx62 wja3o2vx62) {
        while (true) {
            C9997Wja3o2vx62 wja3o2vx622 = atomicReference.get();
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

    public static boolean setOnce(AtomicReference<C9997Wja3o2vx62> atomicReference, C9997Wja3o2vx62 wja3o2vx62) {
        Objects.requireNonNull(wja3o2vx62, "d is null");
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

    public static boolean trySet(AtomicReference<C9997Wja3o2vx62> atomicReference, C9997Wja3o2vx62 wja3o2vx62) {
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

    public static boolean validate(C9997Wja3o2vx62 wja3o2vx62, C9997Wja3o2vx62 wja3o2vx622) {
        if (wja3o2vx622 == null) {
            C8252OooO0OO.OooOo00(new NullPointerException("next is null"));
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

    public static boolean dispose(AtomicReference<C9997Wja3o2vx62> atomicReference) {
        C9997Wja3o2vx62 andSet;
        C9997Wja3o2vx62 wja3o2vx62 = atomicReference.get();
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

    public static boolean isDisposed(C9997Wja3o2vx62 wja3o2vx62) {
        return wja3o2vx62 == DISPOSED;
    }
}
