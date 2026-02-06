package com.facebook.bolts;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class OyIbF7L6XB implements Continuation {
    public final /* synthetic */ TaskCompletionSource BsUTWEAMAI;
    public final /* synthetic */ ArrayList DxDJysLV5r;
    public final /* synthetic */ ReentrantLock HISPj7KHQ7;
    public final /* synthetic */ AtomicBoolean Wja3o2vx62;
    public final /* synthetic */ AtomicInteger eyd3OXAZgV;

    public OyIbF7L6XB(ReentrantLock reentrantLock, AtomicBoolean atomicBoolean, AtomicInteger atomicInteger, ArrayList arrayList, TaskCompletionSource taskCompletionSource) {
        this.HISPj7KHQ7 = reentrantLock;
        this.Wja3o2vx62 = atomicBoolean;
        this.eyd3OXAZgV = atomicInteger;
        this.DxDJysLV5r = arrayList;
        this.BsUTWEAMAI = taskCompletionSource;
    }

    public final Object then(Task task) {
        C8255OooO0o0.OooOOO0(task, "it");
        boolean isFaulted = task.isFaulted();
        ArrayList arrayList = this.DxDJysLV5r;
        if (isFaulted) {
            ReentrantLock reentrantLock = this.HISPj7KHQ7;
            reentrantLock.lock();
            try {
                arrayList.add(task.getError());
            } finally {
                reentrantLock.unlock();
            }
        }
        boolean isCancelled = task.isCancelled();
        AtomicBoolean atomicBoolean = this.Wja3o2vx62;
        if (isCancelled) {
            atomicBoolean.set(true);
        }
        if (this.eyd3OXAZgV.decrementAndGet() == 0) {
            int size = arrayList.size();
            TaskCompletionSource taskCompletionSource = this.BsUTWEAMAI;
            if (size != 0) {
                if (arrayList.size() == 1) {
                    taskCompletionSource.setError((Exception) arrayList.get(0));
                } else {
                    taskCompletionSource.setError(new AggregateException(String.format("There were %d exceptions.", Arrays.copyOf(new Object[]{Integer.valueOf(arrayList.size())}, 1)), arrayList));
                }
            } else if (atomicBoolean.get()) {
                taskCompletionSource.setCancelled();
            } else {
                taskCompletionSource.setResult(null);
            }
        }
        return null;
    }
}
