package com.ironsource;

import com.ironsource.mediationsdk.ISBannerSize;
import com.ironsource.mediationsdk.i;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class s6 extends p1 {
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final ISBannerSize f5118b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public s6(@NotNull e1 e1Var, @Nullable ISBannerSize iSBannerSize) {
        super(e1Var);
        C8255OooO0o0.OooOOO0(e1Var, "adProperties");
        this.f5118b = iSBannerSize;
    }

    public void a(@NotNull i iVar) {
        C8255OooO0o0.OooOOO0(iVar, "auctionRequestParams");
        super.a(iVar);
        iVar.a(this.f5118b);
    }
}
