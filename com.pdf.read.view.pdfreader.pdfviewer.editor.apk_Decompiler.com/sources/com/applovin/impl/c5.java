package com.applovin.impl;

import com.applovin.impl.sdk.k;
import com.applovin.impl.u;

public class c5 extends w4 {
    private final a g;

    public interface a {
        void a(u.a aVar);
    }

    public c5(k kVar, a aVar) {
        super("TaskCollectAdvertisingId", kVar, true);
        this.g = aVar;
    }

    public void run() {
        this.g.a(this.a.B().f());
    }
}
