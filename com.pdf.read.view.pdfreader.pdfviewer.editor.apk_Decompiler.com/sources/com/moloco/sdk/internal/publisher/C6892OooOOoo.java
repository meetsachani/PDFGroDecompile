package com.moloco.sdk.internal.publisher;

import android.content.Context;
import com.moloco.sdk.acm.DxDJysLV5r;
import com.moloco.sdk.acm.SJowARcXwM;
import com.moloco.sdk.internal.C6860OooO0oo;
import com.moloco.sdk.internal.client_metrics_data.a;
import com.moloco.sdk.internal.client_metrics_data.c;
import com.moloco.sdk.internal.client_metrics_data.d;
import com.moloco.sdk.internal.ortb.model.Wja3o2vx62;
import com.moloco.sdk.internal.services.C6898OooO0Oo;
import com.moloco.sdk.internal.services.C6901OooO0oo;
import com.moloco.sdk.publisher.AdFormatType;
import com.moloco.sdk.publisher.AdLoad;
import com.moloco.sdk.publisher.AdShowListener;
import com.moloco.sdk.publisher.FullscreenAd;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C6914OooO0oO;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.HISPj7KHQ7;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.C6920OooOOOo;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooOOOO;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.OyIbF7L6XB;
import com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.R7N8DF4OVS;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineStart;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8374OooOooO;
import oOOO0O0O.oO0oo00O.C8562OooO0oo;
import oOOO0O0O.oO0oo00O.C8577R7N8DF4OVS;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

/* renamed from: com.moloco.sdk.internal.publisher.OooOOoo  reason: case insensitive filesystem */
public final class C6892OooOOoo implements FullscreenAd, OooOOOO {
    public Wja3o2vx62 o000;
    public final C6898OooO0Oo o0000OO;
    public final Context o0000OO0;
    public final OyIbF7L6XB o0000OOO;
    public final String o0000OOo;
    public final OooOOOO o0000Oo;
    public final R7N8DF4OVS o0000Oo0;
    public final Function1 o0000OoO;
    public final HISPj7KHQ7 o0000o;
    public final C6889OooOOOo o0000o0;
    public final AdFormatType o0000o0O;
    public final C6914OooO0oO o0000o0o;
    public final C8577R7N8DF4OVS o0000oO0;
    public final SJowARcXwM o0000oOO;
    public SJowARcXwM o0000oOo;
    public final SJowARcXwM o0000oo0;
    public com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.OyIbF7L6XB o0000ooO;
    public Function1 o000O000;

