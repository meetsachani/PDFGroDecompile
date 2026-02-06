package oOOO0O0O.o00oOoo;

import android.content.BroadcastReceiver;
import android.content.IntentFilter;

/* renamed from: oOOO0O0O.o00oOoo.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C3172HISPj7KHQ7 {
    public boolean DxDJysLV5r;
    public final IntentFilter HISPj7KHQ7;
    public final BroadcastReceiver Wja3o2vx62;
    public boolean eyd3OXAZgV;

    public C3172HISPj7KHQ7(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        this.HISPj7KHQ7 = intentFilter;
        this.Wja3o2vx62 = broadcastReceiver;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("Receiver{");
        sb.append(this.Wja3o2vx62);
        sb.append(" filter=");
        sb.append(this.HISPj7KHQ7);
        if (this.DxDJysLV5r) {
            sb.append(" DEAD");
        }
        sb.append("}");
        return sb.toString();
    }
}
