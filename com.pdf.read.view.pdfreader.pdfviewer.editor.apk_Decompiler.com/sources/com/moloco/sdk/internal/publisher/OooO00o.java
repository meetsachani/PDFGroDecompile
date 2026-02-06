package com.moloco.sdk.internal.publisher;

import com.moloco.sdk.internal.OooOOO;
import com.moloco.sdk.internal.OooOOOO;
import com.moloco.sdk.publisher.AdLoad;
import com.moloco.sdk.publisher.AdShowListener;
import com.moloco.sdk.publisher.FullscreenAd;
import com.moloco.sdk.publisher.RewardedInterstitialAd;
import com.moloco.sdk.publisher.RewardedInterstitialAdShowListener;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.OooO0OO;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class OooO00o implements RewardedInterstitialAd, OooOOOO, FullscreenAd {
    public final String o0000OO;
    public final C6892OooOOoo o0000OO0;

    public OooO00o(C6892OooOOoo oooOOoo, String str) {
        C8255OooO0o0.OooOOO0(str, "adUnitId");
        this.o0000OO0 = oooOOoo;
        this.o0000OO = str;
    }

    public final void destroy() {
        this.o0000OO0.destroy();
    }

    public final boolean isLoaded() {
        return this.o0000OO0.isLoaded();
    }

    public final void load(String str, AdLoad.Listener listener) {
        C8255OooO0o0.OooOOO0(str, "bidResponseJson");
        this.o0000OO0.load(str, listener);
    }

    public final void setCreateAdObjectStartTime(long j) {
        this.o0000OO0.o0000o.o0000OOO = j;
    }

    public final void show(AdShowListener adShowListener) {
        C6884OooO0Oo oooO0Oo = new C6884OooO0Oo((RewardedInterstitialAdShowListener) adShowListener, new f0$c(this), (OooOOO) OooOOOO.HISPj7KHQ7.getValue());
        C6892OooOOoo oooOOoo = this.o0000OO0;
        OooO0OO oooO0OO = (OooO0OO) oooOOoo.o0000o0.HISPj7KHQ7;
        OooO0OO oooO0OO2 = new OooO0OO(new f0$b(this), oooO0Oo, (oooO0OO != null ? oooO0OO.getCreativeType() : null) == i.VAST);
        oooOOoo.o000O000 = new f0$a(oooO0OO2, this);
        oooOOoo.show(oooO0OO2);
    }
}
