package com.facebook.gamingservices;

import com.facebook.FacebookCallback;
import com.facebook.FacebookException;
import com.facebook.GraphResponse;
import com.facebook.gamingservices.cloudgaming.DaemonRequest;
import com.facebook.gamingservices.cloudgaming.internal.SDKAnalyticsEvents;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.facebook.gamingservices.OooO0Oo  reason: case insensitive filesystem */
public final class C3558OooO0Oo implements DaemonRequest.Callback {
    public final /* synthetic */ GameRequestDialog o0000OO0;

    public C3558OooO0Oo(GameRequestDialog gameRequestDialog) {
        this.o0000OO0 = gameRequestDialog;
    }

    /* JADX WARNING: type inference failed for: r1v2, types: [java.lang.Object, com.facebook.gamingservices.GameRequestDialog$Result] */
    public final void onCompleted(GraphResponse graphResponse) {
        GameRequestDialog gameRequestDialog = this.o0000OO0;
        if (gameRequestDialog.mCallback == null) {
            return;
        }
        if (graphResponse.getError() != null) {
            gameRequestDialog.mCallback.onError(new FacebookException(graphResponse.getError().getErrorMessage()));
            return;
        }
        FacebookCallback SJowARcXwM = gameRequestDialog.mCallback;
        ? obj = new Object();
        try {
            JSONObject jSONObject = graphResponse.getJSONObject();
            JSONObject optJSONObject = jSONObject.optJSONObject("data");
            if (optJSONObject != null) {
                jSONObject = optJSONObject;
            }
            obj.HISPj7KHQ7 = jSONObject.getString(SDKAnalyticsEvents.PARAMETER_REQUEST_ID);
            obj.Wja3o2vx62 = new ArrayList();
            JSONArray jSONArray = jSONObject.getJSONArray("to");
            for (int i = 0; i < jSONArray.length(); i++) {
                obj.Wja3o2vx62.add(jSONArray.getString(i));
            }
        } catch (JSONException unused) {
            obj.HISPj7KHQ7 = null;
            obj.Wja3o2vx62 = new ArrayList();
        }
        SJowARcXwM.onSuccess(obj);
    }
}
