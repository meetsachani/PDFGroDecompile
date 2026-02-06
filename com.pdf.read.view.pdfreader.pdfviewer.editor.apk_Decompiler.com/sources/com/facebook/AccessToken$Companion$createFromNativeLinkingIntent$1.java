package com.facebook;

import android.os.Bundle;
import com.facebook.AccessToken;
import com.facebook.internal.Utility;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

public final class AccessToken$Companion$createFromNativeLinkingIntent$1 implements Utility.GraphMeRequestWithCacheCallback {
    public final /* synthetic */ Bundle HISPj7KHQ7;
    public final /* synthetic */ AccessToken.AccessTokenCreationCallback Wja3o2vx62;
    public final /* synthetic */ String eyd3OXAZgV;

    public AccessToken$Companion$createFromNativeLinkingIntent$1(Bundle bundle, AccessToken.AccessTokenCreationCallback accessTokenCreationCallback, String str) {
        this.HISPj7KHQ7 = bundle;
        this.Wja3o2vx62 = accessTokenCreationCallback;
        this.eyd3OXAZgV = str;
    }

    public void onFailure(@Nullable FacebookException facebookException) {
        this.Wja3o2vx62.onError(facebookException);
    }

    public void onSuccess(@Nullable JSONObject jSONObject) {
        String str;
        AccessToken.AccessTokenCreationCallback accessTokenCreationCallback = this.Wja3o2vx62;
        if (jSONObject != null) {
            try {
                str = jSONObject.getString("id");
            } catch (Exception unused) {
                accessTokenCreationCallback.onError(new FacebookException("Unable to generate access token due to missing user id"));
                return;
            }
        } else {
            str = null;
        }
        if (str != null) {
            this.HISPj7KHQ7.putString("user_id", str);
            accessTokenCreationCallback.onSuccess(AccessToken.Companion.getClass());
            return;
        }
        throw new IllegalStateException("Required value was null.".toString());
    }
}
