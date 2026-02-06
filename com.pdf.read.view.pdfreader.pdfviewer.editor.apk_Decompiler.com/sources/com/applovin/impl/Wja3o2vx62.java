package com.applovin.impl;

import com.applovin.impl.b2;
import com.applovin.impl.q3;
import com.applovin.impl.r5;
import com.applovin.sdk.AppLovinAd;
import java.util.concurrent.ScheduledThreadPoolExecutor;

public final /* synthetic */ class Wja3o2vx62 implements Runnable {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ Object o0000OOO;

    public /* synthetic */ Wja3o2vx62(int i, Object obj, Object obj2) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
        this.o0000OOO = obj2;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                ((b2.b) this.o0000OO).a((AppLovinAd) this.o0000OOO);
                return;
            case 1:
                ((q3.c) this.o0000OO).f.accept((q3.d) this.o0000OOO);
                return;
            default:
                ((ScheduledThreadPoolExecutor) this.o0000OO).execute((r5.d) this.o0000OOO);
                return;
        }
    }
}
