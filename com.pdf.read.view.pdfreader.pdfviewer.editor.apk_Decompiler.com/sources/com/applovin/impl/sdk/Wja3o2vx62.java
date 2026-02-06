package com.applovin.impl.sdk;

import com.applovin.impl.sdk.AppLovinAdServiceImpl;
import com.applovin.impl.sdk.ad.b;

public final /* synthetic */ class Wja3o2vx62 implements Runnable {
    public final /* synthetic */ b o0000OO;
    public final /* synthetic */ AppLovinAdServiceImpl.c o0000OO0;

    public /* synthetic */ Wja3o2vx62(AppLovinAdServiceImpl.c cVar, b bVar) {
        this.o0000OO0 = cVar;
        this.o0000OO = bVar;
    }

    public final void run() {
        this.o0000OO0.adReceived(this.o0000OO);
    }
}
