package com.facebook.share;

import com.facebook.FacebookCallback;
import com.facebook.GraphRequest;
import com.facebook.GraphResponse;
import com.facebook.share.internal.ShareInternalUtility;
import org.json.JSONObject;

public final class Wja3o2vx62 implements GraphRequest.Callback {
    public final /* synthetic */ FacebookCallback HISPj7KHQ7;

    public Wja3o2vx62(FacebookCallback facebookCallback) {
        this.HISPj7KHQ7 = facebookCallback;
    }

    public final void onCompleted(GraphResponse graphResponse) {
        JSONObject jSONObject = graphResponse.getJSONObject();
        ShareInternalUtility.invokeCallbackWithResults(this.HISPj7KHQ7, jSONObject == null ? null : jSONObject.optString("id"), graphResponse);
    }
}
