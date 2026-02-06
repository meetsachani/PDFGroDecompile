package com.facebook.gamingservices.cloudgaming;

import com.facebook.GraphResponse;
import java.util.function.Consumer;

public final class HISPj7KHQ7 implements Consumer {
    public final /* synthetic */ DaemonRequest o0000OO0;

    public HISPj7KHQ7(DaemonRequest daemonRequest) {
        this.o0000OO0 = daemonRequest;
    }

    public final void accept(Object obj) {
        GraphResponse graphResponse = (GraphResponse) obj;
        DaemonRequest daemonRequest = this.o0000OO0;
        if (daemonRequest.mCallback != null) {
            daemonRequest.mCallback.onCompleted(graphResponse);
        }
    }
}
