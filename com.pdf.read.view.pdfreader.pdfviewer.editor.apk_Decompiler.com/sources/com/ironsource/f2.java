package com.ironsource;

import com.ironsource.d9;
import java.util.LinkedHashMap;
import java.util.Map;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.OooOO0;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

public final class f2 implements ku<JSONObject>, iu<d2> {
    @NotNull
    private final Map<String, wo> a = new LinkedHashMap();

    @NotNull
    /* renamed from: b */
    public JSONObject a(@NotNull ju juVar) {
        C8255OooO0o0.OooOOO0(juVar, d9.a.t);
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry next : this.a.entrySet()) {
            String str = (String) next.getKey();
            JSONObject b2 = ((wo) next.getValue()).a(juVar);
            if (b2.length() > 0) {
                jSONObject.put(OooOO0.o0000o0O(str, "_", str), b2);
            }
        }
        return jSONObject;
    }

    public void a(@NotNull d2 d2Var) {
        C8255OooO0o0.OooOOO0(d2Var, "record");
        String d = d2Var.d();
        Map<String, wo> map = this.a;
        wo woVar = map.get(d);
        if (woVar == null) {
            woVar = new wo();
            map.put(d, woVar);
        }
        woVar.a(d2Var.a(new e2()));
    }
}
