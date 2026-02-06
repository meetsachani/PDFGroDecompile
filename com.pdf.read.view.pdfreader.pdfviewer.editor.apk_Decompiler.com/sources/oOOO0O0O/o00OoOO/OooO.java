package oOOO0O0O.o00ooOO;

import com.applovin.adview.AppLovinAdView;
import com.applovin.adview.AppLovinAdViewEventListener;
import com.applovin.impl.l2;
import com.applovin.sdk.AppLovinAd;

public final /* synthetic */ class OooO implements Runnable {
    public final /* synthetic */ AppLovinAdViewEventListener o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ AppLovinAd o0000OOO;
    public final /* synthetic */ AppLovinAdView o0000OOo;

    public /* synthetic */ OooO(AppLovinAdViewEventListener appLovinAdViewEventListener, AppLovinAd appLovinAd, AppLovinAdView appLovinAdView, int i) {
        this.o0000OO0 = i;
        this.o0000OO = appLovinAdViewEventListener;
        this.o0000OOO = appLovinAd;
        this.o0000OOo = appLovinAdView;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                l2.e(this.o0000OO, this.o0000OOO, this.o0000OOo);
                return;
            case 1:
                l2.f(this.o0000OO, this.o0000OOO, this.o0000OOo);
                return;
            default:
                l2.d(this.o0000OO, this.o0000OOO, this.o0000OOo);
                return;
        }
    }
}
