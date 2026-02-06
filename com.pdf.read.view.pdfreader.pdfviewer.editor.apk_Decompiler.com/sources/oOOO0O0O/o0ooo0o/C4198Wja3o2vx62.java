package oOOO0O0O.o0OOo0O;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;

/* renamed from: oOOO0O0O.o0OOo0O.Wja3o2vx62  reason: case insensitive filesystem */
public final class C4198Wja3o2vx62 extends BroadcastReceiver implements Runnable {
    private final Handler eventHandler;
    private final C4200eyd3OXAZgV listener;
    public final /* synthetic */ C4139DxDJysLV5r o0000OO0;

    public C4198Wja3o2vx62(C4139DxDJysLV5r dxDJysLV5r, Handler handler, OooOo00 oooOo00) {
        this.o0000OO0 = dxDJysLV5r;
        this.eventHandler = handler;
        this.listener = oooOo00;
    }

    public final void onReceive(Context context, Intent intent) {
        if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
            this.eventHandler.post(this);
        }
    }

    public final void run() {
        if (this.o0000OO0.receiverRegistered) {
            ((OooOo00) this.listener).o0000OO0.o0000OOO(-1, 3, false);
        }
    }
}
