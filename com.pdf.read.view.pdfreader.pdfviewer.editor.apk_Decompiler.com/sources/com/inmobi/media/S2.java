package com.inmobi.media;

import com.inmobi.commons.core.configs.Config;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.json.JSONException;
import org.json.JSONObject;

public final class S2 {
    public final Config a;

    /* renamed from: b  reason: collision with root package name */
    public final int f4421b = -1;
    public N2 c;

    public S2(JSONObject jSONObject, Config config) {
        C8255OooO0o0.OooOOO0(config, "config");
        this.a = config;
        int i = -1;
        if (jSONObject != null) {
            try {
                int i2 = jSONObject.getInt("status");
                if (i2 == 200) {
                    i = 200;
                } else if (i2 != 304) {
                    int i3 = 404;
                    if (i2 != 404) {
                        i3 = 500;
                        if (i2 != 500) {
                        }
                    }
                    i = i3;
                } else {
                    i = 304;
                }
                this.f4421b = i;
                if (i == 200) {
                    JSONObject jSONObject2 = jSONObject.getJSONObject("content");
                    C2 c2 = Config.Companion;
                    String type = config.getType();
                    C8255OooO0o0.OooOO0(jSONObject2);
                    String accountId$media_release = config.getAccountId$media_release();
                    long currentTimeMillis = System.currentTimeMillis();
                    c2.getClass();
                    Config a2 = C2.a(type, jSONObject2, accountId$media_release, currentTimeMillis);
                    if (a2 == null) {
                        this.c = new N2((byte) 3, "The received config has failed backend contract.");
                    } else {
                        this.a = a2;
                    }
                    this.a.getType();
                    this.a.isValid();
                    if (!this.a.isValid()) {
                        N2 n2 = new N2((byte) 2, "The received config has failed validation.");
                        this.a.getType();
                        this.c = n2;
                    }
                } else if (i == 304) {
                    config.getType();
                } else {
                    N2 n22 = new N2((byte) 1, "Internal error");
                    config.getType();
                    this.c = n22;
                }
            } catch (JSONException e) {
                String localizedMessage = e.getLocalizedMessage();
                N2 n23 = new N2((byte) 2, localizedMessage == null ? "Exception in config validation" : localizedMessage);
                this.a.getType();
                this.c = n23;
            }
        }
    }
}
