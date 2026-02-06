package com.google.firebase.crashlytics.internal.metadata;

import com.google.firebase.crashlytics.internal.metadata.UserMetadata;

public final /* synthetic */ class HISPj7KHQ7 implements Runnable {
    public final /* synthetic */ UserMetadata.SerializeableKeysMap o0000OO0;

    public /* synthetic */ HISPj7KHQ7(UserMetadata.SerializeableKeysMap serializeableKeysMap) {
        this.o0000OO0 = serializeableKeysMap;
    }

    public final void run() {
        this.o0000OO0.lambda$scheduleSerializationTaskIfNeeded$0();
    }
}
