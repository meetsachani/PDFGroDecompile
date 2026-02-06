package oOOO0O0O.oO0o0O0o;

import io.reactivex.rxjava3.internal.observers.InnerQueuedObserver;

/* renamed from: oOOO0O0O.oO0o0O0o.HISPj7KHQ7  reason: case insensitive filesystem */
public interface C8098HISPj7KHQ7 {
    void drain();

    void innerComplete(InnerQueuedObserver innerQueuedObserver);

    void innerError(InnerQueuedObserver innerQueuedObserver, Throwable th);

    void innerNext(InnerQueuedObserver innerQueuedObserver, Object obj);
}
