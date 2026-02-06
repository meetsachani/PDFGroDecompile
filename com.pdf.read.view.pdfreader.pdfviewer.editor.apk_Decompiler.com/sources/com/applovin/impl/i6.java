package com.applovin.impl;

import com.applovin.impl.m0;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.JsonUtils;
import java.util.Collections;
import java.util.Map;
import oOOO0O0O.o00oO0o.C3038OoooO;
import org.json.JSONObject;

public abstract class i6 extends e6 {
    public i6(String str, k kVar) {
        super(str, kVar);
    }

    private b4 b(JSONObject jSONObject) {
        Map<String, String> map;
        String str;
        JSONObject jSONObject2 = JsonUtils.getJSONObject(C3038OoooO.OooO(jSONObject, "results"), 0, new JSONObject());
        n0.c(jSONObject2, this.a);
        n0.b(jSONObject, this.a);
        n0.a(jSONObject, this.a);
        try {
            map = JsonUtils.toStringMap((JSONObject) jSONObject2.get("params"));
        } catch (Throwable unused) {
            map = Collections.emptyMap();
        }
        try {
            str = jSONObject2.getString("result");
        } catch (Throwable unused2) {
            str = "network_timeout";
        }
        return b4.a(str, map);
    }

    /* access modifiers changed from: private */
    public void c(JSONObject jSONObject) {
        b4 b2 = b(jSONObject);
        a(b2);
        if (o.a()) {
            o oVar = this.c;
            String str = this.f3570b;
            oVar.a(str, "Pending reward handled: " + b2);
        }
    }

    public abstract void a(b4 b4Var);

    public int g() {
        return ((Integer) this.a.a(l4.a1)).intValue();
    }

    public abstract boolean h();

    public void run() {
        a(e(), new a());
    }

    public class a implements m0.e {
        public a() {
        }

        public void a(String str, JSONObject jSONObject, int i) {
            if (i6.this.h()) {
                o oVar = i6.this.c;
                if (o.a()) {
                    i6 i6Var = i6.this;
                    o oVar2 = i6Var.c;
                    String str2 = i6Var.f3570b;
                    oVar2.b(str2, "Reward validation succeeded with code " + i + " but task was cancelled already");
                }
                o oVar3 = i6.this.c;
                if (o.a()) {
                    i6 i6Var2 = i6.this;
                    o oVar4 = i6Var2.c;
                    String str3 = i6Var2.f3570b;
                    oVar4.b(str3, "Response: " + jSONObject);
                    return;
                }
                return;
            }
            o oVar5 = i6.this.c;
            if (o.a()) {
                i6 i6Var3 = i6.this;
                o oVar6 = i6Var3.c;
                String str4 = i6Var3.f3570b;
                oVar6.a(str4, "Reward validation succeeded with code " + i + " and response: " + jSONObject);
            }
            i6.this.c(jSONObject);
        }

        public void a(String str, int i, String str2, JSONObject jSONObject) {
            if (i6.this.h()) {
                o oVar = i6.this.c;
                if (o.a()) {
                    i6 i6Var = i6.this;
                    o oVar2 = i6Var.c;
                    String str3 = i6Var.f3570b;
                    oVar2.b(str3, "Reward validation failed with error code " + i + " but task was cancelled already");
                    return;
                }
                return;
            }
            o oVar3 = i6.this.c;
            if (o.a()) {
                i6 i6Var2 = i6.this;
                o oVar4 = i6Var2.c;
                String str4 = i6Var2.f3570b;
                oVar4.b(str4, "Reward validation failed with code " + i + " and error: " + str2);
            }
            i6.this.a(i);
        }
    }
}
