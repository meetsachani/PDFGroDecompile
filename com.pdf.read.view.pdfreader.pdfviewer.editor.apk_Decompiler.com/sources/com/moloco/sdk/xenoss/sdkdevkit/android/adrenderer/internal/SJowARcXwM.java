package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import android.content.Context;
import com.mbridge.msdk.MBridgeConstans;
import com.moloco.sdk.internal.DxDJysLV5r;
import com.moloco.sdk.internal.ortb.model.R7N8DF4OVS;
import com.moloco.sdk.internal.services.C6902OooOO0o;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.BsUTWEAMAI;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C6914OooO0oO;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.OyIbF7L6XB;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.cWbN6pumKk;
import kotlin.Unit;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.HISPj7KHQ7;
import kotlinx.coroutines.flow.C7031OooOo0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoo0.C8492OoooOOO;
import oOOO0O0O.oO0oOoo0.C8501OooooOo;
import oOOO0O0O.oO0oOoo0.C8503Oooooo0;
import oOOO0O0O.oO0oo00O.C8577R7N8DF4OVS;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class SJowARcXwM extends BsUTWEAMAI {
    public i o000;
    public final Context o0000OoO;
    public final C6914OooO0oO o0000o;
    public final R7N8DF4OVS o0000o0;
    public final OyIbF7L6XB o0000o0O;
    public final OooOOOO o0000o0o;
    public final DxDJysLV5r o0000oO0;
    public final C8365OooOo0 o0000oOO;
    public final C6902OooOO0o o0000oOo;
    public final cWbN6pumKk o0000oo0;
    public final String o0000ooO = "AggregatedBanner";
    public final C8492OoooOOO o000O00;
    public com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.SJowARcXwM o000O000;
    public final cWbN6pumKk o000O0O;
    public BsUTWEAMAI o000O0o;
    public final C7031OooOo0o o000Oo0;
    public BsUTWEAMAI o000OoO;
    public BsUTWEAMAI o000Ooo;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SJowARcXwM(Context context, com.moloco.sdk.xenoss.sdkdevkit.android.core.services.OyIbF7L6XB oyIbF7L6XB, R7N8DF4OVS r7n8df4ovs, OyIbF7L6XB oyIbF7L6XB2, OooOOOO oooOOOO, C6914OooO0oO oooO0oO, DxDJysLV5r dxDJysLV5r, C8577R7N8DF4OVS r7n8df4ovs2, C6902OooOO0o oooOO0o, cWbN6pumKk cwbn6pumkk) {
        super(context, r7n8df4ovs2);
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "customUserEventBuilderService");
        C8255OooO0o0.OooOOO0(r7n8df4ovs, "bid");
        C8255OooO0o0.OooOOO0(oooOOOO, "externalLinkHandler");
        C8255OooO0o0.OooOOO0(oooO0oO, MBridgeConstans.EXTRA_KEY_WM);
        C8255OooO0o0.OooOOO0(dxDJysLV5r, "viewLifecycleOwner");
        C8255OooO0o0.OooOOO0(oooOO0o, "clickthroughService");
        C8255OooO0o0.OooOOO0(cwbn6pumkk, "buttonTracker");
        this.o0000OoO = context;
        this.o0000o0 = r7n8df4ovs;
        this.o0000o0O = oyIbF7L6XB2;
        this.o0000o0o = oooOOOO;
        this.o0000o = oooO0oO;
        this.o0000oO0 = dxDJysLV5r;
        this.o0000oOO = r7n8df4ovs2;
        this.o0000oOo = oooOO0o;
        this.o0000oo0 = cwbn6pumkk;
        setTag("MolocoAggregatedBannerView");
        this.o000 = null;
        this.o000O0O = new cWbN6pumKk(this, oyIbF7L6XB);
        C7031OooOo0o HISPj7KHQ7 = C8503Oooooo0.HISPj7KHQ7(Boolean.FALSE);
        this.o000Oo0 = HISPj7KHQ7;
        this.o000O00 = kotlinx.coroutines.flow.BsUTWEAMAI.eyd3OXAZgV(HISPj7KHQ7);
    }

    /* access modifiers changed from: private */
    public final BsUTWEAMAI getBannerImpl() {
        BsUTWEAMAI bsUTWEAMAI = this.o000OoO;
        if (bsUTWEAMAI != null) {
            return bsUTWEAMAI;
        }
        BsUTWEAMAI bsUTWEAMAI2 = this.o000O0o;
        return bsUTWEAMAI2 == null ? this.o000Ooo : bsUTWEAMAI2;
    }

    public final void Wja3o2vx62() {
        setAdView(getBannerImpl());
    }

    public final void destroy() {
        HISPj7KHQ7.SJowARcXwM(this.o0000oOO, (C9869SJowARcXwM) null, (CoroutineStart) null, new b$b(this, (C9872eyd3OXAZgV<? super b$b>) null), 3);
    }

    @NotNull
    public com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.DxDJysLV5r getAdLoader() {
        return this.o000O0O;
    }

    @Nullable
    public i getCreativeType() {
        return this.o000;
    }

    public final C8501OooooOo m() {
        return this.o000O00;
    }

    @Nullable
    public com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.SJowARcXwM getAdShowListener() {
        return this.o000O000;
    }

    public void setAdShowListener(@Nullable com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.SJowARcXwM sJowARcXwM) {
        Unit unit;
        this.o000O000 = sJowARcXwM;
        BsUTWEAMAI bsUTWEAMAI = this.o000OoO;
        if (bsUTWEAMAI != null) {
            bsUTWEAMAI.setAdShowListener(sJowARcXwM);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            BsUTWEAMAI bsUTWEAMAI2 = this.o000O0o;
            if (bsUTWEAMAI2 == null) {
                bsUTWEAMAI2 = this.o000Ooo;
            }
            if (bsUTWEAMAI2 != null) {
                bsUTWEAMAI2.setAdShowListener(sJowARcXwM);
            }
        }
    }
}
