package com.facebook.appevents;

import com.facebook.appevents.codeless.CodelessManager;
import com.inmobi.media.C5984r1;

public final /* synthetic */ class HISPj7KHQ7 implements Runnable {
    public final /* synthetic */ String o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ HISPj7KHQ7(String str, int i) {
        this.o0000OO0 = i;
        this.o0000OO = str;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                AnalyticsUserIDStore.HISPj7KHQ7(this.o0000OO);
                return;
            case 1:
                CodelessManager.HISPj7KHQ7(this.o0000OO);
                return;
            default:
                C5984r1.b(this.o0000OO);
                return;
        }
    }
}
