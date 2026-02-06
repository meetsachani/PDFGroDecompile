package com.applovin.impl;

import com.applovin.impl.m0;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.JsonUtils;
import java.util.Map;
import org.json.JSONObject;

public abstract class c6 extends e6 {
    public c6(String str, k kVar) {
        super(str, kVar);
    }

    private JSONObject a(b4 b4Var) {
        JSONObject e = e();
        JsonUtils.putString(e, "result", b4Var.b());
        Map a2 = b4Var.a();
        if (a2 != null) {
            JsonUtils.putJSONObject(e, "params", new JSONObject(a2));
        }
        return e;
    }

    public abstract void b(JSONObject jSONObject);

    public int g() {
        return ((Integer) this.a.a(l4.b1)).intValue();
    }

    public abstract b4 h();

    public abstract void i();

    public void run() {
        b4 h = h();
        if (h != null) {
            if (o.a()) {
                o oVar = this.c;
                String str = this.f3570b;
                oVar.a(str, "Reporting pending reward: " + h + "...");
            }
            a(a(h), new a());
            return;
        }
        if (o.a()) {
            this.c.b(this.f3570b, "Pending reward not found");
        }
        i();
    }

    public class a implements m0.e {
        public a() {
        }

        public void a(String str, JSONObject jSONObject, int i) {
            c6.this.b(jSONObject);
        }

        public void a(String str, int i, String str2, JSONObject jSONObject) {
            c6.this.a(i);
        }
    }
}
