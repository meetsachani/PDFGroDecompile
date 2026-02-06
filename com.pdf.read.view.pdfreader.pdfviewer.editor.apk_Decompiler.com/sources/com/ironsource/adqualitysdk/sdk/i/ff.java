package com.ironsource.adqualitysdk.sdk.i;

public class ff<T> extends ee {

    /* renamed from: ﾒ  reason: contains not printable characters */
    private T f1996;

    public ff(T t, dm dmVar) {
        super(dmVar);
        this.f1996 = t;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            T t = this.f1996;
            T t2 = ((ff) obj).f1996;
            if (t != null) {
                return t.equals(t2);
            }
            if (t2 == null) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        T t = this.f1996;
        if (t != null) {
            return t.hashCode();
        }
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f1996);
        return sb.toString();
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final du m2966(dr drVar, cp cpVar) {
        return new du(this.f1996);
    }
}
