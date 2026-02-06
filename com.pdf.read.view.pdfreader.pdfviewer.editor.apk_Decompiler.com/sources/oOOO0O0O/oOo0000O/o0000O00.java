package oOOO0O0O.oOo0000O;

import java.util.logging.Level;
import java.util.logging.Logger;
import oOOO0O0O.o0Ooo0oO.C5387OooOoO;

public final class o0000O00 implements Runnable {
    private static final Logger log = Logger.getLogger(o0000O00.class.getName());
    private final Runnable task;

    public o0000O00(Runnable runnable) {
        this.task = runnable;
    }

    public final void run() {
        try {
            this.task.run();
        } catch (Throwable th) {
            Logger logger = log;
            Level level = Level.SEVERE;
            logger.log(level, "Exception while executing runnable " + this.task, th);
            int i = C5387OooOoO.HISPj7KHQ7;
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            } else if (!(th instanceof Error)) {
                throw new AssertionError(th);
            } else {
                throw th;
            }
        }
    }

    public final String toString() {
        return "LogExceptionRunnable(" + this.task + ")";
    }
}
