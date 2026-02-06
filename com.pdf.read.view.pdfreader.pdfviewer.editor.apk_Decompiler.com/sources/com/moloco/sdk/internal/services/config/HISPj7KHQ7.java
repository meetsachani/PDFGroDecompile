package com.moloco.sdk.internal.services.config;

import com.moloco.sdk.internal.MolocoLogger;
import java.util.LinkedHashMap;
import java.util.List;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

public final class HISPj7KHQ7 {
    public final LinkedHashMap HISPj7KHQ7 = new LinkedHashMap();
    public final LinkedHashMap Wja3o2vx62 = new LinkedHashMap();
    public final List eyd3OXAZgV = C8368OooOo0o.Oooo0o0(new Object());

    public final Object HISPj7KHQ7(Class cls, Object obj) {
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        MolocoLogger.debug$default(molocoLogger, "RemoteConfigService", "Retrieving config: " + cls, false, 4, (Object) null);
        Object obj2 = this.HISPj7KHQ7.get(cls.getName());
        return obj2 == null ? obj : obj2;
    }
}
