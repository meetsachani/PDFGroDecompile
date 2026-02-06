package oOOO0O0O.o00O00o0;

import android.content.Context;
import android.os.Handler;

public final class DxDJysLV5r {
    private final Context context;
    private final Wja3o2vx62 receiver;
    /* access modifiers changed from: private */
    public boolean receiverRegistered;

    public DxDJysLV5r(Context context2, Handler handler, OooOo oooOo) {
        this.context = context2.getApplicationContext();
        this.receiver = new Wja3o2vx62(this, handler, oooOo);
    }

    public final void Wja3o2vx62() {
        if (this.receiverRegistered) {
            this.context.unregisterReceiver(this.receiver);
            this.receiverRegistered = false;
        }
    }
}
