package com.ironsource;

import com.ironsource.d9;
import com.ironsource.mh;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

public interface s3 {
    @NotNull
    public static final b a = b.a;

    public interface a extends s3 {

        /* renamed from: com.ironsource.s3$a$a  reason: collision with other inner class name */
        public static final class C0140a implements a {
            @NotNull

            /* renamed from: b  reason: collision with root package name */
            private final String f5109b;
            @NotNull
            private final String c;
            @NotNull
            private final mh.e d;
            @NotNull
            private final String e;
            @NotNull
            private final String f;
            @NotNull
            private final C0141a g;
            private final int h;
            private final int i;

            /* renamed from: com.ironsource.s3$a$a$a  reason: collision with other inner class name */
            public static final class C0141a {
                private final int a;

                /* renamed from: b  reason: collision with root package name */
                private final int f5110b;

                public C0141a(int i, int i2) {
                    this.a = i;
                    this.f5110b = i2;
                }

                public final int a() {
                    return this.a;
                }

                public final int b() {
                    return this.f5110b;
                }

                public final int c() {
                    return this.a;
                }

                public final int d() {
                    return this.f5110b;
                }

                public boolean equals(@Nullable Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof C0141a)) {
                        return false;
                    }
                    C0141a aVar = (C0141a) obj;
                    return this.a == aVar.a && this.f5110b == aVar.f5110b;
                }

                public int hashCode() {
                    return Integer.hashCode(this.f5110b) + (Integer.hashCode(this.a) * 31);
                }

                @NotNull
                public String toString() {
                    StringBuilder sb = new StringBuilder("Coordinates(x=");
                    sb.append(this.a);
                    sb.append(", y=");
                    return C2371HISPj7KHQ7.OooO0Oo(sb, this.f5110b, ')');
                }

                @NotNull
                public final C0141a a(int i, int i2) {
                    return new C0141a(i, i2);
                }

                public static /* synthetic */ C0141a a(C0141a aVar, int i, int i2, int i3, Object obj) {
                    if ((i3 & 1) != 0) {
                        i = aVar.a;
                    }
                    if ((i3 & 2) != 0) {
                        i2 = aVar.f5110b;
                    }
                    return aVar.a(i, i2);
                }
            }

            public C0140a(@NotNull String str, @NotNull String str2, @NotNull mh.e eVar, @NotNull String str3, @NotNull String str4, @NotNull C0141a aVar, int i2, int i3) {
                C8255OooO0o0.OooOOO0(str, "successCallback");
                C8255OooO0o0.OooOOO0(str2, "failCallback");
                C8255OooO0o0.OooOOO0(eVar, d9.h.m);
                C8255OooO0o0.OooOOO0(str3, "demandSourceName");
                C8255OooO0o0.OooOOO0(str4, "url");
                C8255OooO0o0.OooOOO0(aVar, e9.f);
                this.f5109b = str;
                this.c = str2;
                this.d = eVar;
                this.e = str3;
                this.f = str4;
                this.g = aVar;
                this.h = i2;
                this.i = i3;
            }

            public static /* synthetic */ C0140a a(C0140a aVar, String str, String str2, mh.e eVar, String str3, String str4, C0141a aVar2, int i2, int i3, int i4, Object obj) {
                C0140a aVar3 = aVar;
                int i5 = i4;
                return aVar.a((i5 & 1) != 0 ? aVar3.f5109b : str, (i5 & 2) != 0 ? aVar3.c : str2, (i5 & 4) != 0 ? aVar3.d : eVar, (i5 & 8) != 0 ? aVar3.e : str3, (i5 & 16) != 0 ? aVar3.f : str4, (i5 & 32) != 0 ? aVar3.g : aVar2, (i5 & 64) != 0 ? aVar3.h : i2, (i5 & 128) != 0 ? aVar3.i : i3);
            }

            @NotNull
            public mh.e b() {
                return this.d;
            }

            @NotNull
            public String c() {
                return this.f5109b;
            }

            @NotNull
            public String d() {
                return this.e;
            }

            @NotNull
            public final String e() {
                return this.f5109b;
            }

