package com.ping.comed.cache;

import java.util.concurrent.atomic.AtomicLong;
import oOOO0O0O.oO00OOOo.C7308OooOoO0;

final class LongAddables$PureJavaLongAddable extends AtomicLong implements C7308OooOoO0 {
    private LongAddables$PureJavaLongAddable() {
    }

    public void add(long j) {
        getAndAdd(j);
    }

    public void increment() {
        getAndIncrement();
    }

    public long sum() {
        return get();
    }

    public /* synthetic */ LongAddables$PureJavaLongAddable(cWbN6pumKk cwbn6pumkk) {
        this();
    }
}
