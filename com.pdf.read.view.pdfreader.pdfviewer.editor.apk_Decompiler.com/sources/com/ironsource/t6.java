package com.ironsource;

import com.ironsource.mediationsdk.l;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oO0.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

public final class t6 {
    @NotNull
    private final b a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Map<String, b> f5243b;

    public static final class a extends Lambda implements Function1<JSONObject, b> {
        public static final a a = new a();

        public a() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final b invoke(@NotNull JSONObject jSONObject) {
            C8255OooO0o0.OooOOO0(jSONObject, "it");
            return new b(jSONObject);
        }
    }

    public static final class b {
        @Nullable
        private final Boolean a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        private final JSONObject f5244b;
        private final int c;
        private final boolean d;
        private final float e;
        @NotNull
        private final List<String> f;

        public b(@NotNull JSONObject jSONObject) {
            C8255OooO0o0.OooOOO0(jSONObject, "features");
            JSONObject jSONObject2 = null;
            JSONObject jSONObject3 = jSONObject.has("isLoadWhileShow") ? jSONObject : null;
            Boolean valueOf = jSONObject3 != null ? Boolean.valueOf(jSONObject3.optBoolean("isLoadWhileShow")) : null;
            this.a = valueOf;
            JSONObject jSONObject4 = jSONObject.has(v6.c) ? jSONObject : null;
            jSONObject2 = jSONObject4 != null ? jSONObject4.optJSONObject(v6.c) : jSONObject2;
            this.f5244b = jSONObject2;
            Boolean bool = Boolean.TRUE;
            int i = 25;
            boolean z = true;
            if (!C8255OooO0o0.OooO0o(valueOf, bool)) {
                i = jSONObject.optInt(v6.a, 25);
            } else if (jSONObject2 != null && jSONObject2.optBoolean("enabled")) {
                int optInt = jSONObject2.optInt(v6.d, 25000);
                i = optInt == 0 ? 0 : optInt / 1000;
            }
            this.c = i;
            if (!C8255OooO0o0.OooO0o(valueOf, bool)) {
                z = jSONObject.optBoolean(v6.a, true);
            } else if (jSONObject2 != null) {
                z = jSONObject2.optBoolean("enabled", true);
            }
            this.d = z;
            this.e = jSONObject.has(v6.g) ? ((float) jSONObject.optInt(v6.g)) / 100.0f : 0.15f;
            List<String> b2 = jSONObject.has(v6.h) ? tk.b(jSONObject.getJSONArray(v6.h)) : OooOO0O.o00Ooo(l.a, l.d);
            C8255OooO0o0.OooOO0o(b2, "BANNER_CONFIGURATIONS_AD…ZE_LEADERBOARD)\n        }");
            this.f = b2;
        }

        @NotNull
        public final List<String> a() {
            return this.f;
        }

        public final int b() {
            return this.c;
        }

        public final float c() {
            return this.e;
        }

        public final boolean d() {
            return this.d;
        }

        @Nullable
        public final Boolean e() {
            return this.a;
        }
    }

    public t6(@NotNull JSONObject jSONObject) {
        C8255OooO0o0.OooOOO0(jSONObject, "bannerConfigurations");
        this.a = new b(jSONObject);
        this.f5243b = new w2(jSONObject).a(a.a);
    }

    @NotNull
    public final Map<String, b> a() {
        return this.f5243b;
    }

    @NotNull
    public final b b() {
        return this.a;
    }
}
