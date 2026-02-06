package com.ironsource;

import com.ironsource.mediationsdk.demandOnly.p;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

public interface u4 {

    public static final class a implements u4 {
        @Nullable
        private final JSONObject a;

        public a() {
            this((JSONObject) null, 1, (C8263OyIbF7L6XB) null);
        }

        @NotNull
        public p a(@NotNull String str) {
            C8255OooO0o0.OooOOO0(str, "instanceId");
            JSONObject jSONObject = this.a;
            String str2 = null;
            JSONObject optJSONObject = jSONObject != null ? jSONObject.optJSONObject(str) : null;
            if (optJSONObject != null) {
                str2 = optJSONObject.optString("plumbus");
            }
            return str2 != null ? new p.a(str2) : new p.b();
        }

        public a(@Nullable JSONObject jSONObject) {
            this.a = jSONObject;
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ a(JSONObject jSONObject, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
            this((i & 1) != 0 ? new JSONObject() : jSONObject);
        }
    }

    @NotNull
    p a(@NotNull String str);
}
