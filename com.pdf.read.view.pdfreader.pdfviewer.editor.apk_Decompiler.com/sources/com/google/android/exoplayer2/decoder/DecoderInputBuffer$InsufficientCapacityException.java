package com.google.android.exoplayer2.decoder;

import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;

public final class DecoderInputBuffer$InsufficientCapacityException extends IllegalStateException {
    public final int currentCapacity;
    public final int requiredCapacity;

    public DecoderInputBuffer$InsufficientCapacityException(int i, int i2) {
        super(C5436HISPj7KHQ7.BsUTWEAMAI(i, i2, "Buffer too small (", " < ", ")"));
        this.currentCapacity = i;
        this.requiredCapacity = i2;
    }
}
