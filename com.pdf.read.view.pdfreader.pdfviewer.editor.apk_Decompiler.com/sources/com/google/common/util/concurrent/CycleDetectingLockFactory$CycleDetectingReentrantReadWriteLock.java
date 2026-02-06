package com.google.common.util.concurrent;

import java.util.concurrent.locks.ReentrantReadWriteLock;
import oOOO0O0O.o0Ooooo0.C5527OooOO0o;
import oOOO0O0O.o0Ooooo0.OooOO0O;
import oOOO0O0O.o0Ooooo0.OooOOO;
import oOOO0O0O.o0Ooooo0.OooOOO0;

final class CycleDetectingLockFactory$CycleDetectingReentrantReadWriteLock extends ReentrantReadWriteLock implements C5527OooOO0o {
    private final OooOOO0 lockGraphNode;
    private final CycleDetectingLockFactory$CycleDetectingReentrantReadLock readLock;
    private final CycleDetectingLockFactory$CycleDetectingReentrantWriteLock writeLock;

    public /* synthetic */ CycleDetectingLockFactory$CycleDetectingReentrantReadWriteLock(OooOOO oooOOO, OooOOO0 oooOOO0, boolean z, OooOO0O oooOO0O) {
        this(oooOOO, oooOOO0, z);
    }

    public OooOOO0 getLockGraphNode() {
        return null;
    }

    public boolean isAcquiredByCurrentThread() {
        return isWriteLockedByCurrentThread() || getReadHoldCount() > 0;
    }

    private CycleDetectingLockFactory$CycleDetectingReentrantReadWriteLock(OooOOO oooOOO, OooOOO0 oooOOO0, boolean z) {
        super(z);
        this.readLock = new CycleDetectingLockFactory$CycleDetectingReentrantReadLock(oooOOO, this);
        this.writeLock = new CycleDetectingLockFactory$CycleDetectingReentrantWriteLock(oooOOO, this);
        throw null;
    }

    public ReentrantReadWriteLock.ReadLock readLock() {
        return this.readLock;
    }

    public ReentrantReadWriteLock.WriteLock writeLock() {
        return this.writeLock;
    }
}
