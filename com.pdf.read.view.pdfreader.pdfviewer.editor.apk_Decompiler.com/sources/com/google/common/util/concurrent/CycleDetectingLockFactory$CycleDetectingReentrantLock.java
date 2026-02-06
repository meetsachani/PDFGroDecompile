package com.google.common.util.concurrent;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import oOOO0O0O.o0Ooooo0.C5527OooOO0o;
import oOOO0O0O.o0Ooooo0.OooOO0O;
import oOOO0O0O.o0Ooooo0.OooOOO;
import oOOO0O0O.o0Ooooo0.OooOOO0;

final class CycleDetectingLockFactory$CycleDetectingReentrantLock extends ReentrantLock implements C5527OooOO0o {
    private final OooOOO0 lockGraphNode;
    final /* synthetic */ OooOOO this$0;

    public /* synthetic */ CycleDetectingLockFactory$CycleDetectingReentrantLock(OooOOO oooOOO, OooOOO0 oooOOO0, boolean z, OooOO0O oooOO0O) {
        this(oooOOO, oooOOO0, z);
    }

    public OooOOO0 getLockGraphNode() {
        return null;
    }

    public boolean isAcquiredByCurrentThread() {
        return isHeldByCurrentThread();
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
            OooOOO.Wja3o2vx62(this);
        }
    }

    private CycleDetectingLockFactory$CycleDetectingReentrantLock(OooOOO oooOOO, OooOOO0 oooOOO0, boolean z) {
        super(z);
        throw null;
    }

    public boolean tryLock(long j, TimeUnit timeUnit) throws InterruptedException {
        int i = OooOOO.HISPj7KHQ7;
        throw null;
    }
}
