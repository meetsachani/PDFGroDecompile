package oOOO0O0O.oO0oooOO;

import com.ironsource.e4;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.o0oO0Ooo.C4818Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO0oooOO.R7N8DF4OVS  reason: case insensitive filesystem */
public class C8804R7N8DF4OVS extends Oooo0 {
    @NotNull
    public static final C8808eyd3OXAZgV Companion = new Object();
    /* access modifiers changed from: private */
    public static final long IDLE_TIMEOUT_MILLIS;
    /* access modifiers changed from: private */
    public static final long IDLE_TIMEOUT_NANOS;
    private static final int TIMEOUT_WRITE_SIZE = 65536;
    /* access modifiers changed from: private */
    @NotNull
    public static final Condition condition;
    /* access modifiers changed from: private */
    @Nullable
    public static C8804R7N8DF4OVS head;
    /* access modifiers changed from: private */
    @NotNull
    public static final ReentrantLock lock;
    /* access modifiers changed from: private */
    public boolean inQueue;
    /* access modifiers changed from: private */
    @Nullable
    public C8804R7N8DF4OVS next;
    /* access modifiers changed from: private */
    public long timeoutAt;

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.oO0oooOO.eyd3OXAZgV, java.lang.Object] */
    static {
        ReentrantLock reentrantLock = new ReentrantLock();
        lock = reentrantLock;
        Condition newCondition = reentrantLock.newCondition();
        C8255OooO0o0.OooOO0o(newCondition, "lock.newCondition()");
        condition = newCondition;
        long millis = TimeUnit.SECONDS.toMillis(60);
        IDLE_TIMEOUT_MILLIS = millis;
        IDLE_TIMEOUT_NANOS = TimeUnit.MILLISECONDS.toNanos(millis);
    }

    public static final long access$remainingNanos(C8804R7N8DF4OVS r7n8df4ovs, long j) {
        return r7n8df4ovs.timeoutAt - j;
    }

    @NotNull
    public final IOException access$newTimeoutException(@Nullable IOException iOException) {
        return newTimeoutException(iOException);
    }

    /* JADX WARNING: type inference failed for: r5v4, types: [java.lang.Object, oOOO0O0O.oO0oooOO.R7N8DF4OVS] */
    public final void enter() {
        long timeoutNanos = timeoutNanos();
        boolean hasDeadline = hasDeadline();
        int i = (timeoutNanos > 0 ? 1 : (timeoutNanos == 0 ? 0 : -1));
        if (i != 0 || hasDeadline) {
            C8808eyd3OXAZgV eyd3oxazgv = Companion;
            eyd3oxazgv.getClass();
            eyd3oxazgv.getClass();
            ReentrantLock access$getLock$cp = lock;
            access$getLock$cp.lock();
            try {
                if (!this.inQueue) {
                    this.inQueue = true;
                    if (head == null) {
                        head = new Object();
                        C4818Wja3o2vx62 wja3o2vx62 = new C4818Wja3o2vx62("Okio Watchdog");
                        wja3o2vx62.setDaemon(true);
                        wja3o2vx62.start();
                    }
                    long nanoTime = System.nanoTime();
                    if (i != 0 && hasDeadline) {
                        this.timeoutAt = Math.min(timeoutNanos, deadlineNanoTime() - nanoTime) + nanoTime;
                    } else if (i != 0) {
                        this.timeoutAt = timeoutNanos + nanoTime;
                    } else if (hasDeadline) {
                        this.timeoutAt = deadlineNanoTime();
                    } else {
                        throw new AssertionError();
                    }
                    long access$remainingNanos = access$remainingNanos(this, nanoTime);
                    C8804R7N8DF4OVS access$getHead$cp = head;
                    C8255OooO0o0.OooOO0(access$getHead$cp);
                    while (true) {
                        if (access$getHead$cp.next == null) {
                            break;
                        }
                        C8804R7N8DF4OVS access$getNext$p = access$getHead$cp.next;
                        C8255OooO0o0.OooOO0(access$getNext$p);
                        if (access$remainingNanos < access$remainingNanos(access$getNext$p, nanoTime)) {
                            break;
                        }
                        access$getHead$cp = access$getHead$cp.next;
                        C8255OooO0o0.OooOO0(access$getHead$cp);
                    }
                    this.next = access$getHead$cp.next;
                    access$getHead$cp.next = this;
                    if (access$getHead$cp == head) {
                        Companion.getClass();
                        condition.signal();
                    }
                    Unit unit = Unit.INSTANCE;
                    access$getLock$cp.unlock();
                    return;
                }
                throw new IllegalStateException("Unbalanced enter/exit".toString());
            } catch (Throwable th) {
                access$getLock$cp.unlock();
                throw th;
            }
        }
    }

    public final boolean exit() {
        C8808eyd3OXAZgV eyd3oxazgv = Companion;
        eyd3oxazgv.getClass();
        eyd3oxazgv.getClass();
        ReentrantLock access$getLock$cp = lock;
        access$getLock$cp.lock();
        try {
            if (!this.inQueue) {
                return false;
            }
            this.inQueue = false;
            for (C8804R7N8DF4OVS access$getHead$cp = head; access$getHead$cp != null; access$getHead$cp = access$getHead$cp.next) {
                if (access$getHead$cp.next == this) {
                    access$getHead$cp.next = this.next;
                    this.next = null;
                    access$getLock$cp.unlock();
                    return false;
                }
            }
            access$getLock$cp.unlock();
            return true;
        } finally {
            access$getLock$cp.unlock();
        }
    }

    @NotNull
    public IOException newTimeoutException(@Nullable IOException iOException) {
        InterruptedIOException interruptedIOException = new InterruptedIOException(e4.f);
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    @NotNull
    public final C8797OooOooO sink(@NotNull C8797OooOooO oooOooO) {
        C8255OooO0o0.OooOOO0(oooOooO, "sink");
        return new C8766DxDJysLV5r(this, oooOooO);
    }

    @NotNull
    public final Oooo000 source(@NotNull Oooo000 oooo000) {
        C8255OooO0o0.OooOOO0(oooo000, "source");
        return new C8765BsUTWEAMAI(this, oooo000);
    }

    public void timedOut() {
    }

    public final <T> T withTimeout(@NotNull Function0<? extends T> function0) {
        C8255OooO0o0.OooOOO0(function0, "block");
        enter();
        try {
            T invoke = function0.invoke();
            if (!exit()) {
                return invoke;
            }
            throw access$newTimeoutException((IOException) null);
        } catch (IOException e) {
            e = e;
            if (exit()) {
                e = access$newTimeoutException(e);
            }
            throw e;
        } finally {
            exit();
        }
    }
}
