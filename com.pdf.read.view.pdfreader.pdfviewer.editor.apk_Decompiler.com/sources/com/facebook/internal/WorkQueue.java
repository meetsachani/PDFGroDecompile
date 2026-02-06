package com.facebook.internal;

import com.facebook.FacebookException;
import com.facebook.FacebookSdk;
import com.facebook.HISPj7KHQ7;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class WorkQueue {
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    public static final int DEFAULT_MAX_CONCURRENT = 8;
    @NotNull
    private final Executor executor;
    private final int maxConcurrent;
    /* access modifiers changed from: private */
    @Nullable
    public C3573OooOo0O pendingJobs;
    private int runningCount;
    @Nullable
    private C3573OooOo0O runningJobs;
    /* access modifiers changed from: private */
    @NotNull
    public final ReentrantLock workLock;

    public static final class Companion {
        public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
        }

        public static final void access$assert(Companion companion, boolean z) {
            companion.getClass();
            if (!z) {
                throw new FacebookException("Validation failed");
            }
        }
    }

    public interface WorkItem {
        boolean cancel();

        boolean isRunning();

        void moveToFront();
    }

    public WorkQueue() {
        this(0, (Executor) null, 3, (C8263OyIbF7L6XB) null);
    }

    public static /* synthetic */ WorkItem addActiveWorkItem$default(WorkQueue workQueue, Runnable runnable, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        return workQueue.addActiveWorkItem(runnable, z);
    }

    public final void HISPj7KHQ7(C3573OooOo0O oooOo0O) {
        C3573OooOo0O oooOo0O2;
        this.workLock.lock();
        if (oooOo0O != null) {
            this.runningJobs = oooOo0O.DxDJysLV5r(this.runningJobs);
            this.runningCount--;
        }
        if (this.runningCount < this.maxConcurrent) {
            oooOo0O2 = this.pendingJobs;
            if (oooOo0O2 != null) {
                this.pendingJobs = oooOo0O2.DxDJysLV5r(oooOo0O2);
                this.runningJobs = oooOo0O2.HISPj7KHQ7(this.runningJobs, false);
                this.runningCount++;
                oooOo0O2.BsUTWEAMAI();
            }
        } else {
            oooOo0O2 = null;
        }
        this.workLock.unlock();
        if (oooOo0O2 != null) {
            this.executor.execute(new HISPj7KHQ7(8, oooOo0O2, this));
        }
    }

    @NotNull
    public final WorkItem addActiveWorkItem(@NotNull Runnable runnable) {
        C8255OooO0o0.OooOOO0(runnable, "callback");
        return addActiveWorkItem$default(this, runnable, false, 2, (Object) null);
    }

    public final void validate() {
        ReentrantLock reentrantLock = this.workLock;
        reentrantLock.lock();
        try {
            C3573OooOo0O oooOo0O = this.runningJobs;
            boolean z = false;
            int i = 0;
            if (oooOo0O != null) {
                while (oooOo0O != null) {
                    oooOo0O.R7N8DF4OVS();
                    i++;
                    oooOo0O = oooOo0O.eyd3OXAZgV();
                    if (oooOo0O == this.runningJobs) {
                    }
                }
                throw new IllegalStateException("Required value was null.".toString());
            }
            Companion companion = Companion;
            if (this.runningCount == i) {
                z = true;
            }
            Companion.access$assert(companion, z);
            Unit unit = Unit.INSTANCE;
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public WorkQueue(int i) {
        this(i, (Executor) null, 2, (C8263OyIbF7L6XB) null);
    }

    /* JADX INFO: finally extract failed */
    @NotNull
    public final WorkItem addActiveWorkItem(@NotNull Runnable runnable, boolean z) {
        C8255OooO0o0.OooOOO0(runnable, "callback");
        C3573OooOo0O oooOo0O = new C3573OooOo0O(this, runnable);
        ReentrantLock reentrantLock = this.workLock;
        reentrantLock.lock();
        try {
            this.pendingJobs = oooOo0O.HISPj7KHQ7(this.pendingJobs, z);
            Unit unit = Unit.INSTANCE;
            reentrantLock.unlock();
            HISPj7KHQ7((C3573OooOo0O) null);
            return oooOo0O;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public WorkQueue(int i, @NotNull Executor executor2) {
        C8255OooO0o0.OooOOO0(executor2, "executor");
        this.maxConcurrent = i;
        this.executor = executor2;
        this.workLock = new ReentrantLock();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ WorkQueue(int i, Executor executor2, int i2, C8263OyIbF7L6XB oyIbF7L6XB) {
        this((i2 & 1) != 0 ? 8 : i, (i2 & 2) != 0 ? FacebookSdk.getExecutor() : executor2);
    }
}
