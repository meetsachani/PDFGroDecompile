package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.OooO;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import org.jetbrains.annotations.Nullable;

public final class a$f extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    public final /* synthetic */ OooO a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ OooO0O0 f6701b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public a$f(OooO oooO, OooO0O0 oooO0O0, int i, int i2) {
        super(2);
        this.a = oooO;
        this.f6701b = oooO0O0;
        this.c = i;
        this.d = i2;
    }

    public final void a(@Nullable C3061cWbN6pumKk cwbn6pumkk, int i) {
        C8275HISPj7KHQ7.cWbN6pumKk(this.a, this.f6701b, cwbn6pumkk, this.c | 1, this.d);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        a((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }
}
