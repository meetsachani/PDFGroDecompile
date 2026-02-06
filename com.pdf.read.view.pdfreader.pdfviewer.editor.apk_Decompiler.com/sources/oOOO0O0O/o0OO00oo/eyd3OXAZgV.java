package oOOO0O0O.o0OO00Oo;

import android.content.Intent;
import com.facebook.FacebookCallback;
import com.facebook.internal.CallbackManagerImpl;
import com.facebook.share.Sharer;
import com.facebook.share.internal.ShareInternalUtility;

public final /* synthetic */ class eyd3OXAZgV implements CallbackManagerImpl.Callback {
    public final /* synthetic */ int HISPj7KHQ7;

    public /* synthetic */ eyd3OXAZgV(int i) {
        this.HISPj7KHQ7 = i;
    }

    public final boolean onActivityResult(int i, Intent intent) {
        return ShareInternalUtility.handleActivityResult(this.HISPj7KHQ7, i, intent, ShareInternalUtility.getShareResultProcessor((FacebookCallback<Sharer.Result>) null));
    }
}
