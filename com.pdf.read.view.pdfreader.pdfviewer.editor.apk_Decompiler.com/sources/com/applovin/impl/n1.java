package com.applovin.impl;

import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import oOOO0O0O.o00oO0o.C3038OoooO;

public class n1 {
    private final String a = UUID.randomUUID().toString();

    /* renamed from: b  reason: collision with root package name */
    private final String f3409b;
    private final Map c;
    private final long d;

    public n1(String str, Map map) {
        this.f3409b = str;
        this.c = map;
        this.d = System.currentTimeMillis();
    }

    public long a() {
        return this.d;
    }

    public String b() {
        return this.a;
    }

    public String c() {
        return this.f3409b;
    }

    public Map d() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        n1 n1Var = (n1) obj;
        if (this.d == n1Var.d && Objects.equals(this.f3409b, n1Var.f3409b) && Objects.equals(this.c, n1Var.c)) {
            return Objects.equals(this.a, n1Var.a);
        }
        return false;
    }

    public int hashCode() {
        String str = this.f3409b;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        Map map = this.c;
        int hashCode2 = map != null ? map.hashCode() : 0;
        long j = this.d;
        int i2 = (((hashCode + hashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str2 = this.a;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return i2 + i;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Event{name='");
        sb.append(this.f3409b);
        sb.append("', id='");
        sb.append(this.a);
        sb.append("', creationTimestampMillis=");
        sb.append(this.d);
        sb.append(", parameters=");
        return C3038OoooO.OooO0oO(sb, this.c, '}');
    }
}
