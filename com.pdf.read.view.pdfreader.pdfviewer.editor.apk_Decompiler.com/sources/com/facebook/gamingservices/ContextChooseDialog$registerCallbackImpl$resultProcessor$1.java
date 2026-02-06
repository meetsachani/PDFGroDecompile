package com.facebook.gamingservices;

import android.os.Bundle;
import com.facebook.FacebookCallback;
import com.facebook.FacebookException;
import com.facebook.gamingservices.ContextChooseDialog;
import com.facebook.internal.AppCall;
import com.facebook.share.internal.ResultProcessor;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ContextChooseDialog$registerCallbackImpl$resultProcessor$1 extends ResultProcessor {
    public final /* synthetic */ FacebookCallback HISPj7KHQ7;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ContextChooseDialog$registerCallbackImpl$resultProcessor$1(FacebookCallback facebookCallback) {
        super(facebookCallback);
        this.HISPj7KHQ7 = facebookCallback;
    }

    public void onSuccess(@NotNull AppCall appCall, @Nullable Bundle bundle) {
        C8255OooO0o0.OooOOO0(appCall, "appCall");
        if (bundle != null) {
            String string = bundle.getString("error_message");
            FacebookCallback facebookCallback = this.HISPj7KHQ7;
            if (string != null) {
                facebookCallback.onError(new FacebookException(bundle.getString("error_message")));
                return;
            }
            String string2 = bundle.getString("id");
            if (string2 != null) {
                GamingContext.Companion.setCurrentGamingContext(new GamingContext(string2));
                facebookCallback.onSuccess(new ContextChooseDialog.Result(bundle));
            }
            facebookCallback.onError(new FacebookException(bundle.getString("Invalid response received from server.")));
            return;
        }
        onCancel(appCall);
    }
}
