package com.applovin.impl;

import java.util.List;
import java.util.Map;

public class y {
    private final Map a;

    /* renamed from: b  reason: collision with root package name */
    private final List f3580b;

    public y(Map map, List list) {
        this.a = map;
        this.f3580b = list;
    }

    public boolean a(Object obj) {
        return obj instanceof y;
    }

    public List b() {
        return this.f3580b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        if (!yVar.a(this)) {
            return false;
        }
        Map a2 = a();
        Map a3 = yVar.a();
        if (a2 != null ? !a2.equals(a3) : a3 != null) {
            return false;
        }
        List b2 = b();
        List b3 = yVar.b();
        return b2 != null ? b2.equals(b3) : b3 == null;
    }

    public int hashCode() {
        Map a2 = a();
        int i = 43;
        int hashCode = a2 == null ? 43 : a2.hashCode();
        List b2 = b();
        int i2 = (hashCode + 59) * 59;
        if (b2 != null) {
            i = b2.hashCode();
        }
        return i2 + i;
    }

    public String toString() {
        return "AppAdsTxt(domainEntries=" + a() + ", invalidEntries=" + b() + ")";
    }

    public Map a() {
        return this.a;
    }
}
