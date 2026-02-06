package com.facebook.appevents;

import com.facebook.appevents.suggestedevents.ViewOnClickListener;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final /* synthetic */ class BsUTWEAMAI implements Runnable {
    public final /* synthetic */ String o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ String o0000OOO;

    public /* synthetic */ BsUTWEAMAI(String str, String str2, int i) {
        this.o0000OO0 = i;
        this.o0000OO = str;
        this.o0000OOO = str2;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                UserDataStore.Wja3o2vx62(this.o0000OO, this.o0000OOO);
                return;
            default:
                String str = this.o0000OO;
                C8255OooO0o0.OooOOO0(str, "$queriedEvent");
                String str2 = this.o0000OOO;
                C8255OooO0o0.OooOOO0(str2, "$buttonText");
                ViewOnClickListener.Companion.getClass();
                ViewOnClickListener.Companion.HISPj7KHQ7(str, str2, new float[0]);
                return;
        }
    }
}
