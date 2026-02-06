package com.ironsource;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

public final class uq {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final a f5280b = new a((C8263OyIbF7L6XB) null);
    @NotNull
    public static final String c = "placements";
    @NotNull
    public static final String d = "placementName";
    @Nullable
    private final JSONArray a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    public uq(@NotNull JSONObject jSONObject) {
        C8255OooO0o0.OooOOO0(jSONObject, "configuration");
        this.a = jSONObject.optJSONArray(c);
    }

    @NotNull
    public final <T> Map<String, T> a(@NotNull Function1<? super JSONObject, ? extends T> function1) {
        C8255OooO0o0.OooOOO0(function1, "valueExtractor");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        JSONArray jSONArray = this.a;
        if (jSONArray != null) {
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                String optString = jSONObject.optString(d);
                Object invoke = function1.invoke(jSONObject);
                C8255OooO0o0.OooOO0o(optString, "key");
                linkedHashMap.put(optString, invoke);
            }
        }
        return linkedHashMap;
    }
}
