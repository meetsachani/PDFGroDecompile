package com.facebook.internal;

import com.facebook.GraphRequest;
import com.facebook.GraphResponse;
import com.facebook.internal.Utility;
import com.ironsource.qt;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.json.JSONObject;

/* renamed from: com.facebook.internal.OooOOOo  reason: case insensitive filesystem */
public final /* synthetic */ class C3568OooOOOo implements GraphRequest.Callback {
    public final /* synthetic */ Utility.GraphMeRequestWithCacheCallback HISPj7KHQ7;
    public final /* synthetic */ String Wja3o2vx62;

    public /* synthetic */ C3568OooOOOo(String str, Utility.GraphMeRequestWithCacheCallback graphMeRequestWithCacheCallback) {
        this.HISPj7KHQ7 = graphMeRequestWithCacheCallback;
        this.Wja3o2vx62 = str;
    }

    public final void onCompleted(GraphResponse graphResponse) {
        Utility.GraphMeRequestWithCacheCallback graphMeRequestWithCacheCallback = this.HISPj7KHQ7;
        C8255OooO0o0.OooOOO0(graphMeRequestWithCacheCallback, "$callback");
        String str = this.Wja3o2vx62;
        C8255OooO0o0.OooOOO0(str, "$accessToken");
        C8255OooO0o0.OooOOO0(graphResponse, qt.n);
        if (graphResponse.getError() != null) {
            graphMeRequestWithCacheCallback.onFailure(graphResponse.getError().getException());
            return;
        }
        JSONObject jsonObject = graphResponse.getJsonObject();
        if (jsonObject != null) {
            ProfileInformationCache.putProfileInformation(str, jsonObject);
            graphMeRequestWithCacheCallback.onSuccess(graphResponse.getJsonObject());
            return;
        }
        throw new IllegalStateException("Required value was null.".toString());
    }
}
