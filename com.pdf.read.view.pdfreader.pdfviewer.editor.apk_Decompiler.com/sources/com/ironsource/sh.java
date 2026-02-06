package com.ironsource;

import android.util.Base64;
import com.ironsource.mediationsdk.logger.IronLog;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

public class sh implements dg {
    public String a(Map<String, Object> map) {
        try {
            String encodeToString = Base64.encodeToString(new JSONObject().put(dc.Q, dc.R).put("data", new JSONObject(map)).toString().getBytes(), 2);
            return "data=" + encodeToString;
        } catch (JSONException e) {
            q9.d().a((Throwable) e);
            IronLog.INTERNAL.error(e.toString());
            return "";
        }
    }
}
