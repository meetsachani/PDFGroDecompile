package oOOO0O0O.o0Ooo;

/* renamed from: oOOO0O0O.o0Ooo.OooO0Oo  reason: case insensitive filesystem */
public abstract class C5172OooO0Oo implements C5261o000OooO {
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C5261o000OooO) {
            return asRanges().equals(((C5261o000OooO) obj).asRanges());
        }
        return false;
    }

    public final int hashCode() {
        return asRanges().hashCode();
    }

    public final String toString() {
        return asRanges().toString();
    }
}
