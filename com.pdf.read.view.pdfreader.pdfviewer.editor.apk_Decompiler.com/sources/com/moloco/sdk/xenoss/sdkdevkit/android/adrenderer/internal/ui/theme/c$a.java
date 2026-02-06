package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.theme;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import org.jetbrains.annotations.Nullable;

public final class c$a extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    public final /* synthetic */ boolean a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> f6595b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c$a(boolean z, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function2, int i, int i2) {
        super(2);
        this.a = z;
        this.f6595b = function2;
        this.c = i;
        this.d = i2;
    }

    public final void a(@Nullable C3061cWbN6pumKk cwbn6pumkk, int i) {
        eyd3OXAZgV.HISPj7KHQ7(this.a, this.f6595b, cwbn6pumkk, this.c | 1, this.d);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        a((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }
}
