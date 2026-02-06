package oOOO0O0O.oO0Ooo0;

import io.reactivex.internal.schedulers.HISPj7KHQ7;
import io.reactivex.internal.schedulers.RxThreadFactory;
import java.util.concurrent.ThreadFactory;
import oOOO0O0O.oO0OOO0.C7793OooOOO;
import oOOO0O0O.oO0OOO0.C7794OooOOO0;

/* renamed from: oOOO0O0O.oO0Ooo0.OooO00o  reason: case insensitive filesystem */
public final class C7991OooO00o extends C7793OooOOO {
    private static final String KEY_NEWTHREAD_PRIORITY = "rx2.newthread-priority";
    private static final RxThreadFactory THREAD_FACTORY = new RxThreadFactory(THREAD_NAME_PREFIX, Math.max(1, Math.min(10, Integer.getInteger(KEY_NEWTHREAD_PRIORITY, 5).intValue())));
    private static final String THREAD_NAME_PREFIX = "RxNewThreadScheduler";
    public final ThreadFactory o0000OOO = THREAD_FACTORY;

    public final C7794OooOOO0 Wja3o2vx62() {
        return new HISPj7KHQ7(this.o0000OOO);
    }
}
