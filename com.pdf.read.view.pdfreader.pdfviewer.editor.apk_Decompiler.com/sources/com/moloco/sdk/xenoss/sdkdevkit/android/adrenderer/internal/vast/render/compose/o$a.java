package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.C6956OooO0oo;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import org.jetbrains.annotations.Nullable;

public final class o$a extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    public final /* synthetic */ C6956OooO0oo a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ OooO0O0 f6744b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public o$a(C6956OooO0oo oooO0oo, OooO0O0 oooO0O0, int i, int i2) {
        super(2);
        this.a = oooO0oo;
        this.f6744b = oooO0O0;
        this.c = i;
        this.d = i2;
    }

    public final void a(@Nullable C3061cWbN6pumKk cwbn6pumkk, int i) {
        eyd3OXAZgV.BsUTWEAMAI(this.a, this.f6744b, cwbn6pumkk, this.c | 1, this.d);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        a((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }
}
