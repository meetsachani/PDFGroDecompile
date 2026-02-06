package io.reactivex.rxjava3.internal.schedulers;

import com.ironsource.d9;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0oO0Ooo.C4818Wja3o2vx62;

public final class RxThreadFactory extends AtomicLong implements ThreadFactory {
    private static final long serialVersionUID = -7789753024099756196L;
    final boolean nonBlocking;
    final String prefix;
    final int priority;

    public RxThreadFactory(String str) {
        this(str, 5, false);
    }

    public Thread newThread(Runnable runnable) {
        String str = this.prefix + '-' + incrementAndGet();
        Thread wja3o2vx62 = this.nonBlocking ? new C4818Wja3o2vx62(runnable, str, 2) : new Thread(runnable, str);
        wja3o2vx62.setPriority(this.priority);
        wja3o2vx62.setDaemon(true);
        return wja3o2vx62;
    }

    public String toString() {
        return C2371HISPj7KHQ7.OooO0oO(new StringBuilder("RxThreadFactory["), this.prefix, d9.i.e);
    }

    public RxThreadFactory(String str, int i) {
        this(str, i, false);
    }

    public RxThreadFactory(String str, int i, boolean z) {
        this.prefix = str;
        this.priority = i;
        this.nonBlocking = z;
    }
}
