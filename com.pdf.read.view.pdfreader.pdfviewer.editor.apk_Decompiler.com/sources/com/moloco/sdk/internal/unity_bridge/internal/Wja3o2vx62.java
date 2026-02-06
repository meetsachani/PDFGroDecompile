package com.moloco.sdk.internal.unity_bridge.internal;

import android.os.Handler;
import com.facebook.bolts.SJowARcXwM;
import com.moloco.sdk.internal.unity_bridge.MolocoUnityLoadCallback;
import com.moloco.sdk.publisher.AdLoad;
import com.moloco.sdk.publisher.InterstitialAd;
import com.moloco.sdk.publisher.MolocoAd;
import com.moloco.sdk.publisher.MolocoAdError;
import io.ktor.util.collections.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class Wja3o2vx62 implements AdLoad.Listener {
    public final /* synthetic */ String o0000OO;
    public final /* synthetic */ BsUTWEAMAI o0000OO0;
    public final /* synthetic */ InterstitialAd o0000OOO;
    public final /* synthetic */ Handler o0000OOo;
    public final /* synthetic */ MolocoUnityLoadCallback o0000Oo0;

    public Wja3o2vx62(BsUTWEAMAI bsUTWEAMAI, String str, InterstitialAd interstitialAd, Handler handler, MolocoUnityLoadCallback molocoUnityLoadCallback) {
        this.o0000OO0 = bsUTWEAMAI;
        this.o0000OO = str;
        this.o0000OOO = interstitialAd;
        this.o0000OOo = handler;
        this.o0000Oo0 = molocoUnityLoadCallback;
    }

    public final void onAdLoadFailed(MolocoAdError molocoAdError) {
        C8255OooO0o0.OooOOO0(molocoAdError, "molocoAdError");
        this.o0000OOo.post(new SJowARcXwM(this.o0000Oo0, 4, this.o0000OO, molocoAdError));
    }

    public final void onAdLoadSuccess(MolocoAd molocoAd) {
        C8255OooO0o0.OooOOO0(molocoAd, "molocoAd");
        HISPj7KHQ7 hISPj7KHQ7 = this.o0000OO0.HISPj7KHQ7;
        InterstitialAd interstitialAd = this.o0000OOO;
        String str = this.o0000OO;
        hISPj7KHQ7.put(str, interstitialAd);
        this.o0000OOo.post(new HISPj7KHQ7(this.o0000Oo0, str, 1));
    }
}
