package com.moloco.sdk.internal.publisher;

import com.moloco.sdk.publisher.AdLoad;
import com.moloco.sdk.publisher.AdShowListener;
import com.moloco.sdk.publisher.FullscreenAd;
import com.moloco.sdk.publisher.InterstitialAd;
import com.moloco.sdk.publisher.InterstitialAdShowListener;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class cWbN6pumKk implements InterstitialAd, OooOOOO, FullscreenAd {
    public final C6892OooOOoo o0000OO0;

    public cWbN6pumKk(C6892OooOOoo oooOOoo) {
        this.o0000OO0 = oooOOoo;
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
        this.o0000OO0.show(new OyIbF7L6XB((InterstitialAdShowListener) adShowListener));
    }
}
