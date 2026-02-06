package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class l4 implements jf {
    @NotNull
    private final cg a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private m4 f4885b;

    public static final class a {
        @NotNull
        public final m4 a(@Nullable j4 j4Var, @NotNull cg cgVar) {
            C8255OooO0o0.OooOOO0(cgVar, "featureAvailabilityService");
            IronLog ironLog = IronLog.INTERNAL;
            ironLog.verbose("isAndroidxApplicationLifecycleAvailable: " + cgVar.a());
            StringBuilder sb = new StringBuilder("isAndroidxApplicationLifecycleEnabled: ");
            sb.append(j4Var != null ? Boolean.valueOf(j4Var.k()) : null);
            ironLog.verbose(sb.toString());
            boolean z = false;
            if (cgVar.a()) {
                ds.i().a(new zb(ac.TROUBLESHOOTING_ANDROIDX_PROCESS_LIFECYCLE_OWNER_AVAILABLE, IronSourceUtils.getMediationAdditionalData(false)));
            }
            if ((j4Var != null ? j4Var.k() : false) && cgVar.a()) {
                z = true;
            }
            ironLog.verbose("isAndroidxEnabled: " + z);
            return z ? new t3() : new rg();
        }
    }

    public l4(@NotNull cg cgVar) {
        C8255OooO0o0.OooOOO0(cgVar, "featureAvailabilityService");
        this.a = cgVar;
    }

    public void a(@Nullable j4 j4Var) {
        if (this.f4885b == null) {
            this.f4885b = new a().a(j4Var, this.a);
        }
    }

    public void b(@NotNull uk ukVar) {
        C8255OooO0o0.OooOOO0(ukVar, "observer");
        m4 m4Var = this.f4885b;
        if (m4Var != null) {
            m4Var.b(ukVar);
        }
    }

    public void a(@NotNull uk ukVar) {
        C8255OooO0o0.OooOOO0(ukVar, "observer");
        m4 m4Var = this.f4885b;
        if (m4Var != null) {
            m4Var.a(ukVar);
        }
    }
}
