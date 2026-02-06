package com.ironsource;

import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;

class hc {
    static final String a = "ironbeast";

    /* renamed from: b  reason: collision with root package name */
    static final String f4811b = "outcome";
    static final int c = 4;
    static final int d = 3;
    static final int e = 2;
    static final int f = 0;

    public static e a(String str, int i) {
        if (a.equals(str)) {
            return new sk(i);
        }
        if (f4811b.equals(str)) {
            return new yp(i);
        }
        if (i == 2) {
            return new sk(i);
        }
        if (i == 3) {
            return new yp(i);
        }
        IronSourceLoggerManager logger = IronSourceLoggerManager.getLogger();
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.NATIVE;
        logger.log(ironSourceTag, "EventsFormatterFactory failed to instantiate a formatter (type: " + str + ", adUnit: " + i + ")", 2);
        return null;
    }
}
