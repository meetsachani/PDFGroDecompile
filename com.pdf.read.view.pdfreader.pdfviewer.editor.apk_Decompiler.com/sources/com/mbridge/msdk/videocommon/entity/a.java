package com.mbridge.msdk.videocommon.entity;

import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.ironsource.d9;
import org.json.JSONObject;

public class a {
    private String a;

    /* renamed from: b  reason: collision with root package name */
    private String f6249b;

    public a(String str, String str2) {
        this.a = str;
        this.f6249b = str2;
    }

    public static a a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            return new a(jSONObject.optString(RemoteConfigConstants.RequestFieldKey.APP_ID), jSONObject.optString(d9.j));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
