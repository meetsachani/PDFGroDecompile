package oOOO0O0O.o00ooOO;

import com.applovin.impl.l2;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdDisplayListener;

/* renamed from: oOOO0O0O.o00ooOO.OooO0o0  reason: case insensitive filesystem */
public final /* synthetic */ class C3383OooO0o0 implements Runnable {
    public final /* synthetic */ AppLovinAdDisplayListener o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ AppLovinAd o0000OOO;

    public /* synthetic */ C3383OooO0o0(AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAd appLovinAd, int i) {
        this.o0000OO0 = i;
        this.o0000OO = appLovinAdDisplayListener;
        this.o0000OOO = appLovinAd;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                l2.d(this.o0000OO, this.o0000OOO);
                return;
            default:
                l2.c(this.o0000OO, this.o0000OOO);
                return;
        }
    }
}
