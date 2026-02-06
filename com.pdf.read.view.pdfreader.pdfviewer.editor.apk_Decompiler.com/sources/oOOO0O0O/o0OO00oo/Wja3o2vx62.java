package oOOO0O0O.o0OO00Oo;

import android.content.Intent;
import com.facebook.FacebookCallback;
import com.facebook.internal.CallbackManagerImpl;
import com.facebook.share.internal.ShareInternalUtility;

public final /* synthetic */ class Wja3o2vx62 implements CallbackManagerImpl.Callback {
    public final /* synthetic */ int HISPj7KHQ7;
    public final /* synthetic */ FacebookCallback Wja3o2vx62;

    public /* synthetic */ Wja3o2vx62(int i, FacebookCallback facebookCallback) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = facebookCallback;
    }

    public final boolean onActivityResult(int i, Intent intent) {
        return ShareInternalUtility.handleActivityResult(this.HISPj7KHQ7, i, intent, ShareInternalUtility.getShareResultProcessor(this.Wja3o2vx62));
    }
}
