package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import android.content.Context;
import com.mbridge.msdk.MBridgeConstans;
import com.moloco.sdk.acm.db.HISPj7KHQ7;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.BsUTWEAMAI;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C6914OooO0oO;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer.Wja3o2vx62;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.CoroutineStart;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoo0.C8501OooooOo;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;

/* renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooOo0o  reason: case insensitive filesystem */
public final class C6926OooOo0o extends BsUTWEAMAI {
    public final Context o0000OoO;
    public final C8365OooOo0 o0000o;
    public final C6914OooO0oO o0000o0;
    public final Wja3o2vx62 o0000o0O;
    public final C6925OooOo0O o0000o0o;
    public final HISPj7KHQ7 o0000oO0;
    public final i o0000oOO = i.STATIC;
    public final C8218SJowARcXwM o0000oOo = kotlin.HISPj7KHQ7.Wja3o2vx62(new z$a(this));

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C6926OooOo0o(Context context, C6914OooO0oO oooO0oO, Wja3o2vx62 wja3o2vx62, C6925OooOo0O oooOo0O, C8365OooOo0 oooOo0) {
        super(context, oooOo0);
        HISPj7KHQ7 hISPj7KHQ7 = new HISPj7KHQ7(12);
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(oooO0oO, MBridgeConstans.EXTRA_KEY_WM);
        C8255OooO0o0.OooOOO0(oooOo0, "scope");
        this.o0000OoO = context;
        this.o0000o0 = oooO0oO;
        this.o0000o0O = wja3o2vx62;
        this.o0000o0o = oooOo0O;
        this.o0000o = oooOo0;
        this.o0000oO0 = hISPj7KHQ7;
        setTag("MolocoStaticBannerView");
    }

    public final void Wja3o2vx62() {
        z$b z_b = new z$b(this, (C9872eyd3OXAZgV<? super z$b>) null);
        kotlinx.coroutines.HISPj7KHQ7.cWbN6pumKk(this.o0000o, EmptyCoroutineContext.INSTANCE, CoroutineStart.DEFAULT, z_b);
    }

    public final void destroy() {
        super.destroy();
        this.o0000o0O.destroy();
    }

    @NotNull
    public i getCreativeType() {
        return this.o0000oOO;
    }

    @NotNull
    public final C6914OooO0oO getWatermark() {
        return this.o0000o0;
    }

    public final C8501OooooOo m() {
        return (C8501OooooOo) this.o0000oOo.getValue();
    }

    @NotNull
    public C6925OooOo0O getAdLoader() {
        return this.o0000o0o;
    }
}
