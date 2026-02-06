package com.ironsource;

import android.content.Context;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

public final class iw {
    @NotNull
    private final String[] a = hw.a.a();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final pe f4846b = new pe();

    @C8197BsUTWEAMAI
    @NotNull
    public final JSONObject a() {
        JSONObject a2 = this.f4846b.a(this.a);
        C8255OooO0o0.OooOO0o(a2, "mGlobalDataReader.getDataByKeys(mTokenKeyList)");
        return a(a2);
    }

    @NotNull
    public final JSONObject a(@NotNull Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        JSONObject a2 = this.f4846b.a(context, this.a);
        C8255OooO0o0.OooOO0o(a2, "mGlobalDataReader.getDat…s(context, mTokenKeyList)");
        return a(a2);
    }

    private final JSONObject a(JSONObject jSONObject) {
        JSONObject b2 = qe.b(jSONObject.optJSONObject(ne.u));
        if (b2 != null) {
            jSONObject.put(ne.u, b2);
        }
        return jSONObject;
    }
}
