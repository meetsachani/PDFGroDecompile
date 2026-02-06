package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.sdk.controller.f;
import java.util.Map;
import java.util.UUID;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class n extends gc {
    @NotNull
    private final IronSource.AD_UNIT a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final UUID f5010b;
    @NotNull
    private final String c;

    public n(@NotNull IronSource.AD_UNIT ad_unit, @NotNull UUID uuid, @NotNull String str) {
        C8255OooO0o0.OooOOO0(ad_unit, "adFormat");
        C8255OooO0o0.OooOOO0(uuid, f.b.c);
        C8255OooO0o0.OooOOO0(str, "adUnitId");
        this.a = ad_unit;
        this.f5010b = uuid;
        this.c = str;
    }

    @NotNull
    public Map<String, Object> a(@Nullable z1 z1Var) {
        return a(new e1(this.a, this.f5010b, this.c, (Placement) null, (jv) null, (Double) null, 56, (C8263OyIbF7L6XB) null));
    }
}
