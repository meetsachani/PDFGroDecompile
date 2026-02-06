package com.applovin.impl;

import java.util.HashSet;
import java.util.Set;
import oOOO0O0O.OoooOoo.C0810OooO0o;

public class h3 {

    /* renamed from: b  reason: collision with root package name */
    private static final Set f3318b = new HashSet();
    public static final h3 c = a("ar");
    public static final h3 d = a("ttdasi_ms");
    private String a;

    public interface a {
        Object a(Object obj);
    }

    private h3(String str) {
        this.a = str;
    }

    public boolean a(Object obj) {
        return obj instanceof h3;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof h3)) {
            return false;
        }
        h3 h3Var = (h3) obj;
        if (!h3Var.a((Object) this)) {
            return false;
        }
        String a2 = a();
        String a3 = h3Var.a();
        return a2 != null ? a2.equals(a3) : a3 == null;
    }

    public int hashCode() {
        String a2 = a();
        return (a2 == null ? 43 : a2.hashCode()) + 59;
    }

    public String toString() {
        return this.a;
    }

    public String a() {
        return this.a;
    }

    private static h3 a(String str) {
        Set set = f3318b;
        if (!set.contains(str)) {
            set.add(str);
            return new h3(str);
        }
        throw new IllegalArgumentException(C0810OooO0o.OooO0o("Key has already been used: ", str));
    }
}
