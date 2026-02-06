package com.ironsource;

import com.ironsource.mediationsdk.d;
import com.ironsource.mediationsdk.demandOnly.a;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.Wja3o2vx62;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOOoO.C8302SJowARcXwM;
import oOOO0O0O.oO0oOOoO.C8304cWbN6pumKk;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

public final class i5 {
    @NotNull
    public static final b h = new b((C8263OyIbF7L6XB) null);
    @Nullable
    private final String a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final com.ironsource.mediationsdk.demandOnly.a f4831b;
    @NotNull
    private final m5 c;
    @Nullable
    private final JSONObject d;
    @Nullable
    private final JSONObject e;
    @Nullable
    private final c5 f;
    @Nullable
    private final n5 g;

    public static final class a {
        @NotNull
        private final JSONObject a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final String f4832b;
        @Nullable
        private final String c;
        @NotNull
        private final com.ironsource.mediationsdk.demandOnly.a d;
        @NotNull
        private final m5 e;
        @Nullable
        private final JSONObject f;
        @Nullable
        private final JSONObject g;
        @Nullable
        private final c5 h;
        @Nullable
        private final n5 i;

        public a(@NotNull JSONObject jSONObject, @NotNull String str) {
            C8255OooO0o0.OooOOO0(jSONObject, "auctionData");
            C8255OooO0o0.OooOOO0(str, "instanceId");
            this.a = jSONObject;
            this.f4832b = str;
            JSONObject a2 = a(jSONObject);
            this.c = jSONObject.optString("auctionId");
            com.ironsource.mediationsdk.demandOnly.a a3 = a(jSONObject, a2);
            this.d = a3;
            this.e = c(a2);
            this.f = d(a2);
            this.g = b(a2);
            this.h = a(a3, str);
            this.i = b(a3, str);
        }

        private final c5 a(com.ironsource.mediationsdk.demandOnly.a aVar, String str) {
            m5 a2 = aVar.a(str);
            if (a2 == null) {
                return null;
            }
            c5 c5Var = new c5();
            c5Var.a(a2.b());
            c5Var.c(a2.h());
            c5Var.b(a2.g());
            return c5Var;
        }

        private final n5 b(com.ironsource.mediationsdk.demandOnly.a aVar, String str) {
            m5 a2 = aVar.a(str);
            if (a2 == null) {
                return null;
            }
            String k = a2.k();
            C8255OooO0o0.OooOO0o(k, "it.serverData");
            return new n5(k);
        }

        private final m5 c(JSONObject jSONObject) {
            return new m5(jSONObject);
        }

        private final JSONObject d(JSONObject jSONObject) {
            return jSONObject.optJSONObject("genericParams");
        }

        @NotNull
        public final i5 a() {
            return new i5(this.c, this.d, this.e, this.f, this.g, this.h, this.i);
        }

        @NotNull
        public final JSONObject b() {
            return this.a;
        }

        @NotNull
        public final String c() {
            return this.f4832b;
        }

        private final JSONObject a(JSONObject jSONObject) {
            JSONObject optJSONObject = jSONObject.optJSONObject("settings");
            return optJSONObject == null ? new JSONObject() : optJSONObject;
        }

        private final JSONObject b(JSONObject jSONObject) {
            return jSONObject.optJSONObject("configurations");
        }

        private final com.ironsource.mediationsdk.demandOnly.a a(JSONObject jSONObject, JSONObject jSONObject2) {
            ArrayList arrayList = new ArrayList();
            JSONObject optJSONObject = jSONObject2.optJSONObject(d.d);
            JSONArray optJSONArray = jSONObject.optJSONArray(d.h);
            if (optJSONArray != null) {
                C8302SJowARcXwM o0000oo = C6676OooO0o.o0000oo(0, optJSONArray.length());
                ArrayList arrayList2 = new ArrayList();
                C8304cWbN6pumKk R7N8DF4OVS = o0000oo.iterator();
                while (R7N8DF4OVS.hasNext()) {
                    int HISPj7KHQ7 = R7N8DF4OVS.HISPj7KHQ7();
                    m5 m5Var = new m5(optJSONArray.getJSONObject(HISPj7KHQ7), HISPj7KHQ7, optJSONObject);
                    if (!m5Var.m()) {
                        m5Var = null;
                    }
                    if (m5Var != null) {
                        arrayList2.add(m5Var);
                    }
                }
                arrayList.addAll(arrayList2);
            }
            return new a.C0137a(arrayList);
        }
    }

    public static final class b {
        private b() {
        }

        private final Object a(i5 i5Var, String str) {
            yg ygVar;
            String b2 = i5Var.b();
            if (b2 == null || b2.length() == 0) {
                ygVar = new yg(wb.a.i());
            } else if (i5Var.i()) {
                ygVar = new yg(wb.a.f());
            } else {
                m5 a = i5Var.a(str);
                if (a == null) {
                    ygVar = new yg(wb.a.j());
                } else {
                    String k = a.k();
                    if (k != null && k.length() != 0) {
                        return Result.m4391constructorimpl(i5Var);
                    }
                    ygVar = new yg(wb.a.e());
                }
            }
            return Result.m4391constructorimpl(Wja3o2vx62.HISPj7KHQ7(ygVar));
        }

        public /* synthetic */ b(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }

        @NotNull
        public final Object a(@NotNull JSONObject jSONObject, @NotNull String str) {
            C8255OooO0o0.OooOOO0(jSONObject, "auctionData");
            C8255OooO0o0.OooOOO0(str, "instanceId");
            return a(new a(jSONObject, str).a(), str);
        }
    }

    public i5(@Nullable String str, @NotNull com.ironsource.mediationsdk.demandOnly.a aVar, @NotNull m5 m5Var, @Nullable JSONObject jSONObject, @Nullable JSONObject jSONObject2, @Nullable c5 c5Var, @Nullable n5 n5Var) {
        C8255OooO0o0.OooOOO0(aVar, d.h);
        C8255OooO0o0.OooOOO0(m5Var, "genericNotifications");
        this.a = str;
        this.f4831b = aVar;
        this.c = m5Var;
        this.d = jSONObject;
        this.e = jSONObject2;
        this.f = c5Var;
        this.g = n5Var;
    }

    private final m5 a(com.ironsource.mediationsdk.demandOnly.a aVar, String str) {
        return aVar.a(str);
    }

    @Nullable
    public final String b() {
        return this.a;
    }

    @Nullable
    public final c5 c() {
        return this.f;
    }

    @Nullable
    public final JSONObject d() {
        return this.e;
    }

    @NotNull
    public final m5 e() {
        return this.c;
    }

    @Nullable
    public final JSONObject f() {
        return this.d;
    }

    @Nullable
    public final n5 g() {
        return this.g;
    }

    @NotNull
    public final com.ironsource.mediationsdk.demandOnly.a h() {
        return this.f4831b;
    }

    public final boolean i() {
        return this.f4831b.isEmpty();
    }

    @Nullable
    public final m5 a(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "providerName");
        return a(this.f4831b, str);
    }

    @Nullable
    public final String a() {
        n5 n5Var = this.g;
        if (n5Var != null) {
            return n5Var.d();
        }
        return null;
    }
}
