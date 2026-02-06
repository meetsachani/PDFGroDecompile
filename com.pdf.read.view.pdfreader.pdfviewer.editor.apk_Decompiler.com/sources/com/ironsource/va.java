package com.ironsource;

import java.util.HashMap;
import java.util.Map;

public class va {
    public static final int h = 0;
    public static final int i = 1;
    public static final int j = 2;
    public static final int k = 3;
    public static final int l = -1;
    private String a;

    /* renamed from: b  reason: collision with root package name */
    private String f5288b;
    private int c;
    private Map<String, String> d;
    private int e;
    private boolean f;
    private zj g;

    public va(zj zjVar) {
        this(zjVar.e(), zjVar.g(), zjVar.a(), zjVar.b());
        this.g = zjVar;
    }

    public void a() {
        Map<String, String> map = this.d;
        if (map != null) {
            map.clear();
        }
        this.d = null;
    }

    public Map<String, String> b() {
        HashMap hashMap = new HashMap();
        hashMap.put("demandSourceId", this.f5288b);
        hashMap.put("demandSourceName", this.a);
        Map<String, String> map = this.d;
        if (map != null) {
            hashMap.putAll(map);
        }
        return hashMap;
    }

    public zj c() {
        return this.g;
    }

    public boolean d() {
        return this.f;
    }

    public int e() {
        return this.e;
    }

    public String f() {
        return this.a;
    }

    public Map<String, String> g() {
        return this.d;
    }

    public String h() {
        return this.f5288b;
    }

    public kp i() {
        if (this.g != null) {
            return c().b();
        }
        return null;
    }

    public int j() {
        return this.c;
    }

    public boolean k() {
        Map<String, String> map = this.d;
        if (map == null || !map.containsKey("rewarded")) {
            return false;
        }
        return Boolean.parseBoolean(this.d.get("rewarded"));
    }

    public va(String str, String str2, Map<String, String> map, kp kpVar) {
        this.c = -1;
        this.f5288b = str;
        this.a = str2;
        this.d = map;
        this.e = 0;
        this.f = false;
        this.g = null;
    }

    public void a(boolean z) {
        this.f = z;
    }

    public synchronized void b(int i2) {
        this.e = i2;
    }

    public void c(int i2) {
        this.c = i2;
    }

    public boolean a(int i2) {
        return this.c == i2;
    }
}
