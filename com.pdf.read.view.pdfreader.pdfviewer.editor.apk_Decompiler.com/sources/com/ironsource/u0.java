package com.ironsource;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

public interface u0 {

    public static final class a implements u0 {
        @NotNull
        private final JSONObject a;

        public a(@NotNull JSONObject jSONObject) {
            C8255OooO0o0.OooOOO0(jSONObject, "applicationConfig");
            this.a = jSONObject;
        }

        @NotNull
        public JSONObject a() {
            JSONObject optJSONObject = this.a.optJSONObject("controllerConfig");
            return optJSONObject == null ? new JSONObject() : optJSONObject;
        }

        public int b() {
            int optInt = this.a.optInt("debugMode", 0);
            if (this.a.optBoolean(b.e, false)) {
                return 3;
            }
            return optInt;
        }

        @NotNull
        public String c() {
            String optString = this.a.optString("controllerUrl");
            return optString == null ? "" : optString;
        }
    }

    public static final class b {
        @NotNull
        public static final b a = new b();
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        public static final String f5266b = "controllerUrl";
        @NotNull
        public static final String c = "controllerConfig";
        @NotNull
        public static final String d = "debugMode";
        @NotNull
        public static final String e = "adptDebugMode";

        private b() {
        }
    }

    @NotNull
    JSONObject a();

    int b();

    @NotNull
    String c();
}
