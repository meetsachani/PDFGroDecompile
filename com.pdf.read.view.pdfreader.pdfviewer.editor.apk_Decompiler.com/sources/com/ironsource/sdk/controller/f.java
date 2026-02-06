package com.ironsource.sdk.controller;

import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

public interface f {

    public static final class a {
        @NotNull
        public static final C0145a c = new C0145a((C8263OyIbF7L6XB) null);
        @NotNull
        private final String a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        private final JSONObject f5154b;

        /* renamed from: com.ironsource.sdk.controller.f$a$a  reason: collision with other inner class name */
        public static final class C0145a {
            private C0145a() {
            }

            @NotNull
            public final a a(@NotNull String str) throws JSONException {
                C8255OooO0o0.OooOOO0(str, "jsonStr");
                JSONObject jSONObject = new JSONObject(str);
                String string = jSONObject.getString(b.f5155b);
                JSONObject optJSONObject = jSONObject.optJSONObject("params");
                C8255OooO0o0.OooOO0o(string, "id");
                return new a(string, optJSONObject);
            }

            public /* synthetic */ C0145a(C8263OyIbF7L6XB oyIbF7L6XB) {
                this();
            }
        }

        public a(@NotNull String str, @Nullable JSONObject jSONObject) {
            C8255OooO0o0.OooOOO0(str, b.f5155b);
            this.a = str;
            this.f5154b = jSONObject;
        }

        public static /* synthetic */ a a(a aVar, String str, JSONObject jSONObject, int i, Object obj) {
            if ((i & 1) != 0) {
                str = aVar.a;
            }
            if ((i & 2) != 0) {
                jSONObject = aVar.f5154b;
            }
            return aVar.a(str, jSONObject);
        }

        @Nullable
        public final JSONObject b() {
            return this.f5154b;
        }

        @NotNull
        public final String c() {
            return this.a;
        }

        @Nullable
        public final JSONObject d() {
            return this.f5154b;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return C8255OooO0o0.OooO0o(this.a, aVar.a) && C8255OooO0o0.OooO0o(this.f5154b, aVar.f5154b);
        }

        public int hashCode() {
            int hashCode = this.a.hashCode() * 31;
            JSONObject jSONObject = this.f5154b;
            return hashCode + (jSONObject == null ? 0 : jSONObject.hashCode());
        }

        @NotNull
        public String toString() {
            return "CallbackToNative(msgId=" + this.a + ", params=" + this.f5154b + ')';
        }

        @NotNull
        public static final a a(@NotNull String str) throws JSONException {
            return c.a(str);
        }

        @NotNull
        public final a a(@NotNull String str, @Nullable JSONObject jSONObject) {
            C8255OooO0o0.OooOOO0(str, b.f5155b);
            return new a(str, jSONObject);
        }

        @NotNull
        public final String a() {
            return this.a;
        }
    }

    public static final class b {
        @NotNull
        public static final b a = new b();
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        public static final String f5155b = "msgId";
        @NotNull
        public static final String c = "adId";
        @NotNull
        public static final String d = "params";
        @NotNull
        public static final String e = "success";
        @NotNull
        public static final String f = "reason";
        @NotNull
        public static final String g = "command";

        private b() {
        }
    }

    public static final class c {
        @NotNull
        private final String a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final String f5156b;
        @NotNull
        private final JSONObject c;
        @NotNull
        private String d = OooOOO0.cWbN6pumKk("randomUUID().toString()");

        public c(@NotNull String str, @NotNull String str2, @NotNull JSONObject jSONObject) {
            C8255OooO0o0.OooOOO0(str, b.c);
            C8255OooO0o0.OooOOO0(str2, b.g);
            C8255OooO0o0.OooOOO0(jSONObject, "params");
            this.a = str;
            this.f5156b = str2;
            this.c = jSONObject;
        }

        public static /* synthetic */ c a(c cVar, String str, String str2, JSONObject jSONObject, int i, Object obj) {
            if ((i & 1) != 0) {
                str = cVar.a;
            }
            if ((i & 2) != 0) {
                str2 = cVar.f5156b;
            }
            if ((i & 4) != 0) {
                jSONObject = cVar.c;
            }
            return cVar.a(str, str2, jSONObject);
        }

        @NotNull
        public final String b() {
            return this.f5156b;
        }

        @NotNull
        public final JSONObject c() {
            return this.c;
        }

        @NotNull
        public final String d() {
            return this.a;
        }

        @NotNull
        public final String e() {
            return this.f5156b;
        }

        public boolean equals(@Nullable Object obj) {
            c cVar = obj instanceof c ? (c) obj : null;
            if (cVar == null) {
                return false;
            }
            if (this == cVar) {
                return true;
            }
            return C8255OooO0o0.OooO0o(this.d, cVar.d) && C8255OooO0o0.OooO0o(this.a, cVar.a) && C8255OooO0o0.OooO0o(this.f5156b, cVar.f5156b) && C8255OooO0o0.OooO0o(this.c.toString(), cVar.c.toString());
        }

        @NotNull
        public final String f() {
            return this.d;
        }

        @NotNull
        public final JSONObject g() {
            return this.c;
        }

        @NotNull
        public final String h() {
            String jSONObject = new JSONObject().put(b.f5155b, this.d).put(b.c, this.a).put("params", this.c).toString();
            C8255OooO0o0.OooOO0o(jSONObject, "JSONObject()\n          .…ms)\n          .toString()");
            return jSONObject;
        }

        public int hashCode() {
            return super.hashCode();
        }

        @NotNull
        public String toString() {
            return "MessageToController(adId=" + this.a + ", command=" + this.f5156b + ", params=" + this.c + ')';
        }

        @NotNull
        public final c a(@NotNull String str, @NotNull String str2, @NotNull JSONObject jSONObject) {
            C8255OooO0o0.OooOOO0(str, b.c);
            C8255OooO0o0.OooOOO0(str2, b.g);
            C8255OooO0o0.OooOOO0(jSONObject, "params");
            return new c(str, str2, jSONObject);
        }

        @NotNull
        public final String a() {
            return this.a;
        }

        public final void a(@NotNull String str) {
            C8255OooO0o0.OooOOO0(str, "<set-?>");
            this.d = str;
        }
    }
}
