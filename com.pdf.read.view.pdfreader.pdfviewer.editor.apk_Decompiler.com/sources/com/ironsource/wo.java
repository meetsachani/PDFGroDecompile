package com.ironsource;

import com.ironsource.d9;
import java.util.LinkedHashMap;
import java.util.Map;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONObject;

public final class wo implements ku<JSONObject>, iu<uo> {
    @NotNull
    private final Map<String, f3> a = new LinkedHashMap();

    @NotNull
    /* renamed from: b */
    public JSONObject a(@NotNull ju juVar) {
        C8255OooO0o0.OooOOO0(juVar, d9.a.t);
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry next : this.a.entrySet()) {
            String str = (String) next.getKey();
            JSONArray b2 = ((f3) next.getValue()).a(juVar);
            if (b2.length() > 0) {
                jSONObject.put(str, b2);
            }
        }
        return jSONObject;
    }

    public void a(@NotNull uo uoVar) {
        C8255OooO0o0.OooOOO0(uoVar, "record");
        String c = uoVar.c();
        Map<String, f3> map = this.a;
        f3 f3Var = map.get(c);
        if (f3Var == null) {
            f3Var = new f3();
            map.put(c, f3Var);
        }
        f3Var.a(uoVar.a(new vo()));
    }
}
