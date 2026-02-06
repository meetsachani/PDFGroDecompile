package oOOO0O0O.OooOoO0;

import android.content.BroadcastReceiver;
import android.content.IntentFilter;
import com.facebook.R7N8DF4OVS;

/* renamed from: oOOO0O0O.OooOoO0.OooO0oO  reason: case insensitive filesystem */
public final class C0466OooO0oO {
    public final /* synthetic */ OooOO0O HISPj7KHQ7;
    private BroadcastReceiver mAutoTimeChangeReceiver;
    private IntentFilter mAutoTimeChangeReceiverFilter;
    private boolean mIsNight;
    private C0470OooOOo mTwilightManager;

    public C0466OooO0oO(OooOO0O oooOO0O, C0470OooOOo oooOOo) {
        this.HISPj7KHQ7 = oooOO0O;
        this.mTwilightManager = oooOOo;
        this.mIsNight = oooOOo.eyd3OXAZgV();
    }

    public final void DxDJysLV5r() {
        HISPj7KHQ7();
        if (this.mAutoTimeChangeReceiver == null) {
            this.mAutoTimeChangeReceiver = new R7N8DF4OVS(this, 3);
        }
        if (this.mAutoTimeChangeReceiverFilter == null) {
            IntentFilter intentFilter = new IntentFilter();
            this.mAutoTimeChangeReceiverFilter = intentFilter;
            intentFilter.addAction("android.intent.action.TIME_SET");
            this.mAutoTimeChangeReceiverFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
            this.mAutoTimeChangeReceiverFilter.addAction("android.intent.action.TIME_TICK");
        }
        this.HISPj7KHQ7.o0000Oo.registerReceiver(this.mAutoTimeChangeReceiver, this.mAutoTimeChangeReceiverFilter);
    }

    public final void HISPj7KHQ7() {
        BroadcastReceiver broadcastReceiver = this.mAutoTimeChangeReceiver;
        if (broadcastReceiver != null) {
            this.HISPj7KHQ7.o0000Oo.unregisterReceiver(broadcastReceiver);
            this.mAutoTimeChangeReceiver = null;
        }
    }

    public final void Wja3o2vx62() {
        boolean eyd3OXAZgV = this.mTwilightManager.eyd3OXAZgV();
        if (eyd3OXAZgV != this.mIsNight) {
            this.mIsNight = eyd3OXAZgV;
            this.HISPj7KHQ7.eyd3OXAZgV();
        }
    }

    public final int eyd3OXAZgV() {
        boolean eyd3OXAZgV = this.mTwilightManager.eyd3OXAZgV();
        this.mIsNight = eyd3OXAZgV;
        return eyd3OXAZgV ? 2 : 1;
    }
}
