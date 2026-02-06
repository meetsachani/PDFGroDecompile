package com.applovin.impl.mediation;

import android.os.Bundle;
import com.applovin.impl.mediation.h;
import com.applovin.impl.t2;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxReward;

public final /* synthetic */ class BsUTWEAMAI implements Runnable {
    public final /* synthetic */ h.b o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ Object o0000OOO;
    public final /* synthetic */ Object o0000OOo;
    public final /* synthetic */ Object o0000Oo0;

    public /* synthetic */ BsUTWEAMAI(h.b bVar, Object obj, Object obj2, Object obj3, int i) {
        this.o0000OO0 = i;
        this.o0000OO = bVar;
        this.o0000OOO = obj;
        this.o0000OOo = obj2;
        this.o0000Oo0 = obj3;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                this.o0000OO.a((t2) this.o0000OOO, (MaxReward) this.o0000OOo, (Bundle) this.o0000Oo0);
                return;
            default:
                this.o0000OO.a((Runnable) this.o0000OOO, (MaxAdListener) this.o0000OOo, (String) this.o0000Oo0);
                return;
        }
    }
}
