package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import java.util.List;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class ox {
    @NotNull
    public static final a c = new a((C8263OyIbF7L6XB) null);
    @NotNull
    private final m1 a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final zp f5050b;

    public static final class a {
        private a() {
        }

        @NotNull
        public final ox a(@NotNull u2 u2Var, @NotNull u1 u1Var, @NotNull zp zpVar, @NotNull jx jxVar, @NotNull f0 f0Var) {
            C8255OooO0o0.OooOOO0(u2Var, "adTools");
            C8255OooO0o0.OooOOO0(u1Var, "adUnitData");
            C8255OooO0o0.OooOOO0(zpVar, "outcomeReporter");
            C8255OooO0o0.OooOOO0(jxVar, "waterfallInstances");
            C8255OooO0o0.OooOOO0(f0Var, "adInstanceLoadStrategy");
            return u1Var.q() ? new su(u2Var, zpVar, jxVar, f0Var) : new na(u2Var, zpVar, jxVar);
        }

        public /* synthetic */ a(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    public ox(@NotNull m1 m1Var, @NotNull zp zpVar) {
        C8255OooO0o0.OooOOO0(m1Var, "adTools");
        C8255OooO0o0.OooOOO0(zpVar, "outcomeReporter");
        this.a = m1Var;
        this.f5050b = zpVar;
    }

    private final void b(z zVar, List<? extends z> list) {
        for (z zVar2 : list) {
            if (zVar2 == zVar) {
                zVar.a(true);
                return;
            }
            zVar2.a(false);
            IronLog ironLog = IronLog.INTERNAL;
            m1 m1Var = this.a;
            ironLog.verbose(m1.a(m1Var, zVar2.p() + " - not ready to show", (String) null, 2, (Object) null));
        }
    }

    public abstract void a();

    public abstract void a(@NotNull z zVar);

    public final void a(@NotNull z zVar, @Nullable String str, @NotNull xk xkVar) {
        C8255OooO0o0.OooOOO0(zVar, m5.p);
        C8255OooO0o0.OooOOO0(xkVar, "publisherDataHolder");
        this.f5050b.a(zVar, str, xkVar);
    }

    public abstract void b(@NotNull z zVar);

    public abstract void c(@NotNull z zVar);

    public final void a(@NotNull z zVar, @NotNull List<? extends z> list) {
        C8255OooO0o0.OooOOO0(zVar, "instanceToShow");
        C8255OooO0o0.OooOOO0(list, "orderedInstances");
        b(zVar, list);
        c(zVar);
    }
}
