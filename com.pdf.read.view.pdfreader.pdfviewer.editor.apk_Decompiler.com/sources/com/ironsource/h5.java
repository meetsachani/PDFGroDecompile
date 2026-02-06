package com.ironsource;

import com.ironsource.mediationsdk.e;
import java.net.URL;
import org.json.JSONObject;

public class h5 extends e.a {
    public h5(r4 r4Var, URL url, JSONObject jSONObject, boolean z, o5 o5Var) {
        super(r4Var, url, jSONObject, z, o5Var);
    }

    public void a(boolean z, r4 r4Var, long j) {
        if (z) {
            try {
                ((a5) r4Var).a(this.f4950b, this.f + 1, j, this.j, this.i);
            } catch (Exception e) {
                q9.d().a((Throwable) e);
                r4Var.a(1009, e.getMessage(), this.f + 1, this.g, j);
            }
        } else {
            r4Var.a(this.c, this.d, this.f + 1, this.g, j);
        }
    }
}
