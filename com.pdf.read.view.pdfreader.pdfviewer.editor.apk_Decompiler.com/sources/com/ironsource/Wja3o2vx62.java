package com.ironsource;

import androidx.lifecycle.Lifecycle;
import com.ironsource.ag;
import com.ironsource.t3;
import com.ironsource.u7;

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
                t3.a.a((Lifecycle.Event) this.o0000OO, (t3.a) this.o0000OOO);
                return;
            default:
                ((u7.c) this.o0000OO).b((ag.a) this.o0000OOO);
                return;
        }
    }
}
