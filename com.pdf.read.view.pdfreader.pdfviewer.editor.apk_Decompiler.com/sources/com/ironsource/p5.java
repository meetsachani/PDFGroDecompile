package com.ironsource;

import android.text.TextUtils;
import com.ironsource.mediationsdk.d;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.List;
import java.util.Map;
import oOOO0O0O.o0oo0OoO.C6591OooOOO;
import oOOO0O0O.o0oo0OoO.C6592OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

public final class p5 extends hx {
    /* access modifiers changed from: private */
    @NotNull
    public final u2 e;
    @NotNull
    private final u1 f;
    @NotNull
    private final q5 g;
    @NotNull
    private final zp h;
    /* access modifiers changed from: private */
    @Nullable
    public r5 i;

    public static final class a implements r5 {
        final /* synthetic */ p5 a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ c0 f5055b;
        final /* synthetic */ ix c;

        public a(p5 p5Var, c0 c0Var, ix ixVar) {
            this.a = p5Var;
            this.f5055b = c0Var;
            this.c = ixVar;
        }

        public void a(int i, @NotNull String str) {
            C8255OooO0o0.OooOOO0(str, "errorReason");
            this.c.a(i, str);
        }

        public void a(int i, @NotNull String str, int i2, @NotNull String str2, long j) {
            C8255OooO0o0.OooOOO0(str, "errorMessage");
            String str3 = str2;
            C8255OooO0o0.OooOOO0(str3, IronSourceConstants.AUCTION_FALLBACK);
            this.a.e.a((Runnable) new C6591OooOOO(this.a, this.f5055b, this.c, i, str, i2, str3, j));
        }

        /* access modifiers changed from: private */
        public static final void a(p5 p5Var, c0 c0Var, ix ixVar, int i, String str, int i2, String str2, long j) {
            C8255OooO0o0.OooOOO0(p5Var, "this$0");
            C8255OooO0o0.OooOOO0(c0Var, "$adInstanceFactory");
            C8255OooO0o0.OooOOO0(ixVar, "$waterfallFetcherListener");
            C8255OooO0o0.OooOOO0(str, "$errorMessage");
            C8255OooO0o0.OooOOO0(str2, "$auctionFallback");
            p5Var.i = null;
            p5Var.a(c0Var, ixVar, i, str, i2, str2, j);
        }

        /* access modifiers changed from: private */
        public static final void a(p5 p5Var, c0 c0Var, ix ixVar, List list, Map map, String str, m5 m5Var, JSONObject jSONObject, JSONObject jSONObject2, int i, long j, int i2, String str2) {
            C8255OooO0o0.OooOOO0(p5Var, "this$0");
            C8255OooO0o0.OooOOO0(c0Var, "$adInstanceFactory");
            C8255OooO0o0.OooOOO0(ixVar, "$waterfallFetcherListener");
            C8255OooO0o0.OooOOO0(list, "$newWaterfall");
            C8255OooO0o0.OooOOO0(map, "$adInstancePayloads");
            C8255OooO0o0.OooOOO0(str, "$auctionId");
            p5Var.i = null;
            p5Var.a(c0Var, ixVar, list, map, str, m5Var, jSONObject, jSONObject2, i, j, i2, str2);
        }

