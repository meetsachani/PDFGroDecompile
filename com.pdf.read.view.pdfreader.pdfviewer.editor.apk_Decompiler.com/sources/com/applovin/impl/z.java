package com.applovin.impl;

public class z {
    private final String a;

    /* renamed from: b  reason: collision with root package name */
    private final String f3586b;
    private final String c;
    private final String d;
    private final String e;
    private final int f;
    private final boolean g;

    public z(String str, int i) {
        this.e = str;
        this.f = i;
        String[] split = str.split(",");
        boolean z = split.length == 3 || split.length == 4;
        this.g = z;
        String str2 = "";
        if (z) {
            this.a = a(split[0]);
            this.f3586b = a(split[1]);
            this.c = a(split[2]);
            this.d = split.length == 4 ? a(split[3]) : str2;
            return;
        }
        this.a = str2;
        this.f3586b = str2;
        this.c = str2;
        this.d = str2;
    }

    public boolean a(Object obj) {
        return obj instanceof z;
    }

    public String b() {
        return this.a;
    }

    public String c() {
        return this.f3586b;
    }

    public String d() {
        return this.e;
    }

    public String e() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        if (!zVar.a((Object) this)) {
            return false;
        }
        String b2 = b();
        String b3 = zVar.b();
        if (b2 != null ? !b2.equals(b3) : b3 != null) {
            return false;
        }
        String c2 = c();
        String c3 = zVar.c();
        if (c2 != null ? !c2.equals(c3) : c3 != null) {
            return false;
        }
        String e2 = e();
        String e3 = zVar.e();
        if (e2 != null ? !e2.equals(e3) : e3 != null) {
            return false;
        }
        String a2 = a();
        String a3 = zVar.a();
        return a2 != null ? a2.equals(a3) : a3 == null;
    }

    public int f() {
        return this.f;
    }

    public boolean g() {
        return this.a.equals("applovin.com");
    }

    public boolean h() {
        return this.g;
    }

    public int hashCode() {
        String b2 = b();
        int i = 43;
        int hashCode = b2 == null ? 43 : b2.hashCode();
        String c2 = c();
        int hashCode2 = ((hashCode + 59) * 59) + (c2 == null ? 43 : c2.hashCode());
        String e2 = e();
        int hashCode3 = (hashCode2 * 59) + (e2 == null ? 43 : e2.hashCode());
        String a2 = a();
        int i2 = hashCode3 * 59;
        if (a2 != null) {
            i = a2.hashCode();
        }
        return i2 + i;
    }

    public String toString() {
        return "AppAdsTxtEntry(domainName=" + b() + ", publisherId=" + c() + ", relationship=" + e() + ", certificateAuthorityId=" + a() + ", rawValue=" + d() + ", rowNumber=" + f() + ", valid=" + h() + ")";
    }

    public String a() {
        return this.d;
    }

    private String a(String str) {
        return str.replace(173, ' ').trim();
    }

    public z(String str) {
        this(str, -1);
    }
}
