package oOOO0O0O.oO0Ooo0;

import io.reactivex.internal.schedulers.RxThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0OOO0.C7793OooOOO;
import oOOO0O0O.oO0OOO0.C7794OooOOO0;

/* renamed from: oOOO0O0O.oO0Ooo0.OyIbF7L6XB  reason: case insensitive filesystem */
public final class C7999OyIbF7L6XB extends C7793OooOOO {
    private static final String EVICTOR_THREAD_NAME_PREFIX = "RxCachedWorkerPoolEvictor";
    private static final long KEEP_ALIVE_TIME = Long.getLong(KEY_KEEP_ALIVE_TIME, 60).longValue();
    private static final TimeUnit KEEP_ALIVE_UNIT = TimeUnit.SECONDS;
    private static final String KEY_IO_PRIORITY = "rx2.io-priority";
    private static final String KEY_KEEP_ALIVE_TIME = "rx2.io-keep-alive-time";
    private static final String KEY_SCHEDULED_RELEASE = "rx2.io-scheduled-release";
    private static final String WORKER_THREAD_NAME_PREFIX = "RxCachedThreadScheduler";
    public static final RxThreadFactory o0000OOo;
    public static final C8001SJowARcXwM o0000Oo;
    public static final RxThreadFactory o0000Oo0;
    public static final boolean o0000OoO = Boolean.getBoolean(KEY_SCHEDULED_RELEASE);
    public static final C8000R7N8DF4OVS o0000o0;
    public final AtomicReference o0000OOO;

    static {
        C8001SJowARcXwM sJowARcXwM = new C8001SJowARcXwM(new RxThreadFactory("RxCachedThreadSchedulerShutdown"));
        o0000Oo = sJowARcXwM;
        sJowARcXwM.dispose();
        int max = Math.max(1, Math.min(10, Integer.getInteger(KEY_IO_PRIORITY, 5).intValue()));
        RxThreadFactory rxThreadFactory = new RxThreadFactory(WORKER_THREAD_NAME_PREFIX, max);
        o0000OOo = rxThreadFactory;
        o0000Oo0 = new RxThreadFactory(EVICTOR_THREAD_NAME_PREFIX, max);
        C8000R7N8DF4OVS r7n8df4ovs = new C8000R7N8DF4OVS(0, (TimeUnit) null, rxThreadFactory);
        o0000o0 = r7n8df4ovs;
        r7n8df4ovs.eyd3OXAZgV();
    }

    public C7999OyIbF7L6XB() {
        AtomicReference atomicReference;
        C8000R7N8DF4OVS r7n8df4ovs = o0000o0;
        this.o0000OOO = new AtomicReference(r7n8df4ovs);
        C8000R7N8DF4OVS r7n8df4ovs2 = new C8000R7N8DF4OVS(KEEP_ALIVE_TIME, KEEP_ALIVE_UNIT, o0000OOo);
        do {
            atomicReference = this.o0000OOO;
            if (atomicReference.compareAndSet(r7n8df4ovs, r7n8df4ovs2)) {
                return;
            }
        } while (atomicReference.get() == r7n8df4ovs);
        r7n8df4ovs2.eyd3OXAZgV();
    }

    public final C7794OooOOO0 Wja3o2vx62() {
        return new C8003cWbN6pumKk((C8000R7N8DF4OVS) this.o0000OOO.get());
    }
}
