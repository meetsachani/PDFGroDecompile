package oOOO0O0O.o00ooOO;

import com.applovin.impl.l2;
import com.applovin.sdk.AppLovinBidTokenCollectionListener;

public final /* synthetic */ class OooOO0 implements Runnable {
    public final /* synthetic */ AppLovinBidTokenCollectionListener o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ String o0000OOO;

    public /* synthetic */ OooOO0(AppLovinBidTokenCollectionListener appLovinBidTokenCollectionListener, String str, int i) {
        this.o0000OO0 = i;
        this.o0000OO = appLovinBidTokenCollectionListener;
        this.o0000OOO = str;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                l2.c(this.o0000OO, this.o0000OOO);
                return;
            default:
                l2.d(this.o0000OO, this.o0000OOO);
                return;
        }
    }
}
