package com.google.firebase.messaging;

import com.google.firebase.messaging.WithinAppServiceConnection;

public final /* synthetic */ class SJowARcXwM implements Runnable {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ SJowARcXwM(Object obj, int i) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                ((SharedPreferencesQueue) this.o0000OO).syncState();
                return;
            default:
                ((WithinAppServiceConnection.BindRequest) this.o0000OO).lambda$arrangeTimeout$0();
                return;
        }
    }
}
