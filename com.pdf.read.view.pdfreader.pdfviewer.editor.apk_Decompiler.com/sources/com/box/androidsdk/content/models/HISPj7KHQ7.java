package com.box.androidsdk.content.models;

import com.box.androidsdk.content.models.BoxSession;

public final class HISPj7KHQ7 implements Runnable {
    public final /* synthetic */ BoxSession.BoxSessionAuthCreationRequest o0000OO0;

    public HISPj7KHQ7(BoxSession.BoxSessionAuthCreationRequest boxSessionAuthCreationRequest) {
        this.o0000OO0 = boxSessionAuthCreationRequest;
    }

    public final void run() {
        BoxSession.BoxSessionAuthCreationRequest boxSessionAuthCreationRequest = this.o0000OO0;
        boxSessionAuthCreationRequest.mSession.g();
        boxSessionAuthCreationRequest.mSession.s();
    }
}
