package oOOO0O0O.oO0oO00o;

import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.oO0oO00o.OooOO0  reason: case insensitive filesystem */
public final class C8209OooOO0 implements Comparable {
    private final long data;

    public /* synthetic */ C8209OooOO0(long j) {
        this.data = j;
    }

    public final /* synthetic */ long HISPj7KHQ7() {
        return this.data;
    }

    public final int compareTo(Object obj) {
        return C8255OooO0o0.OooOOoo(this.data ^ Long.MIN_VALUE, ((C8209OooOO0) obj).data ^ Long.MIN_VALUE);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C8209OooOO0) && this.data == ((C8209OooOO0) obj).data;
    }

    public final int hashCode() {
        return Long.hashCode(this.data);
    }

    public final String toString() {
        long j = this.data;
        if (j >= 0) {
            C8253OooO0Oo.OooOO0o(10);
            String l = Long.toString(j, 10);
            C8255OooO0o0.OooOO0o(l, "toString(...)");
            return l;
        }
        long j2 = (long) 10;
        long j3 = ((j >>> 1) / j2) << 1;
        long j4 = j - (j3 * j2);
        if (j4 >= j2) {
            j4 -= j2;
            j3++;
        }
        C8253OooO0Oo.OooOO0o(10);
        String l2 = Long.toString(j3, 10);
        C8255OooO0o0.OooOO0o(l2, "toString(...)");
        C8253OooO0Oo.OooOO0o(10);
        String l3 = Long.toString(j4, 10);
        C8255OooO0o0.OooOO0o(l3, "toString(...)");
        return l2.concat(l3);
    }
}
