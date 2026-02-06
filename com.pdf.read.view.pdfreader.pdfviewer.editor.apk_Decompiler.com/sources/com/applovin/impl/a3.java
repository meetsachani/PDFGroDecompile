package com.applovin.impl;

import android.os.Bundle;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.utils.BundleUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import oOOO0O0O.OoooOO0.C0761HISPj7KHQ7;
import oOOO0O0O.o00OOO.eyd3OXAZgV;
import org.json.JSONArray;
import org.json.JSONObject;

public class a3 {
    protected final k a;

    /* renamed from: b  reason: collision with root package name */
    private final JSONObject f3259b;
    private final Object c = new Object();
    protected final JSONObject d;
    protected final Object e = new Object();
    private final Map f;
    private final v4 g;
    protected final v4 h;
    private String i;
    private String j;

    public a3(Map map, JSONObject jSONObject, JSONObject jSONObject2, k kVar) {
        if (kVar == null) {
            throw new IllegalArgumentException("No sdk specified");
        } else if (jSONObject2 == null) {
            throw new IllegalArgumentException("No full response specified");
        } else if (jSONObject != null) {
            this.a = kVar;
            if (((Boolean) kVar.a(l4.Y5)).booleanValue()) {
                this.g = new v4(jSONObject2);
                this.h = new v4(jSONObject);
                this.f3259b = null;
                this.d = null;
            } else {
                this.f3259b = jSONObject2;
                this.d = jSONObject;
                this.g = null;
                this.h = null;
            }
            this.f = map;
        } else {
            throw new IllegalArgumentException("No ad object specified");
        }
    }

    private int j() {
        return a("mute_state", b("mute_state", ((Integer) this.a.a(g3.z7)).intValue()));
    }

    public JSONObject a() {
        JSONObject jSONObject;
        v4 v4Var = this.h;
        if (v4Var != null) {
            return v4Var.a();
        }
        synchronized (this.e) {
            jSONObject = this.d;
        }
        return jSONObject;
    }

    public Boolean b(String str, Boolean bool) {
        Boolean bool2;
        v4 v4Var = this.g;
        if (v4Var != null) {
            return v4Var.a(str, bool);
        }
        synchronized (this.c) {
            bool2 = JsonUtils.getBoolean(this.f3259b, str, bool);
        }
        return bool2;
    }

    public boolean c(String str) {
        boolean has;
        v4 v4Var = this.h;
        if (v4Var != null) {
            return v4Var.a(str);
        }
        synchronized (this.e) {
            has = this.d.has(str);
        }
        return has;
    }

    public boolean d(String str) {
        boolean has;
        v4 v4Var = this.g;
        if (v4Var != null) {
            return v4Var.a(str);
        }
        synchronized (this.c) {
            has = this.f3259b.has(str);
        }
        return has;
    }

    public Object e(String str) {
        Object opt;
        v4 v4Var = this.h;
        if (v4Var != null) {
            return v4Var.b(str);
        }
        synchronized (this.e) {
            opt = this.d.opt(str);
        }
        return opt;
    }

    public Bundle f() {
        return BundleUtils.getBundle("custom_parameters", new Bundle(), l());
    }

    public JSONObject g() {
        JSONObject jSONObject;
        v4 v4Var = this.g;
        if (v4Var != null) {
            return v4Var.a();
        }
        synchronized (this.c) {
            jSONObject = this.f3259b;
        }
        return jSONObject;
    }

    public String getAdUnitId() {
        return b("ad_unit_id", "");
    }

    public String getPlacement() {
        return this.i;
    }

    public long h() {
        return a("init_completion_delay_ms", -1);
    }

    public Map i() {
        return this.f;
    }

    public String k() {
        return c().split("_")[0];
    }