    public C6892OooOOoo(Context context, C6898OooO0Oo oooO0Oo, OyIbF7L6XB oyIbF7L6XB, String str, R7N8DF4OVS r7n8df4ovs, C6920OooOOOo oooOOOo, Function1 function1, C6889OooOOOo oooOOOo2, AdFormatType adFormatType, HISPj7KHQ7 hISPj7KHQ7, HISPj7KHQ7 hISPj7KHQ72) {
        Function1 function12 = function1;
        AdFormatType adFormatType2 = adFormatType;
        HISPj7KHQ7 hISPj7KHQ73 = hISPj7KHQ72;
        C8255OooO0o0.OooOOO0(oooO0Oo, "appLifecycleTrackerService");
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "customUserEventBuilderService");
        C8255OooO0o0.OooOOO0(str, "adUnitId");
        C8255OooO0o0.OooOOO0(r7n8df4ovs, "persistentHttpRequest");
        C8255OooO0o0.OooOOO0(function12, "generateAggregatedOptions");
        C8255OooO0o0.OooOOO0(adFormatType2, "adFormatType");
        this.o0000OO0 = context;
        this.o0000OO = oooO0Oo;
        this.o0000OOO = oyIbF7L6XB;
        this.o0000OOo = str;
        this.o0000Oo0 = r7n8df4ovs;
        this.o0000Oo = oooOOOo;
        this.o0000OoO = function12;
        this.o0000o0 = oooOOOo2;
        this.o0000o0O = adFormatType2;
        this.o0000o0o = hISPj7KHQ7;
        this.o0000o = hISPj7KHQ73;
        int i = C8374OooOooO.HISPj7KHQ7;
        C8577R7N8DF4OVS HISPj7KHQ7 = C6887OooO0oo.HISPj7KHQ7(C8562OooO0oo.HISPj7KHQ7);
        this.o0000oO0 = HISPj7KHQ7;
        com.moloco.sdk.acm.HISPj7KHQ7 hISPj7KHQ74 = com.moloco.sdk.acm.HISPj7KHQ7.HISPj7KHQ7;
        SJowARcXwM OooO = com.moloco.sdk.acm.HISPj7KHQ7.OooO(d.CreateToLoad.b());
        String b2 = c.AdType.b();
        String lowerCase = adFormatType.name().toLowerCase(Locale.ROOT);
        C8255OooO0o0.OooOO0o(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        OooO.R7N8DF4OVS(b2, lowerCase);
        this.o0000oOO = OooO;
        this.o0000oo0 = C4651Wja3o2vx62.Wja3o2vx62(HISPj7KHQ7, new u$a(hISPj7KHQ73), str, new u$b(this), adFormatType, (C6901OooO0oo) com.moloco.sdk.service_locator.HISPj7KHQ7.HISPj7KHQ7.getValue());
        this.o0000ooO = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.OyIbF7L6XB) function12.invoke(null);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0025, code lost:
        if (((java.lang.Boolean) r1.getValue()).booleanValue() == true) goto L_0x0029;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void HISPj7KHQ7(com.moloco.sdk.internal.C6860OooO0oo r5) {
        /*
            r4 = this;
            com.moloco.sdk.internal.publisher.OooOOOo r0 = r4.o0000o0
            java.lang.Object r1 = r0.DxDJysLV5r
            oOOO0O0O.oO0oOoO0.OoooOoO r1 = (oOOO0O0O.oO0oOoO0.C8395OoooOoO) r1
            r2 = 0
            if (r1 == 0) goto L_0x000c
            r1.Wja3o2vx62(r2)
        L_0x000c:
            r0.DxDJysLV5r = r2
            java.lang.Object r1 = r0.HISPj7KHQ7
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.OooO0OO r1 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.OooO0OO) r1
            if (r1 == 0) goto L_0x0028
            oOOO0O0O.oO0oOoo0.OooooOo r1 = r1.m()
            if (r1 == 0) goto L_0x0028
            java.lang.Object r1 = r1.getValue()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            r3 = 1
            if (r1 != r3) goto L_0x0028
            goto L_0x0029
        L_0x0028:
            r3 = 0
        L_0x0029:
            java.lang.Object r1 = r0.HISPj7KHQ7
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.OooO0OO r1 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.OooO0OO) r1
            if (r1 == 0) goto L_0x0032
            r1.destroy()
        L_0x0032:
            r0.HISPj7KHQ7 = r2
            java.lang.Object r1 = r0.BsUTWEAMAI
            com.moloco.sdk.internal.publisher.OooOo0O r1 = (com.moloco.sdk.internal.publisher.C6894OooOo0O) r1
            r0.BsUTWEAMAI = r2
            if (r5 == 0) goto L_0x0041
            if (r1 == 0) goto L_0x0041
            r1.SJowARcXwM(r5)
        L_0x0041:
            if (r3 == 0) goto L_0x004f
            if (r1 == 0) goto L_0x004f
            java.lang.String r5 = r4.o0000OOo
            r3 = 2
            com.moloco.sdk.publisher.MolocoAd r5 = com.moloco.sdk.publisher.MolocoAdKt.createAdInfo$default(r5, r2, r3, r2)
            r1.onAdHidden(r5)
        L_0x004f:
            r0.Wja3o2vx62 = r2
            r0.eyd3OXAZgV = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.publisher.C6892OooOOoo.HISPj7KHQ7(com.moloco.sdk.internal.OooO0oo):void");
    }

    public final void destroy() {
        C6887OooO0oo.OooO0oo(this.o0000oO0, (CancellationException) null);
        HISPj7KHQ7((C6860OooO0oo) null);
        this.o000O000 = null;
    }

    public final boolean isLoaded() {
        return this.o0000oo0.o0000o0O;
    }

    public final void load(String str, AdLoad.Listener listener) {
        C8255OooO0o0.OooOOO0(str, "bidResponseJson");
        com.moloco.sdk.acm.HISPj7KHQ7 hISPj7KHQ7 = com.moloco.sdk.acm.HISPj7KHQ7.HISPj7KHQ7;
        com.moloco.sdk.acm.HISPj7KHQ7.OooO0oo(this.o0000oOO);
        this.o0000oOo = com.moloco.sdk.acm.HISPj7KHQ7.OooO(d.LoadToShow.b());
        kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(this.o0000oO0, (C9869SJowARcXwM) null, (CoroutineStart) null, new u$d(this, str, listener, (C9872eyd3OXAZgV<? super u$d>) null), 3);
    }

    public final void setCreateAdObjectStartTime(long j) {
        this.o0000o.o0000OOO = j;
    }

    public final void show(AdShowListener adShowListener) {
        SJowARcXwM sJowARcXwM = this.o0000oOo;
        AdFormatType adFormatType = this.o0000o0O;
        if (sJowARcXwM != null) {
            com.moloco.sdk.acm.HISPj7KHQ7 hISPj7KHQ7 = com.moloco.sdk.acm.HISPj7KHQ7.HISPj7KHQ7;
            String b2 = c.AdType.b();
            String lowerCase = adFormatType.name().toLowerCase(Locale.ROOT);
            C8255OooO0o0.OooOO0o(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
            sJowARcXwM.R7N8DF4OVS(b2, lowerCase);
            com.moloco.sdk.acm.HISPj7KHQ7.OooO0oo(sJowARcXwM);
        }
        com.moloco.sdk.acm.HISPj7KHQ7 hISPj7KHQ72 = com.moloco.sdk.acm.HISPj7KHQ7.HISPj7KHQ7;
        DxDJysLV5r dxDJysLV5r = new DxDJysLV5r(a.ShowAdAttempt.b());
        String b3 = c.AdType.b();
        String lowerCase2 = adFormatType.name().toLowerCase(Locale.ROOT);
        C8255OooO0o0.OooOO0o(lowerCase2, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        dxDJysLV5r.BsUTWEAMAI(b3, lowerCase2);
        com.moloco.sdk.acm.HISPj7KHQ7.OooO0oO(dxDJysLV5r);
        kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(this.o0000oO0, (C9869SJowARcXwM) null, (CoroutineStart) null, new u$g(adShowListener, this, (C9872eyd3OXAZgV<? super u$g>) null), 3);
    }
}
