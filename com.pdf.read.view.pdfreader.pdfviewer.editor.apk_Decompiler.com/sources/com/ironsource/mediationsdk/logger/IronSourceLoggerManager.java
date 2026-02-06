package com.ironsource.mediationsdk.logger;

import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mm;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class IronSourceLoggerManager extends IronSourceLogger implements LogListener {
    private static volatile IronSourceLoggerManager d;
    private final List<IronSourceLogger> c = new CopyOnWriteArrayList();

    private IronSourceLoggerManager(String str) {
        super(str);
        c();
    }

    private IronSourceLogger a(String str) {
        for (IronSourceLogger next : this.c) {
            if (next.b().equals(str)) {
                return next;
            }
        }
        return null;
    }

    private void c() {
        this.c.add(new a(0));
    }

    public static IronSourceLoggerManager getLogger() {
        if (d == null) {
            synchronized (IronSourceLoggerManager.class) {
                try {
                    if (d == null) {
                        d = new IronSourceLoggerManager("IronSourceLoggerManager");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return d;
    }

    public void addLogger(IronSourceLogger ironSourceLogger) {
        this.c.add(ironSourceLogger);
    }

    @Deprecated(forRemoval = true, since = "8.3.0")
    public void log(IronSourceLogger.IronSourceTag ironSourceTag, String str, int i) {
        if (!a(i)) {
            a(ironSourceTag, str, i);
        }
    }

    public void logException(IronSourceLogger.IronSourceTag ironSourceTag, String str, Throwable th) {
        if (th == null) {
            for (IronSourceLogger log : this.c) {
                log.log(ironSourceTag, str, 3);
            }
            return;
        }
        for (IronSourceLogger logException : this.c) {
            logException.logException(ironSourceTag, str, th);
        }
    }

    public void onLog(IronSourceLogger.IronSourceTag ironSourceTag, String str, int i) {
        log(ironSourceTag, str, i);
    }

    public void setLoggerDebugLevel(String str, int i) {
        if (str != null) {
            IronSourceLogger a = a(str);
            if (a == null) {
                IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.NATIVE;
                log(ironSourceTag, "Failed to find logger:setLoggerDebugLevel(loggerName:" + str + " ,debugLevel:" + i + ")", 0);
            } else if (i < 0 || i > 3) {
                this.c.remove(a);
            } else {
                IronSourceLogger.IronSourceTag ironSourceTag2 = IronSourceLogger.IronSourceTag.NATIVE;
                log(ironSourceTag2, "setLoggerDebugLevel(loggerName:" + str + " ,debugLevel:" + i + ")", 0);
                a.setDebugLevel(i);
            }
        }
    }

    private IronSourceLoggerManager(String str, int i) {
        super(str, i);
        c();
    }

    public static IronSourceLoggerManager getLogger(int i) {
        IronSourceLoggerManager logger = getLogger();
        logger.a = i;
        return logger;
    }

    public void a(IronSourceLogger.IronSourceTag ironSourceTag, mm mmVar) {
        if (!a(mmVar.a())) {
            a(ironSourceTag, mmVar.c(), mmVar.a());
        }
    }

    public void a(IronSourceLogger.IronSourceTag ironSourceTag, String str, int i) {
        for (IronSourceLogger next : this.c) {
            if (next.a() <= i) {
                next.log(ironSourceTag, str, i);
            }
        }
    }

    private boolean a(int i) {
        return i < this.a;
    }
}
