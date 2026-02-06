package com.applovin.impl;

import android.text.TextUtils;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.utils.JsonUtils;
import java.util.List;
import org.json.JSONObject;

public class f1 {
    private final String a;

    /* renamed from: b  reason: collision with root package name */
    private final String f3307b;
    private final boolean c;

    public f1(JSONObject jSONObject, k kVar) {
        this.a = JsonUtils.getString(jSONObject, "name", "");
        this.f3307b = JsonUtils.getString(jSONObject, "description", "");
        List list = JsonUtils.getList(jSONObject, "existence_classes", (List) null);
        if (list != null) {
            this.c = a7.a(list);
        } else {
            this.c = a7.a(JsonUtils.getString(jSONObject, "existence_class", ""));
        }
    }

    public String a() {
        return this.f3307b;
    }

    public String b() {
        return this.a;
    }

    public boolean c() {
        return this.c;
    }

    public static boolean a(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        if (str2 != null && a7.a(str2, str) == 1) {
            return false;
        }
        if (str3 == null || a7.a(str3, str) != -1) {
            return true;
        }
        return false;
    }
}
