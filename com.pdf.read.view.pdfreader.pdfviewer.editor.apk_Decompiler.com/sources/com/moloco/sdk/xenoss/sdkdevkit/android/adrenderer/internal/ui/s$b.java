package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui;

import android.app.Activity;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;
import org.jetbrains.annotations.Nullable;

public final class s$b extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    public final /* synthetic */ Activity a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f6591b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public s$b(Activity activity, int i) {
        super(2);
        this.a = activity;
        this.f6591b = i;
    }

    public final void a(@Nullable C3061cWbN6pumKk cwbn6pumkk, int i) {
        C8253OooO0Oo.OooO0OO(this.a, cwbn6pumkk, this.f6591b | 1);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        a((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }
}
