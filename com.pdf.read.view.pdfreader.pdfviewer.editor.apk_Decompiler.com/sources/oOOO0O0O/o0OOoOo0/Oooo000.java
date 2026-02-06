package oOOO0O0O.o0Ooooo0;

import java.lang.Thread;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

public final class Oooo000 implements ThreadFactory {
    public final /* synthetic */ String o0000OO;
    public final /* synthetic */ ThreadFactory o0000OO0;
    public final /* synthetic */ AtomicLong o0000OOO;
    public final /* synthetic */ Boolean o0000OOo;
    public final /* synthetic */ Thread.UncaughtExceptionHandler o0000Oo;
    public final /* synthetic */ Integer o0000Oo0;

    public Oooo000(ThreadFactory threadFactory, String str, AtomicLong atomicLong, Boolean bool, Integer num, Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.o0000OO0 = threadFactory;
        this.o0000OO = str;
        this.o0000OOO = atomicLong;
        this.o0000OOo = bool;
        this.o0000Oo0 = num;
        this.o0000Oo = uncaughtExceptionHandler;
    }

    public final Thread newThread(Runnable runnable) {
        Thread newThread = this.o0000OO0.newThread(runnable);
        Objects.requireNonNull(newThread);
        String str = this.o0000OO;
        if (str != null) {
            AtomicLong atomicLong = this.o0000OOO;
            Objects.requireNonNull(atomicLong);
            newThread.setName(String.format(Locale.ROOT, str, new Object[]{Long.valueOf(atomicLong.getAndIncrement())}));
        }
        Boolean bool = this.o0000OOo;
        if (bool != null) {
            newThread.setDaemon(bool.booleanValue());
        }
        Integer num = this.o0000Oo0;
        if (num != null) {
            newThread.setPriority(num.intValue());
        }
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.o0000Oo;
        if (uncaughtExceptionHandler != null) {
            newThread.setUncaughtExceptionHandler(uncaughtExceptionHandler);
        }
        return newThread;
    }
}
