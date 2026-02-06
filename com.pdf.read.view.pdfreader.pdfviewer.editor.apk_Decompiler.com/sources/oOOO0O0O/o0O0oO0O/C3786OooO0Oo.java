package oOOO0O0O.o0O0OO0O;

/* renamed from: oOOO0O0O.o0O0OO0O.OooO0Oo  reason: case insensitive filesystem */
public final class C3786OooO0Oo {
    private Class<?> first;
    private Class<?> second;
    private Class<?> third;

    public C3786OooO0Oo(Class cls, Class cls2, Class cls3) {
        HISPj7KHQ7(cls, cls2, cls3);
    }

    public final void HISPj7KHQ7(Class cls, Class cls2, Class cls3) {
        this.first = cls;
        this.second = cls2;
        this.third = cls3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C3786OooO0Oo.class != obj.getClass()) {
            return false;
        }
        C3786OooO0Oo oooO0Oo = (C3786OooO0Oo) obj;
        return this.first.equals(oooO0Oo.first) && this.second.equals(oooO0Oo.second) && OooO0o.Wja3o2vx62(this.third, oooO0Oo.third);
    }

    public final int hashCode() {
        int hashCode = (this.second.hashCode() + (this.first.hashCode() * 31)) * 31;
        Class<?> cls = this.third;
        return hashCode + (cls != null ? cls.hashCode() : 0);
    }

    public final String toString() {
        return "MultiClassKey{first=" + this.first + ", second=" + this.second + '}';
    }
}
