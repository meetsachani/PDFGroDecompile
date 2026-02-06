package com.ironsource;

import com.ironsource.sdk.controller.f;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

public final class qn {
    @NotNull
    public static final a d = new a((C8263OyIbF7L6XB) null);
    @NotNull
    private final String a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f5085b;
    @Nullable
    private final JSONObject c;

    public static final class a {
        private a() {
        }

        @NotNull
        public final qn a(@NotNull String str) throws JSONException {
            C8255OooO0o0.OooOOO0(str, "jsonStr");
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString(f.b.c);
            String string2 = jSONObject.getString(f.b.g);
            JSONObject optJSONObject = jSONObject.optJSONObject("params");
            C8255OooO0o0.OooOO0o(string, f.b.c);
            C8255OooO0o0.OooOO0o(string2, f.b.g);
            return new qn(string, string2, optJSONObject);
        }

        public /* synthetic */ a(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    public qn(@NotNull String str, @NotNull String str2, @Nullable JSONObject jSONObject) {
        C8255OooO0o0.OooOOO0(str, f.b.c);
        C8255OooO0o0.OooOOO0(str2, f.b.g);
        this.a = str;
        this.f5085b = str2;
        this.c = jSONObject;
    }

    public static /* synthetic */ qn a(qn qnVar, String str, String str2, JSONObject jSONObject, int i, Object obj) {
        if ((i & 1) != 0) {
            str = qnVar.a;
        }
        if ((i & 2) != 0) {
            str2 = qnVar.f5085b;
        }
        if ((i & 4) != 0) {
            jSONObject = qnVar.c;
        }
        return qnVar.a(str, str2, jSONObject);
    }

    @NotNull
    public final String b() {
        return this.f5085b;
    }

    @Nullable
    public final JSONObject c() {
        return this.c;
    }

    @NotNull
    public final String d() {
        return this.a;
    }

    @NotNull
    public final String e() {
        return this.f5085b;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qn)) {
            return false;
        }
        qn qnVar = (qn) obj;
        return C8255OooO0o0.OooO0o(this.a, qnVar.a) && C8255OooO0o0.OooO0o(this.f5085b, qnVar.f5085b) && C8255OooO0o0.OooO0o(this.c, qnVar.c);
    }

    @Nullable
    public final JSONObject f() {
        return this.c;
    }

    public int hashCode() {
        int HISPj7KHQ7 = OooOOO0.HISPj7KHQ7(this.a.hashCode() * 31, 31, this.f5085b);
        JSONObject jSONObject = this.c;
        return HISPj7KHQ7 + (jSONObject == null ? 0 : jSONObject.hashCode());
    }

    @NotNull
    public String toString() {
        return "MessageToNative(adId=" + this.a + ", command=" + this.f5085b + ", params=" + this.c + ')';
    }

    @NotNull
    public static final qn a(@NotNull String str) throws JSONException {
        return d.a(str);
    }

    @NotNull
    public final qn a(@NotNull String str, @NotNull String str2, @Nullable JSONObject jSONObject) {
        C8255OooO0o0.OooOOO0(str, f.b.c);
        C8255OooO0o0.OooOOO0(str2, f.b.g);
        return new qn(str, str2, jSONObject);
    }

    @NotNull
    public final String a() {
        return this.a;
    }
}
