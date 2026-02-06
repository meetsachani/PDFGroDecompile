package com.google.common.base;

import java.io.Serializable;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0Ooo0oO.C5382OooOo;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

class Suppliers$ExpiringMemoizingSupplier<T> implements C5382OooOo, Serializable {
    private static final long serialVersionUID = 0;
    final C5382OooOo delegate;
    final long durationNanos;
    volatile transient long expirationNanos;
    volatile transient T value;

    public Suppliers$ExpiringMemoizingSupplier(C5382OooOo oooOo, long j, TimeUnit timeUnit) {
        oooOo.getClass();
        this.delegate = oooOo;
        this.durationNanos = timeUnit.toNanos(j);
        C5505OooOOO0.Oooo(j > 0, "duration (%s %s) must be > 0", j, timeUnit);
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
