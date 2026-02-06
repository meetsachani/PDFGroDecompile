package com.applovin.impl;

import com.applovin.impl.sdk.k;
import oOOO0O0O.OoooOoo.C0810OooO0o;

public class f6 extends w4 {
    private final Runnable g;

    public f6(k kVar, String str, Runnable runnable) {
        this(kVar, false, str, runnable);
    }

    public void run() {
        this.g.run();
    }

    public f6(k kVar, boolean z, String str, Runnable runnable) {
        super(C0810OooO0o.OooO0o("TaskRunnable:", str), kVar, z);
        this.g = runnable;
    }
}
