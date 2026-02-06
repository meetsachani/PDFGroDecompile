package com.google.firebase.messaging;

import android.content.Context;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledExecutorService;

public final /* synthetic */ class OyIbF7L6XB implements Callable {
    public final /* synthetic */ ScheduledExecutorService o0000OO;
    public final /* synthetic */ Context o0000OO0;
    public final /* synthetic */ FirebaseMessaging o0000OOO;
    public final /* synthetic */ Metadata o0000OOo;
    public final /* synthetic */ GmsRpc o0000Oo0;

    public /* synthetic */ OyIbF7L6XB(Context context, ScheduledExecutorService scheduledExecutorService, FirebaseMessaging firebaseMessaging, Metadata metadata, GmsRpc gmsRpc) {
        this.o0000OO0 = context;
        this.o0000OO = scheduledExecutorService;
        this.o0000OOO = firebaseMessaging;
        this.o0000OOo = metadata;
        this.o0000Oo0 = gmsRpc;
    }

    public final Object call() {
        return TopicsSubscriber.lambda$createInstance$0(this.o0000OO0, this.o0000OO, this.o0000OOO, this.o0000OOo, this.o0000Oo0);
    }
}
