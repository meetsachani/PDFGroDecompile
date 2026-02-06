package com.applovin.impl.mediation;

import com.applovin.impl.mediation.ads.a;
import com.applovin.impl.mediation.d;
import com.applovin.impl.mediation.e;

public final /* synthetic */ class HISPj7KHQ7 implements Runnable {
    public final /* synthetic */ int o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ String o0000OOO;
    public final /* synthetic */ a.C0012a o0000OOo;

    public /* synthetic */ HISPj7KHQ7(a.C0012a aVar, int i, String str, int i2) {
        this.o0000OO0 = i2;
        this.o0000OOo = aVar;
        this.o0000OO = i;
        this.o0000OOO = str;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                ((d.b) this.o0000OOo).a(this.o0000OO, this.o0000OOO);
                return;
            default:
                ((e.b) this.o0000OOo).a(this.o0000OO, this.o0000OOO);
                return;
        }
    }
}