    public Bundle l() {
        Bundle bundle;
        if (e("server_parameters") instanceof JSONObject) {
            v4 v4Var = this.h;
            bundle = v4Var != null ? (Bundle) v4Var.a((C0761HISPj7KHQ7) new eyd3OXAZgV(11)) : JsonUtils.toBundle(a("server_parameters", (JSONObject) null));
        } else {
            bundle = new Bundle();
        }
        int j2 = j();
        if (j2 != -1) {
            if (j2 == 2) {
                bundle.putBoolean("is_muted", this.a.n0().isMuted());
            } else {
                bundle.putBoolean("is_muted", j2 == 0);
            }
        }
        if (!bundle.containsKey("amount")) {
            bundle.putLong("amount", b("amount", 0));
        }
        if (!bundle.containsKey("currency")) {
            bundle.putString("currency", b("currency", ""));
        }
        return bundle;
    }

    public long m() {
        return a("adapter_timeout_ms", ((Long) this.a.a(g3.U6)).longValue());
    }

    public Boolean n() {
        String str = this.a.n0().getExtraParameters().get("huc");
        return StringUtils.isValidString(str) ? Boolean.valueOf(str) : c("huc") ? a("huc", Boolean.FALSE) : b("huc", (Boolean) null);
    }

    public Boolean o() {
        String str = this.a.n0().getExtraParameters().get("dns");
        return StringUtils.isValidString(str) ? Boolean.valueOf(str) : c("dns") ? a("dns", Boolean.FALSE) : b("dns", (Boolean) null);
    }

    public boolean p() {
        return a("is_testing", Boolean.FALSE).booleanValue();
    }

    public boolean q() {
        return a("reinitialize_if_init_fails", Boolean.FALSE).booleanValue();
    }

    public boolean r() {
        return a("run_on_ui_thread", Boolean.TRUE).booleanValue();
    }

    public boolean s() {
        return a("eagerly_initialize", Boolean.TRUE).booleanValue();
    }

    public String toString() {
        return "MediationAdapterSpec{adapterClass='" + b() + "', adapterName='" + c() + "', isTesting=" + p() + '}';
    }

    public void f(String str) {
        this.j = str;
    }

    public Boolean a(String str, Boolean bool) {
        Boolean bool2;
        v4 v4Var = this.h;
        if (v4Var != null) {
            return v4Var.a(str, bool);
        }
        synchronized (this.e) {
            bool2 = JsonUtils.getBoolean(this.d, str, bool);
        }
        return bool2;
    }

    public int b(String str, int i2) {
        int i3;
        v4 v4Var = this.g;
        if (v4Var != null) {
            return v4Var.a(str, i2);
        }
        synchronized (this.c) {
            i3 = JsonUtils.getInt(this.f3259b, str, i2);
        }
        return i3;
    }

    public void c(String str, int i2) {
        v4 v4Var = this.h;
        if (v4Var != null) {
            v4Var.b(str, i2);
            return;
        }
        synchronized (this.e) {
            JsonUtils.putInt(this.d, str, i2);
        }
    }

    public String d() {
        if (c("consent_string")) {
            return a("consent_string", (String) null);
        }
        if (d("consent_string")) {
            return b("consent_string", (String) null);
        }
        return this.a.r0().j();
    }

    public String e() {
        return this.j;
    }

    public void g(String str) {
        this.i = str;
    }

    public float a(String str, float f2) {
        float f3;
        v4 v4Var = this.h;
        if (v4Var != null) {
            return v4Var.a(str, f2);
        }
        synchronized (this.e) {
            f3 = JsonUtils.getFloat(this.d, str, f2);
        }
        return f3;
    }

    public JSONArray b(String str, JSONArray jSONArray) {
        JSONArray jSONArray2;
        v4 v4Var = this.g;
        if (v4Var != null) {
            return v4Var.a(str, jSONArray);
        }
        synchronized (this.c) {
            jSONArray2 = JsonUtils.getJSONArray(this.f3259b, str, jSONArray);
        }
        return jSONArray2;
    }

