package com.facebook.gamingservices;

import android.content.Intent;
import com.facebook.FacebookCallback;
import com.facebook.FacebookRequestError;
import com.facebook.gamingservices.FriendFinderDialog;
import com.facebook.internal.CallbackManagerImpl;

public final class OooO00o implements CallbackManagerImpl.Callback {
    public final /* synthetic */ FacebookCallback HISPj7KHQ7;

    public OooO00o(FacebookCallback facebookCallback) {
        this.HISPj7KHQ7 = facebookCallback;
    }

    public final boolean onActivityResult(int i, Intent intent) {
        FacebookCallback facebookCallback = this.HISPj7KHQ7;
        if (intent == null || !intent.hasExtra("error")) {
            facebookCallback.onSuccess(new FriendFinderDialog.Result());
            return true;
        }
        facebookCallback.onError(((FacebookRequestError) intent.getParcelableExtra("error")).getException());
        return true;
    }
}
