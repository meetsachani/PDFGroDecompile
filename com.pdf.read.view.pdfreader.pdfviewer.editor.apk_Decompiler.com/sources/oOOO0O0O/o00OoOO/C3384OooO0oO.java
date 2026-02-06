package oOOO0O0O.o00ooOO;

import com.applovin.impl.l2;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdRewardListener;
import java.util.Map;

/* renamed from: oOOO0O0O.o00ooOO.OooO0oO  reason: case insensitive filesystem */
public final /* synthetic */ class C3384OooO0oO implements Runnable {
    public final /* synthetic */ AppLovinAdRewardListener o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ AppLovinAd o0000OOO;
    public final /* synthetic */ Map o0000OOo;

    public /* synthetic */ C3384OooO0oO(AppLovinAdRewardListener appLovinAdRewardListener, AppLovinAd appLovinAd, Map map, int i) {
        this.o0000OO0 = i;
        this.o0000OO = appLovinAdRewardListener;
        this.o0000OOO = appLovinAd;
        this.o0000OOo = map;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                l2.e(this.o0000OO, this.o0000OOO, this.o0000OOo);
                return;
            case 1:
                l2.d(this.o0000OO, this.o0000OOO, this.o0000OOo);
                return;
            default:
                l2.f(this.o0000OO, this.o0000OOO, this.o0000OOo);
                return;
        }
    }
}
