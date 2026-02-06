package com.ironsource;

import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.e;
import com.ironsource.mediationsdk.f;
import com.ironsource.mediationsdk.h;
import com.ironsource.mediationsdk.i;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.p4;
import java.util.List;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

public class q5 {
    @NotNull
    private final u2 a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final u1 f5075b;
    @NotNull
    private final e c;
    @NotNull
    private final d5 d;

    public static final class a implements p4.d {
        final /* synthetic */ q5 a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ r5 f5076b;

        public a(q5 q5Var, r5 r5Var) {
            this.a = q5Var;
            this.f5076b = r5Var;
        }

        public void a(@NotNull p4 p4Var) {
            C8255OooO0o0.OooOOO0(p4Var, a4.f);
            this.a.b(p4Var, this.f5076b);
        }

        public void a(@NotNull p4 p4Var, @NotNull String str) {
            C8255OooO0o0.OooOOO0(p4Var, a4.f);
            C8255OooO0o0.OooOOO0(str, "error");
            this.a.b(p4Var, this.f5076b);
        }
    }

    public static final class b implements r4 {
        final /* synthetic */ r5 a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ p4 f5077b;

        public b(r5 r5Var, p4 p4Var) {
            this.a = r5Var;
            this.f5077b = p4Var;
        }

        public void a(int i, @NotNull String str, int i2, @NotNull String str2, long j) {
            C8255OooO0o0.OooOOO0(str, "errorMessage");
            C8255OooO0o0.OooOOO0(str2, IronSourceConstants.AUCTION_FALLBACK);
            this.a.a(i, str, i2, str2, j);
        }

        public void a(@NotNull List<m5> list, @NotNull String str, @Nullable m5 m5Var, @Nullable JSONObject jSONObject, @Nullable JSONObject jSONObject2, int i, long j, int i2, @Nullable String str2) {
            C8255OooO0o0.OooOOO0(list, "newWaterfall");
            String str3 = str;
            C8255OooO0o0.OooOOO0(str3, "auctionId");
            this.a.a(list, this.f5077b.c(), str3, m5Var, jSONObject, jSONObject2, i, j, i2, str2);
        }
    }

    public q5(@NotNull u2 u2Var, @NotNull u1 u1Var) {
        C8255OooO0o0.OooOOO0(u2Var, "adTools");
        C8255OooO0o0.OooOOO0(u1Var, "adUnitData");
        this.a = u2Var;
        this.f5075b = u1Var;
        o5 e = u1Var.e();
        String sessionId = IronSourceUtils.getSessionId();
        C8255OooO0o0.OooOO0o(sessionId, "getSessionId()");
        e eVar = new e(new f(e, sessionId));
        this.c = eVar;
        this.d = new d5(u2Var, eVar);
    }

    private final i a(p4 p4Var, int i) {
        i iVar = new i(this.f5075b.b().a());
        iVar.b(IronSourceUtils.isEncryptedResponse());
        iVar.a(p4Var.d().a());
        iVar.a(p4Var.d().b());
        iVar.a((h) this.a.h());
        iVar.a(i);
        iVar.a(this.a.l());
        jv g = this.f5075b.b().g();
        iVar.e(g != null ? g.b() : false);
        iVar.a(this.f5075b.b().d());
        g5 i2 = this.a.i();
        if (i2 != null) {
            i2.a(iVar);
        }
        return iVar;
    }

    @NotNull
    public final d5 b() {
        return this.d;
    }

    private final String a() {
        return m1.a(this.a, (String) null, (String) null, 2, (Object) null);
    }

    /* access modifiers changed from: private */
    public final void b(p4 p4Var, r5 r5Var) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(a("auction waterfallString = " + p4Var.d().c()));
        if (!p4Var.g()) {
            ironLog.verbose(a("auction failed - no candidates"));
            this.a.e().b().a(1005, "No candidates available for auctioning");
            r5Var.a(y1.e(this.f5075b.b().a()), "no available ad to load");
            return;
        }
        this.a.e().b().b(p4Var.d().c().toString());
        int f = this.a.f();
        this.c.a(ContextProvider.getInstance().getApplicationContext(), a(p4Var, f), (r4) new b(r5Var, p4Var));
    }

    private final String a(String str) {
        return m1.a(this.a, str, (String) null, 2, (Object) null);
    }

    private final void a(p4 p4Var, r5 r5Var) {
        if (!p4Var.f()) {
            b(p4Var, r5Var);
        } else {
            p4Var.a((p4.d) new a(this, r5Var));
        }
    }

    public void a(@NotNull r5 r5Var) {
        C8255OooO0o0.OooOOO0(r5Var, "completionListener");
        IronLog.INTERNAL.verbose(a());
        this.a.e().b().a(this.f5075b.b().d());
        a(new p4(this.a, this.f5075b), r5Var);
    }
}
