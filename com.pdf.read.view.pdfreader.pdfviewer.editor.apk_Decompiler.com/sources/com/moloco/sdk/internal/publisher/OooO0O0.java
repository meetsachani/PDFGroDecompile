package com.moloco.sdk.internal.publisher;

import com.facebook.login.LoginLogger;
import com.moloco.sdk.acm.DxDJysLV5r;
import com.moloco.sdk.acm.HISPj7KHQ7;
import com.moloco.sdk.acm.SJowARcXwM;
import com.moloco.sdk.internal.C6860OooO0oo;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.OooOOO;
import com.moloco.sdk.internal.client_metrics_data.a;
import com.moloco.sdk.internal.client_metrics_data.c;
import com.moloco.sdk.internal.ortb.model.C6877OooOo0o;
import com.moloco.sdk.publisher.AdFormatType;
import com.moloco.sdk.publisher.AdLoad;
import com.moloco.sdk.publisher.MolocoAd;
import com.moloco.sdk.publisher.MolocoAdError;
import java.util.Locale;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class OooO0O0 implements C6893OooOo0 {
    public final AdFormatType DxDJysLV5r;
    public final AdLoad.Listener HISPj7KHQ7;
    public final OooOOO Wja3o2vx62;
    public final SJowARcXwM eyd3OXAZgV;

    public OooO0O0(AdLoad.Listener listener, OooOOO oooOOO, SJowARcXwM sJowARcXwM, AdFormatType adFormatType) {
        C8255OooO0o0.OooOOO0(oooOOO, "sdkEventUrlTracker");
        C8255OooO0o0.OooOOO0(sJowARcXwM, "acmLoadTimerEvent");
        C8255OooO0o0.OooOOO0(adFormatType, "adFormatType");
        this.HISPj7KHQ7 = listener;
        this.Wja3o2vx62 = oooOOO;
        this.eyd3OXAZgV = sJowARcXwM;
        this.DxDJysLV5r = adFormatType;
    }

    public final void HISPj7KHQ7(C6860OooO0oo oooO0oo, C6877OooOo0o oooOo0o) {
        String str;
        C8255OooO0o0.OooOOO0(oooO0oo, "internalError");
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        MolocoLogger.info$default(molocoLogger, "AdLoadListenerTrackerImpl", "onAdLoadFailed: " + oooO0oo, (Throwable) null, false, 12, (Object) null);
        if (!(oooOo0o == null || (str = oooOo0o.Wja3o2vx62) == null)) {
            this.Wja3o2vx62.HISPj7KHQ7(str, System.currentTimeMillis(), oooO0oo);
        }
        HISPj7KHQ7 hISPj7KHQ7 = HISPj7KHQ7.HISPj7KHQ7;
        String b2 = c.Result.b();
        SJowARcXwM sJowARcXwM = this.eyd3OXAZgV;
        sJowARcXwM.R7N8DF4OVS(b2, LoginLogger.EVENT_EXTRAS_FAILURE);
        c cVar = c.Reason;
        String b3 = cVar.b();
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.HISPj7KHQ7 hISPj7KHQ72 = oooO0oo.Wja3o2vx62;
        sJowARcXwM.R7N8DF4OVS(b3, hISPj7KHQ72.a());
        c cVar2 = c.AdType;
        String b4 = cVar2.b();
        AdFormatType adFormatType = this.DxDJysLV5r;
        String name = adFormatType.name();
        Locale locale = Locale.ROOT;
        String lowerCase = name.toLowerCase(locale);
        C8255OooO0o0.OooOO0o(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        sJowARcXwM.R7N8DF4OVS(b4, lowerCase);
        HISPj7KHQ7.OooO0oo(sJowARcXwM);
        DxDJysLV5r dxDJysLV5r = new DxDJysLV5r(a.LoadAdFailed.b());
        MolocoAdError molocoAdError = oooO0oo.HISPj7KHQ7;
        dxDJysLV5r.BsUTWEAMAI("network", molocoAdError.getNetworkName());
        dxDJysLV5r.BsUTWEAMAI(cVar.b(), hISPj7KHQ72.a());
        String b5 = cVar2.b();
        String lowerCase2 = adFormatType.name().toLowerCase(locale);
        C8255OooO0o0.OooOO0o(lowerCase2, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        dxDJysLV5r.BsUTWEAMAI(b5, lowerCase2);
        HISPj7KHQ7.OooO0oO(dxDJysLV5r);
        AdLoad.Listener listener = this.HISPj7KHQ7;
        if (listener != null) {
            listener.onAdLoadFailed(molocoAdError);
        }
    }

    public final void Wja3o2vx62(MolocoAd molocoAd, long j, C6877OooOo0o oooOo0o) {
        String str;
        C8255OooO0o0.OooOOO0(molocoAd, "molocoAd");
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        MolocoLogger.info$default(molocoLogger, "AdLoadListenerTrackerImpl", "onAdLoadStarted: " + molocoAd + ", " + j, (Throwable) null, false, 12, (Object) null);
        if (oooOo0o != null && (str = oooOo0o.HISPj7KHQ7) != null) {
            this.Wja3o2vx62.HISPj7KHQ7(str, j, (C6860OooO0oo) null);
        }
    }

    public final void eyd3OXAZgV(MolocoAd molocoAd, C6877OooOo0o oooOo0o) {
        String str;
        C8255OooO0o0.OooOOO0(molocoAd, "molocoAd");
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        MolocoLogger.info$default(molocoLogger, "AdLoadListenerTrackerImpl", "onAdLoadSuccess: " + molocoAd, (Throwable) null, false, 12, (Object) null);
        if (!(oooOo0o == null || (str = oooOo0o.eyd3OXAZgV) == null)) {
            this.Wja3o2vx62.HISPj7KHQ7(str, System.currentTimeMillis(), (C6860OooO0oo) null);
        }
        HISPj7KHQ7 hISPj7KHQ7 = HISPj7KHQ7.HISPj7KHQ7;
        String b2 = c.Result.b();
        SJowARcXwM sJowARcXwM = this.eyd3OXAZgV;
        sJowARcXwM.R7N8DF4OVS(b2, "success");
        c cVar = c.AdType;
        String b3 = cVar.b();
        AdFormatType adFormatType = this.DxDJysLV5r;
        String name = adFormatType.name();
        Locale locale = Locale.ROOT;
        String lowerCase = name.toLowerCase(locale);
        C8255OooO0o0.OooOO0o(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        sJowARcXwM.R7N8DF4OVS(b3, lowerCase);
        HISPj7KHQ7.OooO0oo(sJowARcXwM);
        DxDJysLV5r dxDJysLV5r = new DxDJysLV5r(a.LoadAdSuccess.b());
        String b4 = cVar.b();
        String lowerCase2 = adFormatType.name().toLowerCase(locale);
        C8255OooO0o0.OooOO0o(lowerCase2, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        dxDJysLV5r.BsUTWEAMAI(b4, lowerCase2);
        HISPj7KHQ7.OooO0oO(dxDJysLV5r);
        AdLoad.Listener listener = this.HISPj7KHQ7;
        if (listener != null) {
            listener.onAdLoadSuccess(molocoAd);
        }
    }
}
