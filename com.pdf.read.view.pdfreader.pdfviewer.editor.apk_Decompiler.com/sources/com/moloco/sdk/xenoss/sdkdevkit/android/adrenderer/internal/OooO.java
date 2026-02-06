package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import android.content.Context;
import android.view.View;
import com.moloco.sdk.internal.C6861OooOO0o;
import com.moloco.sdk.internal.OooOO0O;
import com.moloco.sdk.internal.OooOOO0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.BsUTWEAMAI;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C6913OooO0o0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.OooO0o;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.HISPj7KHQ7;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.OyIbF7L6XB;
import kotlin.NoWhenBranchMatchedException;
import kotlinx.coroutines.flow.C7028OooOOoo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoo0.C8462OooOOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;

public final class OooO extends BsUTWEAMAI {
    public final Context o0000OoO;
    public final C8365OooOo0 o0000o;
    public final OyIbF7L6XB o0000o0;
    public final OooO0o o0000o0O;
    public final OooOOOO o0000o0o;
    public final OooO0o o0000oO0;
    public final i o0000oOO = i.VAST;
    public com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.OyIbF7L6XB o0000oOo;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public OooO(Context context, OyIbF7L6XB oyIbF7L6XB, OooO0o oooO0o, OooOOOO oooOOOO, C8365OooOo0 oooOo0, OooO0o oooO0o2) {
        super(context, oooOo0);
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "customUserEventBuilderService");
        C8255OooO0o0.OooOOO0(oooOOOO, "externalLinkHandler");
        C8255OooO0o0.OooOOO0(oooOo0, "scope");
        this.o0000OoO = context;
        this.o0000o0 = oyIbF7L6XB;
        this.o0000o0O = oooO0o;
        this.o0000o0o = oooOOOO;
        this.o0000o = oooOo0;
        this.o0000oO0 = oooO0o2;
        setTag("MolocoVastBannerView");
    }

    public final void Wja3o2vx62() {
        C7028OooOOoo oooOOoo;
        OooOOO0 oooOOO0 = getAdLoader().o0000Oo;
        if (oooOOO0 instanceof OooOO0O) {
            HISPj7KHQ7 hISPj7KHQ7 = (HISPj7KHQ7) ((OooOO0O) oooOOO0).HISPj7KHQ7;
            C6913OooO0o0 oooO0o0 = (C6913OooO0o0) getAdShowListener();
            if (oooO0o0 != null) {
                oooO0o0.HISPj7KHQ7(hISPj7KHQ7);
            }
        } else if (oooOOO0 instanceof C6861OooOO0o) {
            OooO0o oooO0o = this.o0000o0O;
            boolean z = oooO0o.HISPj7KHQ7;
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.OyIbF7L6XB Wja3o2vx62 = C8259OooOO0O.Wja3o2vx62((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.HISPj7KHQ7) ((C6861OooOO0o) oooOOO0).HISPj7KHQ7, this.o0000o0o, this.o0000OoO, this.o0000o0, z, oooO0o.Wja3o2vx62, oooO0o.eyd3OXAZgV, oooO0o.DxDJysLV5r, oooO0o.BsUTWEAMAI, oooO0o.R7N8DF4OVS, oooO0o.cWbN6pumKk);
            this.o0000oOo = Wja3o2vx62;
            setAdView((View) oooO0o.SJowARcXwM.invoke(this.o0000OoO, Wja3o2vx62));
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.OyIbF7L6XB oyIbF7L6XB = this.o0000oOo;
            if (!(oyIbF7L6XB == null || (oooOOoo = oyIbF7L6XB.o0000o0O) == null)) {
                kotlinx.coroutines.flow.BsUTWEAMAI.OooO0o(new C8462OooOOo0(oooOOoo, new h0$a(this, (C9872eyd3OXAZgV<? super h0$a>) null), 1), this.o0000o);
            }
            Wja3o2vx62.eyd3OXAZgV();
        } else {
            throw new NoWhenBranchMatchedException();
        }
    }

    public final void destroy() {
        super.destroy();
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.OyIbF7L6XB oyIbF7L6XB = this.o0000oOo;
        if (oyIbF7L6XB != null) {
            oyIbF7L6XB.destroy();
        }
        this.o0000oOo = null;
    }

    @NotNull
    public i getCreativeType() {
        return this.o0000oOO;
    }

    @NotNull
    public OooO0o getAdLoader() {
        return this.o0000oO0;
    }
}
