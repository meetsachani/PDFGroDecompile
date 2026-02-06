package com.facebook.login;

import android.os.Bundle;
import com.facebook.FacebookException;
import com.facebook.internal.NativeProtocol;
import com.facebook.internal.Utility;
import com.facebook.login.LoginClient;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

public final class GetTokenLoginMethodHandler$complete$1 implements Utility.GraphMeRequestWithCacheCallback {
    public final /* synthetic */ Bundle HISPj7KHQ7;
    public final /* synthetic */ GetTokenLoginMethodHandler Wja3o2vx62;
    public final /* synthetic */ LoginClient.Request eyd3OXAZgV;

    public GetTokenLoginMethodHandler$complete$1(Bundle bundle, GetTokenLoginMethodHandler getTokenLoginMethodHandler, LoginClient.Request request) {
        this.HISPj7KHQ7 = bundle;
        this.Wja3o2vx62 = getTokenLoginMethodHandler;
        this.eyd3OXAZgV = request;
    }

    public void onFailure(@Nullable FacebookException facebookException) {
        GetTokenLoginMethodHandler getTokenLoginMethodHandler = this.Wja3o2vx62;
        getTokenLoginMethodHandler.getLoginClient().complete(LoginClient.Result.Companion.createErrorResult$default(LoginClient.Result.Companion, getTokenLoginMethodHandler.getLoginClient().getPendingRequest(), "Caught exception", facebookException != null ? facebookException.getMessage() : null, (String) null, 8, (Object) null));
    }

    public void onSuccess(@Nullable JSONObject jSONObject) {
        String str;
        Bundle bundle = this.HISPj7KHQ7;
        GetTokenLoginMethodHandler getTokenLoginMethodHandler = this.Wja3o2vx62;
        if (jSONObject != null) {
            try {
                str = jSONObject.getString("id");
            } catch (JSONException e) {
                getTokenLoginMethodHandler.getLoginClient().complete(LoginClient.Result.Companion.createErrorResult$default(LoginClient.Result.Companion, getTokenLoginMethodHandler.getLoginClient().getPendingRequest(), "Caught exception", e.getMessage(), (String) null, 8, (Object) null));
                return;
            }
        } else {
            str = null;
        }
        bundle.putString(NativeProtocol.EXTRA_USER_ID, str);
        getTokenLoginMethodHandler.onComplete(this.eyd3OXAZgV, bundle);
    }
}
