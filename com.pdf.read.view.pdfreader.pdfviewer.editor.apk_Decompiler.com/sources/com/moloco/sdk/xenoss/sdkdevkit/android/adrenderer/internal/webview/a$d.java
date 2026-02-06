package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview;

import android.webkit.WebView;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C6914OooO0oO;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import org.jetbrains.annotations.Nullable;

public final class a$d extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    public final /* synthetic */ WebView a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ OooO0O0 f6785b;
    public final /* synthetic */ C6914OooO0oO c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public a$d(WebView webView, OooO0O0 oooO0O0, C6914OooO0oO oooO0oO, int i, int i2) {
        super(2);
        this.a = webView;
        this.f6785b = oooO0O0;
        this.c = oooO0oO;
        this.d = i;
        this.e = i2;
    }

    public final void a(@Nullable C3061cWbN6pumKk cwbn6pumkk, int i) {
        oOOO0O0O.o00oo000.OooO0O0.BsUTWEAMAI(this.a, this.f6785b, this.c, cwbn6pumkk, this.d | 1, this.e);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        a((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }
}
