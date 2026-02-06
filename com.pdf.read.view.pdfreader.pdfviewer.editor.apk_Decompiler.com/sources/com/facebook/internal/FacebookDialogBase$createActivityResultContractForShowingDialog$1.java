package com.facebook.internal;

import android.content.Context;
import android.content.Intent;
import com.facebook.CallbackManager;
import com.facebook.FacebookException;
import oOOO0O0O.Oooo0O0.C0613Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class FacebookDialogBase$createActivityResultContractForShowingDialog$1 extends C0613Wja3o2vx62 {
    public final /* synthetic */ FacebookDialogBase HISPj7KHQ7;
    public final /* synthetic */ Object Wja3o2vx62;
    public final /* synthetic */ CallbackManager eyd3OXAZgV;

    public FacebookDialogBase$createActivityResultContractForShowingDialog$1(FacebookDialogBase facebookDialogBase, Object obj, CallbackManager callbackManager) {
        this.HISPj7KHQ7 = facebookDialogBase;
        this.Wja3o2vx62 = obj;
        this.eyd3OXAZgV = callbackManager;
    }

    @NotNull
    public Intent createIntent(@NotNull Context context, Object obj) {
        C8255OooO0o0.OooOOO0(context, "context");
        AppCall access$createAppCallForMode = this.HISPj7KHQ7.Wja3o2vx62(obj, this.Wja3o2vx62);
        Intent requestIntent = access$createAppCallForMode != null ? access$createAppCallForMode.getRequestIntent() : null;
        if (requestIntent != null) {
            access$createAppCallForMode.setPending();
            return requestIntent;
        }
        throw new FacebookException("Content " + obj + " is not supported");
    }

    @NotNull
    public CallbackManager.ActivityResultParameters parseResult(int i, @Nullable Intent intent) {
        FacebookDialogBase facebookDialogBase = this.HISPj7KHQ7;
        CallbackManager callbackManager = this.eyd3OXAZgV;
        if (callbackManager != null) {
            callbackManager.onActivityResult(facebookDialogBase.getRequestCode(), i, intent);
        }
        return new CallbackManager.ActivityResultParameters(facebookDialogBase.getRequestCode(), i, intent);
    }
}
