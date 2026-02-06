package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui;

import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a$a$c$a;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.eyd3OXAZgV;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8258OooOO0;
import org.jetbrains.annotations.Nullable;

public final class v$b extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    public final /* synthetic */ OooO0O0 a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ a$a$c$a f6597b;
    public final /* synthetic */ Function1<eyd3OXAZgV, Unit> c;
    public final /* synthetic */ Function3<OooO0O0, C3061cWbN6pumKk, Integer, Unit> d;
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public v$b(OooO0O0 oooO0O0, a$a$c$a a_a_c_a, Function1<? super eyd3OXAZgV, Unit> function1, Function3<? super OooO0O0, ? super C3061cWbN6pumKk, ? super Integer, Unit> function3, int i, int i2) {
        super(2);
        this.a = oooO0O0;
        this.f6597b = a_a_c_a;
        this.c = function1;
        this.d = function3;
        this.e = i;
        this.f = i2;
    }

    public final void a(@Nullable C3061cWbN6pumKk cwbn6pumkk, int i) {
        C8258OooOO0.R7N8DF4OVS(this.a, this.f6597b, this.c, this.d, cwbn6pumkk, this.e | 1, this.f);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        a((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }
}
