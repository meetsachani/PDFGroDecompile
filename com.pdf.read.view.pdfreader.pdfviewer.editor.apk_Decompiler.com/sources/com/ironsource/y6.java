package com.ironsource;

import com.ironsource.mediationsdk.ISBannerSize;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class y6 extends sq {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final m1 f5355b;
    @NotNull
    private final ISBannerSize c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public y6(@NotNull m1 m1Var, @NotNull ISBannerSize iSBannerSize, @NotNull String str) {
        super(str);
        C8255OooO0o0.OooOOO0(m1Var, "adTools");
        C8255OooO0o0.OooOOO0(iSBannerSize, "size");
        C8255OooO0o0.OooOOO0(str, "placement");
        this.f5355b = m1Var;
        this.c = iSBannerSize;
    }

    @NotNull
    public Map<String, Object> a(@Nullable z1 z1Var) {
        LinkedHashMap OooO0o = HISPj7KHQ7.OooO0o(super.a(z1Var));
        this.f5355b.a((Map<String, Object>) OooO0o, this.c);
        return OooO0o;
    }
}
