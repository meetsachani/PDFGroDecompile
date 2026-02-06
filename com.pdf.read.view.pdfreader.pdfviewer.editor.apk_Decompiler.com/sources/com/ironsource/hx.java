package com.ironsource;

import com.ironsource.mediationsdk.c;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.model.NetworkSettings;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;

public abstract class hx {
    @NotNull
    public static final a d = new a((C8263OyIbF7L6XB) null);
    @NotNull
    private final u2 a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final u1 f4828b;
    @NotNull
    private final zp c = new b();

    public static final class a {
        private a() {
        }

        @NotNull
        public final hx a(@NotNull u2 u2Var, @NotNull u1 u1Var) {
            C8255OooO0o0.OooOOO0(u2Var, "adTools");
            C8255OooO0o0.OooOOO0(u1Var, "adUnitData");
            return u1Var.t() ? new p5(u2Var, u1Var) : new hp(u2Var, u1Var);
        }

        public /* synthetic */ a(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    public static final class b implements zp {
    }

    public hx(@NotNull u2 u2Var, @NotNull u1 u1Var) {
        C8255OooO0o0.OooOOO0(u2Var, "adTools");
        C8255OooO0o0.OooOOO0(u1Var, "adUnitData");
        this.a = u2Var;
        this.f4828b = u1Var;
    }

    @NotNull
    public final jx a(@NotNull List<? extends m5> list, @NotNull Map<String, g0> map, @NotNull j5 j5Var, @NotNull c0 c0Var) {
        C8255OooO0o0.OooOOO0(list, "waterfallItems");
        C8255OooO0o0.OooOOO0(map, "adInstancePayloads");
        C8255OooO0o0.OooOOO0(j5Var, "auctionData");
        C8255OooO0o0.OooOOO0(c0Var, "adInstanceFactory");
        IronLog ironLog = IronLog.INTERNAL;
        u2 u2Var = this.a;
        ironLog.verbose(m1.a(u2Var, "waterfall.size() = " + list.size(), (String) null, 2, (Object) null));
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            m5 m5Var = (m5) list.get(i);
            z a2 = a(m5Var, j5Var, c0Var, map.get(m5Var.c()));
            if (!(a2 == null || a2.g() == null)) {
                arrayList.add(a2);
            }
        }
        jx jxVar = new jx(arrayList);
        IronLog.INTERNAL.verbose(m1.a(this.a, "updateWaterfall() - next waterfall is " + jxVar + ".toWaterfallString()", (String) null, 2, (Object) null));
        return jxVar;
    }

    public abstract void a(@NotNull c0 c0Var, @NotNull ix ixVar);

    private final z a(m5 m5Var, j5 j5Var, c0 c0Var, g0 g0Var) {
        String c2;
        String str;
        u1 u1Var = this.f4828b;
        String c3 = m5Var.c();
        C8255OooO0o0.OooOO0o(c3, "item.instanceName");
        NetworkSettings a2 = u1Var.a(c3);
        if (a2 == null) {
            c2 = m5Var.c();
            C8255OooO0o0.OooOO0o(c2, "item.instanceName");
            str = "Could not find matching provider settings for auction response item";
        } else if (g0Var == null) {
            c2 = m5Var.c();
            C8255OooO0o0.OooOO0o(c2, "item.instanceName");
            str = "Could not find matching adInstancePayload for auction response item";
        } else {
            c.b().b(a2, this.f4828b.b().a(), this.f4828b.b().b());
            int f = this.a.f();
            u1 u1Var2 = this.f4828b;
            return c0Var.a(new a0(u1Var2, a2, j5Var, new a3(a2, u1Var2.b(a2), this.f4828b.b().a()), m5Var, f), g0Var);
        }
        a(str, c2);
        return null;
    }

    @NotNull
    public zp a() {
        return this.c;
    }

    private final void a(String str, String str2) {
        String OooO0oo = C0810OooO0o.OooO0oo(str, " - item = ", str2);
        IronLog.INTERNAL.error(m1.a(this.a, OooO0oo, (String) null, 2, (Object) null));
        this.a.e().h().i(OooO0oo);
    }
}
