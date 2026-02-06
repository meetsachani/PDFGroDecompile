package com.moloco.sdk.internal.services;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.internal.services.ConnectivityServiceImpl", f = "ConnectivityService.kt", l = {40}, m = "waitForNetwork")
public final class v$a extends ContinuationImpl {
    public /* synthetic */ Object a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ OooOOO f6405b;
    public int c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public v$a(OooOOO oooOOO, C9872eyd3OXAZgV<? super v$a> eyd3oxazgv) {
        super(eyd3oxazgv);
        this.f6405b = oooOOO;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.f6405b.HISPj7KHQ7(0, this);
    }
}
