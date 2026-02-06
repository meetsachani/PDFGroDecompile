package com.google.ads.mediation.line;

import com.five_corp.ad.FiveAdNativeEventListener;
import com.five_corp.ad.internal.l;
import com.google.android.gms.ads.mediation.MediationNativeAdCallback;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o0OO0Ooo.OooO0OO;
import oOOO0O0O.o0OO0o00.C3982OooO0o0;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "com.google.ads.mediation.line.LineNativeAd$loadRtbAd$1$onLoad$1", f = "LineNativeAd.kt", l = {102}, m = "invokeSuspend")
public final class LineNativeAd$loadRtbAd$1$onLoad$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    int label;
    final /* synthetic */ LineNativeAd this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public LineNativeAd$loadRtbAd$1$onLoad$1(LineNativeAd lineNativeAd, C9872eyd3OXAZgV<? super LineNativeAd$loadRtbAd$1$onLoad$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.this$0 = lineNativeAd;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new LineNativeAd$loadRtbAd$1$onLoad$1(this.this$0, eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            LineNativeAd lineNativeAd = this.this$0;
            this.label = 1;
            if (lineNativeAd.mapNativeAd(this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        LineNativeAd lineNativeAd2 = this.this$0;
        lineNativeAd2.mediationNativeAdCallback = (MediationNativeAdCallback) lineNativeAd2.mediationNativeAdLoadCallback.onSuccess(this.this$0);
        OooO0OO access$getNativeAd$p = this.this$0.nativeAd;
        if (access$getNativeAd$p != null) {
            LineNativeAd lineNativeAd3 = this.this$0;
            oOOO0O0O.o0OO0o00.Wja3o2vx62 wja3o2vx62 = new oOOO0O0O.o0OO0o00.Wja3o2vx62(lineNativeAd3, access$getNativeAd$p, 3);
            C3982OooO0o0 oooO0o0 = access$getNativeAd$p.o0000Oo0;
            oooO0o0.DxDJysLV5r.set(wja3o2vx62);
            oooO0o0.R7N8DF4OVS.set(l.a((FiveAdNativeEventListener) lineNativeAd3, access$getNativeAd$p));
            return Unit.INSTANCE;
        }
        C8255OooO0o0.Ooooo00("nativeAd");
        throw null;
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((LineNativeAd$loadRtbAd$1$onLoad$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
