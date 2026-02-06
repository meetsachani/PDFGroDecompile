package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview;

import android.content.Context;
import android.view.View;
import android.webkit.WebView;
import androidx.compose.foundation.layout.OooO;
import androidx.compose.runtime.DxDJysLV5r;
import com.ironsource.x6;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C6914OooO0oO;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.C6958OooO0Oo;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.C6959OooO0o0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.OooO0O0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.OooO0OO;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.OooO0o;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.eyd3OXAZgV;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.functions.Function9;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.flow.C7031OooOo0o;
import oOOO0O0O.o000000o.OyIbF7L6XB;
import oOOO0O0O.o000Ooo.C1482DxDJysLV5r;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;
import oOOO0O0O.oO0oOoo0.C8491OoooOO0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class b$c extends Lambda implements Function3<OooO0o, C3061cWbN6pumKk, Integer, Unit> {
    public final /* synthetic */ Function9<Context, WebView, Integer, C8491OoooOO0, Function1<? super eyd3OXAZgV, Unit>, Function0<Unit>, C6914OooO0oO, C1482DxDJysLV5r, Boolean, View> a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ WebView f6787b;
    public final /* synthetic */ int c;
    public final /* synthetic */ C8491OoooOO0 d;
    public final /* synthetic */ Function1<eyd3OXAZgV, Unit> e;
    public final /* synthetic */ C6914OooO0oO f;
    public final /* synthetic */ Function0<Unit> g;

    public static final class a extends Lambda implements Function1<Context, View> {
        public final /* synthetic */ Function9<Context, WebView, Integer, C8491OoooOO0, Function1<? super eyd3OXAZgV, Unit>, Function0<Unit>, C6914OooO0oO, C1482DxDJysLV5r, Boolean, View> a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ WebView f6788b;
        public final /* synthetic */ int c;
        public final /* synthetic */ C8491OoooOO0 d;
        public final /* synthetic */ Function1<eyd3OXAZgV, Unit> e;
        public final /* synthetic */ C6914OooO0oO f;
        public final /* synthetic */ Function0<Unit> g;

        /* renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview.b$c$a$a  reason: collision with other inner class name */
        public static final class C0282a extends Lambda implements Function0<Unit> {
            public final /* synthetic */ C8491OoooOO0 a;

            /* renamed from: b  reason: collision with root package name */
            public final /* synthetic */ Function0<Unit> f6789b;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public C0282a(C8491OoooOO0 ooooOO0, Function0<Unit> function0) {
                super(0);
                this.a = ooooOO0;
                this.f6789b = function0;
            }

            public final void a() {
                C8491OoooOO0 ooooOO0 = this.a;
                Function0<Unit> function0 = this.f6789b;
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
        public a(Function9<? super Context, ? super WebView, ? super Integer, ? super C8491OoooOO0, ? super Function1<? super eyd3OXAZgV, Unit>, ? super Function0<Unit>, ? super C6914OooO0oO, ? super C1482DxDJysLV5r, ? super Boolean, ? extends View> function9, WebView webView, int i, C8491OoooOO0 ooooOO0, Function1<? super eyd3OXAZgV, Unit> function1, C6914OooO0oO oooO0oO, Function0<Unit> function0) {
            super(1);
            this.a = function9;
            this.f6788b = webView;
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
            WebView webView = this.f6788b;
            Integer valueOf = Integer.valueOf(this.c);
            C8491OoooOO0 ooooOO0 = this.d;
            return function9.invoke(context, webView, valueOf, ooooOO0, this.e, new C0282a(ooooOO0, this.g), this.f, new C1482DxDJysLV5r(HISPj7KHQ7.HISPj7KHQ7), Boolean.TRUE);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public b$c(Function9<? super Context, ? super WebView, ? super Integer, ? super C8491OoooOO0, ? super Function1<? super eyd3OXAZgV, Unit>, ? super Function0<Unit>, ? super C6914OooO0oO, ? super C1482DxDJysLV5r, ? super Boolean, ? extends View> function9, WebView webView, int i, C8491OoooOO0 ooooOO0, Function1<? super eyd3OXAZgV, Unit> function1, C6914OooO0oO oooO0oO, Function0<Unit> function0) {
        super(3);
        this.a = function9;
        this.f6787b = webView;
        this.c = i;
        this.d = ooooOO0;
        this.e = function1;
        this.f = oooO0oO;
        this.g = function0;
    }

    public final void a(@Nullable OooO0o oooO0o, @Nullable C3061cWbN6pumKk cwbn6pumkk, int i) {
        if ((i & 14) == 0) {
            i |= ((DxDJysLV5r) cwbn6pumkk).OooO0oO(oooO0o) ? 4 : 2;
        }
        if ((i & 91) == 18) {
            DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
            if (dxDJysLV5r.OoooO0()) {
                dxDJysLV5r.o0OoOo0();
                return;
            }
        }
        if (oooO0o instanceof OooO0O0) {
            DxDJysLV5r dxDJysLV5r2 = (DxDJysLV5r) cwbn6pumkk;
            dxDJysLV5r2.o0ooOO0(1878992711);
            dxDJysLV5r2.OooOo(false);
        } else if (oooO0o instanceof C6958OooO0Oo) {
            DxDJysLV5r dxDJysLV5r3 = (DxDJysLV5r) cwbn6pumkk;
            dxDJysLV5r3.o0ooOO0(1878992774);
            dxDJysLV5r3.OooOo(false);
        } else if (oooO0o instanceof OooO0OO) {
            DxDJysLV5r dxDJysLV5r4 = (DxDJysLV5r) cwbn6pumkk;
            dxDJysLV5r4.o0ooOO0(1878992854);
            C8368OooOo0o.OooO0oO(((OooO0OO) oooO0o).HISPj7KHQ7, (Function0) null, (Function6) null, OooO.BsUTWEAMAI(OyIbF7L6XB.o0000OO0), dxDJysLV5r4, x6.b.f, 0);
            dxDJysLV5r4.OooOo(false);
        } else if (oooO0o instanceof C6959OooO0o0) {
            DxDJysLV5r dxDJysLV5r5 = (DxDJysLV5r) cwbn6pumkk;
            dxDJysLV5r5.o0ooOO0(1878993130);
            androidx.compose.ui.viewinterop.DxDJysLV5r.HISPj7KHQ7(new a(this.a, this.f6787b, this.c, this.d, this.e, this.f, this.g), (oOOO0O0O.o000000o.OooO0O0) null, (Function1) null, dxDJysLV5r5, 0, 6);
            dxDJysLV5r5.OooOo(false);
        } else if (oooO0o == null) {
            DxDJysLV5r dxDJysLV5r6 = (DxDJysLV5r) cwbn6pumkk;
            dxDJysLV5r6.o0ooOO0(1878993738);
            dxDJysLV5r6.OooOo(false);
        } else {
            DxDJysLV5r dxDJysLV5r7 = (DxDJysLV5r) cwbn6pumkk;
            dxDJysLV5r7.o0ooOO0(1878993754);
            dxDJysLV5r7.OooOo(false);
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        a((OooO0o) obj, (C3061cWbN6pumKk) obj2, ((Number) obj3).intValue());
        return Unit.INSTANCE;
    }
}
