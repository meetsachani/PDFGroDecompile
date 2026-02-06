package com.ping.comed.base;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.io.Serializable;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO00OOO.OooOOOO;

class Suppliers$ExpiringMemoizingSupplier<T> implements OooOOOO, Serializable {
    private static final long serialVersionUID = 0;
    final OooOOOO delegate;
    final long durationNanos;
    volatile transient long expirationNanos;
    volatile transient T value;

    public Suppliers$ExpiringMemoizingSupplier(OooOOOO oooOOOO, long j, TimeUnit timeUnit) {
        oooOOOO.getClass();
        this.delegate = oooOOOO;
        this.durationNanos = timeUnit.toNanos(j);
        C6887OooO0oo.OooO(j > 0);
    }

    public T get() {
        long j = this.expirationNanos;
        long nanoTime = System.nanoTime();
        if (j == 0 || nanoTime - j >= 0) {
            synchronized (this) {
                try {
                    if (j == this.expirationNanos) {
                        T t = this.delegate.get();
                        this.value = t;
                        long j2 = nanoTime + this.durationNanos;
                        if (j2 == 0) {
                            j2 = 1;
                        }
                        this.expirationNanos = j2;
                        return t;
                    }
                } catch (Throwable th) {
                    while (true) {
                        throw th;
                    }
                }
            }
        }
        return this.value;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Suppliers.memoizeWithExpiration(");
        sb.append(this.delegate);
        sb.append(", ");
        return C2371HISPj7KHQ7.OooO0o(sb, this.durationNanos, ", NANOS)");
    }
}
