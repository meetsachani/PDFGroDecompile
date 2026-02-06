package oOOO0O0O.o0OOo0O;

import android.content.Context;
import android.os.Handler;

/* renamed from: oOOO0O0O.o0OOo0O.DxDJysLV5r  reason: case insensitive filesystem */
public final class C4139DxDJysLV5r {
    private final Context context;
    private final C4198Wja3o2vx62 receiver;
    /* access modifiers changed from: private */
    public boolean receiverRegistered;

    public C4139DxDJysLV5r(Context context2, Handler handler, OooOo00 oooOo00) {
        this.context = context2.getApplicationContext();
        this.receiver = new C4198Wja3o2vx62(this, handler, oooOo00);
    }

    public final void Wja3o2vx62() {
        if (this.receiverRegistered) {
            this.context.unregisterReceiver(this.receiver);
            this.receiverRegistered = false;
        }
    }
}
