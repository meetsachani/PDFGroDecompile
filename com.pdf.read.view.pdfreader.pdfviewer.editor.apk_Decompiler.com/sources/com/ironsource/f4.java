package com.ironsource;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.EmptyList;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oO0.C8181OooOO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOoO.C8302SJowARcXwM;
import oOOO0O0O.oO0oOOoO.C8304cWbN6pumKk;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONObject;

public final class f4 {
    private final boolean a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f4749b;
    private final boolean c;
    private final int d;
    @NotNull
    private final String e;
    @NotNull
    private final String f;
    private final int g;
    private final int h;
    private final int i;
    @NotNull
    private final List<Integer> j;
    @NotNull
    private final List<Integer> k;
    @NotNull
    private final List<Integer> l;
    @NotNull
    private final List<Integer> m;

    public f4(@NotNull JSONObject jSONObject) {
        C8255OooO0o0.OooOOO0(jSONObject, "applicationEvents");
        this.a = jSONObject.optBoolean(h4.a, false);
        this.f4749b = jSONObject.optBoolean(h4.f4809b, false);
        this.c = jSONObject.optBoolean(h4.c, false);
        this.d = jSONObject.optInt(h4.d, -1);
        String optString = jSONObject.optString(h4.e);
        C8255OooO0o0.OooOO0o(optString, "applicationEvents.optStr…(SERVER_EVENTS_URL_FIELD)");
        this.e = optString;
        String optString2 = jSONObject.optString(h4.f);
        C8255OooO0o0.OooOO0o(optString2, "applicationEvents.optString(SERVER_EVENTS_TYPE)");
        this.f = optString2;
        this.g = jSONObject.optInt(h4.g, -1);
        this.h = jSONObject.optInt(h4.h, -1);
        this.i = jSONObject.optInt(h4.i, 5000);
        this.j = a(jSONObject, h4.j);
        this.k = a(jSONObject, h4.k);
        this.l = a(jSONObject, h4.l);
        this.m = a(jSONObject, h4.m);
    }

    public final int a() {
        return this.g;
    }

    public final boolean b() {
        return this.c;
    }

    public final int c() {
        return this.d;
    }

    @NotNull
    public final String d() {
        return this.f;
    }

    public final int e() {
        return this.i;
    }

    public final int f() {
        return this.h;
    }

    @NotNull
    public final List<Integer> g() {
        return this.m;
    }

    @NotNull
    public final List<Integer> h() {
        return this.k;
    }

    @NotNull
    public final List<Integer> i() {
        return this.j;
    }

    public final boolean j() {
        return this.f4749b;
    }

    public final boolean k() {
        return this.a;
    }

    @NotNull
    public final String l() {
        return this.e;
    }

    @NotNull
    public final List<Integer> m() {
        return this.l;
    }

    private final List<Integer> a(JSONObject jSONObject, String str) {
        JSONArray optJSONArray = jSONObject.optJSONArray(str);
        if (optJSONArray == null) {
            return EmptyList.INSTANCE;
        }
        C8302SJowARcXwM o0000oo = C6676OooO0o.o0000oo(0, optJSONArray.length());
        ArrayList arrayList = new ArrayList(C8181OooOO0o.o0ooOO0(o0000oo, 10));
        C8304cWbN6pumKk R7N8DF4OVS = o0000oo.iterator();
        while (R7N8DF4OVS.hasNext()) {
            arrayList.add(Integer.valueOf(optJSONArray.getInt(R7N8DF4OVS.HISPj7KHQ7())));
        }
        return arrayList;
    }
}
