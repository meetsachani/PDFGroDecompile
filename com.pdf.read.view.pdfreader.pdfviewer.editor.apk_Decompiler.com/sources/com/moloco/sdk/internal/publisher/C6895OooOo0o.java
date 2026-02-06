package com.moloco.sdk.internal.publisher;

import com.moloco.sdk.acm.DxDJysLV5r;
import com.moloco.sdk.acm.HISPj7KHQ7;
import com.moloco.sdk.internal.C6860OooO0oo;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.OooO00o;
import com.moloco.sdk.internal.OooOOO;
import com.moloco.sdk.internal.client_metrics_data.a;
import com.moloco.sdk.internal.client_metrics_data.c;
import com.moloco.sdk.internal.ortb.model.C6877OooOo0o;
import com.moloco.sdk.internal.services.C6898OooO0Oo;
import com.moloco.sdk.internal.services.g$c;
import com.moloco.sdk.publisher.AdFormatType;
import com.moloco.sdk.publisher.AdShowListener;
import com.moloco.sdk.publisher.MolocoAd;
import com.moloco.sdk.publisher.MolocoAdError;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.OyIbF7L6XB;
import java.util.Locale;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineStart;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

/* renamed from: com.moloco.sdk.internal.publisher.OooOo0o  reason: case insensitive filesystem */
public final class C6895OooOo0o implements C6894OooOo0O {
    public final C6898OooO0Oo o0000OO;
    public final AdShowListener o0000OO0;
    public final OyIbF7L6XB o0000OOO;
    public final Function0 o0000OOo;
    public final OooOOO o0000Oo;
    public final Function0 o0000Oo0;
    public final OooO00o o0000OoO;
    public final AdFormatType o0000o0;

