package oOOO0O0O.o0oo0ooO;

/* renamed from: oOOO0O0O.o0oo0ooO.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C6633HISPj7KHQ7 {
    private int hashCode = 1;

    public final void HISPj7KHQ7(double d) {
        int i = this.hashCode;
        long doubleToLongBits = Double.doubleToLongBits(d);
        this.hashCode = (i * 31) + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
    }

    public final int hashCode() {
        return this.hashCode;
    }
}
