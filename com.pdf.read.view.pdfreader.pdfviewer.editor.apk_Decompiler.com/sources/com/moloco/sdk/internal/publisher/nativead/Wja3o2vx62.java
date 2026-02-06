package com.moloco.sdk.internal.publisher.nativead;

import androidx.compose.ui.platform.OooO00o;
import com.moloco.sdk.acm.SJowARcXwM;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.client_metrics_data.d;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import com.moloco.sdk.internal.publisher.HISPj7KHQ7;
import com.moloco.sdk.internal.publisher.OooOOOO;
import com.moloco.sdk.internal.publisher.nativead.model.cWbN6pumKk;
import com.moloco.sdk.internal.publisher.nativead.ui.eyd3OXAZgV;
import com.moloco.sdk.internal.services.C6898OooO0Oo;
import com.moloco.sdk.publisher.AdFormatType;
import com.moloco.sdk.publisher.AdLoad;
import com.moloco.sdk.publisher.MolocoAdKt;
import com.moloco.sdk.publisher.NativeAd;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.C6920OooOOOo;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.OyIbF7L6XB;
import com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.R7N8DF4OVS;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlinx.coroutines.CoroutineStart;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8374OooOooO;
import oOOO0O0O.oO0oOoO0.o0ooOOo;
import oOOO0O0O.oO0oo00O.C8562OooO0oo;
import oOOO0O0O.oO0oo00O.C8577R7N8DF4OVS;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class Wja3o2vx62 implements NativeAd, OooOOOO {
    public final DxDJysLV5r o0000OO;
    public final String o0000OO0;
    public final HISPj7KHQ7 o0000OOO;
    public final C6898OooO0Oo o0000OOo;
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooOOOO o0000Oo;
    public final OyIbF7L6XB o0000Oo0;
    public final R7N8DF4OVS o0000OoO;
    public final C8577R7N8DF4OVS o0000o;
    public final HISPj7KHQ7 o0000o0;
    public NativeAd.InteractionListener o0000o0O;
    public final AdFormatType o0000o0o = AdFormatType.NATIVE;
    public final SJowARcXwM o0000oO0;
    public R7N8DF4OVS o0000oOO;
    public o0ooOOo o0000oOo;

    public Wja3o2vx62(String str, DxDJysLV5r dxDJysLV5r, HISPj7KHQ7 hISPj7KHQ7, C6898OooO0Oo oooO0Oo, OyIbF7L6XB oyIbF7L6XB, C6920OooOOOo oooOOOo, R7N8DF4OVS r7n8df4ovs, HISPj7KHQ7 hISPj7KHQ72) {
        C8255OooO0o0.OooOOO0(str, "adUnitId");
        C8255OooO0o0.OooOOO0(oooO0Oo, "appLifecycleTrackerService");
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "customUserEventBuilderService");
        C8255OooO0o0.OooOOO0(r7n8df4ovs, "persistentHttpRequest");
        this.o0000OO0 = str;
        this.o0000OO = dxDJysLV5r;
        this.o0000OOO = hISPj7KHQ7;
        this.o0000OOo = oooO0Oo;
        this.o0000Oo0 = oyIbF7L6XB;
        this.o0000Oo = oooOOOo;
        this.o0000OoO = r7n8df4ovs;
        this.o0000o0 = hISPj7KHQ72;
        int i = C8374OooOooO.HISPj7KHQ7;
        this.o0000o = C6887OooO0oo.HISPj7KHQ7(C8562OooO0oo.HISPj7KHQ7);
        com.moloco.sdk.acm.HISPj7KHQ7 hISPj7KHQ73 = com.moloco.sdk.acm.HISPj7KHQ7.HISPj7KHQ7;
        this.o0000oO0 = com.moloco.sdk.acm.HISPj7KHQ7.OooO(d.LoadAd.b());
    }

    public final void destroy() {
        C6887OooO0oo.OooO0oo(this.o0000o, (CancellationException) null);
        HISPj7KHQ7 hISPj7KHQ7 = this.o0000OOO;
        eyd3OXAZgV eyd3oxazgv = hISPj7KHQ7.OooO00o;
        if (eyd3oxazgv != null) {
            eyd3oxazgv.o0000OO0.destroy();
            eyd3oxazgv.removeAllViews();
            OooO00o oooO00o = eyd3oxazgv.o0000OOO;
            if (oooO00o != null) {
                oooO00o.DxDJysLV5r();
            }
            eyd3oxazgv.o0000OOO = null;
        }
        hISPj7KHQ7.OooO00o = null;
        this.o0000o0O = null;
    }

    public final NativeAd.Assets getAssets() {
        return this.o0000OOO;
    }

    public final NativeAd.InteractionListener getInteractionListener() {
        return this.o0000o0O;
    }

    public final void handleGeneralAdClick() {
        NativeAd.InteractionListener interactionListener = this.o0000o0O;
        if (interactionListener != null) {
            interactionListener.onGeneralClickHandled();
        }
        R7N8DF4OVS r7n8df4ovs = this.o0000oOO;
        if (r7n8df4ovs != null) {
            cWbN6pumKk cwbn6pumkk = r7n8df4ovs.eyd3OXAZgV.Wja3o2vx62;
            if (cwbn6pumkk != null) {
                BsUTWEAMAI bsUTWEAMAI = r7n8df4ovs.R7N8DF4OVS;
                bsUTWEAMAI.getClass();
                List<String> list = cwbn6pumkk.Wja3o2vx62;
                C8255OooO0o0.OooOOO0(list, "urls");
                for (String str : list) {
                    LinkedHashSet linkedHashSet = (LinkedHashSet) bsUTWEAMAI.o0000Oo0;
                    if (!linkedHashSet.contains(str)) {
                        ((com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.cWbN6pumKk) ((R7N8DF4OVS) bsUTWEAMAI.o0000OOo)).a(str);
                        linkedHashSet.add(str);
                    }
                }
                ((C6920OooOOOo) r7n8df4ovs.DxDJysLV5r).HISPj7KHQ7(cwbn6pumkk.HISPj7KHQ7);
            }
            r7n8df4ovs.BsUTWEAMAI.onAdClicked(MolocoAdKt.createAdInfo$default(r7n8df4ovs.HISPj7KHQ7, (Float) null, 2, (Object) null));
        }
    }

    public final void handleImpression() {
        NativeAd.InteractionListener interactionListener = this.o0000o0O;
        if (interactionListener != null) {
            interactionListener.onImpressionHandled();
        }
        R7N8DF4OVS r7n8df4ovs = this.o0000oOO;
        if (r7n8df4ovs != null) {
            BsUTWEAMAI bsUTWEAMAI = r7n8df4ovs.R7N8DF4OVS;
            List<String> list = (List) bsUTWEAMAI.o0000OO;
            R7N8DF4OVS r7n8df4ovs2 = (R7N8DF4OVS) bsUTWEAMAI.o0000OOo;
            if (list != null) {
                for (String a : list) {
                    ((com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.cWbN6pumKk) r7n8df4ovs2).a(a);
                }
            }
            bsUTWEAMAI.o0000OO = null;
            List<com.moloco.sdk.internal.publisher.nativead.model.R7N8DF4OVS> list2 = (List) bsUTWEAMAI.o0000OOO;
            if (list2 != null) {
                for (com.moloco.sdk.internal.publisher.nativead.model.R7N8DF4OVS r7n8df4ovs3 : list2) {
                    String str = r7n8df4ovs3.eyd3OXAZgV;
                    if (str != null && r7n8df4ovs3.HISPj7KHQ7 == 1 && r7n8df4ovs3.Wja3o2vx62 == 1) {
                        ((com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.cWbN6pumKk) r7n8df4ovs2).a(str);
                    }
                }
            }
            bsUTWEAMAI.o0000OOO = null;
            r7n8df4ovs.BsUTWEAMAI.onAdShowSuccess(MolocoAdKt.createAdInfo$default(r7n8df4ovs.HISPj7KHQ7, (Float) null, 2, (Object) null));
        }
    }

    public final boolean isLoaded() {
        return this.o0000OOO.cWbN6pumKk != null;
    }

    public final synchronized void load(String str, AdLoad.Listener listener) {
        C8255OooO0o0.OooOOO0(str, "bidResponseJson");
        o0ooOOo o0ooooo = this.o0000oOo;
        if (o0ooooo != null && o0ooooo.isActive()) {
            MolocoLogger.warn$default(MolocoLogger.INSTANCE, "NativeAdImpl", "load() called while another load operation is in progress. Ignoring this call.", (Throwable) null, false, 12, (Object) null);
        } else if (isLoaded()) {
            MolocoLogger.warn$default(MolocoLogger.INSTANCE, "NativeAdImpl", "load() called but ad is already loaded. Ignoring this call.", (Throwable) null, false, 12, (Object) null);
        } else {
            this.o0000oOo = kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(this.o0000o, (C9869SJowARcXwM) null, (CoroutineStart) null, new b$b(this, listener, str, (C9872eyd3OXAZgV<? super b$b>) null), 3);
        }
    }

    public final void setCreateAdObjectStartTime(long j) {
        this.o0000o0.o0000OOO = j;
    }

    public final void setInteractionListener(NativeAd.InteractionListener interactionListener) {
        this.o0000o0O = interactionListener;
    }
}
