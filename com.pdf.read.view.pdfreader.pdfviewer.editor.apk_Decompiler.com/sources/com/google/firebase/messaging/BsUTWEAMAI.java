package com.google.firebase.messaging;

import android.content.Context;
import com.google.android.gms.tasks.TaskCompletionSource;

public final /* synthetic */ class BsUTWEAMAI implements Runnable {
    public final /* synthetic */ boolean o0000OO;
    public final /* synthetic */ Context o0000OO0;
    public final /* synthetic */ TaskCompletionSource o0000OOO;

    public /* synthetic */ BsUTWEAMAI(Context context, boolean z, TaskCompletionSource taskCompletionSource) {
        this.o0000OO0 = context;
        this.o0000OO = z;
        this.o0000OOO = taskCompletionSource;
    }

    public final void run() {
        ProxyNotificationInitializer.lambda$setEnableProxyNotification$0(this.o0000OO0, this.o0000OO, this.o0000OOO);
    }
}
