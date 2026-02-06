package com.ironsource;

import com.ironsource.d9;
import java.lang.ref.WeakReference;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class mp implements lp {
    @Nullable
    private a6 a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private WeakReference<c6> f5003b = new WeakReference<>((Object) null);

    public final void a(@NotNull a6 a6Var) {
        C8255OooO0o0.OooOOO0(a6Var, "loadListener");
        this.a = a6Var;
    }

    public void onBannerClick() {
        c6 c6Var = this.f5003b.get();
        if (c6Var != null) {
            c6Var.onBannerClick();
        }
    }

    public void onBannerInitFailed(@Nullable String str) {
    }

    public void onBannerInitSuccess() {
    }

    public void onBannerLoadFail(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "description");
        a6 a6Var = this.a;
        if (a6Var != null) {
            a6Var.onBannerLoadFail(str);
        }
    }

    public void onBannerLoadSuccess(@NotNull zj zjVar, @NotNull dh dhVar) {
        C8255OooO0o0.OooOOO0(zjVar, d9.h.p0);
        C8255OooO0o0.OooOOO0(dhVar, "adContainer");
        a6 a6Var = this.a;
        if (a6Var != null) {
            a6Var.onBannerLoadSuccess(zjVar, dhVar);
        }
    }

    public void onBannerShowSuccess() {
        c6 c6Var = this.f5003b.get();
        if (c6Var != null) {
            c6Var.onBannerShowSuccess();
        }
    }

    public final void a(@NotNull c6 c6Var) {
        C8255OooO0o0.OooOOO0(c6Var, "showListener");
        this.f5003b = new WeakReference<>(c6Var);
    }
}
