package com.ironsource;

import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.utils.IronSourceAES;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

public final class yi {
    @NotNull
    public static final yi a = new yi();

    private yi() {
    }

    @NotNull
    public static final JSONObject a() {
        new hk().b(ContextProvider.getInstance().getApplicationContext());
        JSONObject put = new JSONObject().put("data", IronSourceAES.encode(mb.b().c(), new xi().a().toString()));
        C8255OooO0o0.OooOO0o(put, "InitProvider()\n        .…ATA_KEY, encryptedData) }");
        return put;
    }
}
