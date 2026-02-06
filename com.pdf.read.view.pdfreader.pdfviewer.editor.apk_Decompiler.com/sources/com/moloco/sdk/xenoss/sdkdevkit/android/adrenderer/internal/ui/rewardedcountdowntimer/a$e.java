package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer;

import com.moloco.sdk.internal.ortb.model.OooO0o;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import org.jetbrains.annotations.Nullable;

public final class a$e extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    public final /* synthetic */ OooO0o a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f6589b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public a$e(OooO0o oooO0o, int i, int i2, int i3) {
        super(2);
        this.a = oooO0o;
        this.f6589b = i;
        this.c = i2;
        this.d = i3;
    }

    public final void a(@Nullable C3061cWbN6pumKk cwbn6pumkk, int i) {
        C8252OooO0OO.R7N8DF4OVS(this.a, this.f6589b, this.c, cwbn6pumkk, this.d | 1);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        a((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }
}
