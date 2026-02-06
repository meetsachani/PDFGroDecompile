package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer;

import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import androidx.webkit.WebViewClientCompat;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.services.C6902OooOO0o;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.g;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer.model.HISPj7KHQ7;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.R7N8DF4OVS;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.cWbN6pumKk;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a$a$c$a;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.BsUTWEAMAI;
import kotlinx.coroutines.flow.C7028OooOOoo;
import kotlinx.coroutines.flow.C7031OooOo0o;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoo0.C8492OoooOOO;
import oOOO0O0O.oO0oOoo0.C8497Ooooo00;
import oOOO0O0O.oO0oOoo0.C8503Oooooo0;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class eyd3OXAZgV extends WebViewClientCompat implements R7N8DF4OVS {
    public final C6902OooOO0o o0000OO;
    public final C8365OooOo0 o0000OO0;
    public final cWbN6pumKk o0000OOO;
    public final C7031OooOo0o o0000OOo;
    public final C7031OooOo0o o0000Oo;
    public final C7031OooOo0o o0000Oo0;
    public final C8492OoooOOO o0000OoO;
    public final C7028OooOOoo o0000o;
    public final C7031OooOo0o o0000o0;
    public final C8492OoooOOO o0000o0O;
    public final C7028OooOOoo o0000o0o;
    public HISPj7KHQ7 o0000oO0;

    public eyd3OXAZgV(C8365OooOo0 oooOo0, C6902OooOO0o oooOO0o, cWbN6pumKk cwbn6pumkk) {
        C8255OooO0o0.OooOOO0(oooOo0, "scope");
        C8255OooO0o0.OooOOO0(oooOO0o, "clickthroughService");
        C8255OooO0o0.OooOOO0(cwbn6pumkk, "buttonTracker");
        this.o0000OO0 = oooOo0;
        this.o0000OO = oooOO0o;
        this.o0000OOO = cwbn6pumkk;
        Boolean bool = Boolean.FALSE;
        C7031OooOo0o HISPj7KHQ7 = C8503Oooooo0.HISPj7KHQ7(bool);
        this.o0000OOo = HISPj7KHQ7;
        this.o0000Oo0 = HISPj7KHQ7;
        C7031OooOo0o HISPj7KHQ72 = C8503Oooooo0.HISPj7KHQ7(bool);
        this.o0000Oo = HISPj7KHQ72;
        this.o0000OoO = BsUTWEAMAI.eyd3OXAZgV(HISPj7KHQ72);
        C7031OooOo0o HISPj7KHQ73 = C8503Oooooo0.HISPj7KHQ7((Object) null);
        this.o0000o0 = HISPj7KHQ73;
        this.o0000o0O = BsUTWEAMAI.eyd3OXAZgV(HISPj7KHQ73);
        C7028OooOOoo Wja3o2vx62 = C8497Ooooo00.Wja3o2vx62(0, 0, (BufferOverflow) null, 7);
        this.o0000o0o = Wja3o2vx62;
        this.o0000o = Wja3o2vx62;
    }

    public final void HISPj7KHQ7(com.moloco.sdk.xenoss.sdkdevkit.android.core.services.eyd3OXAZgV eyd3oxazgv) {
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "button");
        this.o0000OOO.HISPj7KHQ7(eyd3oxazgv);
    }

    public final void Wja3o2vx62(a$a$c$a a_a_c_a) {
        throw null;
    }

    public final void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        Boolean bool = Boolean.TRUE;
        C7031OooOo0o oooOo0o = this.o0000OOo;
        oooOo0o.getClass();
        oooOo0o.OooO0o0((Object) null, bool);
        C7031OooOo0o oooOo0o2 = this.o0000Oo;
        oooOo0o2.getClass();
        oooOo0o2.OooO0o0((Object) null, bool);
    }

    public final void onReceivedError(WebView webView, int i, String str, String str2) {
        super.onReceivedError(webView, i, str, str2);
        this.o0000o0.OooO0Oo(g.STATIC_AD_WEBVIEW_RECEIVED_ERROR);
        MolocoLogger.error$default(MolocoLogger.INSTANCE, "WebViewClientImpl", C0810OooO0o.OooO0o("onReceivedError ", str), (Throwable) null, false, 12, (Object) null);
    }

    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        this.o0000o0.OooO0Oo(g.STATIC_AD_WEBVIEW_RENDER_PROCESS_GONE_ERROR);
        MolocoLogger.error$default(MolocoLogger.INSTANCE, "WebViewClientImpl", "onRenderProcessGone", (Throwable) null, false, 12, (Object) null);
        return true;
    }

    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        HISPj7KHQ7 hISPj7KHQ7;
        if (str == null || (hISPj7KHQ7 = this.o0000oO0) == null) {
            return true;
        }
        kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(this.o0000OO0, (C9869SJowARcXwM) null, (CoroutineStart) null, new c$b(this, str, hISPj7KHQ7, (C9872eyd3OXAZgV<? super c$b>) null), 3);
        return true;
    }
}
