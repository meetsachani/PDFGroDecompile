package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import org.jetbrains.annotations.Nullable;

public final class a0$b extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    public final /* synthetic */ HISPj7KHQ7 a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> f6416b;
    public final /* synthetic */ int c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public a0$b(HISPj7KHQ7 hISPj7KHQ7, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function2, int i) {
        super(2);
        this.a = hISPj7KHQ7;
        this.f6416b = function2;
        this.c = i;
    }

    public final void a(@Nullable C3061cWbN6pumKk cwbn6pumkk, int i) {
        this.a.Wja3o2vx62(this.f6416b, cwbn6pumkk, this.c | 1);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        a((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }
}
