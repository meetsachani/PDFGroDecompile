package com.google.common.hash;

import java.util.concurrent.atomic.AtomicLong;
import oOOO0O0O.o0Oooo0o.C5451OooO0OO;

final class LongAddables$PureJavaLongAddable extends AtomicLong implements C5451OooO0OO {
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

    public /* synthetic */ LongAddables$PureJavaLongAddable(DxDJysLV5r dxDJysLV5r) {
        this();
    }
}
