package com.ironsource;

import java.util.HashMap;
import java.util.List;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

public final class zo {
    @Nullable
    private final i5 a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f5389b;

    public static final class a {
        @NotNull
        public static final a a = new a();
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        public static final String f5390b = "adm";
        @NotNull
        public static final String c = "isOneFlow";
        @NotNull
        public static final String d = "isMultipleAdObjects";
        @NotNull
        public static final String e = "adsInternalInfo";
        @NotNull
        public static final String f = "success";
        @NotNull
        public static final String g = "error";
        @NotNull
        public static final String h = "data";

        private a() {
        }
    }

    public zo() {
        this((i5) null, false, 3, (C8263OyIbF7L6XB) null);
    }

    @NotNull
    public final HashMap<String, String> a() {
        n5 g;
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("isOneFlow", String.valueOf(this.f5389b));
        hashMap.put("isMultipleAdObjects", "true");
        List<n0> a2 = on.s.d().G().a();
        String jSONObject = (a2 != null ? new JSONObject().put("success", true).put("data", a2) : new JSONObject().put("success", false).put("error", "Failed to get ad internal info")).toString();
        C8255OooO0o0.OooOO0o(jSONObject, "if (jsonAdInternalInfo !…    .toString()\n        }");
        hashMap.put(a.e, jSONObject);
        i5 i5Var = this.a;
        if (!(i5Var == null || (g = i5Var.g()) == null)) {
            hashMap.put("adm", g.a());
            hashMap.putAll(g.b());
        }
        return hashMap;
    }

    public zo(@Nullable i5 i5Var, boolean z) {
        this.a = i5Var;
        this.f5389b = z;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zo(i5 i5Var, boolean z, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this((i & 1) != 0 ? null : i5Var, (i & 2) != 0 ? false : z);
    }
}
