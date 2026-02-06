package com.moloco.sdk.internal;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import org.jetbrains.annotations.Nullable;

public final class u$a extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    public final /* synthetic */ OooO0O0 a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f6408b;
    public final /* synthetic */ String c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;
    public final /* synthetic */ Function0<Unit> f;
    public final /* synthetic */ int g;
    public final /* synthetic */ int h;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public u$a(OooO0O0 oooO0O0, String str, String str2, long j, long j2, Function0<Unit> function0, int i, int i2) {
        super(2);
        this.a = oooO0O0;
        this.f6408b = str;
        this.c = str2;
        this.d = j;
        this.e = j2;
        this.f = function0;
        this.g = i;
        this.h = i2;
    }

    public final void a(@Nullable C3061cWbN6pumKk cwbn6pumkk, int i) {
        OooOO0.HISPj7KHQ7(this.a, this.f6408b, this.c, this.d, this.e, this.f, cwbn6pumkk, this.g | 1, this.h);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        a((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }
}
