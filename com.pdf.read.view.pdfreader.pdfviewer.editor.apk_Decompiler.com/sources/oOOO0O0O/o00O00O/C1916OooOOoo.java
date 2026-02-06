package oOOO0O0O.o00O00O;

import android.os.Handler;
import android.os.Message;

/* renamed from: oOOO0O0O.o00O00O.OooOOoo  reason: case insensitive filesystem */
public final class C1916OooOOoo {
    private OooOo00 handler;
    private Message message;

    public final boolean HISPj7KHQ7(Handler handler2) {
        Message message2 = this.message;
        message2.getClass();
        boolean sendMessageAtFrontOfQueue = handler2.sendMessageAtFrontOfQueue(message2);
        this.message = null;
        this.handler = null;
        OooOo00.HISPj7KHQ7(this);
        return sendMessageAtFrontOfQueue;
    }

    public final void Wja3o2vx62() {
        Message message2 = this.message;
        message2.getClass();
        message2.sendToTarget();
        this.message = null;
        this.handler = null;
        OooOo00.HISPj7KHQ7(this);
    }

    public final void eyd3OXAZgV(Message message2, OooOo00 oooOo00) {
        this.message = message2;
        this.handler = oooOo00;
    }
}
