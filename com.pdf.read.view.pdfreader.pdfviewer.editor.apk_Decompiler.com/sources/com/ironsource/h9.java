package com.ironsource;

import org.json.JSONObject;

public class h9 {
    public static final String a = "SSA_CORE.SDKController.runFunction";

    public static String a(i9 i9Var) {
        return String.format("%1$s('%2$s%3$s'%4$s)", new Object[]{a, i9Var.b(), a(i9Var.c()), b(i9Var)});
    }

    private static String b(i9 i9Var) {
        return (i9Var.d() == null || i9Var.a() == null) ? "" : String.format(", '%1$s', '%2$s'", new Object[]{i9Var.d(), i9Var.a()});
    }

    private static String a(JSONObject jSONObject) {
        return (jSONObject == null || jSONObject.length() == 0) ? "" : jSONObject.toString();
    }
}
