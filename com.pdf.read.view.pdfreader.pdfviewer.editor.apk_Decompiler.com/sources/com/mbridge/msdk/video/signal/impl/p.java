package com.mbridge.msdk.video.signal.impl;

import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.tools.r;
import org.json.JSONException;
import org.json.JSONObject;

public class p extends g {
    public void a(JSONObject jSONObject) {
        try {
            jSONObject.put("device", new r(c.m().d()).a());
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }
}
