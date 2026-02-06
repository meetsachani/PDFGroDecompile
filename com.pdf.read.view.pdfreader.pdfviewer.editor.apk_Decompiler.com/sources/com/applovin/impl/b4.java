package com.applovin.impl;

import java.util.Map;

public class b4 {
    private final String a;

    /* renamed from: b  reason: collision with root package name */
    private Map f3279b;

    private b4(String str, Map map) {
        this.a = str;
        this.f3279b = map;
    }

    public static b4 a(String str) {
        return a(str, (Map) null);
    }

    public String b() {
        return this.a;
    }

    public String toString() {
        return "PendingReward{result='" + this.a + "'params='" + this.f3279b + "'}";
    }

    public static b4 a(String str, Map map) {
        return new b4(str, map);
    }

    public Map a() {
        return this.f3279b;
    }
}
