package com.applovin.impl;

import android.text.TextUtils;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.Locale;
import java.util.UUID;

public final class z6 {
    private final k a;

    /* renamed from: b  reason: collision with root package name */
    private String f3592b;
    private final String c = a(n4.j);
    private final String d = a(n4.k);
    private String e = ((String) o4.a(n4.l, (Object) null, k.o()));
    private String f = ((String) o4.a(n4.m, (Object) null, k.o()));

    public z6(k kVar) {
        this.a = kVar;
        a(f());
    }

    private String f() {
        if (!((Boolean) this.a.a(l4.A3)).booleanValue()) {
            this.a.c(n4.i);
        }
        String str = (String) this.a.a(n4.i);
        if (!StringUtils.isValidString(str)) {
            return null;
        }
        this.a.O();
        if (o.a()) {
            o O = this.a.O();
            O.a("AppLovinSdk", "Using identifier (" + str + ") from previous session");
        }
        return str;
    }

    public String a() {
        return this.d;
    }

    public String b() {
        return this.e;
    }

    public String c() {
        return this.c;
    }

    public String d() {
        return this.f;
    }

    public String e() {
        return this.f3592b;
    }

    private String a(n4 n4Var) {
        String str = (String) o4.a(n4Var, (Object) null, k.o());
        if (StringUtils.isValidString(str)) {
            return str;
        }
        String lowerCase = UUID.randomUUID().toString().toLowerCase(Locale.US);
        o4.b(n4Var, (Object) lowerCase, k.o());
        return lowerCase;
    }

    public void b(String str) {
        this.e = str;
        o4.b(n4.l, (Object) str, k.o());
    }

    public void c(String str) {
        this.f = str;
        o4.b(n4.m, (Object) str, k.o());
    }

    public void a(String str) {
        if (((Boolean) this.a.a(l4.A3)).booleanValue()) {
            this.a.b(n4.i, (Object) str);
        }
        this.f3592b = str;
        this.a.u().b(str, a());
    }

    public static String a(k kVar) {
        n4 n4Var = n4.n;
        String str = (String) kVar.a(n4Var);
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        String valueOf = String.valueOf(((int) (Math.random() * 100.0d)) + 1);
        kVar.b(n4Var, (Object) valueOf);
        return valueOf;
    }
}