            public boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0140a)) {
                    return false;
                }
                C0140a aVar = (C0140a) obj;
                return C8255OooO0o0.OooO0o(this.f5109b, aVar.f5109b) && C8255OooO0o0.OooO0o(this.c, aVar.c) && this.d == aVar.d && C8255OooO0o0.OooO0o(this.e, aVar.e) && C8255OooO0o0.OooO0o(this.f, aVar.f) && C8255OooO0o0.OooO0o(this.g, aVar.g) && this.h == aVar.h && this.i == aVar.i;
            }

            @NotNull
            public final String f() {
                return this.c;
            }

            @NotNull
            public final mh.e g() {
                return this.d;
            }

            @NotNull
            public String getUrl() {
                return this.f;
            }

            @NotNull
            public final String h() {
                return this.e;
            }

            public int hashCode() {
                int HISPj7KHQ7 = OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7((this.d.hashCode() + OooOOO0.HISPj7KHQ7(this.f5109b.hashCode() * 31, 31, this.c)) * 31, 31, this.e), 31, this.f);
                return Integer.hashCode(this.i) + C0810OooO0o.Wja3o2vx62(this.h, (this.g.hashCode() + HISPj7KHQ7) * 31, 31);
            }

            @NotNull
            public final String i() {
                return this.f;
            }

            @NotNull
            public final C0141a j() {
                return this.g;
            }

            public final int k() {
                return this.h;
            }

            public final int l() {
                return this.i;
            }

            public final int m() {
                return this.h;
            }

            @NotNull
            public final C0141a n() {
                return this.g;
            }

            public final int o() {
                return this.i;
            }

            @NotNull
            public String toString() {
                StringBuilder sb = new StringBuilder("Click(successCallback=");
                sb.append(this.f5109b);
                sb.append(", failCallback=");
                sb.append(this.c);
                sb.append(", productType=");
                sb.append(this.d);
                sb.append(", demandSourceName=");
                sb.append(this.e);
                sb.append(", url=");
                sb.append(this.f);
                sb.append(", coordinates=");
                sb.append(this.g);
                sb.append(", action=");
                sb.append(this.h);
                sb.append(", metaState=");
                return C2371HISPj7KHQ7.OooO0Oo(sb, this.i, ')');
            }

            @NotNull
            public final C0140a a(@NotNull String str, @NotNull String str2, @NotNull mh.e eVar, @NotNull String str3, @NotNull String str4, @NotNull C0141a aVar, int i2, int i3) {
                C8255OooO0o0.OooOOO0(str, "successCallback");
                C8255OooO0o0.OooOOO0(str2, "failCallback");
                C8255OooO0o0.OooOOO0(eVar, d9.h.m);
                C8255OooO0o0.OooOOO0(str3, "demandSourceName");
                C8255OooO0o0.OooOOO0(str4, "url");
                C0141a aVar2 = aVar;
                C8255OooO0o0.OooOOO0(aVar2, e9.f);
                return new C0140a(str, str2, eVar, str3, str4, aVar2, i2, i3);
            }

            @NotNull
            public String a() {
                return this.c;
            }
        }

        public static final class b implements a {
            @NotNull

            /* renamed from: b  reason: collision with root package name */
            private final String f5111b;
            @NotNull
            private final String c;
            @NotNull
            private final mh.e d;
            @NotNull
            private final String e;
            @NotNull
            private final String f;

            public b(@NotNull String str, @NotNull String str2, @NotNull mh.e eVar, @NotNull String str3, @NotNull String str4) {
                C8255OooO0o0.OooOOO0(str, "successCallback");
                C8255OooO0o0.OooOOO0(str2, "failCallback");
                C8255OooO0o0.OooOOO0(eVar, d9.h.m);
                C8255OooO0o0.OooOOO0(str3, "demandSourceName");
                C8255OooO0o0.OooOOO0(str4, "url");
                this.f5111b = str;
                this.c = str2;
                this.d = eVar;
                this.e = str3;
                this.f = str4;
            }

            public static /* synthetic */ b a(b bVar, String str, String str2, mh.e eVar, String str3, String str4, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = bVar.f5111b;
                }
                if ((i & 2) != 0) {
                    str2 = bVar.c;
                }
                String str5 = str2;
                if ((i & 4) != 0) {
                    eVar = bVar.d;
                }
                mh.e eVar2 = eVar;
                if ((i & 8) != 0) {
                    str3 = bVar.e;
                }
                String str6 = str3;
                if ((i & 16) != 0) {
                    str4 = bVar.f;
                }
                return bVar.a(str, str5, eVar2, str6, str4);
            }

            @NotNull
            public mh.e b() {
                return this.d;
            }

            @NotNull
            public String c() {
                return this.f5111b;
            }

            @NotNull
            public String d() {
                return this.e;
            }

            @NotNull
            public final String e() {
                return this.f5111b;
            }

            public boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof b)) {
                    return false;
                }
                b bVar = (b) obj;
                return C8255OooO0o0.OooO0o(this.f5111b, bVar.f5111b) && C8255OooO0o0.OooO0o(this.c, bVar.c) && this.d == bVar.d && C8255OooO0o0.OooO0o(this.e, bVar.e) && C8255OooO0o0.OooO0o(this.f, bVar.f);
            }

            @NotNull
            public final String f() {
                return this.c;
            }

            @NotNull
            public final mh.e g() {
                return this.d;
            }

            @NotNull
            public String getUrl() {
                return this.f;
            }

            @NotNull
            public final String h() {
                return this.e;
            }

            public int hashCode() {
                return this.f.hashCode() + OooOOO0.HISPj7KHQ7((this.d.hashCode() + OooOOO0.HISPj7KHQ7(this.f5111b.hashCode() * 31, 31, this.c)) * 31, 31, this.e);
            }

            @NotNull
            public final String i() {
                return this.f;
            }

            @NotNull
            public String toString() {
                StringBuilder sb = new StringBuilder("Impression(successCallback=");
                sb.append(this.f5111b);
                sb.append(", failCallback=");
                sb.append(this.c);
                sb.append(", productType=");
                sb.append(this.d);
                sb.append(", demandSourceName=");
                sb.append(this.e);
                sb.append(", url=");
                return OooOOO0.OooO0OO(sb, this.f, ')');
            }

            @NotNull
            public final b a(@NotNull String str, @NotNull String str2, @NotNull mh.e eVar, @NotNull String str3, @NotNull String str4) {
                C8255OooO0o0.OooOOO0(str, "successCallback");
                C8255OooO0o0.OooOOO0(str2, "failCallback");
                C8255OooO0o0.OooOOO0(eVar, d9.h.m);
                C8255OooO0o0.OooOOO0(str3, "demandSourceName");
                C8255OooO0o0.OooOOO0(str4, "url");
                return new b(str, str2, eVar, str3, str4);
            }

            @NotNull
            public String a() {
                return this.c;
            }
        }

        @NotNull
        String getUrl();
    }

    public static final class b {
        static final /* synthetic */ b a = new b();

        private b() {
        }

        private final a a(JSONObject jSONObject) {
            String string = jSONObject.getString("success");
            String string2 = jSONObject.getString(d9.f.e);
            String string3 = jSONObject.getString("demandSourceName");
            String string4 = jSONObject.getString(d9.h.m);
            C8255OooO0o0.OooOO0o(string4, "json.getString(ParametersKeys.PRODUCT_TYPE)");
            mh.e valueOf = mh.e.valueOf(string4);
            JSONObject jSONObject2 = jSONObject.getJSONObject("params");
            String string5 = jSONObject2.getString("url");
            String optString = jSONObject2.optString("type");
            if (C8255OooO0o0.OooO0o(optString, "click")) {
                JSONObject jSONObject3 = jSONObject2.getJSONObject(e9.f);
                int i = jSONObject3.getInt(e9.g);
                int i2 = jSONObject3.getInt(e9.h);
                int optInt = jSONObject2.optInt("action", 0);
                int optInt2 = jSONObject2.optInt(e9.j, 0);
                C8255OooO0o0.OooOO0o(string, "successCallback");
                C8255OooO0o0.OooOO0o(string2, "failCallback");
                C8255OooO0o0.OooOO0o(string3, "demandSourceName");
                C8255OooO0o0.OooOO0o(string5, "url");
                return new a.C0140a(string, string2, valueOf, string3, string5, new a.C0140a.C0141a(i, i2), optInt, optInt2);
            } else if (C8255OooO0o0.OooO0o(optString, "impression")) {
                C8255OooO0o0.OooOO0o(string, "successCallback");
                C8255OooO0o0.OooOO0o(string2, "failCallback");
                C8255OooO0o0.OooOO0o(string3, "demandSourceName");
                C8255OooO0o0.OooOO0o(string5, "url");
                return new a.b(string, string2, valueOf, string3, string5);
            } else {
                throw new IllegalArgumentException("JSON does not contain valid type: " + jSONObject2.optString("type"));
            }
        }

        @NotNull
        public final s3 a(@NotNull String str) {
            C8255OooO0o0.OooOOO0(str, "jsonString");
            JSONObject jSONObject = new JSONObject(str);
            String optString = jSONObject.optString("type", "none");
            if (C8255OooO0o0.OooO0o(optString, e9.c)) {
                return a(jSONObject);
            }
            throw new IllegalArgumentException(C0810OooO0o.OooO0o("unsupported message type: ", optString));
        }
    }

    @NotNull
    static s3 a(@NotNull String str) {
        return a.a(str);
    }

    @NotNull
    String a();

    @NotNull
    mh.e b();

    @NotNull
    String c();

    @NotNull
    String d();
}
