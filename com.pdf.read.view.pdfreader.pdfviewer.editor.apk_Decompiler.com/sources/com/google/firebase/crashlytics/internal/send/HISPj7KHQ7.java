package com.google.firebase.crashlytics.internal.send;

import java.util.concurrent.CountDownLatch;

public final /* synthetic */ class HISPj7KHQ7 implements Runnable {
    public final /* synthetic */ CountDownLatch o0000OO;
    public final /* synthetic */ ReportQueue o0000OO0;

    public /* synthetic */ HISPj7KHQ7(ReportQueue reportQueue, CountDownLatch countDownLatch) {
        this.o0000OO0 = reportQueue;
        this.o0000OO = countDownLatch;
    }

    public final void run() {
        this.o0000OO0.lambda$flushScheduledReportsIfAble$0(this.o0000OO);
    }
}
