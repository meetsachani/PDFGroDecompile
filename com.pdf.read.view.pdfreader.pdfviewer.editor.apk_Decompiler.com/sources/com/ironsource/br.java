package com.ironsource;

import com.unity3d.mediation.LevelPlay;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.EmptyList;
import oOOO0O0O.oO0oO0.C8181OooOO0o;
import oOOO0O0O.oO0oO0.C8190OooOoO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONObject;

public final class br {
    @NotNull
    private final Map<LevelPlay.AdFormat, a> a;

    public static final class a {
        @NotNull
        private final Map<String, b> a;

        public a(@NotNull JSONObject jSONObject) {
            C8255OooO0o0.OooOOO0(jSONObject, "adFormatProviderOrder");
            Iterable b2 = tk.b(jSONObject.names());
            b2 = b2 == null ? EmptyList.INSTANCE : b2;
            int Wja3o2vx62 = C8190OooOoO0.Wja3o2vx62(C8181OooOO0o.o0ooOO0(b2, 10));
            LinkedHashMap linkedHashMap = new LinkedHashMap(Wja3o2vx62 < 16 ? 16 : Wja3o2vx62);
            for (Object next : b2) {
                JSONArray optJSONArray = jSONObject.optJSONArray((String) next);
                if (optJSONArray == null) {
                    optJSONArray = new JSONArray();
                }
                linkedHashMap.put(next, new b(optJSONArray));
            }
            this.a = linkedHashMap;
        }

        @NotNull
        public final Map<String, b> a() {
            return this.a;
        }
    }

    public static final class b {
        @NotNull
        private final List<String> a;

        public b(@NotNull JSONArray jSONArray) {
            C8255OooO0o0.OooOOO0(jSONArray, xs.a);
            List<String> b2 = tk.b(jSONArray);
            C8255OooO0o0.OooOO0o(b2, "jsonArrayToStringList(providerOrder)");
            this.a = b2;
        }

        @NotNull
        public final List<String> a() {
            return this.a;
        }
    }

    public br(@NotNull JSONObject jSONObject) {
        C8255OooO0o0.OooOOO0(jSONObject, xs.a);
        LevelPlay.AdFormat[] values = LevelPlay.AdFormat.values();
        int Wja3o2vx62 = C8190OooOoO0.Wja3o2vx62(values.length);
        LinkedHashMap linkedHashMap = new LinkedHashMap(Wja3o2vx62 < 16 ? 16 : Wja3o2vx62);
        for (LevelPlay.AdFormat adFormat : values) {
            JSONObject optJSONObject = jSONObject.optJSONObject(av.a(adFormat));
            if (optJSONObject == null) {
                optJSONObject = new JSONObject();
            }
            linkedHashMap.put(adFormat, new a(optJSONObject));
        }
        this.a = linkedHashMap;
    }

    @NotNull
    public final Map<LevelPlay.AdFormat, a> a() {
        return this.a;
    }
}
