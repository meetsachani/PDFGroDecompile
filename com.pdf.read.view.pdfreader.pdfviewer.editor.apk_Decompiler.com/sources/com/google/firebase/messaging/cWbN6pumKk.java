package com.google.firebase.messaging;

import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;

public final /* synthetic */ class cWbN6pumKk implements Continuation {
    public final /* synthetic */ String o0000OO;
    public final /* synthetic */ RequestDeduplicator o0000OO0;

    public /* synthetic */ cWbN6pumKk(RequestDeduplicator requestDeduplicator, String str) {
        this.o0000OO0 = requestDeduplicator;
        this.o0000OO = str;
    }

    public final Object then(Task task) {
        return this.o0000OO0.lambda$getOrStartGetTokenRequest$0(this.o0000OO, task);
    }
}
