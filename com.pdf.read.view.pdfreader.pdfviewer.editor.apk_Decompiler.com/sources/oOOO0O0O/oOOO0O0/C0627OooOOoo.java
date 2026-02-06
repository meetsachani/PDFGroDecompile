package oOOO0O0O.Oooo0o0;

import android.content.BroadcastReceiver;
import android.content.IntentFilter;
import com.facebook.R7N8DF4OVS;

/* renamed from: oOOO0O0O.Oooo0o0.OooOOoo  reason: case insensitive filesystem */
public abstract class C0627OooOOoo {
    public final /* synthetic */ OooOo HISPj7KHQ7;
    private BroadcastReceiver mReceiver;

    public C0627OooOOoo(OooOo oooOo) {
        this.HISPj7KHQ7 = oooOo;
    }

    public final void BsUTWEAMAI() {
        HISPj7KHQ7();
        IntentFilter Wja3o2vx62 = Wja3o2vx62();
        if (Wja3o2vx62.countActions() != 0) {
            if (this.mReceiver == null) {
                this.mReceiver = new R7N8DF4OVS(this, 4);
            }
            this.HISPj7KHQ7.o0000OOO.registerReceiver(this.mReceiver, Wja3o2vx62);
        }
    }

    public abstract void DxDJysLV5r();

    public final void HISPj7KHQ7() {
        BroadcastReceiver broadcastReceiver = this.mReceiver;
        if (broadcastReceiver != null) {
            try {
                this.HISPj7KHQ7.o0000OOO.unregisterReceiver(broadcastReceiver);
            } catch (IllegalArgumentException unused) {
            }
            this.mReceiver = null;
        }
    }

    public abstract IntentFilter Wja3o2vx62();

    public abstract int eyd3OXAZgV();
}
