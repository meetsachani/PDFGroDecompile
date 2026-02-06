package com.google.common.util.concurrent;

import com.google.j2objc.annotations.Weak;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import oOOO0O0O.o0Ooooo0.OooOOO;

class CycleDetectingLockFactory$CycleDetectingReentrantWriteLock extends ReentrantReadWriteLock.WriteLock {
    @Weak
    final CycleDetectingLockFactory$CycleDetectingReentrantReadWriteLock readWriteLock;
    final /* synthetic */ OooOOO this$0;

    public CycleDetectingLockFactory$CycleDetectingReentrantWriteLock(OooOOO oooOOO, CycleDetectingLockFactory$CycleDetectingReentrantReadWriteLock cycleDetectingLockFactory$CycleDetectingReentrantReadWriteLock) {
        super(cycleDetectingLockFactory$CycleDetectingReentrantReadWriteLock);
        this.readWriteLock = cycleDetectingLockFactory$CycleDetectingReentrantReadWriteLock;
    }

    public void lock() {
        int i = OooOOO.HISPj7KHQ7;
        throw null;
    }

    public void lockInterruptibly() throws InterruptedException {
        int i = OooOOO.HISPj7KHQ7;
        throw null;
    }

    public boolean tryLock() {
        int i = OooOOO.HISPj7KHQ7;
        throw null;
    }

    public void unlock() {
        try {
            super.unlock();
        } finally {
            OooOOO.Wja3o2vx62(this.readWriteLock);
        }
    }

    public boolean tryLock(long j, TimeUnit timeUnit) throws InterruptedException {
        int i = OooOOO.HISPj7KHQ7;
        throw null;
    }
}
