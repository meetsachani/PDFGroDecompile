package com.ironsource;

import androidx.core.app.NotificationCompat;
import com.ironsource.c2;
import com.ironsource.mediationsdk.IronSource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.EmptyList;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class bc implements b2 {
    @NotNull
    private final IronSource.AD_UNIT a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final c2 f4646b;
    @NotNull
    private final List<b2> c;
    @NotNull
    private final si d;
    @NotNull
    private final bn e;
    @NotNull
    private final gw f;
    @NotNull
    private final q4 g;
    @NotNull
    private final m0 h;
    @NotNull
    private final lw i;
    @NotNull
    private final xp j;

    public bc(@NotNull IronSource.AD_UNIT ad_unit, @NotNull c2.b bVar, @NotNull List<? extends b2> list, @Nullable u7 u7Var) {
        C8255OooO0o0.OooOOO0(ad_unit, "adFormat");
        C8255OooO0o0.OooOOO0(bVar, "level");
        C8255OooO0o0.OooOOO0(list, "eventsInterfaces");
        this.a = ad_unit;
        c2 c2Var = new c2(ad_unit, bVar, this, u7Var);
        this.f4646b = c2Var;
        this.c = OooOO0.o0000ooO(list);
        si siVar = c2Var.e;
        C8255OooO0o0.OooOO0o(siVar, "wrapper.init");
        this.d = siVar;
        bn bnVar = c2Var.f;
        C8255OooO0o0.OooOO0o(bnVar, "wrapper.load");
        this.e = bnVar;
        gw gwVar = c2Var.g;
        C8255OooO0o0.OooOO0o(gwVar, "wrapper.token");
        this.f = gwVar;
        q4 q4Var = c2Var.h;
        C8255OooO0o0.OooOO0o(q4Var, "wrapper.auction");
        this.g = q4Var;
        m0 m0Var = c2Var.i;
        C8255OooO0o0.OooOO0o(m0Var, "wrapper.adInteraction");
        this.h = m0Var;
        lw lwVar = c2Var.j;
        C8255OooO0o0.OooOO0o(lwVar, "wrapper.troubleshoot");
        this.i = lwVar;
        xp xpVar = c2Var.k;
        C8255OooO0o0.OooOO0o(xpVar, "wrapper.operational");
        this.j = xpVar;
    }

    @NotNull
    public final m0 a() {
        return this.h;
    }

    @NotNull
    public final q4 b() {
        return this.g;
    }

    @NotNull
    public final List<b2> c() {
        return this.c;
    }

    @NotNull
    public final si d() {
        return this.d;
    }

    @NotNull
    public final bn e() {
        return this.e;
    }

    @NotNull
    public final xp f() {
        return this.j;
    }

    @NotNull
    public final gw g() {
        return this.f;
    }

    @NotNull
    public final lw h() {
        return this.i;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public bc(IronSource.AD_UNIT ad_unit, c2.b bVar, List list, u7 u7Var, int i2, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(ad_unit, bVar, (i2 & 4) != 0 ? EmptyList.INSTANCE : list, (i2 & 8) != 0 ? null : u7Var);
    }

    @NotNull
    public Map<String, Object> a(@NotNull z1 z1Var) {
        C8255OooO0o0.OooOOO0(z1Var, NotificationCompat.CATEGORY_EVENT);
        HashMap hashMap = new HashMap();
        for (b2 a2 : this.c) {
            Map<String, Object> a3 = a2.a(z1Var);
            C8255OooO0o0.OooOO0o(a3, "it.getEventsAdditionalDataMap(event)");
            hashMap.putAll(a3);
        }
        return hashMap;
    }

    public final void a(@NotNull b2 b2Var) {
        C8255OooO0o0.OooOOO0(b2Var, "eventInterface");
        this.c.add(b2Var);
    }

    public final void a(boolean z) {
        bn bnVar;
        boolean z2 = true;
        if (z) {
            bnVar = this.e;
        } else if (z) {
            throw new NoWhenBranchMatchedException();
        } else if (this.a == IronSource.AD_UNIT.BANNER) {
            this.e.a();
            return;
        } else {
            bnVar = this.e;
            z2 = false;
        }
        bnVar.a(z2);
    }
}
