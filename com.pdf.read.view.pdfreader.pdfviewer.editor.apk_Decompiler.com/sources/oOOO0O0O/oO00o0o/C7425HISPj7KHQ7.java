package oOOO0O0O.oO00o0o;

import com.ironsource.dn;
import com.unity3d.ironsourceads.banner.BannerAdLoader;
import com.unity3d.ironsourceads.interstitial.InterstitialAdLoader;
import com.unity3d.ironsourceads.rewarded.RewardedAdLoader;

/* renamed from: oOOO0O0O.oO00o0o.HISPj7KHQ7  reason: case insensitive filesystem */
public final /* synthetic */ class C7425HISPj7KHQ7 implements Runnable {
    public final /* synthetic */ dn o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C7425HISPj7KHQ7(dn dnVar, int i) {
        this.o0000OO0 = i;
        this.o0000OO = dnVar;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                RewardedAdLoader.a(this.o0000OO);
                return;
            case 1:
                InterstitialAdLoader.a(this.o0000OO);
                return;
            default:
                BannerAdLoader.a(this.o0000OO);
                return;
        }
    }
}
