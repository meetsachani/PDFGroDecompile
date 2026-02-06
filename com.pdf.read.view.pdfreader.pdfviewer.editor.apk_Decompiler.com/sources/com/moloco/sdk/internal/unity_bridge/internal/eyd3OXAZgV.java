package com.moloco.sdk.internal.unity_bridge.internal;

import com.moloco.sdk.internal.unity_bridge.MolocoUnityShowCallback;
import com.moloco.sdk.publisher.MolocoAd;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final /* synthetic */ class eyd3OXAZgV implements Runnable {
    public final /* synthetic */ MolocoUnityShowCallback o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ MolocoAd o0000OOO;

    public /* synthetic */ eyd3OXAZgV(MolocoUnityShowCallback molocoUnityShowCallback, MolocoAd molocoAd, int i) {
        this.o0000OO0 = i;
        this.o0000OO = molocoUnityShowCallback;
        this.o0000OOO = molocoAd;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                MolocoUnityShowCallback molocoUnityShowCallback = this.o0000OO;
                C8255OooO0o0.OooOOO0(molocoUnityShowCallback, "$callback");
                MolocoAd molocoAd = this.o0000OOO;
                C8255OooO0o0.OooOOO0(molocoAd, "$molocoAd");
                molocoUnityShowCallback.onAdHidden(molocoAd.getAdUnitId());
                return;
            case 1:
                MolocoUnityShowCallback molocoUnityShowCallback2 = this.o0000OO;
                C8255OooO0o0.OooOOO0(molocoUnityShowCallback2, "$callback");
                MolocoAd molocoAd2 = this.o0000OOO;
                C8255OooO0o0.OooOOO0(molocoAd2, "$molocoAd");
                molocoUnityShowCallback2.onAdShowSuccess(molocoAd2.getAdUnitId());
                return;
            default:
                MolocoUnityShowCallback molocoUnityShowCallback3 = this.o0000OO;
                C8255OooO0o0.OooOOO0(molocoUnityShowCallback3, "$callback");
                MolocoAd molocoAd3 = this.o0000OOO;
                C8255OooO0o0.OooOOO0(molocoAd3, "$molocoAd");
                molocoUnityShowCallback3.onAdClicked(molocoAd3.getAdUnitId());
                return;
        }
    }
}
