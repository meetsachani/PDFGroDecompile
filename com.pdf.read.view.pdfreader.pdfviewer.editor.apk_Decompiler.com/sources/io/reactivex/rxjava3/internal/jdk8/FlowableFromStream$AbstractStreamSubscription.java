package io.reactivex.rxjava3.internal.jdk8;

import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0o0O0O.C8097HISPj7KHQ7;
import oOOO0O0O.oO0o0o0.C8136DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;

abstract class FlowableFromStream$AbstractStreamSubscription<T> extends AtomicLong implements C8136DxDJysLV5r {
    private static final long serialVersionUID = -9082954702547571853L;
    volatile boolean cancelled;
    AutoCloseable closeable;
    Iterator<T> iterator;
    boolean once;

    public FlowableFromStream$AbstractStreamSubscription(Iterator<T> it2, AutoCloseable autoCloseable) {
        this.iterator = it2;
        this.closeable = autoCloseable;
    }

    public void cancel() {
        this.cancelled = true;
        request(1);
    }

    public void clear() {
        this.iterator = null;
        AutoCloseable autoCloseable = this.closeable;
        this.closeable = null;
        if (autoCloseable != null) {
            int i = C8097HISPj7KHQ7.o0000OO;
            try {
                autoCloseable.close();
            } catch (Throwable th) {
                C3607eyd3OXAZgV.Oooo0OO(th);
                C8252OooO0OO.OooOo00(th);
            }
        }
    }

    public boolean isEmpty() {
        Iterator<T> it2 = this.iterator;
        if (it2 == null) {
            return true;
        }
        if (!this.once || it2.hasNext()) {
            return false;
        }
        clear();
        return true;
    }

    public boolean offer(T t) {
        throw new UnsupportedOperationException();
    }

    public T poll() {
        Iterator<T> it2 = this.iterator;
        if (it2 == null) {
            return null;
        }
        if (!this.once) {
            this.once = true;
        } else if (!it2.hasNext()) {
            clear();
            return null;
        }
        T next = this.iterator.next();
        Objects.requireNonNull(next, "The Stream's Iterator.next() returned a null value");
        return next;
    }

    public void request(long j) {
        if (SubscriptionHelper.validate(j) && C3595DxDJysLV5r.OooO0OO(this, j) == 0) {
            run(j);
        }
    }

    public int requestFusion(int i) {
        if ((i & 1) == 0) {
            return 0;
        }
        lazySet(Long.MAX_VALUE);
        return 1;
    }

    public abstract void run(long j);

    public boolean offer(T t, T t2) {
        throw new UnsupportedOperationException();
    }
}
