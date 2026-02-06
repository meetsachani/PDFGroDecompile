package com.ironsource;

import java.util.HashSet;
import java.util.List;
import oOOO0O0O.oO0oO0.C8181OooOO0o;
import oOOO0O0O.oO0oO0.C8190OooOoO0;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

public final class c4 {
    private final boolean a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final HashSet<String> f4661b;
    @NotNull
    private final String c;
    @NotNull
    private final String d;
    private final boolean e;
    private final int f;
    private final boolean g;

    public c4(@NotNull JSONObject jSONObject) {
        HashSet<String> hashSet;
        C8255OooO0o0.OooOOO0(jSONObject, "applicationCrashReporterSettings");
        this.a = jSONObject.optBoolean("enabled", false);
        List<String> b2 = tk.b(jSONObject.optJSONArray(e4.f4721b));
        if (b2 != null) {
            hashSet = new HashSet<>(C8190OooOoO0.Wja3o2vx62(C8181OooOO0o.o0ooOO0(b2, 12)));
            OooOO0.o0000oOO(b2, hashSet);
        } else {
            hashSet = null;
        }
        this.f4661b = hashSet;
        String optString = jSONObject.optString(e4.c);
        C8255OooO0o0.OooOO0o(optString, "applicationCrashReporter…(CRASHREPORTER_URL_FIELD)");
        this.c = optString;
        String optString2 = jSONObject.optString(e4.d);
        C8255OooO0o0.OooOO0o(optString2, "applicationCrashReporter…SHREPORTER_KEYWORD_FIELD)");
        this.d = optString2;
        this.e = jSONObject.optBoolean(e4.e, false);
        this.f = jSONObject.optInt(e4.f, 5000);
        this.g = jSONObject.optBoolean(e4.g, false);
    }

    public final int a() {
        return this.f;
    }

    @Nullable
    public final HashSet<String> b() {
        return this.f4661b;
    }

    @NotNull
    public final String c() {
        return this.d;
    }

    @NotNull
    public final String d() {
        return this.c;
    }

    public final boolean e() {
        return this.e;
    }

    public final boolean f() {
        return this.a;
    }

    public final boolean g() {
        return this.g;
    }
}
