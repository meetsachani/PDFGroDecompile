package oOOO0O0O.oO0oO00o;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.oO0oO00o.OooO0oO  reason: case insensitive filesystem */
public final class C8207OooO0oO implements Comparable {
    private final int data;

    public /* synthetic */ C8207OooO0oO(int i) {
        this.data = i;
    }

    public final /* synthetic */ int HISPj7KHQ7() {
        return this.data;
    }

    public final int compareTo(Object obj) {
        return C8255OooO0o0.OooOOo(this.data ^ Integer.MIN_VALUE, ((C8207OooO0oO) obj).data ^ Integer.MIN_VALUE);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C8207OooO0oO) && this.data == ((C8207OooO0oO) obj).data;
    }

    public final int hashCode() {
        return Integer.hashCode(this.data);
    }

    public final String toString() {
        return String.valueOf(((long) this.data) & 4294967295L);
    }
}
