package com.google.ads.mediation.line;

import android.util.Log;
import com.google.android.gms.ads.AdError;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o0OO.DxDJysLV5r;
import oOOO0O0O.o0OO0Ooo.OooO0OO;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "com.google.ads.mediation.line.LineNativeAd$mapNativeAd$2", f = "LineNativeAd.kt", l = {125}, m = "invokeSuspend")
public final class LineNativeAd$mapNativeAd$2 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    int label;
    final /* synthetic */ LineNativeAd this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public LineNativeAd$mapNativeAd$2(LineNativeAd lineNativeAd, C9872eyd3OXAZgV<? super LineNativeAd$mapNativeAd$2> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.this$0 = lineNativeAd;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new LineNativeAd$mapNativeAd$2(this.this$0, eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        String str;
        String str2;
        String str3;
        String str4;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            LineNativeAd lineNativeAd = this.this$0;
            OooO0OO access$getNativeAd$p = lineNativeAd.nativeAd;
            if (access$getNativeAd$p != null) {
                DxDJysLV5r HISPj7KHQ7 = access$getNativeAd$p.HISPj7KHQ7();
                String str5 = "";
                if (HISPj7KHQ7 == null || (str = HISPj7KHQ7.HISPj7KHQ7.OooO0oO) == null) {
                    str = str5;
                }
                lineNativeAd.setHeadline(str);
                LineNativeAd lineNativeAd2 = this.this$0;
                OooO0OO access$getNativeAd$p2 = lineNativeAd2.nativeAd;
                if (access$getNativeAd$p2 != null) {
                    DxDJysLV5r HISPj7KHQ72 = access$getNativeAd$p2.HISPj7KHQ7();
                    if (HISPj7KHQ72 == null || (str2 = HISPj7KHQ72.HISPj7KHQ7.OooO) == null) {
                        str2 = str5;
                    }
                    lineNativeAd2.setBody(str2);
                    LineNativeAd lineNativeAd3 = this.this$0;
                    OooO0OO access$getNativeAd$p3 = lineNativeAd3.nativeAd;
                    if (access$getNativeAd$p3 != null) {
                        DxDJysLV5r HISPj7KHQ73 = access$getNativeAd$p3.HISPj7KHQ7();
                        if (HISPj7KHQ73 == null || (str3 = HISPj7KHQ73.HISPj7KHQ7.OooO0oo) == null) {
                            str3 = str5;
                        }
                        lineNativeAd3.setCallToAction(str3);
                        LineNativeAd lineNativeAd4 = this.this$0;
                        OooO0OO access$getNativeAd$p4 = lineNativeAd4.nativeAd;
                        if (access$getNativeAd$p4 != null) {
                            lineNativeAd4.setMediaView(access$getNativeAd$p4.o0000oOo);
                            LineNativeAd lineNativeAd5 = this.this$0;
                            OooO0OO access$getNativeAd$p5 = lineNativeAd5.nativeAd;
                            if (access$getNativeAd$p5 != null) {
                                DxDJysLV5r HISPj7KHQ74 = access$getNativeAd$p5.HISPj7KHQ7();
                                if (!(HISPj7KHQ74 == null || (str4 = HISPj7KHQ74.HISPj7KHQ7.OooO0o) == null)) {
                                    str5 = str4;
                                }
                                lineNativeAd5.setAdvertiser(str5);
                                this.this$0.setOverrideClickHandling(true);
                                LineNativeAd lineNativeAd6 = this.this$0;
                                this.label = 1;
                                obj = lineNativeAd6.loadImages(this);
                                if (obj == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                            } else {
                                C8255OooO0o0.Ooooo00("nativeAd");
                                throw null;
                            }
                        } else {
                            C8255OooO0o0.Ooooo00("nativeAd");
                            throw null;
                        }
                    } else {
                        C8255OooO0o0.Ooooo00("nativeAd");
                        throw null;
                    }
                } else {
                    C8255OooO0o0.Ooooo00("nativeAd");
                    throw null;
                }
            } else {
                C8255OooO0o0.Ooooo00("nativeAd");
                throw null;
            }
        } else if (i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        if (!((Boolean) obj).booleanValue()) {
            AdError adError = new AdError(106, LineMediationAdapter.ERROR_MSG_MINIMUM_NATIVE_INFO_NOT_RECEIVED, LineMediationAdapter.SDK_ERROR_DOMAIN);
            Log.w(LineNativeAd.TAG, adError.getMessage());
            this.this$0.mediationNativeAdLoadCallback.onFailure(adError);
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((LineNativeAd$mapNativeAd$2) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
