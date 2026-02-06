package com.mbridge.msdk.foundation.tools;

import android.content.Context;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.authoritycontroller.c;
import org.json.JSONException;
import org.json.JSONObject;

public class s extends d {
    public int w = k0.h();
    public int x = k0.v();

    public s(Context context) {
        super(context);
    }

    public JSONObject a() {
        JSONObject a = super.a();
        try {
            if (c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("dmt", this.x + "");
                jSONObject.put("dmf", this.w);
            }
        } catch (JSONException e) {
            if (MBridgeConstans.DEBUG) {
                o0.b("DomainDeviceInfo", e.getMessage());
            }
        }
        return a;
    }
}
