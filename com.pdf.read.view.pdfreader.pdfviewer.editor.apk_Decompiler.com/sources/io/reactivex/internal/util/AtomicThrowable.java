package io.reactivex.internal.util;

import java.util.concurrent.atomic.AtomicReference;

public final class AtomicThrowable extends AtomicReference<Throwable> {
    private static final long serialVersionUID = 3949248817947090603L;

    public boolean addThrowable(Throwable th) {
        return HISPj7KHQ7.HISPj7KHQ7(this, th);
    }

    public boolean isTerminated() {
        return get() == HISPj7KHQ7.HISPj7KHQ7;
    }

    public Throwable terminate() {
        return HISPj7KHQ7.Wja3o2vx62(this);
    }
}
