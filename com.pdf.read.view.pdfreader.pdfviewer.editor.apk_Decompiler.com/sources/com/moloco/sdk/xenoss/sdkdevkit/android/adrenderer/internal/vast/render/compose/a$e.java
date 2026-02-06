package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.OooO00o;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import org.jetbrains.annotations.Nullable;

public final class a$e extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    public final /* synthetic */ OooO00o a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Function0<Unit> f6700b;
    public final /* synthetic */ OooO0O0 c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public a$e(OooO00o oooO00o, Function0<Unit> function0, OooO0O0 oooO0O0, int i, int i2) {
        super(2);
        this.a = oooO00o;
        this.f6700b = function0;
        this.c = oooO0O0;
        this.d = i;
        this.e = i2;
    }

    public final void a(@Nullable C3061cWbN6pumKk cwbn6pumkk, int i) {
        C8275HISPj7KHQ7.R7N8DF4OVS(this.a, this.f6700b, this.c, cwbn6pumkk, this.d | 1, this.e);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        a((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }
}
