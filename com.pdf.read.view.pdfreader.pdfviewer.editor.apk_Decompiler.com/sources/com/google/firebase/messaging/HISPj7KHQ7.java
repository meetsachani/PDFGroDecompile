package com.google.firebase.messaging;

import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;

public final /* synthetic */ class HISPj7KHQ7 implements SuccessContinuation {
    public final /* synthetic */ String o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ HISPj7KHQ7(String str, int i) {
        this.o0000OO0 = i;
        this.o0000OO = str;
    }

    public final Task then(Object obj) {
        switch (this.o0000OO0) {
            case 0:
                return ((TopicsSubscriber) obj).subscribeToTopic(this.o0000OO);
            default:
                return ((TopicsSubscriber) obj).unsubscribeFromTopic(this.o0000OO);
        }
    }
}
