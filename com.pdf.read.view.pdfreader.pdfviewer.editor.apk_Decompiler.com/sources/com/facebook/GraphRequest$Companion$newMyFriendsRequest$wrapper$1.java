package com.facebook;

import com.facebook.GraphRequest;
import com.ironsource.qt;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

public final class GraphRequest$Companion$newMyFriendsRequest$wrapper$1 implements GraphRequest.Callback {
    public final /* synthetic */ GraphRequest.GraphJSONArrayCallback HISPj7KHQ7;

    public GraphRequest$Companion$newMyFriendsRequest$wrapper$1(GraphRequest.GraphJSONArrayCallback graphJSONArrayCallback) {
        this.HISPj7KHQ7 = graphJSONArrayCallback;
    }

    public void onCompleted(@NotNull GraphResponse graphResponse) {
        C8255OooO0o0.OooOOO0(graphResponse, qt.n);
        GraphRequest.GraphJSONArrayCallback graphJSONArrayCallback = this.HISPj7KHQ7;
        if (graphJSONArrayCallback != null) {
            JSONObject jSONObject = graphResponse.getJSONObject();
            graphJSONArrayCallback.onCompleted(jSONObject != null ? jSONObject.optJSONArray("data") : null, graphResponse);
        }
    }
}
