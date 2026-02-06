package com.ironsource;

import android.content.Context;
import com.ironsource.d9;
import com.ironsource.sdk.service.Connectivity.BroadcastReceiverStrategy;
import com.ironsource.sdk.utils.Logger;
import org.json.JSONObject;

public abstract class x8 implements qf {
    private pf a;

    public x8(JSONObject jSONObject, Context context) {
        pf a2 = a(jSONObject, context);
        this.a = a2;
        Logger.i("x8", "created ConnectivityAdapter with strategy ".concat(a2.getClass().getSimpleName()));
    }

    private pf a(JSONObject jSONObject, Context context) {
        if (jSONObject.optInt(d9.i.g0) == 1) {
            return new BroadcastReceiverStrategy(this);
        }
        return !b4.c(context, "android.permission.ACCESS_NETWORK_STATE") ? new BroadcastReceiverStrategy(this) : new lo(this);
    }

    public void b() {
        this.a.a();
    }

    public void c(Context context) {
        this.a.a(context);
    }

    public JSONObject a(Context context) {
        return this.a.c(context);
    }

    public void b(Context context) {
        this.a.b(context);
    }

    public void a() {
    }

    public void b(String str, JSONObject jSONObject) {
    }

    public void a(String str, JSONObject jSONObject) {
    }
}
