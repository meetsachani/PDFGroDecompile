package com.facebook.gamingservices;

import android.content.Intent;
import com.facebook.FacebookCallback;
import com.facebook.FacebookRequestError;
import com.facebook.gamingservices.GamingGroupIntegration;
import com.facebook.internal.CallbackManagerImpl;

/* renamed from: com.facebook.gamingservices.OooO0oo  reason: case insensitive filesystem */
public final class C3561OooO0oo implements CallbackManagerImpl.Callback {
    public final /* synthetic */ FacebookCallback HISPj7KHQ7;

    public C3561OooO0oo(FacebookCallback facebookCallback) {
        this.HISPj7KHQ7 = facebookCallback;
    }

    public final boolean onActivityResult(int i, Intent intent) {
        FacebookCallback facebookCallback = this.HISPj7KHQ7;
        if (intent == null || !intent.hasExtra("error")) {
            facebookCallback.onSuccess(new GamingGroupIntegration.Result());
            return true;
        }
        facebookCallback.onError(((FacebookRequestError) intent.getParcelableExtra("error")).getException());
        return true;
    }
}
