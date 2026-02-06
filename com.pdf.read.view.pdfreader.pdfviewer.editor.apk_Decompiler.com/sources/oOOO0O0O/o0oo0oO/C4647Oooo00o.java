package oOOO0O0O.o0Oo0Oo;

import android.os.Handler;
import android.os.Message;
import androidx.annotation.Nullable;

/* renamed from: oOOO0O0O.o0Oo0Oo.Oooo00o  reason: case insensitive filesystem */
public final class C4647Oooo00o {
    @Nullable
    private Oooo0 handler;
    @Nullable
    private Message message;

    public final boolean HISPj7KHQ7(Handler handler2) {
        Message message2 = this.message;
        message2.getClass();
        boolean sendMessageAtFrontOfQueue = handler2.sendMessageAtFrontOfQueue(message2);
        this.message = null;
        this.handler = null;
        Oooo0.HISPj7KHQ7(this);
        return sendMessageAtFrontOfQueue;
    }

    public final void Wja3o2vx62() {
        Message message2 = this.message;
        message2.getClass();
        message2.sendToTarget();
        this.message = null;
        this.handler = null;
        Oooo0.HISPj7KHQ7(this);
    }

    public final void eyd3OXAZgV(Message message2, Oooo0 oooo0) {
        this.message = message2;
        this.handler = oooo0;
    }
}
