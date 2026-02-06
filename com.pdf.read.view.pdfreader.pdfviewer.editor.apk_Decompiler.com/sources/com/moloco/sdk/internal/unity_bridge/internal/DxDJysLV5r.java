package com.moloco.sdk.internal.unity_bridge.internal;

import android.os.Handler;
import com.facebook.HISPj7KHQ7;
import com.moloco.sdk.internal.unity_bridge.MolocoUnityShowCallback;
import com.moloco.sdk.publisher.InterstitialAdShowListener;
import com.moloco.sdk.publisher.MolocoAd;
import com.moloco.sdk.publisher.MolocoAdError;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class DxDJysLV5r implements InterstitialAdShowListener {
    public final /* synthetic */ MolocoUnityShowCallback o0000OO;
    public final /* synthetic */ Handler o0000OO0;

    public DxDJysLV5r(Handler handler, MolocoUnityShowCallback molocoUnityShowCallback) {
        this.o0000OO0 = handler;
        this.o0000OO = molocoUnityShowCallback;
    }

    public final void onAdClicked(MolocoAd molocoAd) {
        C8255OooO0o0.OooOOO0(molocoAd, "molocoAd");
        this.o0000OO0.post(new eyd3OXAZgV(this.o0000OO, molocoAd, 2));
    }

    public final void onAdHidden(MolocoAd molocoAd) {
        C8255OooO0o0.OooOOO0(molocoAd, "molocoAd");
        this.o0000OO0.post(new eyd3OXAZgV(this.o0000OO, molocoAd, 0));
    }

    public final void onAdShowFailed(MolocoAdError molocoAdError) {
        C8255OooO0o0.OooOOO0(molocoAdError, "molocoAdError");
        this.o0000OO0.post(new HISPj7KHQ7(11, this.o0000OO, molocoAdError));
    }

    public final void onAdShowSuccess(MolocoAd molocoAd) {
        C8255OooO0o0.OooOOO0(molocoAd, "molocoAd");
        this.o0000OO0.post(new eyd3OXAZgV(this.o0000OO, molocoAd, 1));
    }
}
