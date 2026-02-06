package oOOO0O0O.oO0oO0;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.oO0oO0.OooOOo  reason: case insensitive filesystem */
public final class C8183OooOOo {
    private final int index;
    private final Object value;

    public C8183OooOOo(int i, Object obj) {
        this.index = i;
        this.value = obj;
    }

    public final int HISPj7KHQ7() {
        return this.index;
    }

    public final Object Wja3o2vx62() {
        return this.value;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8183OooOOo)) {
            return false;
        }
        C8183OooOOo oooOOo = (C8183OooOOo) obj;
        return this.index == oooOOo.index && C8255OooO0o0.OooO0o(this.value, oooOOo.value);
    }

    public final int hashCode() {
        int hashCode = Integer.hashCode(this.index) * 31;
        Object obj = this.value;
        return hashCode + (obj == null ? 0 : obj.hashCode());
    }

    public final String toString() {
        return "IndexedValue(index=" + this.index + ", value=" + this.value + ')';
    }
}
