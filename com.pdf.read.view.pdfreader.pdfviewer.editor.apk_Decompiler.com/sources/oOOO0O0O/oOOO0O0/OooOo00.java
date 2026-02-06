package oOOO0O0O.Oooo0o0;

import android.content.IntentFilter;

public final class OooOo00 extends C0627OooOOoo {
    public final /* synthetic */ OooOo Wja3o2vx62;
    private final C0641Oooo0OO mTwilightManager;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public OooOo00(OooOo oooOo, C0641Oooo0OO oooo0OO) {
        super(oooOo);
        this.Wja3o2vx62 = oooOo;
        this.mTwilightManager = oooo0OO;
    }

    public final void DxDJysLV5r() {
        this.Wja3o2vx62.OooOo0O(true, true);
    }

    public final IntentFilter Wja3o2vx62() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.TIME_SET");
        intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
        intentFilter.addAction("android.intent.action.TIME_TICK");
        return intentFilter;
    }

    public final int eyd3OXAZgV() {
        return this.mTwilightManager.eyd3OXAZgV() ? 2 : 1;
    }
}
