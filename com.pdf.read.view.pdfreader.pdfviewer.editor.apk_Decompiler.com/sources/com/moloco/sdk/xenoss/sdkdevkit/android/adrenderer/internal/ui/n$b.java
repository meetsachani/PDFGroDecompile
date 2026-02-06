package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui;

import com.moloco.sdk.internal.ortb.model.OooO0o;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import org.jetbrains.annotations.Nullable;

public final class n$b extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    public final /* synthetic */ C6934OooO0o0 a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ OooO0O0 f6574b;
    public final /* synthetic */ Function0<Unit> c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ long e;
    public final /* synthetic */ long f;
    public final /* synthetic */ long g;
    public final /* synthetic */ OooO0o h;
    public final /* synthetic */ int i;
    public final /* synthetic */ int j;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public n$b(C6934OooO0o0 oooO0o0, OooO0O0 oooO0O0, Function0<Unit> function0, boolean z, long j2, long j3, long j4, OooO0o oooO0o, int i2, int i3) {
        super(2);
        this.a = oooO0o0;
        this.f6574b = oooO0O0;
        this.c = function0;
        this.d = z;
        this.e = j2;
        this.f = j3;
        this.g = j4;
        this.h = oooO0o;
        this.i = i2;
        this.j = i3;
    }

    public final void a(@Nullable C3061cWbN6pumKk cwbn6pumkk, int i2) {
        C3607eyd3OXAZgV.Wja3o2vx62(this.a, this.f6574b, this.c, this.d, this.e, this.f, this.g, this.h, cwbn6pumkk, this.i | 1, this.j);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        a((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }
}
