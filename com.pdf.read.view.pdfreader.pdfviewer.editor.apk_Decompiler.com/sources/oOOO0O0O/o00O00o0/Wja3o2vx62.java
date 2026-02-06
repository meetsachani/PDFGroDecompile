package oOOO0O0O.o00O00o0;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;

public final class Wja3o2vx62 extends BroadcastReceiver implements Runnable {
    private final Handler eventHandler;
    private final eyd3OXAZgV listener;
    public final /* synthetic */ DxDJysLV5r o0000OO0;

    public Wja3o2vx62(DxDJysLV5r dxDJysLV5r, Handler handler, OooOo oooOo) {
        this.o0000OO0 = dxDJysLV5r;
        this.eventHandler = handler;
        this.listener = oooOo;
    }

    public final void onReceive(Context context, Intent intent) {
        if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
            this.eventHandler.post(this);
        }
    }

    public final void run() {
        if (this.o0000OO0.receiverRegistered) {
            ((OooOo) this.listener).o0000OO0.o0OOO0o(-1, 3, false);
        }
    }
}
