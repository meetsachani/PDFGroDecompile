package com.facebook.gamingservices;

import android.content.Intent;
import com.facebook.internal.CallbackManagerImpl;
import com.facebook.share.internal.ResultProcessor;
import com.facebook.share.internal.ShareInternalUtility;

public final class OooO0OO implements CallbackManagerImpl.Callback {
    public final /* synthetic */ ResultProcessor HISPj7KHQ7;
    public final /* synthetic */ GameRequestDialog Wja3o2vx62;

    public OooO0OO(GameRequestDialog gameRequestDialog, OooO0O0 oooO0O0) {
        this.Wja3o2vx62 = gameRequestDialog;
        this.HISPj7KHQ7 = oooO0O0;
    }

    public final boolean onActivityResult(int i, Intent intent) {
        return ShareInternalUtility.handleActivityResult(this.Wja3o2vx62.getRequestCode(), i, intent, this.HISPj7KHQ7);
    }
}
