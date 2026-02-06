package com.applovin.impl;

import java.util.Collections;
import java.util.List;

public class m2 implements Comparable {
    private final String a;

    /* renamed from: b  reason: collision with root package name */
    private final String f3363b;
    private final boolean c;
    private final v2 d;

    public m2(String str, String str2, boolean z, v2 v2Var) {
        this.a = str;
        this.f3363b = str2;
        this.c = z;
        this.d = v2Var;
    }

    public String a() {
        return this.f3363b;
    }

    public List b() {
        List l = this.d.l();
        return (l == null || l.isEmpty()) ? Collections.singletonList(this.a) : l;
    }

    public String c() {
        return this.a;
    }

    public v2 d() {
        return this.d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        m2 m2Var = (m2) obj;
        String str = this.a;
        if (str == null ? m2Var.a != null : !str.equals(m2Var.a)) {
            return false;
        }
        String str2 = this.f3363b;
        if (str2 == null ? m2Var.f3363b == null : str2.equals(m2Var.f3363b)) {
            return this.c == m2Var.c;
        }
        return false;
    }

    public int hashCode() {
        String str = this.a;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f3363b;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return ((hashCode + i) * 31) + (this.c ? 1 : 0);
    }

    /* renamed from: a */
    public int compareTo(m2 m2Var) {
        return this.f3363b.compareToIgnoreCase(m2Var.f3363b);
    }
}
