package com.applovin.impl;

import com.applovin.impl.sdk.j;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.l;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.Collections;
import java.util.List;
import oOOO0O0O.o00oO0o.C3038OoooO;
import org.json.JSONArray;
import org.json.JSONObject;

public class s6 {
    private final k a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f3470b;
    private List c;

    public s6(k kVar) {
        this.a = kVar;
        n4 n4Var = n4.G;
        this.f3470b = ((Boolean) kVar.a(n4Var, (Object) Boolean.FALSE)).booleanValue() || x.a(k.o()).a("applovin.sdk.is_test_environment") || AppLovinSdkUtils.isEmulator() || kVar.B().R();
        kVar.c(n4Var);
    }

    private void e() {
        j u = this.a.u();
        if (this.f3470b) {
            u.b(this.c);
        } else {
            u.a(this.c);
        }
    }

    public void a(String str) {
        if (StringUtils.isValidString(str)) {
            a(Collections.singletonList(str));
        } else {
            a((List) null);
        }
    }

    public List b() {
        return this.c;
    }

    public boolean c() {
        return this.f3470b;
    }

    public boolean d() {
        List list = this.c;
        return list != null && !list.isEmpty();
    }

    public void a(List list) {
        if (list != null || this.c != null) {
            if (list == null || !list.equals(this.c)) {
                this.c = list;
                e();
            }
        }
    }

    public void a() {
        this.a.b(n4.G, (Object) Boolean.TRUE);
    }

    public void a(JSONObject jSONObject) {
        if (!this.f3470b) {
            JSONArray OooO = C3038OoooO.OooO(jSONObject, "test_mode_idfas");
            l B = this.a.B();
            boolean R = B.R();
            String a2 = B.f().a();
            l.b E = B.E();
            this.f3470b = R || JsonUtils.containsCaseInsensitiveString(a2, OooO) || JsonUtils.containsCaseInsensitiveString(E != null ? E.a : null, OooO);
        }
    }
}
