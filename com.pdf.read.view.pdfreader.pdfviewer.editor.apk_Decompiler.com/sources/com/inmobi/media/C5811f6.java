package com.inmobi.media;

import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.f6  reason: case insensitive filesystem */
public final class C5811f6 extends Lambda implements Function1 {
    public final /* synthetic */ C5826g6 a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C5811f6(C5826g6 g6Var) {
        super(1);
        this.a = g6Var;
    }

    public final Object invoke(Object obj) {
        C5747b2 b2Var = (C5747b2) obj;
        C8255OooO0o0.OooOOO0(b2Var, "it");
        int i = b2Var.a;
        if (i != 1 && i != 2) {
            switch (i) {
                case 150:
                case 151:
                case 152:
                    Map map = b2Var.c;
                    if (map != null && map.containsKey("data")) {
                        Object obj2 = b2Var.c.get("data");
                        C8255OooO0o0.OooOO0O(obj2, "null cannot be cast to non-null type com.inmobi.commons.core.incident.IncidentEvent");
                        this.a.b((C6072x5) obj2);
                        break;
                    }
            }
        } else {
            C5826g6 g6Var = this.a;
            C5824g4 g4Var = g6Var.f4499b;
            if (g4Var != null) {
                ScheduledExecutorService scheduledExecutorService = g4Var.h;
                if (scheduledExecutorService != null) {
                    scheduledExecutorService.shutdownNow();
                }
                g4Var.h = null;
                g4Var.e.set(false);
                g4Var.f.set(true);
                g4Var.g.clear();
                g4Var.i = null;
            }
            g6Var.f4499b = null;
            Kb.f().a((Function1) g6Var.d);
        }
        return Unit.INSTANCE;
    }
}
