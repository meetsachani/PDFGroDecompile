package oOOO0O0O.o00ooOO;

import com.applovin.impl.l2;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;

/* renamed from: oOOO0O0O.o00ooOO.OooO0oo  reason: case insensitive filesystem */
public final /* synthetic */ class C3385OooO0oo implements Runnable {
    public final /* synthetic */ AppLovinAd o0000OO;
    public final /* synthetic */ AppLovinAdVideoPlaybackListener o0000OO0;
    public final /* synthetic */ double o0000OOO;
    public final /* synthetic */ boolean o0000OOo;

    public /* synthetic */ C3385OooO0oo(AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener, AppLovinAd appLovinAd, double d, boolean z) {
        this.o0000OO0 = appLovinAdVideoPlaybackListener;
        this.o0000OO = appLovinAd;
        this.o0000OOO = d;
        this.o0000OOo = z;
    }

    public final void run() {
        l2.b(this.o0000OO0, this.o0000OO, this.o0000OOO, this.o0000OOo);
    }
}
