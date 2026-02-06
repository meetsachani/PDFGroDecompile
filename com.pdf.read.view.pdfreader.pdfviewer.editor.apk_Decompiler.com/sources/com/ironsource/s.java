package com.ironsource;

import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

public final class s {
    @NotNull
    public static final c d = new c((C8263OyIbF7L6XB) null);
    @NotNull
    public static final String e = "capping";
    @NotNull
    public static final String f = "pacing";
    @NotNull
    public static final String g = "delivery";
    @NotNull
    public static final String h = "progressiveLoadingConfig";
    @NotNull
    public static final String i = "expiredDurationInMinutes";
    @NotNull
    public static final String j = "reward";
    @NotNull
    public static final String k = "name";
    @NotNull
    public static final String l = "amount";
    @NotNull
    public static final String m = "virtualItemName";
    @NotNull
    public static final String n = "virtualItemCount";
    public static final long o = 60;
    @NotNull
    private final Map<String, d> a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final d f5106b;
    @NotNull
    private final Map<String, d> c;

    public static final class a extends Lambda implements Function1<JSONObject, d> {
        public static final a a = new a();

        public a() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final d invoke(@NotNull JSONObject jSONObject) {
            C8255OooO0o0.OooOOO0(jSONObject, "it");
            return new d(jSONObject);
        }
    }

    public static final class b extends Lambda implements Function1<JSONObject, d> {
        public static final b a = new b();

        public b() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final d invoke(@NotNull JSONObject jSONObject) {
            C8255OooO0o0.OooOOO0(jSONObject, "it");
            return new d(jSONObject);
        }
    }

    public static final class c {
        private c() {
        }

        public /* synthetic */ c(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    public static final class d {
        @Nullable
        private final j8 a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        private final eq f5107b;
        @Nullable
        private final qa c;
        @Nullable
        private final Long d;
        @Nullable
        private final jr e;
        @Nullable
        private final jr f;
        @Nullable
        private final yq g;

        public d(@NotNull JSONObject jSONObject) {
            j8 j8Var;
            eq eqVar;
            C8255OooO0o0.OooOOO0(jSONObject, "features");
            yq yqVar = null;
            if (jSONObject.has(s.e)) {
                JSONObject jSONObject2 = jSONObject.getJSONObject(s.e);
                C8255OooO0o0.OooOO0o(jSONObject2, "features.getJSONObject(key)");
                j8Var = new j8(jSONObject2);
            } else {
                j8Var = null;
            }
            this.a = j8Var;
            if (jSONObject.has(s.f)) {
                JSONObject jSONObject3 = jSONObject.getJSONObject(s.f);
                C8255OooO0o0.OooOO0o(jSONObject3, "features.getJSONObject(key)");
                eqVar = new eq(jSONObject3);
            } else {
                eqVar = null;
            }
            this.f5107b = eqVar;
            this.c = jSONObject.has(s.g) ? new qa(jSONObject.getBoolean(s.g)) : null;
            this.d = jSONObject.has(s.i) ? Long.valueOf(jSONObject.getLong(s.i)) : null;
            JSONObject optJSONObject = jSONObject.optJSONObject(s.j);
            this.e = optJSONObject != null ? new jr(optJSONObject, "name", "amount") : null;
            jr jrVar = new jr(jSONObject, s.m, s.n);
            String b2 = jrVar.b();
            this.f = (b2 == null || b2.length() == 0 || jrVar.a() == null) ? null : jrVar;
            if (jSONObject.has(s.h)) {
                JSONObject jSONObject4 = jSONObject.getJSONObject(s.h);
                C8255OooO0o0.OooOO0o(jSONObject4, "features.getJSONObject(key)");
                yqVar = new yq(jSONObject4);
            }
            this.g = yqVar;
        }

        @Nullable
        public final jr a() {
            return this.e;
        }

        @Nullable
        public final j8 b() {
            return this.a;
        }

        @Nullable
        public final qa c() {
            return this.c;
        }

        @Nullable
        public final Long d() {
            return this.d;
        }

        @Nullable
        public final eq e() {
            return this.f5107b;
        }

        @Nullable
        public final jr f() {
            return this.f;
        }

        @Nullable
        public final yq g() {
            return this.g;
        }
    }

    public s(@NotNull JSONObject jSONObject) {
        C8255OooO0o0.OooOOO0(jSONObject, "configurations");
        this.a = new uq(jSONObject).a(b.a);
        this.f5106b = new d(jSONObject);
        this.c = new w2(jSONObject).a(a.a);
    }

    @NotNull
    public final Map<String, d> a() {
        return this.c;
    }

    @NotNull
    public final d b() {
        return this.f5106b;
    }

    @NotNull
    public final Map<String, d> c() {
        return this.a;
    }
}
