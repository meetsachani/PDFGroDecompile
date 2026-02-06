package oOOO0O0O.oO0Ooo0;

import io.reactivex.internal.schedulers.HISPj7KHQ7;
import io.reactivex.internal.schedulers.RxThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0OOO0.C7793OooOOO;
import oOOO0O0O.oO0OOO0.C7794OooOOO0;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;

/* renamed from: oOOO0O0O.oO0Ooo0.DxDJysLV5r  reason: case insensitive filesystem */
public final class C7988DxDJysLV5r extends C7793OooOOO {
    private static final String KEY_COMPUTATION_PRIORITY = "rx2.computation-priority";
    private static final String THREAD_NAME_PREFIX = "RxComputationThreadPool";
    public static final C8002Wja3o2vx62 o0000OOo;
    public static final int o0000Oo;
    public static final RxThreadFactory o0000Oo0;
    public static final C8004eyd3OXAZgV o0000OoO;
    public final AtomicReference o0000OOO;

    /* JADX WARNING: type inference failed for: r0v3, types: [io.reactivex.internal.schedulers.HISPj7KHQ7, oOOO0O0O.oO0Ooo0.eyd3OXAZgV] */
    static {
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        int intValue = Integer.getInteger("rx2.computation-threads", 0).intValue();
        if (intValue > 0 && intValue <= availableProcessors) {
            availableProcessors = intValue;
        }
        o0000Oo = availableProcessors;
        ? hISPj7KHQ7 = new HISPj7KHQ7(new RxThreadFactory("RxComputationShutdown"));
        o0000OoO = hISPj7KHQ7;
        hISPj7KHQ7.dispose();
        RxThreadFactory rxThreadFactory = new RxThreadFactory(THREAD_NAME_PREFIX, Math.max(1, Math.min(10, Integer.getInteger(KEY_COMPUTATION_PRIORITY, 5).intValue())), true);
        o0000Oo0 = rxThreadFactory;
        C8002Wja3o2vx62 wja3o2vx62 = new C8002Wja3o2vx62(0, rxThreadFactory);
        o0000OOo = wja3o2vx62;
        for (C8004eyd3OXAZgV dispose : wja3o2vx62.Wja3o2vx62) {
            dispose.dispose();
        }
    }

    public C7988DxDJysLV5r() {
        AtomicReference atomicReference;
        C8002Wja3o2vx62 wja3o2vx62 = o0000OOo;
        this.o0000OOO = new AtomicReference(wja3o2vx62);
        C8002Wja3o2vx62 wja3o2vx622 = new C8002Wja3o2vx62(o0000Oo, o0000Oo0);
        do {
            atomicReference = this.o0000OOO;
            if (atomicReference.compareAndSet(wja3o2vx62, wja3o2vx622)) {
                return;
            }
        } while (atomicReference.get() == wja3o2vx62);
        for (C8004eyd3OXAZgV dispose : wja3o2vx622.Wja3o2vx62) {
            dispose.dispose();
        }
    }

    public final Wja3o2vx62 BsUTWEAMAI(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        return ((C8002Wja3o2vx62) this.o0000OOO.get()).HISPj7KHQ7().BsUTWEAMAI(runnable, j, j2, timeUnit);
    }

    public final Wja3o2vx62 DxDJysLV5r(Runnable runnable, long j, TimeUnit timeUnit) {
        return ((C8002Wja3o2vx62) this.o0000OOO.get()).HISPj7KHQ7().DxDJysLV5r(runnable, j, timeUnit);
    }

    public final C7794OooOOO0 Wja3o2vx62() {
        return new C7989HISPj7KHQ7(((C8002Wja3o2vx62) this.o0000OOO.get()).HISPj7KHQ7());
    }
}