    public void c(String str, long j2) {
        v4 v4Var = this.h;
        if (v4Var != null) {
            v4Var.b(str, j2);
            return;
        }
        synchronized (this.e) {
            JsonUtils.putLong(this.d, str, j2);
        }
    }

    public int a(String str, int i2) {
        int i3;
        v4 v4Var = this.h;
        if (v4Var != null) {
            return v4Var.a(str, i2);
        }
        synchronized (this.e) {
            i3 = JsonUtils.getInt(this.d, str, i2);
        }
        return i3;
    }

    public long b(String str, long j2) {
        long j3;
        v4 v4Var = this.g;
        if (v4Var != null) {
            return v4Var.a(str, j2);
        }
        synchronized (this.c) {
            j3 = JsonUtils.getLong(this.f3259b, str, j2);
        }
        return j3;
    }

    public void c(String str, String str2) {
        v4 v4Var = this.h;
        if (v4Var != null) {
            v4Var.b(str, str2);
            return;
        }
        synchronized (this.e) {
            JsonUtils.putString(this.d, str, str2);
        }
    }

    public JSONArray a(String str, JSONArray jSONArray) {
        JSONArray jSONArray2;
        v4 v4Var = this.h;
        if (v4Var != null) {
            return v4Var.a(str, jSONArray);
        }
        synchronized (this.e) {
            jSONArray2 = JsonUtils.getJSONArray(this.d, str, jSONArray);
        }
        return jSONArray2;
    }

    public String b(String str, String str2) {
        String string;
        v4 v4Var = this.g;
        if (v4Var != null) {
            return v4Var.a(str, str2);
        }
        synchronized (this.c) {
            string = JsonUtils.getString(this.f3259b, str, str2);
        }
        return string;
    }

    public String c() {
        return a("name", (String) null);
    }

    public JSONObject a(String str, JSONObject jSONObject) {
        JSONObject jSONObject2;
        v4 v4Var = this.h;
        if (v4Var != null) {
            return v4Var.a(str, jSONObject);
        }
        synchronized (this.e) {
            jSONObject2 = JsonUtils.getJSONObject(this.d, str, jSONObject);
        }
        return jSONObject2;
    }

    public String b() {
        return a("class", (String) null);
    }

    public List b(String str) {
        List list;
        List list2;
        if (str != null) {
            v4 v4Var = this.g;
            if (v4Var != null) {
                list = v4Var.b(str, Collections.emptyList());
            } else {
                list = JsonUtils.optList(b(str, new JSONArray()), Collections.emptyList());
            }
            v4 v4Var2 = this.h;
            if (v4Var2 != null) {
                list2 = v4Var2.b(str, Collections.emptyList());
            } else {
                list2 = JsonUtils.optList(a(str, new JSONArray()), Collections.emptyList());
            }
            ArrayList arrayList = new ArrayList(list2.size() + list.size());
            arrayList.addAll(list);
            arrayList.addAll(list2);
            return arrayList;
        }
        throw new IllegalArgumentException("No key specified");
    }

    public long a(String str, long j2) {
        long j3;
        v4 v4Var = this.h;
        if (v4Var != null) {
            return v4Var.a(str, j2);
        }
        synchronized (this.e) {
            j3 = JsonUtils.getLong(this.d, str, j2);
        }
        return j3;
    }

    public String a(String str, String str2) {
        String string;
        v4 v4Var = this.h;
        if (v4Var != null) {
            return v4Var.a(str, str2);
        }
        synchronized (this.e) {
            string = JsonUtils.getString(this.d, str, str2);
        }
        return string;
    }

    public void a(String str, Object obj) {
        v4 v4Var = this.h;
        if (v4Var != null) {
            v4Var.a(str, obj);
            return;
        }
        synchronized (this.e) {
            JsonUtils.putObject(this.d, str, obj);
        }
    }

    public String a(String str) {
        String a2 = a(str, "");
        if (StringUtils.isValidString(a2)) {
            return a2;
        }
        return b(str, "");
    }
}
