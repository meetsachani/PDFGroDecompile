package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import android.content.Context;
import android.widget.FrameLayout;
import com.mbridge.msdk.MBridgeConstans;
import com.moloco.sdk.acm.db.HISPj7KHQ7;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.BsUTWEAMAI;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C6914OooO0oO;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.OooO0O0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.OooOOOO;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.R7N8DF4OVS;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import org.jetbrains.annotations.NotNull;

/* renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooOOoo  reason: case insensitive filesystem */
public final class C6923OooOOoo extends BsUTWEAMAI {
    public static final /* synthetic */ int o0000oOO = 0;
    public final Context o0000OoO;
    public final OooO0O0 o0000o;
    public final C6914OooO0oO o0000o0;
    public final HISPj7KHQ7 o0000o0O;
    public final i o0000o0o = i.MRAID;
    public final C6921OooOOo o0000oO0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C6923OooOOoo(Context context, String str, OooOOOO oooOOOO, C6914OooO0oO oooO0oO, C8365OooOo0 oooOo0) {
        super(context, oooOo0);
        HISPj7KHQ7 hISPj7KHQ7 = new HISPj7KHQ7(12);
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(str, "adm");
        C8255OooO0o0.OooOOO0(oooOOOO, "externalLinkHandler");
        C8255OooO0o0.OooOOO0(oooO0oO, MBridgeConstans.EXTRA_KEY_WM);
        C8255OooO0o0.OooOOO0(oooOo0, "scope");
        this.o0000OoO = context;
        this.o0000o0 = oooO0oO;
        this.o0000o0O = hISPj7KHQ7;
        setTag("MolocoMraidBannerView");
        OooO0O0 oooO0O0 = new OooO0O0(context, str, new t$b(this), new t$c(this), new t$d(this), new t$e(this), oooOOOO, new R7N8DF4OVS(context, oooOo0, false));
        this.o0000o = oooO0O0;
        this.o0000oO0 = new C6921OooOOo(oooOo0, (com.moloco.sdk.internal.ortb.model.R7N8DF4OVS) null, com.moloco.sdk.service_locator.HISPj7KHQ7.HISPj7KHQ7(), new t$a(oooO0O0));
    }

    public final void Wja3o2vx62() {
        OooOOOO oooOOOO = this.o0000o.o0000OoO.o0000Oo;
        this.o0000o0O.getClass();
        FrameLayout Wja3o2vx62 = HISPj7KHQ7.Wja3o2vx62(this.o0000OoO, oooOOOO);
        ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.HISPj7KHQ7) this.o0000o0).HISPj7KHQ7(Wja3o2vx62);
        setAdView(Wja3o2vx62);
    }

    public final void destroy() {
        super.destroy();
        this.o0000o.destroy();
    }

    @NotNull
    public i getCreativeType() {
        return this.o0000o0o;
    }

    @NotNull
    public C6921OooOOo getAdLoader() {
        return this.o0000oO0;
    }
}
