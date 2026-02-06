package com.google.common.cache;

import java.util.concurrent.atomic.AtomicLong;
import oOOO0O0O.o0Ooo0oo.C5424OooOoO;

final class LongAddables$PureJavaLongAddable extends AtomicLong implements C5424OooOoO {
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
