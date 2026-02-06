package com.facebook.internal;

import com.facebook.internal.WorkQueue;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: com.facebook.internal.OooOo0O  reason: case insensitive filesystem */
public final class C3573OooOo0O implements WorkQueue.WorkItem {
    public final /* synthetic */ WorkQueue HISPj7KHQ7;
    @NotNull
    private final Runnable callback;
    private boolean isRunning;
    @Nullable
    private C3573OooOo0O next;
    @Nullable
    private C3573OooOo0O prev;

    public C3573OooOo0O(WorkQueue workQueue, Runnable runnable) {
        C8255OooO0o0.OooOOO0(runnable, "callback");
        this.HISPj7KHQ7 = workQueue;
        this.callback = runnable;
    }

    public final void BsUTWEAMAI() {
        this.isRunning = true;
    }

    public final C3573OooOo0O DxDJysLV5r(C3573OooOo0O oooOo0O) {
        WorkQueue.Companion companion = WorkQueue.Companion;
        boolean z = false;
        WorkQueue.Companion.access$assert(companion, this.next != null);
        if (this.prev != null) {
            z = true;
        }
        WorkQueue.Companion.access$assert(companion, z);
        if (oooOo0O == this && (oooOo0O = this.next) == this) {
            oooOo0O = null;
        }
        C3573OooOo0O oooOo0O2 = this.next;
        if (oooOo0O2 != null) {
            oooOo0O2.prev = this.prev;
        }
        C3573OooOo0O oooOo0O3 = this.prev;
        if (oooOo0O3 != null) {
            oooOo0O3.next = oooOo0O2;
        }
        this.prev = null;
        this.next = null;
        return oooOo0O;
    }

    public final C3573OooOo0O HISPj7KHQ7(C3573OooOo0O oooOo0O, boolean z) {
        WorkQueue.Companion companion = WorkQueue.Companion;
        boolean z2 = false;
        WorkQueue.Companion.access$assert(companion, this.next == null);
        if (this.prev == null) {
            z2 = true;
        }
        WorkQueue.Companion.access$assert(companion, z2);
        if (oooOo0O == null) {
            this.prev = this;
            this.next = this;
            oooOo0O = this;
        } else {
            this.next = oooOo0O;
            C3573OooOo0O oooOo0O2 = oooOo0O.prev;
            this.prev = oooOo0O2;
            if (oooOo0O2 != null) {
                oooOo0O2.next = this;
            }
            C3573OooOo0O oooOo0O3 = this.next;
            if (oooOo0O3 != null) {
                oooOo0O3.prev = oooOo0O2 != null ? oooOo0O2.next : null;
            }
        }
        return z ? this : oooOo0O;
    }

    public final void R7N8DF4OVS() {
        C3573OooOo0O oooOo0O;
        C3573OooOo0O oooOo0O2;
        WorkQueue.Companion companion = WorkQueue.Companion;
        C3573OooOo0O oooOo0O3 = this.prev;
        if (oooOo0O3 == null || (oooOo0O = oooOo0O3.next) == null) {
            oooOo0O = this;
        }
        boolean z = true;
        WorkQueue.Companion.access$assert(companion, oooOo0O == this);
        C3573OooOo0O oooOo0O4 = this.next;
        if (oooOo0O4 == null || (oooOo0O2 = oooOo0O4.prev) == null) {
            oooOo0O2 = this;
        }
        WorkQueue.Companion.access$assert(companion, oooOo0O2 == this);
        if (!this.isRunning) {
            z = false;
        }
        WorkQueue.Companion.access$assert(companion, z);
    }

    public final Runnable Wja3o2vx62() {
        return this.callback;
    }

    /* JADX INFO: finally extract failed */
    public final boolean cancel() {
        WorkQueue workQueue = this.HISPj7KHQ7;
        ReentrantLock access$getWorkLock$p = workQueue.workLock;
        access$getWorkLock$p.lock();
        try {
            if (!this.isRunning) {
                workQueue.pendingJobs = DxDJysLV5r(workQueue.pendingJobs);
                access$getWorkLock$p.unlock();
                return true;
            }
            Unit unit = Unit.INSTANCE;
            access$getWorkLock$p.unlock();
            return false;
        } catch (Throwable th) {
            access$getWorkLock$p.unlock();
            throw th;
        }
    }

    public final C3573OooOo0O eyd3OXAZgV() {
        return this.next;
    }

    public final boolean isRunning() {
        return this.isRunning;
    }

    public final void moveToFront() {
        WorkQueue workQueue = this.HISPj7KHQ7;
        ReentrantLock access$getWorkLock$p = workQueue.workLock;
        access$getWorkLock$p.lock();
        try {
            if (!this.isRunning) {
                workQueue.pendingJobs = DxDJysLV5r(workQueue.pendingJobs);
                workQueue.pendingJobs = HISPj7KHQ7(workQueue.pendingJobs, true);
            }
            Unit unit = Unit.INSTANCE;
            access$getWorkLock$p.unlock();
        } catch (Throwable th) {
            access$getWorkLock$p.unlock();
            throw th;
        }
    }
}
