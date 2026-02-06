package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import org.jetbrains.annotations.Nullable;

public final class p$b extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    public final /* synthetic */ OooO0O0 a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f6575b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ Function0<Unit> e;
    public final /* synthetic */ int f;
    public final /* synthetic */ int g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public p$b(OooO0O0 oooO0O0, String str, String str2, String str3, Function0<Unit> function0, int i, int i2) {
        super(2);
        this.a = oooO0O0;
        this.f6575b = str;
        this.c = str2;
        this.d = str3;
        this.e = function0;
        this.f = i;
        this.g = i2;
    }

    public final void a(@Nullable C3061cWbN6pumKk cwbn6pumkk, int i) {
        OooO0o.HISPj7KHQ7(this.a, this.f6575b, this.c, this.d, this.e, cwbn6pumkk, this.f | 1, this.g);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        a((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }
}
