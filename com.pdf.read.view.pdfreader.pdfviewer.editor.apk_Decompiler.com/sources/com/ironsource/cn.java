package com.ironsource;

import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

public final class cn {
    @NotNull
    public static final a c = new a((C8263OyIbF7L6XB) null);
    @NotNull
    public static final String d = "revenue";
    @NotNull
    public static final String e = "precision";
    private final double a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f4672b;

    public static final class a {
        private a() {
        }

        @Nullable
        public final cn a(@NotNull JSONObject jSONObject) {
            C8255OooO0o0.OooOOO0(jSONObject, "json");
            try {
                double d = jSONObject.getDouble("revenue");
                String string = jSONObject.getString("precision");
                C8255OooO0o0.OooOO0o(string, "precision");
                return new cn(d, string);
            } catch (Exception e) {
                q9.d().a((Throwable) e);
                av.a(e);
                return null;
            }
        }

        public /* synthetic */ a(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    public cn(double d2, @NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "precision");
        this.a = d2;
        this.f4672b = str;
    }

    public final double a() {
        return this.a;
    }

    @NotNull
    public final String b() {
        return this.f4672b;
    }

    @NotNull
    public final String c() {
        return this.f4672b;
    }

    public final double d() {
        return this.a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cn)) {
            return false;
        }
        cn cnVar = (cn) obj;
        return Double.compare(this.a, cnVar.a) == 0 && C8255OooO0o0.OooO0o(this.f4672b, cnVar.f4672b);
    }

    public int hashCode() {
        return this.f4672b.hashCode() + (Double.hashCode(this.a) * 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("LoadArmData(revenue=");
        sb.append(this.a);
        sb.append(", precision=");
        return OooOOO0.OooO0OO(sb, this.f4672b, ')');
    }

    @NotNull
    public final cn a(double d2, @NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "precision");
        return new cn(d2, str);
    }

    public static /* synthetic */ cn a(cn cnVar, double d2, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            d2 = cnVar.a;
        }
        if ((i & 2) != 0) {
            str = cnVar.f4672b;
        }
        return cnVar.a(d2, str);
    }

    @Nullable
    public static final cn a(@NotNull JSONObject jSONObject) {
        return c.a(jSONObject);
    }
}
