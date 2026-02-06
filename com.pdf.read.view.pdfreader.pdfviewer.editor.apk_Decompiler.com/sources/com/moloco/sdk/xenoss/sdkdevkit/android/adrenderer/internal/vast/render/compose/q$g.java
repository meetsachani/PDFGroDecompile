package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.C6919OooOO0o;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.l;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.C6955OooO0oO;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.C6957OooOO0o;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import org.jetbrains.annotations.Nullable;

public final class q$g extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    public final /* synthetic */ String a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f6758b;
    public final /* synthetic */ C6957OooOO0o c;
    public final /* synthetic */ C6957OooOO0o d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ Function1<Boolean, Unit> f;
    public final /* synthetic */ Function1<Boolean, Unit> g;
    public final /* synthetic */ C6919OooOO0o h;
    public final /* synthetic */ Function1<C6955OooO0oO, Unit> i;
    public final /* synthetic */ Function1<l, Unit> j;
    public final /* synthetic */ OooO0O0 k;
    public final /* synthetic */ int l;
    public final /* synthetic */ int m;
    public final /* synthetic */ int n;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public q$g(String str, boolean z, C6957OooOO0o oooOO0o, C6957OooOO0o oooOO0o2, boolean z2, Function1<? super Boolean, Unit> function1, Function1<? super Boolean, Unit> function12, C6919OooOO0o oooOO0o3, Function1<? super C6955OooO0oO, Unit> function13, Function1<? super l, Unit> function14, OooO0O0 oooO0O0, int i2, int i3, int i4) {
        super(2);
        this.a = str;
        this.f6758b = z;
        this.c = oooOO0o;
        this.d = oooOO0o2;
        this.e = z2;
        this.f = function1;
        this.g = function12;
        this.h = oooOO0o3;
        this.i = function13;
        this.j = function14;
        this.k = oooO0O0;
        this.l = i2;
        this.m = i3;
        this.n = i4;
    }

    public final void a(@Nullable C3061cWbN6pumKk cwbn6pumkk, int i2) {
        OooO0O0.HISPj7KHQ7(this.a, this.f6758b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, cwbn6pumkk, this.l | 1, this.m, this.n);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        a((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }
}
