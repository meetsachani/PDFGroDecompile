package oOOO0O0O.o0Ooooo0;

import java.lang.Thread;
import java.util.Locale;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: oOOO0O0O.o0Ooooo0.Oooo00O  reason: case insensitive filesystem */
public final class C5542Oooo00O {
    private ThreadFactory backingThreadFactory = null;
    private Boolean daemon = null;
    private String nameFormat = null;
    private Integer priority = null;
    private Thread.UncaughtExceptionHandler uncaughtExceptionHandler = null;

    public final Oooo000 HISPj7KHQ7() {
        String str = this.nameFormat;
        Boolean bool = this.daemon;
        Integer num = this.priority;
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler2 = this.uncaughtExceptionHandler;
        ThreadFactory threadFactory = this.backingThreadFactory;
        if (threadFactory == null) {
            threadFactory = Executors.defaultThreadFactory();
        }
        return new Oooo000(threadFactory, str, str != null ? new AtomicLong(0) : null, bool, num, uncaughtExceptionHandler2);
    }

    public final void Wja3o2vx62() {
        this.daemon = Boolean.TRUE;
    }

    public final void eyd3OXAZgV(String str) {
        String.format(Locale.ROOT, str, new Object[]{0});
        this.nameFormat = str;
    }
}
