package com.bytedance.sdk.openadsdk.sWS.Eq;

import com.facebook.devicerequests.internal.DeviceRequestsHelper;
import com.ironsource.ne;
import org.json.JSONException;
import org.json.JSONObject;

public class Eq {

    public static class Is {
        public final String Is;
        public final JSONObject vDE;

        public Is(String str, JSONObject jSONObject) {
            this.Is = str;
            this.vDE = jSONObject;
            JSONObject optJSONObject = jSONObject.optJSONObject(DeviceRequestsHelper.DEVICE_INFO_PARAM);
            if (optJSONObject != null) {
                try {
                    optJSONObject.put(ne.T0, com.bytedance.sdk.openadsdk.Dv.Is.vDE.Is.Is().vDE());
                    jSONObject.put(DeviceRequestsHelper.DEVICE_INFO_PARAM, optJSONObject);
                } catch (JSONException unused) {
                }
            }
        }
    }

    public static vDE Is() {
        return EM.Is();
    }
}
