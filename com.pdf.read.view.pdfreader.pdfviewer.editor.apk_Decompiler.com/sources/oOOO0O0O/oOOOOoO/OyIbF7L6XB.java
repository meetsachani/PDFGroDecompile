package oOOO0O0O.OooOOoo;

import android.os.Handler;
import android.os.Message;

public final class OyIbF7L6XB implements Handler.Callback {
    public final /* synthetic */ C0432OooO0Oo o0000OO0;

    public OyIbF7L6XB(C0432OooO0Oo oooO0Oo) {
        this.o0000OO0 = oooO0Oo;
    }

    public final boolean handleMessage(Message message) {
        int i = message.what;
        C0432OooO0Oo oooO0Oo = this.o0000OO0;
        if (i == 0) {
            oooO0Oo.HISPj7KHQ7();
            return true;
        } else if (i != 1) {
            return true;
        } else {
            oooO0Oo.Wja3o2vx62((Runnable) message.obj);
            return true;
        }
    }
}
