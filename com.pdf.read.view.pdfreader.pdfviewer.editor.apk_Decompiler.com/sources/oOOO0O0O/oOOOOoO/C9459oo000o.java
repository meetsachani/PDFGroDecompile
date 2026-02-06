package oOOO0O0O.oOOOOoo;

import java.util.Locale;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.oOOOOoo.oo000o  reason: case insensitive filesystem */
public final class C9459oo000o implements ThreadFactory {
    public final AtomicInteger o0000OO0 = new AtomicInteger(0);

    public final Thread newThread(Runnable runnable) {
        Locale locale = Locale.ENGLISH;
        Thread thread = new Thread(runnable, C2371HISPj7KHQ7.cWbN6pumKk(this.o0000OO0.getAndIncrement(), "ZendeskThread-"));
        thread.setPriority(10);
        return thread;
    }
}
