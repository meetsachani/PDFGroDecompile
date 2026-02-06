package oOOO0O0O.Oooo0o0;

import android.content.Context;
import android.content.IntentFilter;
import android.os.PowerManager;

/* renamed from: oOOO0O0O.Oooo0o0.OooOOo  reason: case insensitive filesystem */
public final class C0625OooOOo extends C0627OooOOoo {
    public final /* synthetic */ OooOo Wja3o2vx62;
    private final PowerManager mPowerManager;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0625OooOOo(OooOo oooOo, Context context) {
        super(oooOo);
        this.Wja3o2vx62 = oooOo;
        this.mPowerManager = (PowerManager) context.getApplicationContext().getSystemService("power");
    }

    public final void DxDJysLV5r() {
        this.Wja3o2vx62.OooOo0O(true, true);
    }

    public final IntentFilter Wja3o2vx62() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
        return intentFilter;
    }

    public final int eyd3OXAZgV() {
        return OooOOO.HISPj7KHQ7(this.mPowerManager) ? 2 : 1;
    }
}
