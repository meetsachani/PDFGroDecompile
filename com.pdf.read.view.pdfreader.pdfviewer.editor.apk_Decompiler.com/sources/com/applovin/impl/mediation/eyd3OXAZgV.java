package com.applovin.impl.mediation;

import android.os.Bundle;
import com.applovin.impl.mediation.h;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.adapter.MaxAdapter;

public final /* synthetic */ class eyd3OXAZgV implements Runnable {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ Object o0000OOO;
    public final /* synthetic */ Object o0000OOo;

    public /* synthetic */ eyd3OXAZgV(Object obj, int i, Object obj2, Object obj3) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
        this.o0000OOO = obj2;
        this.o0000OOo = obj3;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                ((h.b) this.o0000OO).a((MaxError) this.o0000OOO, (Bundle) this.o0000OOo);
                return;
            default:
                ((h.c) this.o0000OO).a((MaxAdapter.InitializationStatus) this.o0000OOO, (String) this.o0000OOo);
                return;
        }
    }
}
