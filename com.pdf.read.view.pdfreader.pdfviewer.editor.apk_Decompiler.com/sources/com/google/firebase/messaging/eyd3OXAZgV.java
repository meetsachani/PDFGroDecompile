package com.google.firebase.messaging;

import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.firebase.messaging.RequestDeduplicator;
import com.google.firebase.messaging.Store;

public final /* synthetic */ class eyd3OXAZgV implements SuccessContinuation, RequestDeduplicator.GetTokenRequest {
    public final /* synthetic */ String o0000OO;
    public final /* synthetic */ FirebaseMessaging o0000OO0;
    public final /* synthetic */ Store.Token o0000OOO;

    public /* synthetic */ eyd3OXAZgV(FirebaseMessaging firebaseMessaging, String str, Store.Token token) {
        this.o0000OO0 = firebaseMessaging;
        this.o0000OO = str;
        this.o0000OOO = token;
    }

    public Task start() {
        return this.o0000OO0.lambda$blockingGetToken$14(this.o0000OO, this.o0000OOO);
    }

    public Task then(Object obj) {
        return this.o0000OO0.lambda$blockingGetToken$13(this.o0000OO, this.o0000OOO, (String) obj);
    }
}