    public C6895OooOo0o(AdShowListener adShowListener, C6898OooO0Oo oooO0Oo, OyIbF7L6XB oyIbF7L6XB, Function0 function0, Function0 function02, OooOOO oooOOO, OooO00o oooO00o, AdFormatType adFormatType) {
        C8255OooO0o0.OooOOO0(oooO0Oo, "appLifecycleTrackerService");
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "customUserEventBuilderService");
        C8255OooO0o0.OooOOO0(adFormatType, "adType");
        this.o0000OO0 = adShowListener;
        this.o0000OO = oooO0Oo;
        this.o0000OOO = oyIbF7L6XB;
        this.o0000OOo = function0;
        this.o0000Oo0 = function02;
        this.o0000Oo = oooOOO;
        this.o0000OoO = oooO00o;
        this.o0000o0 = adFormatType;
    }

    public final void SJowARcXwM(C6860OooO0oo oooO0oo) {
        String str;
        C8255OooO0o0.OooOOO0(oooO0oo, "internalError");
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        MolocoLogger.debug$default(molocoLogger, "InternalAdShowListenerImpl", "onAdShowFailed: " + oooO0oo, false, 4, (Object) null);
        C6877OooOo0o oooOo0o = (C6877OooOo0o) this.o0000OOo.invoke();
        if (!(oooOo0o == null || (str = oooOo0o.DxDJysLV5r) == null)) {
            this.o0000Oo.HISPj7KHQ7(str, System.currentTimeMillis(), oooO0oo);
        }
        HISPj7KHQ7 hISPj7KHQ7 = HISPj7KHQ7.HISPj7KHQ7;
        DxDJysLV5r dxDJysLV5r = new DxDJysLV5r(a.ShowAdFailed.b());
        String b2 = c.AdType.b();
        String lowerCase = this.o0000o0.name().toLowerCase(Locale.ROOT);
        C8255OooO0o0.OooOO0o(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        dxDJysLV5r.BsUTWEAMAI(b2, lowerCase);
        String b3 = c.Reason.b();
        MolocoAdError molocoAdError = oooO0oo.HISPj7KHQ7;
        dxDJysLV5r.BsUTWEAMAI(b3, String.valueOf(molocoAdError.getErrorType()));
        HISPj7KHQ7.OooO0oO(dxDJysLV5r);
        AdShowListener adShowListener = this.o0000OO0;
        if (adShowListener != null) {
            adShowListener.onAdShowFailed(molocoAdError);
        }
    }

    public final void onAdClicked(MolocoAd molocoAd) {
        String str;
        C8255OooO0o0.OooOOO0(molocoAd, "molocoAd");
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        MolocoLogger.debug$default(molocoLogger, "InternalAdShowListenerImpl", "onAdClicked: " + molocoAd, false, 4, (Object) null);
        C6898OooO0Oo oooO0Oo = this.o0000OO;
        kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(oooO0Oo.eyd3OXAZgV, (C9869SJowARcXwM) null, (CoroutineStart) null, new g$c(oooO0Oo, (C9872eyd3OXAZgV<? super g$c>) null), 3);
        C6877OooOo0o oooOo0o = (C6877OooOo0o) this.o0000OOo.invoke();
        if (!(oooOo0o == null || (str = oooOo0o.R7N8DF4OVS) == null)) {
            this.o0000Oo.HISPj7KHQ7(str, System.currentTimeMillis(), (C6860OooO0oo) null);
        }
        HISPj7KHQ7 hISPj7KHQ7 = HISPj7KHQ7.HISPj7KHQ7;
        DxDJysLV5r dxDJysLV5r = new DxDJysLV5r(a.AdClicked.b());
        String b2 = c.AdType.b();
        String lowerCase = this.o0000o0.name().toLowerCase(Locale.ROOT);
        C8255OooO0o0.OooOO0o(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        dxDJysLV5r.BsUTWEAMAI(b2, lowerCase);
        HISPj7KHQ7.OooO0oO(dxDJysLV5r);
        AdShowListener adShowListener = this.o0000OO0;
        if (adShowListener != null) {
            adShowListener.onAdClicked(molocoAd);
        }
    }

    public final void onAdHidden(MolocoAd molocoAd) {
        String str;
        C8255OooO0o0.OooOOO0(molocoAd, "molocoAd");
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        MolocoLogger.debug$default(molocoLogger, "InternalAdShowListenerImpl", "onAdHidden: " + molocoAd, false, 4, (Object) null);
        C6877OooOo0o oooOo0o = (C6877OooOo0o) this.o0000OOo.invoke();
        if (!(oooOo0o == null || (str = oooOo0o.cWbN6pumKk) == null)) {
            this.o0000Oo.HISPj7KHQ7(str, System.currentTimeMillis(), (C6860OooO0oo) null);
        }
        AdShowListener adShowListener = this.o0000OO0;
        if (adShowListener != null) {
            adShowListener.onAdHidden(molocoAd);
        }
    }

    public final void onAdShowSuccess(MolocoAd molocoAd) {
        String str;
        C8255OooO0o0.OooOOO0(molocoAd, "molocoAd");
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        MolocoLogger.debug$default(molocoLogger, "InternalAdShowListenerImpl", "onAdShowSuccess: " + molocoAd, false, 4, (Object) null);
        C6877OooOo0o oooOo0o = (C6877OooOo0o) this.o0000OOo.invoke();
        if (!(oooOo0o == null || (str = oooOo0o.BsUTWEAMAI) == null)) {
            this.o0000Oo.HISPj7KHQ7(str, System.currentTimeMillis(), (C6860OooO0oo) null);
        }
        C6885OooO0o0 oooO0o0 = (C6885OooO0o0) this.o0000Oo0.invoke();
        if (oooO0o0 != null) {
            kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(com.moloco.sdk.internal.scheduling.HISPj7KHQ7.HISPj7KHQ7, (C9869SJowARcXwM) null, (CoroutineStart) null, new z$b(this, System.currentTimeMillis(), oooO0o0, (C9872eyd3OXAZgV<? super z$b>) null), 3);
        }
        HISPj7KHQ7 hISPj7KHQ7 = HISPj7KHQ7.HISPj7KHQ7;
        DxDJysLV5r dxDJysLV5r = new DxDJysLV5r(a.ShowAdSuccess.b());
        String b2 = c.AdType.b();
        String lowerCase = this.o0000o0.name().toLowerCase(Locale.ROOT);
        C8255OooO0o0.OooOO0o(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        dxDJysLV5r.BsUTWEAMAI(b2, lowerCase);
        HISPj7KHQ7.OooO0oO(dxDJysLV5r);
        AdShowListener adShowListener = this.o0000OO0;
        if (adShowListener != null) {
            adShowListener.onAdShowSuccess(molocoAd);
        }
    }
}
