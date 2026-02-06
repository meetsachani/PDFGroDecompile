package com.ironsource;

import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import oOOO0O0O.oO0oO0.C8190OooOoO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class xp {
    @NotNull
    private final c2 a;

    public xp(@NotNull c2 c2Var) {
        C8255OooO0o0.OooOOO0(c2Var, "eventsWrapper");
        this.a = c2Var;
    }

    public final void a() {
        this.a.a(z1.OPERATIONAL_LOAD_AD, new HashMap());
    }

    public final void b() {
        this.a.a(z1.PAUSE_AD, (Map<String, Object>) null);
    }

    public final void c() {
        this.a.a(z1.RESUME_AD, (Map<String, Object>) null);
    }

    public final void a(long j) {
        HashMap hashMap = new HashMap();
        hashMap.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(j));
        this.a.a(z1.OPERATIONAL_LOAD_SUCCESS, hashMap);
    }

    public final void a(long j, int i, @NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "reason");
        HashMap hashMap = new HashMap();
        hashMap.put(IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(i));
        hashMap.put("reason", str);
        hashMap.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(j));
        this.a.a(z1.OPERATIONAL_LOAD_FAILED, hashMap);
    }

    public final void a(double d) {
        c2 c2Var = this.a;
        z1 z1Var = z1.OPERATIONAL_SET_CONFIGURATIONS;
        c2Var.a(z1Var, C8190OooOoO0.eyd3OXAZgV(new Pair(IronSourceConstants.EVENTS_EXT1, "flooring=" + d)));
    }
}