        public void a(@NotNull List<m5> list, @NotNull Map<String, g0> map, @NotNull String str, @Nullable m5 m5Var, @Nullable JSONObject jSONObject, @Nullable JSONObject jSONObject2, int i, long j, int i2, @Nullable String str2) {
            List<m5> list2 = list;
            C8255OooO0o0.OooOOO0(list2, "newWaterfall");
            Map<String, g0> map2 = map;
            C8255OooO0o0.OooOOO0(map2, "adInstancePayloads");
            String str3 = str;
            C8255OooO0o0.OooOOO0(str3, "auctionId");
            u2 a2 = this.a.e;
            C6592OooOOO0 oooOOO0 = r2;
            C6592OooOOO0 oooOOO02 = new C6592OooOOO0(this.a, this.f5055b, this.c, list2, map2, str3, m5Var, jSONObject, jSONObject2, i, j, i2, str2);
            a2.a((Runnable) oooOOO0);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public p5(@NotNull u2 u2Var, @NotNull u1 u1Var) {
        super(u2Var, u1Var);
        C8255OooO0o0.OooOOO0(u2Var, "adTools");
        C8255OooO0o0.OooOOO0(u1Var, "adUnitData");
        this.e = u2Var;
        this.f = u1Var;
        q5 q5Var = new q5(u2Var, u1Var);
        this.g = q5Var;
        this.h = q5Var.b();
    }

    @NotNull
    public zp a() {
        return this.h;
    }

    public void a(@NotNull c0 c0Var, @NotNull ix ixVar) {
        C8255OooO0o0.OooOOO0(c0Var, "adInstanceFactory");
        C8255OooO0o0.OooOOO0(ixVar, "waterfallFetcherListener");
        a aVar = new a(this, c0Var, ixVar);
        this.g.a((r5) aVar);
        this.i = aVar;
    }

    /* access modifiers changed from: private */
    public final void a(c0 c0Var, ix ixVar, int i2, String str, int i3, String str2, long j) {
        int i4 = i2;
        String str3 = str;
        IronLog ironLog = IronLog.INTERNAL;
        u2 u2Var = this.e;
        ironLog.verbose(m1.a(u2Var, "Auction failed (error " + i4 + " - " + str3 + ')', (String) null, 2, (Object) null));
        boolean n = this.f.e().n();
        String a2 = x4.a.a(n);
        j5 j5Var = new j5(a2, (JSONObject) null, (m5) null, i3, str2);
        bc e2 = this.e.e();
        e2.a((b2) new t4(j5Var));
        e2.b().a(j, i4, str3);
        if (n) {
            a(c0Var, ixVar, i3, str2, a2);
            return;
        }
        ix ixVar2 = ixVar;
        a(ixVar);
    }

    private final void a(c0 c0Var, ix ixVar, int i2, String str, String str2) {
        IronLog.INTERNAL.verbose(m1.a(this.e, "Moving to fallback waterfall", (String) null, 2, (Object) null));
        new hp(this.e, this.f).a(ixVar, i2, str, str2, c0Var);
    }

    /* access modifiers changed from: private */
    public final void a(c0 c0Var, ix ixVar, List<m5> list, Map<String, g0> map, String str, m5 m5Var, JSONObject jSONObject, JSONObject jSONObject2, int i2, long j, int i3, String str2) {
        IronLog.INTERNAL.verbose(m1.a(this.e, (String) null, (String) null, 3, (Object) null));
        j5 j5Var = new j5(str, jSONObject, m5Var, i2, "");
        if (!TextUtils.isEmpty(str2)) {
            this.e.e().h().a(i3, str2);
        }
        a(jSONObject2);
        c0 c0Var2 = c0Var;
        List<m5> list2 = list;
        Map<String, g0> map2 = map;
        jx a2 = a((List<? extends m5>) list, map, j5Var, c0Var);
        this.e.e().a((b2) new t4(j5Var));
        q4 b2 = this.e.e().b();
        b2.a(j, this.f.v() + ";wtf=" + a2.c());
        this.e.e().b().c(a2.d());
        ix ixVar2 = ixVar;
        a(a2, ixVar);
    }

    private final void a(ix ixVar) {
        ixVar.a(IronSourceError.ERROR_CODE_NO_ADS_TO_SHOW, "Mediation No fill");
    }

    private final void a(jx jxVar, ix ixVar) {
        this.e.h().a(jxVar);
        ixVar.a(jxVar);
    }

    private final void a(JSONObject jSONObject) {
        int i2;
        if (jSONObject == null) {
            this.f.b(false);
            IronLog ironLog = IronLog.INTERNAL;
            u2 u2Var = this.e;
            ironLog.verbose(m1.a(u2Var, "loading configuration from auction response is null, using the following: " + this.f.v(), (String) null, 2, (Object) null));
            return;
        }
        try {
            if (jSONObject.has(d.x) && (i2 = jSONObject.getInt(d.x)) > 0) {
                this.f.a(i2);
            }
            if (jSONObject.has(d.y)) {
                this.f.a(jSONObject.getBoolean(d.y));
            }
            this.f.b(jSONObject.optBoolean(d.z, false));
            IronLog.INTERNAL.verbose(m1.a(this.e, this.f.v(), (String) null, 2, (Object) null));
        } catch (JSONException e2) {
            q9.d().a((Throwable) e2);
            IronLog ironLog2 = IronLog.INTERNAL;
            ironLog2.error("failed to update loading configuration for" + this.f.b().a() + " Error: " + e2.getMessage());
            ironLog2.verbose(m1.a(this.e, this.f.v(), (String) null, 2, (Object) null));
        } catch (Throwable th) {
            IronLog.INTERNAL.verbose(m1.a(this.e, this.f.v(), (String) null, 2, (Object) null));
            throw th;
        }
    }
}
