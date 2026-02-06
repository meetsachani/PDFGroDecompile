package com.pgl.ssdk;

public final class o<A, B> {
    private final A a;

    /* renamed from: b  reason: collision with root package name */
    private final B f6838b;

    public o(A a2, B b2) {
        this.a = a2;
        this.f6838b = b2;
    }

    public static <A, B> o<A, B> a(A a2, B b2) {
        return new o<>(a2, b2);
    }

    public B b() {
        return this.f6838b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || o.class != obj.getClass()) {
            return false;
        }
        o oVar = (o) obj;
        A a2 = this.a;
        if (a2 == null) {
            if (oVar.a != null) {
                return false;
            }
        } else if (!a2.equals(oVar.a)) {
            return false;
        }
        B b2 = this.f6838b;
        if (b2 == null) {
            if (oVar.f6838b != null) {
                return false;
            }
        } else if (!b2.equals(oVar.f6838b)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        A a2 = this.a;
        int i = 0;
        int hashCode = ((a2 == null ? 0 : a2.hashCode()) + 31) * 31;
        B b2 = this.f6838b;
        if (b2 != null) {
            i = b2.hashCode();
        }
        return hashCode + i;
    }

    public A a() {
        return this.a;
    }
}
