package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad;

import android.content.Context;
import com.moloco.sdk.acm.eventprocessing.eyd3OXAZgV;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.DxDJysLV5r;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.OooO0O0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.Wja3o2vx62;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers.OyIbF7L6XB;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers.SJowARcXwM;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlinx.coroutines.flow.C7031OooOo0o;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8374OooOooO;
import oOOO0O0O.oO0oOoo0.C8501OooooOo;
import oOOO0O0O.oO0oOoo0.C8503Oooooo0;
import oOOO0O0O.oO0oo00O.C8562OooO0oo;
import oOOO0O0O.oO0oo00O.C8577R7N8DF4OVS;

public final class HISPj7KHQ7 implements DxDJysLV5r, Wja3o2vx62, OooO0O0 {
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.creative.mraid.Wja3o2vx62 o0000OO;
    public final C8577R7N8DF4OVS o0000OO0 = C6887OooO0oo.HISPj7KHQ7(C8562OooO0oo.HISPj7KHQ7);
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.DxDJysLV5r o0000OOO;
    public final eyd3OXAZgV o0000OOo;
    public final C7031OooOo0o o0000Oo;
    public final C8218SJowARcXwM o0000Oo0;
    public final C8218SJowARcXwM o0000OoO;
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.loader.HISPj7KHQ7 o0000o0;

    public HISPj7KHQ7(Context context, String str, Set set, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers.Wja3o2vx62 wja3o2vx62, OyIbF7L6XB oyIbF7L6XB, SJowARcXwM sJowARcXwM) {
        C8255OooO0o0.OooOOO0(str, "adm");
        C8255OooO0o0.OooOOO0(set, "eventHandlers");
        int i = C8374OooOooO.HISPj7KHQ7;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers.DxDJysLV5r dxDJysLV5r = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers.DxDJysLV5r(set);
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.DxDJysLV5r dxDJysLV5r2 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.DxDJysLV5r(context, oyIbF7L6XB, sJowARcXwM);
        dxDJysLV5r2.addJavascriptInterface(new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.HISPj7KHQ7(dxDJysLV5r), "AndroidTemplateBridge");
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.creative.mraid.Wja3o2vx62 wja3o2vx622 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.creative.mraid.Wja3o2vx62(context, dxDJysLV5r2, wja3o2vx62);
        this.o0000OO = wja3o2vx622;
        dxDJysLV5r2.addJavascriptInterface(wja3o2vx622.R7N8DF4OVS, "AndroidMraid");
        this.o0000OOO = dxDJysLV5r2;
        this.o0000OOo = new eyd3OXAZgV(dxDJysLV5r2, 3);
        C8218SJowARcXwM Wja3o2vx62 = kotlin.HISPj7KHQ7.Wja3o2vx62(new a$a(str, this));
        this.o0000Oo0 = Wja3o2vx62;
        this.o0000Oo = C8503Oooooo0.HISPj7KHQ7(Boolean.FALSE);
        this.o0000OoO = kotlin.HISPj7KHQ7.Wja3o2vx62(new a$b(this));
        this.o0000o0 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.loader.HISPj7KHQ7) Wja3o2vx62.getValue();
    }

    public final void HISPj7KHQ7(long j, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.eyd3OXAZgV eyd3oxazgv) {
        ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.loader.HISPj7KHQ7) this.o0000Oo0.getValue()).HISPj7KHQ7(j, new com.moloco.sdk.acm.eventprocessing.Wja3o2vx62(8, (Object) this, (Object) eyd3oxazgv));
    }

    public final void destroy() {
        Boolean bool = Boolean.FALSE;
        C7031OooOo0o oooOo0o = this.o0000Oo;
        oooOo0o.getClass();
        oooOo0o.OooO0o0((Object) null, bool);
        this.o0000OO.Wja3o2vx62.removeJavascriptInterface("AndroidMraid");
        this.o0000OOO.destroy();
        C6887OooO0oo.OooO0oo(this.o0000OO0, (CancellationException) null);
    }

    public final C8501OooooOo isLoaded() {
        return this.o0000o0.o0000Oo0;
    }

    public final C8501OooooOo m() {
        return (C8501OooooOo) this.o0000OoO.getValue();
    }
}
