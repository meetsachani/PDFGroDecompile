package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C6914OooO0oO;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.C6960OooO0oO;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.HISPj7KHQ7;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import org.jetbrains.annotations.Nullable;

public final class c$d extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    public final /* synthetic */ Activity a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ HISPj7KHQ7 f6607b;
    public final /* synthetic */ Function2<Context, C6960OooO0oO, View> c;
    public final /* synthetic */ C6914OooO0oO d;
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c$d(Activity activity, HISPj7KHQ7 hISPj7KHQ7, Function2<? super Context, ? super C6960OooO0oO, ? extends View> function2, C6914OooO0oO oooO0oO, int i, int i2) {
        super(2);
        this.a = activity;
        this.f6607b = hISPj7KHQ7;
        this.c = function2;
        this.d = oooO0oO;
        this.e = i;
        this.f = i2;
    }

    public final void a(@Nullable C3061cWbN6pumKk cwbn6pumkk, int i) {
        C6938OooO0o0.OooO00o(this.a, this.f6607b, this.c, this.d, cwbn6pumkk, this.e | 1, this.f);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        a((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }
}
