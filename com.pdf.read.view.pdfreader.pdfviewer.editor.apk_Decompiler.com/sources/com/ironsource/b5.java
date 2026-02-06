package com.ironsource;

import com.ironsource.ne;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

public final class b5 {
    @Nullable
    private final ne.a a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final ArrayList<String> f4642b = new ArrayList<>(new z4().a());
    @NotNull
    private final pe c = new pe();

    public b5(@Nullable ne.a aVar) {
        this.a = aVar;
    }

    @NotNull
    public final JSONObject a() {
        ne.a aVar = this.a;
        JSONObject a2 = aVar != null ? this.c.a((List<String>) this.f4642b, aVar) : null;
        if (a2 == null) {
            a2 = this.c.a((List<String>) this.f4642b);
            C8255OooO0o0.OooOO0o(a2, "mGlobalDataReader.getDataByKeys(mAuctionKeyList)");
        }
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
