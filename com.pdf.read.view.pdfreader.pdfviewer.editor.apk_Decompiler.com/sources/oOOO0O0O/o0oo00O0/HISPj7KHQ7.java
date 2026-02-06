package oOOO0O0O.o0OO00o0;

import android.content.Intent;
import com.facebook.internal.CallbackManagerImpl;
import com.facebook.share.internal.ResultProcessor;
import com.facebook.share.internal.ShareInternalUtility;
import com.facebook.share.widget.GameRequestDialog;

public final class HISPj7KHQ7 implements CallbackManagerImpl.Callback {
    public final /* synthetic */ ResultProcessor HISPj7KHQ7;
    public final /* synthetic */ GameRequestDialog Wja3o2vx62;

    public HISPj7KHQ7(GameRequestDialog gameRequestDialog, com.facebook.share.widget.HISPj7KHQ7 hISPj7KHQ7) {
        this.Wja3o2vx62 = gameRequestDialog;
        this.HISPj7KHQ7 = hISPj7KHQ7;
    }

    public final boolean onActivityResult(int i, Intent intent) {
        return ShareInternalUtility.handleActivityResult(this.Wja3o2vx62.getRequestCode(), i, intent, this.HISPj7KHQ7);
    }
}
