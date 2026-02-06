package com.google.firebase.inappmessaging.internal;

import com.google.firebase.inappmessaging.FirebaseInAppMessagingDisplayCallbacks;
import com.google.firebase.inappmessaging.internal.DeveloperListenerManager;
import com.google.firebase.inappmessaging.model.Action;
import com.google.firebase.inappmessaging.model.InAppMessage;

public final /* synthetic */ class HISPj7KHQ7 implements Runnable {
    public final /* synthetic */ InAppMessage o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ DeveloperListenerManager.ExecutorAndListener o0000OOO;
    public final /* synthetic */ Object o0000OOo;

    public /* synthetic */ HISPj7KHQ7(DeveloperListenerManager.ExecutorAndListener executorAndListener, InAppMessage inAppMessage, Object obj, int i) {
        this.o0000OO0 = i;
        this.o0000OOO = executorAndListener;
        this.o0000OO = inAppMessage;
        this.o0000OOo = obj;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                ((DeveloperListenerManager.ErrorsExecutorAndListener) this.o0000OOO).getListener().displayErrorEncountered(this.o0000OO, (FirebaseInAppMessagingDisplayCallbacks.InAppMessagingErrorReason) this.o0000OOo);
                return;
            default:
                ((DeveloperListenerManager.ClicksExecutorAndListener) this.o0000OOO).getListener().messageClicked(this.o0000OO, (Action) this.o0000OOo);
                return;
        }
    }
}
