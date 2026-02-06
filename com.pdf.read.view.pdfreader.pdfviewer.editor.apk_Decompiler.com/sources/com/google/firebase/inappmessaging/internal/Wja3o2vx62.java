package com.google.firebase.inappmessaging.internal;

import com.google.firebase.inappmessaging.internal.DeveloperListenerManager;
import com.google.firebase.inappmessaging.model.InAppMessage;

public final /* synthetic */ class Wja3o2vx62 implements Runnable {
    public final /* synthetic */ InAppMessage o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ DeveloperListenerManager.ExecutorAndListener o0000OOO;

    public /* synthetic */ Wja3o2vx62(DeveloperListenerManager.ExecutorAndListener executorAndListener, InAppMessage inAppMessage, int i) {
        this.o0000OO0 = i;
        this.o0000OOO = executorAndListener;
        this.o0000OO = inAppMessage;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                ((DeveloperListenerManager.DismissExecutorAndListener) this.o0000OOO).getListener().messageDismissed(this.o0000OO);
                return;
            default:
                ((DeveloperListenerManager.ImpressionExecutorAndListener) this.o0000OOO).getListener().impressionDetected(this.o0000OO);
                return;
        }
    }
}
