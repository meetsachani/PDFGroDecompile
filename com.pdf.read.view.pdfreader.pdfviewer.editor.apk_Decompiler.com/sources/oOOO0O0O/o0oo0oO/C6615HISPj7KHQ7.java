package oOOO0O0O.o0oo0oO;

import com.ironsource.mediationsdk.ads.nativead.LevelPlayNativeAd;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;

/* renamed from: oOOO0O0O.o0oo0oO.HISPj7KHQ7  reason: case insensitive filesystem */
public final /* synthetic */ class C6615HISPj7KHQ7 implements Runnable {
    public final /* synthetic */ LevelPlayNativeAd o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ AdInfo o0000OOO;

    public /* synthetic */ C6615HISPj7KHQ7(LevelPlayNativeAd levelPlayNativeAd, AdInfo adInfo, int i) {
        this.o0000OO0 = i;
        this.o0000OO = levelPlayNativeAd;
        this.o0000OOO = adInfo;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                LevelPlayNativeAd.a(this.o0000OO, this.o0000OOO);
                return;
            default:
                LevelPlayNativeAd.b(this.o0000OO, this.o0000OOO);
                return;
        }
    }
}
