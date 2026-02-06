package com.google.common.util.concurrent;

import java.io.Closeable;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;
import java.util.logging.Logger;
import oOOO0O0O.o0OOo0o.C4299cWbN6pumKk;
import oOOO0O0O.o0Ooooo0.C5535OooOoO;

public abstract class R7N8DF4OVS {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static final C5535OooOoO logger = new C5535OooOoO(R7N8DF4OVS.class);

    public static void HISPj7KHQ7(Closeable closeable) {
        try {
            closeable.close();
        } catch (Exception e) {
            if (e instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            logger.HISPj7KHQ7().log(Level.WARNING, "thrown by close()", e);
        }
    }

    public static void Wja3o2vx62(Closeable closeable, Executor executor) {
        if (closeable != null) {
            try {
                executor.execute(new C4299cWbN6pumKk(closeable, 10));
            } catch (RejectedExecutionException e) {
                C5535OooOoO oooOoO = logger;
                Logger HISPj7KHQ72 = oooOoO.HISPj7KHQ7();
                Level level = Level.WARNING;
                if (HISPj7KHQ72.isLoggable(level)) {
                    oooOoO.HISPj7KHQ7().log(level, String.format("while submitting close to %s; will close inline", new Object[]{executor}), e);
                }
                Wja3o2vx62(closeable, DirectExecutor.INSTANCE);
            }
        }
    }
}
