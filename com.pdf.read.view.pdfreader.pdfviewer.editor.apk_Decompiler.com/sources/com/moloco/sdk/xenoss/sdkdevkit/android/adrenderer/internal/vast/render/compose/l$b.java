package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.OooOO0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import org.jetbrains.annotations.Nullable;

public final class l$b extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    public final /* synthetic */ OooOO0 a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Function0<Unit> f6723b;
    public final /* synthetic */ Function0<Unit> c;
    public final /* synthetic */ OooO0O0 d;
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public l$b(OooOO0 oooOO0, Function0<Unit> function0, Function0<Unit> function02, OooO0O0 oooO0O0, int i, int i2) {
        super(2);
        this.a = oooOO0;
        this.f6723b = function0;
        this.c = function02;
        this.d = oooO0O0;
        this.e = i;
        this.f = i2;
    }

    public final void a(@Nullable C3061cWbN6pumKk cwbn6pumkk, int i) {
        OyIbF7L6XB.HISPj7KHQ7(this.a, this.f6723b, this.c, this.d, cwbn6pumkk, this.e | 1, this.f);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        a((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }
}
