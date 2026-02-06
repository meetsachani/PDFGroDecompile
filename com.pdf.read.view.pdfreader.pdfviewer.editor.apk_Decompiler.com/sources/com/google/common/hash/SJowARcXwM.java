package com.google.common.hash;

import sun.misc.Unsafe;

public final class SJowARcXwM {
    private static final Unsafe UNSAFE;
    private static final long valueOffset;
    public volatile long HISPj7KHQ7;

    static {
        try {
            Unsafe access$000 = Striped64.getUnsafe();
            UNSAFE = access$000;
            valueOffset = access$000.objectFieldOffset(SJowARcXwM.class.getDeclaredField("HISPj7KHQ7"));
        } catch (Exception e) {
            throw new Error(e);
        }
    }

    public SJowARcXwM(long j) {
        this.HISPj7KHQ7 = j;
    }

    public final boolean HISPj7KHQ7(long j, long j2) {
        return UNSAFE.compareAndSwapLong(this, valueOffset, j, j2);
    }
}
