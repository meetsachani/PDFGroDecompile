package oOOO0O0O.o0O000o;

import java.util.concurrent.ThreadFactory;

public final class OooOO0O implements ThreadFactory {
    public final Thread newThread(Runnable runnable) {
        return new Thread(runnable);
    }
}
