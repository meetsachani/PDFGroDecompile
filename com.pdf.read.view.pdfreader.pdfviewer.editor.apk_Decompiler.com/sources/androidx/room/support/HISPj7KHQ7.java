package androidx.room.support;

import android.os.SystemClock;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineStart;
import oOOO0O0O.o00OOO.eyd3OXAZgV;
import oOOO0O0O.o00OoOo.C2517HISPj7KHQ7;
import oOOO0O0O.o00OoOo.C2525SJowARcXwM;
import oOOO0O0O.o00Ooo0o.C2628Wja3o2vx62;
import oOOO0O0O.o00Ooo0o.C2629cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoO0.C8395OoooOoO;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class HISPj7KHQ7 {
    private C8395OoooOoO autoCloseJob;
    /* access modifiers changed from: private */
    public final long autoCloseTimeoutInMs;
    private C8365OooOo0 coroutineScope;
    private C2628Wja3o2vx62 delegateDatabase;
    private C2629cWbN6pumKk delegateOpenHelper;
    private AtomicLong lastDecrementRefCountTimeStamp;
    private final Object lock = new Object();
    private boolean manuallyClosed;
    private Function0<Unit> onAutoCloseCallback;
    private final AtomicInteger referenceCount;
    private final C2517HISPj7KHQ7 watch;

    public HISPj7KHQ7(long j, TimeUnit timeUnit) {
        eyd3OXAZgV eyd3oxazgv = new eyd3OXAZgV(5);
        C8255OooO0o0.OooOOO0(timeUnit, "timeUnit");
        this.watch = eyd3oxazgv;
        this.autoCloseTimeoutInMs = timeUnit.toMillis(j);
        this.referenceCount = new AtomicInteger(0);
        this.lastDecrementRefCountTimeStamp = new AtomicLong(SystemClock.uptimeMillis());
    }

    public static final void HISPj7KHQ7(HISPj7KHQ7 hISPj7KHQ7) {
        synchronized (hISPj7KHQ7.lock) {
            try {
                ((eyd3OXAZgV) hISPj7KHQ7.watch).getClass();
                if (SystemClock.uptimeMillis() - hISPj7KHQ7.lastDecrementRefCountTimeStamp.get() >= hISPj7KHQ7.autoCloseTimeoutInMs) {
                    if (hISPj7KHQ7.referenceCount.get() == 0) {
                        Function0<Unit> function0 = hISPj7KHQ7.onAutoCloseCallback;
                        if (function0 != null) {
                            function0.invoke();
                            C2628Wja3o2vx62 wja3o2vx62 = hISPj7KHQ7.delegateDatabase;
                            if (wja3o2vx62 != null && wja3o2vx62.isOpen()) {
                                wja3o2vx62.close();
                            }
                            hISPj7KHQ7.delegateDatabase = null;
                            Unit unit = Unit.INSTANCE;
                            return;
                        }
                        throw new IllegalStateException("onAutoCloseCallback is null but it should  have been set before use. Please file a bug against Room at: https://issuetracker.google.com/issues/new?component=413107&template=1096568".toString());
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Object BsUTWEAMAI(Function1 function1) {
        C8255OooO0o0.OooOOO0(function1, "block");
        try {
            return function1.invoke(cWbN6pumKk());
        } finally {
            DxDJysLV5r();
        }
    }

    public final void DxDJysLV5r() {
        int decrementAndGet = this.referenceCount.decrementAndGet();
        if (decrementAndGet >= 0) {
            AtomicLong atomicLong = this.lastDecrementRefCountTimeStamp;
            ((eyd3OXAZgV) this.watch).getClass();
            atomicLong.set(SystemClock.uptimeMillis());
            if (decrementAndGet == 0) {
                C8365OooOo0 oooOo0 = this.coroutineScope;
                if (oooOo0 != null) {
                    this.autoCloseJob = kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(oooOo0, (C9869SJowARcXwM) null, (CoroutineStart) null, new AutoCloser$decrementCountAndScheduleClose$2(this, (C9872eyd3OXAZgV<? super AutoCloser$decrementCountAndScheduleClose$2>) null), 3);
                } else {
                    C8255OooO0o0.Ooooo00("coroutineScope");
                    throw null;
                }
            }
        } else {
            throw new IllegalStateException("Unbalanced reference count.".toString());
        }
    }

    public final void OooO00o(Function0 function0) {
        this.onAutoCloseCallback = function0;
    }

    public final void OyIbF7L6XB(C2629cWbN6pumKk cwbn6pumkk) {
        C8255OooO0o0.OooOOO0(cwbn6pumkk, "delegateOpenHelper");
        if (!(cwbn6pumkk instanceof C2525SJowARcXwM)) {
            this.delegateOpenHelper = cwbn6pumkk;
            return;
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    public final C2628Wja3o2vx62 R7N8DF4OVS() {
        return this.delegateDatabase;
    }

    public final void SJowARcXwM(C8365OooOo0 oooOo0) {
        C8255OooO0o0.OooOOO0(oooOo0, "coroutineScope");
        this.coroutineScope = oooOo0;
    }

    public final C2628Wja3o2vx62 cWbN6pumKk() {
        C8395OoooOoO ooooOoO = this.autoCloseJob;
        if (ooooOoO != null) {
            ooooOoO.Wja3o2vx62((CancellationException) null);
        }
        this.autoCloseJob = null;
        this.referenceCount.incrementAndGet();
        if (!this.manuallyClosed) {
            synchronized (this.lock) {
                C2628Wja3o2vx62 wja3o2vx62 = this.delegateDatabase;
                if (wja3o2vx62 != null && wja3o2vx62.isOpen()) {
                    return wja3o2vx62;
                }
                C2629cWbN6pumKk cwbn6pumkk = this.delegateOpenHelper;
                if (cwbn6pumkk != null) {
                    C2628Wja3o2vx62 writableDatabase = cwbn6pumkk.getWritableDatabase();
                    this.delegateDatabase = writableDatabase;
                    return writableDatabase;
                }
                C8255OooO0o0.Ooooo00("delegateOpenHelper");
                throw null;
            }
        }
        throw new IllegalStateException("Attempting to open already closed database.".toString());
    }

    public final void eyd3OXAZgV() {
        synchronized (this.lock) {
            try {
                this.manuallyClosed = true;
                C8395OoooOoO ooooOoO = this.autoCloseJob;
                if (ooooOoO != null) {
                    ooooOoO.Wja3o2vx62((CancellationException) null);
                }
                this.autoCloseJob = null;
                C2628Wja3o2vx62 wja3o2vx62 = this.delegateDatabase;
                if (wja3o2vx62 != null) {
                    wja3o2vx62.close();
                }
                this.delegateDatabase = null;
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
