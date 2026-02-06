package com.moloco.sdk.internal.publisher;

import com.moloco.sdk.acm.DxDJysLV5r;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.client_metrics_data.a;
import com.moloco.sdk.internal.client_metrics_data.c;
import com.moloco.sdk.internal.client_metrics_data.d;
import com.moloco.sdk.internal.ortb.HISPj7KHQ7;
import com.moloco.sdk.internal.ortb.model.C6879OooOoO0;
import com.moloco.sdk.internal.ortb.model.OooO00o;
import com.moloco.sdk.internal.ortb.model.R7N8DF4OVS;
import com.moloco.sdk.internal.services.C6901OooO0oo;
import com.moloco.sdk.publisher.AdFormatType;
import com.moloco.sdk.publisher.AdLoad;
import com.moloco.sdk.publisher.MolocoAdError;
import com.moloco.sdk.publisher.MolocoAdErrorKt;
import java.util.List;
import java.util.Locale;
import kotlin.Result;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineStart;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8374OooOooO;
import oOOO0O0O.oO0oOoO0.o0ooOOo;
import oOOO0O0O.oO0oo00O.C8562OooO0oo;
import oOOO0O0O.oO0oo00O.C8577R7N8DF4OVS;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class SJowARcXwM implements AdLoad {
    public final String o0000OO;
    public final Function1 o0000OO0;
    public final Function1 o0000OOO;
    public final HISPj7KHQ7 o0000OOo;
    public final AdFormatType o0000Oo;
    public final OooOOO0 o0000Oo0;
    public final C6901OooO0oo o0000OoO;
    public OooO00o o0000o;
    public final C8577R7N8DF4OVS o0000o0;
    public boolean o0000o0O;
    public String o0000o0o;
    public final com.moloco.sdk.acm.SJowARcXwM o0000oO0 = com.moloco.sdk.acm.HISPj7KHQ7.OooO(d.LoadAd.b());
    public o0ooOOo o0000oOO;

    public SJowARcXwM(C8577R7N8DF4OVS r7n8df4ovs, Function1 function1, String str, Function1 function12, HISPj7KHQ7 hISPj7KHQ7, OooOOO0 oooOOO0, AdFormatType adFormatType, C6901OooO0oo oooO0oo) {
        C8255OooO0o0.OooOOO0(str, "adUnitId");
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "parseBidResponse");
        C8255OooO0o0.OooOOO0(adFormatType, "adFormatType");
        C8255OooO0o0.OooOOO0(oooO0oo, "webViewChecker");
        this.o0000OO0 = function1;
        this.o0000OO = str;
        this.o0000OOO = function12;
        this.o0000OOo = hISPj7KHQ7;
        this.o0000Oo0 = oooOOO0;
        this.o0000Oo = adFormatType;
        this.o0000OoO = oooO0oo;
        int i = C8374OooOooO.HISPj7KHQ7;
        this.o0000o0 = new C8577R7N8DF4OVS(r7n8df4ovs.getCoroutineContext().plus(C8562OooO0oo.HISPj7KHQ7));
        com.moloco.sdk.acm.HISPj7KHQ7 hISPj7KHQ72 = com.moloco.sdk.acm.HISPj7KHQ7.HISPj7KHQ7;
    }

    public static final R7N8DF4OVS HISPj7KHQ7(SJowARcXwM sJowARcXwM, OooO00o oooO00o) {
        List list;
        C6879OooOoO0 oooOoO0;
        List list2;
        sJowARcXwM.getClass();
        if (oooO00o == null || (list = oooO00o.HISPj7KHQ7) == null || (oooOoO0 = (C6879OooOoO0) list.get(0)) == null || (list2 = oooOoO0.HISPj7KHQ7) == null) {
            return null;
        }
        return (R7N8DF4OVS) list2.get(0);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v3, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v3, resolved type: java.lang.String} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0037  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x005a  */
    /* JADX WARNING: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object Wja3o2vx62(com.moloco.sdk.internal.publisher.SJowARcXwM r4, java.lang.String r5, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r6) {
        /*
            r4.getClass()
            boolean r0 = r6 instanceof com.moloco.sdk.internal.publisher.d$c
            if (r0 == 0) goto L_0x0016
            r0 = r6
            com.moloco.sdk.internal.publisher.d$c r0 = (com.moloco.sdk.internal.publisher.d$c) r0
            int r1 = r0.d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0016
            int r1 = r1 - r2
            r0.d = r1
            goto L_0x001b
        L_0x0016:
            com.moloco.sdk.internal.publisher.d$c r0 = new com.moloco.sdk.internal.publisher.d$c
            r0.<init>(r4, r6)
        L_0x001b:
            java.lang.Object r6 = r0.f6311b
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.d
            r3 = 1
            if (r2 == 0) goto L_0x0037
            if (r2 != r3) goto L_0x002f
            java.lang.Object r4 = r0.a
            r5 = r4
            java.lang.String r5 = (java.lang.String) r5
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            goto L_0x0054
        L_0x002f:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L_0x0037:
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            r0.a = r5
            r0.d = r3
            com.moloco.sdk.internal.publisher.OooOOO0 r4 = r4.o0000Oo0
            r4.getClass()
            kotlinx.coroutines.eyd3OXAZgV r6 = oOOO0O0O.oO0oOoO0.C8374OooOooO.HISPj7KHQ7()
            com.moloco.sdk.internal.publisher.n$b r2 = new com.moloco.sdk.internal.publisher.n$b
            r3 = 0
            r2.<init>(r4, r5, r3)
            java.lang.Object r6 = kotlinx.coroutines.HISPj7KHQ7.OooO0Oo(r6, r2, r0)
            if (r6 != r1) goto L_0x0054
            goto L_0x005b
        L_0x0054:
            r1 = r6
            java.lang.String r1 = (java.lang.String) r1
            if (r1 == 0) goto L_0x005a
            goto L_0x005b
        L_0x005a:
            r1 = r5
        L_0x005b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.publisher.SJowARcXwM.Wja3o2vx62(com.moloco.sdk.internal.publisher.SJowARcXwM, java.lang.String, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public final boolean isLoaded() {
        return this.o0000o0O;
    }

    public final void load(String str, AdLoad.Listener listener) {
        C8255OooO0o0.OooOOO0(str, "bidResponseJson");
        Throwable r0 = Result.m4394exceptionOrNullimpl(this.o0000OoO.HISPj7KHQ7());
        if (r0 != null) {
            MolocoLogger.INSTANCE.error("AdLoad", OooOOO0.OooO0o0(r0, new StringBuilder("WebView Error: ")), r0, true);
            if (listener != null) {
                listener.onAdLoadFailed(MolocoAdErrorKt.createAdErrorInfo(this.o0000OO, MolocoAdError.ErrorType.AD_LOAD_WEBVIEW_FAILED));
                return;
            }
            return;
        }
        com.moloco.sdk.service_locator.SJowARcXwM.Wja3o2vx62().getClass();
        long currentTimeMillis = System.currentTimeMillis();
        MolocoLogger.debug$default(MolocoLogger.INSTANCE, "AdLoadImpl", "load() called with bidResponseJson: ".concat(str), false, 4, (Object) null);
        this.o0000oO0.DxDJysLV5r();
        com.moloco.sdk.acm.HISPj7KHQ7 hISPj7KHQ7 = com.moloco.sdk.acm.HISPj7KHQ7.HISPj7KHQ7;
        DxDJysLV5r dxDJysLV5r = new DxDJysLV5r(a.LoadAdAttempt.b());
        String b2 = c.AdType.b();
        String lowerCase = this.o0000Oo.name().toLowerCase(Locale.ROOT);
        C8255OooO0o0.OooOO0o(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        dxDJysLV5r.BsUTWEAMAI(b2, lowerCase);
        com.moloco.sdk.acm.HISPj7KHQ7.OooO0oO(dxDJysLV5r);
        kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(this.o0000o0, (C9869SJowARcXwM) null, (CoroutineStart) null, new d$b(this, str, listener, currentTimeMillis, (C9872eyd3OXAZgV<? super d$b>) null), 3);
    }
}
