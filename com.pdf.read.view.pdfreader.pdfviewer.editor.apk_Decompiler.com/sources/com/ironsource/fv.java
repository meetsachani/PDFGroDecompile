package com.ironsource;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import com.ironsource.mediationsdk.testSuite.TestSuiteActivity;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

public final class fv {
    private final SharedPreferences a(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.unity3d.ad-mediation.testSuite", 0);
        C8255OooO0o0.OooOO0o(sharedPreferences, "context.getSharedPrefere…EY, Context.MODE_PRIVATE)");
        return sharedPreferences;
    }

    @Nullable
    public final String b(@NotNull Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        return a(context).getString("dataString", "");
    }

    private final JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry next : qv.a.d().entrySet()) {
            jSONObject.putOpt((String) next.getKey(), new JSONArray((List) next.getValue()));
        }
        return jSONObject;
    }

    private final void a(Context context, String str) {
        SharedPreferences.Editor edit = a(context).edit();
        C8255OooO0o0.OooOO0o(edit, "getTestSuitePrefs(context).edit()");
        edit.putString("dataString", str);
        edit.apply();
    }

    public final void a(@NotNull Context context, @NotNull String str, @NotNull JSONObject jSONObject, @NotNull String str2, @NotNull String str3, @Nullable Boolean bool, boolean z) {
        Context context2 = context;
        String str4 = str3;
        C8255OooO0o0.OooOOO0(context2, "context");
        String str5 = str;
        C8255OooO0o0.OooOOO0(str5, "appKey");
        JSONObject jSONObject2 = jSONObject;
        C8255OooO0o0.OooOOO0(jSONObject2, "initResponse");
        String str6 = str2;
        C8255OooO0o0.OooOOO0(str6, "sdkVersion");
        C8255OooO0o0.OooOOO0(str4, "testSuiteControllerUrl");
        qv qvVar = qv.a;
        a(context2, a(str5, str6, qvVar.c(context2), qvVar.a(context2), qvVar.b(context2), bool, jSONObject2, z, qvVar.b(), qvVar.c(), a()));
        Intent intent = new Intent(context2, TestSuiteActivity.class);
        intent.setFlags(805306368);
        intent.putExtra("controllerUrl", str4);
        context2.startActivity(intent);
    }

    private final String a(String str, String str2, String str3, String str4, String str5, Boolean bool, JSONObject jSONObject, boolean z, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4) {
        String jSONObject5 = new JSONObject(HISPj7KHQ7.SJowARcXwM(new Pair("deviceOS", d9.d), new Pair("appKey", str), new Pair("sdkVersion", str2), new Pair("bundleId", str3), new Pair("appName", str4), new Pair("appVersion", str5), new Pair("initResponse", jSONObject), new Pair("isRvManual", Boolean.valueOf(z)), new Pair("generalProperties", jSONObject2), new Pair("adaptersVersion", jSONObject3), new Pair("metaData", jSONObject4), new Pair("gdprConsent", bool))).toString();
        C8255OooO0o0.OooOO0o(jSONObject5, "JSONObject(\n            …ent))\n        .toString()");
        return jSONObject5;
    }
}
