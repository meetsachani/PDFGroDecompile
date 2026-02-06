package com.inmobi.media;

import java.util.Collections;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.NoWhenBranchMatchedException;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.ob  reason: case insensitive filesystem */
public abstract class C5951ob {
    public static final Set a;

    static {
        Set newSetFromMap = Collections.newSetFromMap(new ConcurrentHashMap());
        C8255OooO0o0.OooOO0o(newSetFromMap, "newSetFromMap(...)");
        a = newSetFromMap;
    }

    public static void a(C5921mb mbVar, long j) {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor;
        int ordinal = mbVar.f.ordinal();
        if (ordinal == 0) {
            scheduledThreadPoolExecutor = (ScheduledThreadPoolExecutor) C5914m4.c.getValue();
        } else if (ordinal == 1) {
            scheduledThreadPoolExecutor = (ScheduledThreadPoolExecutor) C5914m4.f4532b.getValue();
        } else {
            throw new NoWhenBranchMatchedException();
        }
        scheduledThreadPoolExecutor.schedule(new C5966pb(mbVar, C5936nb.a), j, TimeUnit.MILLISECONDS);
    }
}
