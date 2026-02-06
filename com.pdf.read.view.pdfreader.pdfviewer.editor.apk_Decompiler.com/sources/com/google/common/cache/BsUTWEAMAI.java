package com.google.common.cache;

import oOOO0O0O.o0Ooo0oo.C5409OooOO0;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;

public final /* synthetic */ class BsUTWEAMAI implements Runnable {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ LocalCache$Segment o0000OO0;
    public final /* synthetic */ int o0000OOO;
    public final /* synthetic */ C5409OooOO0 o0000OOo;
    public final /* synthetic */ C5537OooOoOO o0000Oo0;

    public /* synthetic */ BsUTWEAMAI(LocalCache$Segment localCache$Segment, Object obj, int i, C5409OooOO0 oooOO0, C5537OooOoOO oooOoOO) {
        this.o0000OO0 = localCache$Segment;
        this.o0000OO = obj;
        this.o0000OOO = i;
        this.o0000OOo = oooOO0;
        this.o0000Oo0 = oooOoOO;
    }

    public final void run() {
        this.o0000OO0.lambda$loadAsync$0(this.o0000OO, this.o0000OOO, this.o0000OOo, this.o0000Oo0);
    }
}
