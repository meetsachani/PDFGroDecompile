package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.webkit.WebView;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C6914OooO0oO;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.eyd3OXAZgV;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function9;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000Ooo.C1482DxDJysLV5r;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oO0oOoo0.C8491OoooOO0;
import org.jetbrains.annotations.Nullable;

public final class b$h extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    public final /* synthetic */ Activity a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ WebView f6795b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Function1<eyd3OXAZgV, Unit> d;
    public final /* synthetic */ Function0<Unit> e;
    public final /* synthetic */ Function9<Context, WebView, Integer, C8491OoooOO0, Function1<? super eyd3OXAZgV, Unit>, Function0<Unit>, C6914OooO0oO, C1482DxDJysLV5r, Boolean, View> f;
    public final /* synthetic */ C6914OooO0oO g;
    public final /* synthetic */ int h;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public b$h(Activity activity, WebView webView, int i, Function1<? super eyd3OXAZgV, Unit> function1, Function0<Unit> function0, Function9<? super Context, ? super WebView, ? super Integer, ? super C8491OoooOO0, ? super Function1<? super eyd3OXAZgV, Unit>, ? super Function0<Unit>, ? super C6914OooO0oO, ? super C1482DxDJysLV5r, ? super Boolean, ? extends View> function9, C6914OooO0oO oooO0oO, int i2) {
        super(2);
        this.a = activity;
        this.f6795b = webView;
        this.c = i;
        this.d = function1;
        this.e = function0;
        this.f = function9;
        this.g = oooO0oO;
        this.h = i2;
    }

    public final void a(@Nullable C3061cWbN6pumKk cwbn6pumkk, int i) {
        HISPj7KHQ7.HISPj7KHQ7(this.a, this.f6795b, this.c, this.d, this.e, this.f, this.g, cwbn6pumkk, this.h | 1);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        a((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }
}
