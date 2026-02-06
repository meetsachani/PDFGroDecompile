package com.ironsource;

import java.util.HashMap;
import java.util.Map;

public class zj {
    private final boolean a;

    /* renamed from: b  reason: collision with root package name */
    private String f5386b;
    private String c;
    private boolean d;
    private bh e;
    private Map<String, String> f;
    private kp g;
    private String h;
    private boolean i;
    private boolean j;

    public zj(String str, String str2, boolean z, boolean z2, boolean z3, boolean z4, String str3, Map<String, String> map, kp kpVar, bh bhVar) {
        this.f5386b = str;
        this.c = str2;
        this.a = z;
        this.d = z2;
        this.f = map;
        this.g = kpVar;
        this.e = bhVar;
        this.i = z3;
        this.j = z4;
        this.h = str3;
    }

    public Map<String, String> a() {
        HashMap hashMap = new HashMap();
        hashMap.put("instanceId", this.f5386b);
        hashMap.put("instanceName", this.c);
        hashMap.put("rewarded", Boolean.toString(this.a));
        hashMap.put("inAppBidding", Boolean.toString(this.d));
        hashMap.put("isOneFlow", Boolean.toString(this.i));
        hashMap.put(d9.r, String.valueOf(2));
        bh bhVar = this.e;
        String str = "0";
        hashMap.put("width", bhVar != null ? Integer.toString(bhVar.c()) : str);
        bh bhVar2 = this.e;
        if (bhVar2 != null) {
            str = Integer.toString(bhVar2.a());
        }
        hashMap.put("height", str);
        bh bhVar3 = this.e;
        hashMap.put("label", bhVar3 != null ? bhVar3.b() : "");
        hashMap.put(d9.v, Boolean.toString(i()));
        if (this.j) {
            hashMap.put("isMultipleAdObjects", "true");
        }
        String str2 = this.h;
        if (str2 != null) {
            hashMap.put("adUnitId", str2);
        }
        Map<String, String> map = this.f;
        if (map != null) {
            hashMap.putAll(map);
        }
        return hashMap;
    }

    public final kp b() {
        return this.g;
    }

    public String c() {
        return this.h;
    }

    public Map<String, String> d() {
        return this.f;
    }

    public String e() {
        return this.f5386b;
    }

    public String f() {
        return this.c.replaceAll("IronSource_", "");
    }

    public String g() {
        return this.c;
    }

    public bh h() {
        return this.e;
    }

    public boolean i() {
        return h() != null && h().d();
    }

    public boolean j() {
        return this.d;
    }

    public boolean k() {
        return j() || m();
    }

    public boolean l() {
        return this.j;
    }

    public boolean m() {
        return this.i;
    }

    public boolean n() {
        return this.a;
    }

    public void a(kp kpVar) {
        this.g = kpVar;
    }

    public void a(String str) {
        this.h = str;
    }
}
