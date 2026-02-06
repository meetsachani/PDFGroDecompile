package com.ironsource.sdk.controller;

import android.app.Activity;
import android.content.Context;
import com.ironsource.mh;
import com.ironsource.qn;
import com.ironsource.sdk.controller.f;
import com.ironsource.v9;
import com.ironsource.va;
import com.ironsource.w9;
import com.ironsource.x9;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

public interface l {

    public interface a {
        void a(@NotNull f.a aVar);
    }

    public interface b {
        void a(@NotNull qn qnVar);
    }

    void a();

    void a(Activity activity);

    void a(Context context);

    void a(f.c cVar, @Nullable a aVar);

    void a(va vaVar);

    void a(va vaVar, Map<String, String> map, v9 v9Var);

    void a(va vaVar, Map<String, String> map, w9 w9Var);

    void a(String str, w9 w9Var);

    void a(String str, String str2, va vaVar, v9 v9Var);

    void a(String str, String str2, va vaVar, w9 w9Var);

    void a(String str, String str2, va vaVar, x9 x9Var);

    void a(JSONObject jSONObject);

    void a(JSONObject jSONObject, v9 v9Var);

    void a(JSONObject jSONObject, w9 w9Var);

    void a(JSONObject jSONObject, x9 x9Var);

    boolean a(String str);

    void b(Context context);

    void b(va vaVar);

    void b(va vaVar, Map<String, String> map, w9 w9Var);

    void b(JSONObject jSONObject);

    void d();

    void destroy();

    @Deprecated
    void e();

    void f();

    mh.c g();
}
