package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview;

import android.content.Context;
import android.view.View;
import android.webkit.WebView;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C6914OooO0oO;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.eyd3OXAZgV;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function9;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.flow.C7031OooOo0o;
import oOOO0O0O.o000Ooo.C1482DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoo0.C8491OoooOO0;
import org.jetbrains.annotations.NotNull;

public final class b$f extends Lambda implements Function1<Context, View> {
    public final /* synthetic */ Function9<Context, WebView, Integer, C8491OoooOO0, Function1<? super eyd3OXAZgV, Unit>, Function0<Unit>, C6914OooO0oO, C1482DxDJysLV5r, Boolean, View> a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ WebView f6792b;
    public final /* synthetic */ int c;
    public final /* synthetic */ C8491OoooOO0 d;
    public final /* synthetic */ Function1<eyd3OXAZgV, Unit> e;
    public final /* synthetic */ C6914OooO0oO f;
    public final /* synthetic */ Function0<Unit> g;

    public static final class a extends Lambda implements Function0<Unit> {
        public final /* synthetic */ C8491OoooOO0 a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ Function0<Unit> f6793b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(C8491OoooOO0 ooooOO0, Function0<Unit> function0) {
            super(0);
            this.a = ooooOO0;
            this.f6793b = function0;
        }

        public final void a() {
            C8491OoooOO0 ooooOO0 = this.a;
            Function0<Unit> function0 = this.f6793b;
            float f = HISPj7KHQ7.HISPj7KHQ7;
            if (((Boolean) ((C7031OooOo0o) ooooOO0).getValue()).booleanValue()) {
                function0.invoke();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public b$f(Function9<? super Context, ? super WebView, ? super Integer, ? super C8491OoooOO0, ? super Function1<? super eyd3OXAZgV, Unit>, ? super Function0<Unit>, ? super C6914OooO0oO, ? super C1482DxDJysLV5r, ? super Boolean, ? extends View> function9, WebView webView, int i, C8491OoooOO0 ooooOO0, Function1<? super eyd3OXAZgV, Unit> function1, C6914OooO0oO oooO0oO, Function0<Unit> function0) {
        super(1);
        this.a = function9;
        this.f6792b = webView;
        this.c = i;
        this.d = ooooOO0;
        this.e = function1;
        this.f = oooO0oO;
        this.g = function0;
    }

    @NotNull
    /* renamed from: a */
    public final View invoke(@NotNull Context context) {
        C8255OooO0o0.OooOOO0(context, "it");
        Function9<Context, WebView, Integer, C8491OoooOO0, Function1<? super eyd3OXAZgV, Unit>, Function0<Unit>, C6914OooO0oO, C1482DxDJysLV5r, Boolean, View> function9 = this.a;
        WebView webView = this.f6792b;
        Integer valueOf = Integer.valueOf(this.c);
        C8491OoooOO0 ooooOO0 = this.d;
        return function9.invoke(context, webView, valueOf, ooooOO0, this.e, new a(ooooOO0, this.g), this.f, new C1482DxDJysLV5r(HISPj7KHQ7.HISPj7KHQ7), Boolean.FALSE);
    }
}
