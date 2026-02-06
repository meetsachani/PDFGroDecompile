package com.ironsource;

import com.ironsource.c2;
import com.ironsource.ii;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.IronSourceSegment;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.c;
import com.ironsource.mediationsdk.d;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.p;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.sdk.controller.f;
import java.util.Map;
import java.util.UUID;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class u2 extends m1 {
    @NotNull
    private final m1 g;
    @NotNull
    private final q2 h;
    @Nullable
    private g5 i;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public u2(@NotNull m1 m1Var, @NotNull u1 u1Var, @NotNull c2.b bVar) {
        super(m1Var, bVar);
        C8255OooO0o0.OooOOO0(m1Var, "adTools");
        C8255OooO0o0.OooOOO0(u1Var, "adUnitData");
        C8255OooO0o0.OooOOO0(bVar, "level");
        this.g = m1Var;
        q2 a = av.a(u1Var, u1Var.e().c());
        C8255OooO0o0.OooOO0o(a, "getAdUnitPerformance(\n  …auctionSavedHistoryLimit)");
        this.h = a;
    }

    @Nullable
    public final BaseAdAdapter<?, ?> a(@NotNull a0 a0Var) {
        C8255OooO0o0.OooOOO0(a0Var, "instanceData");
        return c.b().a(a0Var.u(), a0Var.h(), a0Var.i().b().b());
    }

    public final void c(@NotNull ks ksVar) {
        C8255OooO0o0.OooOOO0(ksVar, "task");
        bv.a(bv.a, ksVar, 0, 2, (Object) null);
    }

    @NotNull
    public final String e(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, m5.s);
        String c = d.b().c(str);
        C8255OooO0o0.OooOO0o(c, "getInstance().getDynamic…romServerData(serverData)");
        return c;
    }

    @NotNull
    public final q2 h() {
        return this.h;
    }

    @Nullable
    public final g5 i() {
        return this.i;
    }

    @Nullable
    public final String j() {
        return p.j().i();
    }

    @Nullable
    public final Map<String, String> k() {
        return p.j().p();
    }

    @Nullable
    public final IronSourceSegment l() {
        return av.a();
    }

    @NotNull
    public final ii.a m() {
        return on.s.a().e();
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public u2(@NotNull u2 u2Var, @NotNull c2.b bVar) {
        super((m1) u2Var, bVar);
        C8255OooO0o0.OooOOO0(u2Var, "adUnitTools");
        C8255OooO0o0.OooOOO0(bVar, "level");
        this.g = u2Var.g;
        this.h = u2Var.h;
        this.i = u2Var.i;
    }

    @Nullable
    public final BaseAdAdapter<?, ?> a(@NotNull NetworkSettings networkSettings, @NotNull IronSource.AD_UNIT ad_unit, @NotNull UUID uuid) {
        C8255OooO0o0.OooOOO0(networkSettings, xs.f5349b);
        C8255OooO0o0.OooOOO0(ad_unit, "adFormat");
        C8255OooO0o0.OooOOO0(uuid, f.b.c);
        return c.b().a(networkSettings, ad_unit, uuid);
    }

    @NotNull
    public final String a(long j, @NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "instanceName");
        String transId = IronSourceUtils.getTransId(j, str);
        C8255OooO0o0.OooOO0o(transId, "getTransId(timeStamp, instanceName)");
        return transId;
    }

    public final void a(@Nullable g5 g5Var) {
        this.i = g5Var;
    }
}
