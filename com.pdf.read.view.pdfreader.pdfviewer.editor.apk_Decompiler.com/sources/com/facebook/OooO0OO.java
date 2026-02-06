package com.facebook;

import android.content.Context;
import com.applovin.impl.a7;

public final /* synthetic */ class OooO0OO implements Runnable {
    public final /* synthetic */ Context o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ String o0000OOO;

    public /* synthetic */ OooO0OO(Context context, String str, int i) {
        this.o0000OO0 = i;
        this.o0000OO = context;
        this.o0000OOO = str;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                FacebookSdk.HISPj7KHQ7(this.o0000OO, this.o0000OOO);
                return;
            default:
                a7.a(this.o0000OO, this.o0000OOO);
                return;
        }
    }
}
