package oOOO0O0O.oO0oO00o;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.oO0oO00o.OooOOO  reason: case insensitive filesystem */
public final class C8212OooOOO implements Comparable {
    private final short data;

    public /* synthetic */ C8212OooOOO(short s) {
        this.data = s;
    }

    public final /* synthetic */ short HISPj7KHQ7() {
        return this.data;
    }

    public final /* synthetic */ int compareTo(Object obj) {
        return C8255OooO0o0.OooOOo(this.data & 65535, ((C8212OooOOO) obj).data & 65535);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C8212OooOOO) && this.data == ((C8212OooOOO) obj).data;
    }

    public final int hashCode() {
        return Short.hashCode(this.data);
    }

    public final String toString() {
        return String.valueOf(this.data & 65535);
    }
}
