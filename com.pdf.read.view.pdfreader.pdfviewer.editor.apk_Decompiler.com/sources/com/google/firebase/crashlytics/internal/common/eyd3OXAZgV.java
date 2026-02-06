package com.google.firebase.crashlytics.internal.common;

public final /* synthetic */ class eyd3OXAZgV implements Runnable {
    public final /* synthetic */ String o0000OO;
    public final /* synthetic */ CrashlyticsController o0000OO0;

    public /* synthetic */ eyd3OXAZgV(CrashlyticsController crashlyticsController, String str) {
        this.o0000OO0 = crashlyticsController;
        this.o0000OO = str;
    }

    public final void run() {
        this.o0000OO0.lambda$openSession$1(this.o0000OO);
    }
}
