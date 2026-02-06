package oOOO0O0O.oO0OOO0;

import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;

/* renamed from: oOOO0O0O.oO0OOO0.OooOOO  reason: case insensitive filesystem */
public abstract class C7793OooOOO {
    public static final long o0000OO = TimeUnit.MINUTES.toNanos(Long.getLong("rx2.scheduler.drift-tolerance", 15).longValue());
    public static final boolean o0000OO0 = Boolean.getBoolean("rx2.scheduler.use-nanotime");

    public static long HISPj7KHQ7(TimeUnit timeUnit) {
        return !o0000OO0 ? timeUnit.convert(System.currentTimeMillis(), TimeUnit.MILLISECONDS) : timeUnit.convert(System.nanoTime(), TimeUnit.NANOSECONDS);
    }

    public Wja3o2vx62 BsUTWEAMAI(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        Runnable runnable2 = runnable;
        long j3 = j;
        TimeUnit timeUnit2 = timeUnit;
        C7794OooOOO0 Wja3o2vx62 = Wja3o2vx62();
        C7880Wja3o2vx62.Wja3o2vx62(runnable2, "run is null");
        C7791OooOO0O oooOO0O = new C7791OooOO0O(runnable2, Wja3o2vx62);
        SequentialDisposable sequentialDisposable = new SequentialDisposable();
        SequentialDisposable sequentialDisposable2 = new SequentialDisposable(sequentialDisposable);
        long nanos = timeUnit2.toNanos(j2);
        long HISPj7KHQ7 = HISPj7KHQ7(TimeUnit.NANOSECONDS);
        SequentialDisposable sequentialDisposable3 = sequentialDisposable2;
        C7791OooOO0O oooOO0O2 = oooOO0O;
        C7792OooOO0o oooOO0o = r4;
        C7792OooOO0o oooOO0o2 = new C7792OooOO0o(Wja3o2vx62, timeUnit2.toNanos(j3) + HISPj7KHQ7, oooOO0O, HISPj7KHQ7, sequentialDisposable2, nanos);
        Wja3o2vx62 Wja3o2vx622 = Wja3o2vx62.Wja3o2vx62(oooOO0o, j3, timeUnit2);
        EmptyDisposable emptyDisposable = EmptyDisposable.INSTANCE;
        if (Wja3o2vx622 != emptyDisposable) {
            sequentialDisposable.replace(Wja3o2vx622);
            Wja3o2vx622 = sequentialDisposable3;
        }
        return Wja3o2vx622 == emptyDisposable ? Wja3o2vx622 : oooOO0O2;
    }

    public Wja3o2vx62 DxDJysLV5r(Runnable runnable, long j, TimeUnit timeUnit) {
        C7794OooOOO0 Wja3o2vx62 = Wja3o2vx62();
        C7880Wja3o2vx62.Wja3o2vx62(runnable, "run is null");
        C7790OooOO0 oooOO0 = new C7790OooOO0(runnable, Wja3o2vx62);
        Wja3o2vx62.Wja3o2vx62(oooOO0, j, timeUnit);
        return oooOO0;
    }

    public abstract C7794OooOOO0 Wja3o2vx62();

    public Wja3o2vx62 eyd3OXAZgV(Runnable runnable) {
        return DxDJysLV5r(runnable, 0, TimeUnit.NANOSECONDS);
    }
}
