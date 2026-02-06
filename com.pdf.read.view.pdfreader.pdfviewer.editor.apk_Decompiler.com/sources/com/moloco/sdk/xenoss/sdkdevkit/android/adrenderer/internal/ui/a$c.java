package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import org.jetbrains.annotations.Nullable;

public final class a$c extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    public final /* synthetic */ OooO0O0 a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f6552b;
    public final /* synthetic */ Function1<String, Unit> c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public a$c(OooO0O0 oooO0O0, String str, Function1<? super String, Unit> function1, int i, int i2) {
        super(2);
        this.a = oooO0O0;
        this.f6552b = str;
        this.c = function1;
        this.d = i;
        this.e = i2;
    }

    public final void a(@Nullable C3061cWbN6pumKk cwbn6pumkk, int i) {
        SJowARcXwM.SJowARcXwM(this.a, this.f6552b, this.c, cwbn6pumkk, this.d | 1, this.e);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        a((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }
}
