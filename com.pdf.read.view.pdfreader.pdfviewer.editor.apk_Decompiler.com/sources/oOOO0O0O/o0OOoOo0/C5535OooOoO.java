package oOOO0O0O.o0Ooooo0;

import java.util.logging.Logger;

/* renamed from: oOOO0O0O.o0Ooooo0.OooOoO  reason: case insensitive filesystem */
public final class C5535OooOoO {
    private volatile Logger logger;
    private final String loggerName;

    public C5535OooOoO(Class cls) {
        this.loggerName = cls.getName();
    }

    public final Logger HISPj7KHQ7() {
        Logger logger2 = this.logger;
        if (logger2 != null) {
            return logger2;
        }
        synchronized (this) {
            try {
                Logger logger3 = this.logger;
                if (logger3 != null) {
                    return logger3;
                }
                Logger logger4 = Logger.getLogger(this.loggerName);
                this.logger = logger4;
                return logger4;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
