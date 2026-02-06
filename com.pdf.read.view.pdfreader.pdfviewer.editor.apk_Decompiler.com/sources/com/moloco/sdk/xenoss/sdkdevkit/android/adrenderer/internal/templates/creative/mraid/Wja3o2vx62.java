package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.creative.mraid;

import android.content.Context;
import android.webkit.WebView;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.C6929OooO0oO;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.OooOOO;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.OooOOO0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.p;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.r;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.t;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.DxDJysLV5r;
import kotlinx.coroutines.flow.BsUTWEAMAI;
import kotlinx.coroutines.flow.C7031OooOo0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8374OooOooO;
import oOOO0O0O.oO0oOoo0.C8462OooOOo0;
import oOOO0O0O.oO0oOoo0.C8503Oooooo0;
import oOOO0O0O.oO0oo00O.C8562OooO0oo;
import oOOO0O0O.oO0oo00O.C8577R7N8DF4OVS;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.json.JSONObject;

public final class Wja3o2vx62 implements HISPj7KHQ7 {
    public final DxDJysLV5r BsUTWEAMAI;
    public final C8577R7N8DF4OVS DxDJysLV5r;
    public final Context HISPj7KHQ7;
    public final C7031OooOo0o OooO00o;
    public final C7031OooOo0o OyIbF7L6XB;
    public final eyd3OXAZgV R7N8DF4OVS;
    public final OooOOO SJowARcXwM;
    public final WebView Wja3o2vx62;
    public t cWbN6pumKk = t.Default;
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers.Wja3o2vx62 eyd3OXAZgV;

    public Wja3o2vx62(Context context, DxDJysLV5r dxDJysLV5r, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers.Wja3o2vx62 wja3o2vx62) {
        this.HISPj7KHQ7 = context;
        this.Wja3o2vx62 = dxDJysLV5r;
        this.eyd3OXAZgV = wja3o2vx62;
        int i = C8374OooOooO.HISPj7KHQ7;
        C8577R7N8DF4OVS HISPj7KHQ72 = C6887OooO0oo.HISPj7KHQ7(C8562OooO0oo.HISPj7KHQ7);
        this.DxDJysLV5r = HISPj7KHQ72;
        this.BsUTWEAMAI = new DxDJysLV5r(dxDJysLV5r);
        this.R7N8DF4OVS = new eyd3OXAZgV(context, this);
        this.SJowARcXwM = new OooOOO(dxDJysLV5r, context, HISPj7KHQ72);
        C7031OooOo0o HISPj7KHQ73 = C8503Oooooo0.HISPj7KHQ7(new C6929OooO0oO(true, p.None));
        this.OyIbF7L6XB = HISPj7KHQ73;
        this.OooO00o = HISPj7KHQ73;
    }

    public final void HISPj7KHQ7() {
        this.cWbN6pumKk = t.Default;
        DxDJysLV5r dxDJysLV5r = this.BsUTWEAMAI;
        dxDJysLV5r.getClass();
        dxDJysLV5r.DxDJysLV5r("mraidbridge.setSupports(false,false,false,false,true)");
        t tVar = this.cWbN6pumKk;
        C8255OooO0o0.OooOOO0(tVar, "state");
        dxDJysLV5r.DxDJysLV5r("mraidbridge.setState(" + JSONObject.quote(tVar.b()) + ')');
        r rVar = r.Interstitial;
        C8255OooO0o0.OooOOO0(rVar, "placementType");
        dxDJysLV5r.DxDJysLV5r("mraidbridge.setPlacementType(" + JSONObject.quote(rVar.b()) + ')');
        OooOOO oooOOO = this.SJowARcXwM;
        dxDJysLV5r.Wja3o2vx62(((OooOOO0) oooOOO.o0000o0O.getValue()).HISPj7KHQ7);
        C8462OooOOo0 oooOOo0 = new C8462OooOOo0(oooOOO.o0000Oo, new b$b(this, (C9872eyd3OXAZgV<? super b$b>) null), 1);
        C8577R7N8DF4OVS r7n8df4ovs = this.DxDJysLV5r;
        BsUTWEAMAI.OooO0o(oooOOo0, r7n8df4ovs);
        BsUTWEAMAI.OooO0o(new C8462OooOOo0(oooOOO.o0000o0O, new b$c(this, (C9872eyd3OXAZgV<? super b$c>) null), 1), r7n8df4ovs);
    }
}
