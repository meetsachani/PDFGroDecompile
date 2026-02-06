package com.facebook;

import com.facebook.AccessTokenManager;
import com.facebook.GraphRequest;
import com.facebook.internal.Logger;
import com.facebook.internal.Utility;
import com.facebook.internal.instrument.InstrumentData;
import com.facebook.internal.instrument.errorreport.ErrorReportData;
import com.ironsource.qt;
import java.util.ArrayList;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final /* synthetic */ class eyd3OXAZgV implements GraphRequest.Callback {
    public final /* synthetic */ int HISPj7KHQ7;
    public final /* synthetic */ Object Wja3o2vx62;

    public /* synthetic */ eyd3OXAZgV(Object obj, int i) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = obj;
    }

    public final void onCompleted(GraphResponse graphResponse) {
        JSONObject jsonObject;
        JSONObject jsonObject2;
        JSONArray jSONArray = null;
        Object obj = this.Wja3o2vx62;
        switch (this.HISPj7KHQ7) {
            case 0:
                AccessTokenManager.Companion companion = AccessTokenManager.Companion;
                BsUTWEAMAI bsUTWEAMAI = (BsUTWEAMAI) obj;
                C8255OooO0o0.OooOOO0(bsUTWEAMAI, "$refreshResult");
                C8255OooO0o0.OooOOO0(graphResponse, qt.n);
                JSONObject jsonObject3 = graphResponse.getJsonObject();
                if (jsonObject3 != null) {
                    bsUTWEAMAI.R7N8DF4OVS(jsonObject3.optString("access_token"));
                    bsUTWEAMAI.SJowARcXwM(jsonObject3.optInt("expires_at"));
                    bsUTWEAMAI.OyIbF7L6XB(jsonObject3.optInt(AccessToken.EXPIRES_IN_KEY));
                    bsUTWEAMAI.cWbN6pumKk(Long.valueOf(jsonObject3.optLong(AccessToken.DATA_ACCESS_EXPIRATION_TIME)));
                    bsUTWEAMAI.OooO00o(jsonObject3.optString("graph_domain", (String) null));
                    return;
                }
                return;
            case 1:
                GraphRequest.Companion companion2 = GraphRequest.Companion;
                C8255OooO0o0.OooOOO0(graphResponse, qt.n);
                JSONObject jSONObject = graphResponse.getJSONObject();
                JSONObject optJSONObject = jSONObject != null ? jSONObject.optJSONObject("__debug__") : null;
                JSONArray optJSONArray = optJSONObject != null ? optJSONObject.optJSONArray("messages") : null;
                if (optJSONArray != null) {
                    int length = optJSONArray.length();
                    for (int i = 0; i < length; i++) {
                        JSONObject optJSONObject2 = optJSONArray.optJSONObject(i);
                        String optString = optJSONObject2 != null ? optJSONObject2.optString("message") : null;
                        String optString2 = optJSONObject2 != null ? optJSONObject2.optString("type") : null;
                        String optString3 = optJSONObject2 != null ? optJSONObject2.optString("link") : null;
                        if (!(optString == null || optString2 == null)) {
                            LoggingBehavior loggingBehavior = LoggingBehavior.GRAPH_API_DEBUG_INFO;
                            if (optString2.equals("warning")) {
                                loggingBehavior = LoggingBehavior.GRAPH_API_DEBUG_WARNING;
                            }
                            if (!Utility.isNullOrEmpty(optString3)) {
                                optString = C0810OooO0o.OooO0oo(optString, " Link: ", optString3);
                            }
                            Logger.Companion companion3 = Logger.Companion;
                            String str = GraphRequest.TAG;
                            C8255OooO0o0.OooOO0o(str, "TAG");
                            companion3.log(loggingBehavior, str, optString);
                        }
                    }
                }
                GraphRequest.Callback callback = (GraphRequest.Callback) obj;
                if (callback != null) {
                    callback.onCompleted(graphResponse);
                    return;
                }
                return;
            case 2:
                C8255OooO0o0.OooOOO0(graphResponse, qt.n);
                GraphRequest.GraphJSONArrayCallback graphJSONArrayCallback = (GraphRequest.GraphJSONArrayCallback) obj;
                if (graphJSONArrayCallback != null) {
                    JSONObject jSONObject2 = graphResponse.getJSONObject();
                    if (jSONObject2 != null) {
                        jSONArray = jSONObject2.optJSONArray("data");
                    }
                    graphJSONArrayCallback.onCompleted(jSONArray, graphResponse);
                    return;
                }
                return;
            case 3:
                C8255OooO0o0.OooOOO0(graphResponse, qt.n);
                GraphRequest.GraphJSONObjectCallback graphJSONObjectCallback = (GraphRequest.GraphJSONObjectCallback) obj;
                if (graphJSONObjectCallback != null) {
                    graphJSONObjectCallback.onCompleted(graphResponse.getJSONObject(), graphResponse);
                    return;
                }
                return;
            case 4:
                InstrumentData instrumentData = (InstrumentData) obj;
                C8255OooO0o0.OooOOO0(instrumentData, "$instrumentData");
                C8255OooO0o0.OooOOO0(graphResponse, qt.n);
                try {
                    if (graphResponse.getError() == null && (jsonObject = graphResponse.getJsonObject()) != null && jsonObject.getBoolean("success")) {
                        instrumentData.clear();
                        return;
                    }
                    return;
                } catch (JSONException unused) {
                    return;
                }
            default:
                ArrayList<ErrorReportData> arrayList = (ArrayList) obj;
                C8255OooO0o0.OooOOO0(arrayList, "$validReports");
                C8255OooO0o0.OooOOO0(graphResponse, qt.n);
                try {
                    if (graphResponse.getError() == null && (jsonObject2 = graphResponse.getJsonObject()) != null && jsonObject2.getBoolean("success")) {
                        for (ErrorReportData clear : arrayList) {
                            clear.clear();
                        }
                        return;
                    }
                    return;
                } catch (JSONException unused2) {
                    return;
                }
        }
    }
}
