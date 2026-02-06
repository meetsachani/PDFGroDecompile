package oOOO0O0O.o00000Oo;

/* renamed from: oOOO0O0O.o00000Oo.Oooo  reason: case insensitive filesystem */
public final class C1108Oooo {
    /* access modifiers changed from: private */
    public static final int Bevel = 2;
    /* access modifiers changed from: private */
    public static final int Miter = 0;
    /* access modifiers changed from: private */
    public static final int Round = 1;
    private final int value;

    public /* synthetic */ C1108Oooo(int i) {
        this.value = i;
    }

    public static String BsUTWEAMAI(int i) {
        return DxDJysLV5r(i, Miter) ? "Miter" : DxDJysLV5r(i, Round) ? "Round" : DxDJysLV5r(i, Bevel) ? "Bevel" : "Unknown";
    }

    public static final boolean DxDJysLV5r(int i, int i2) {
        return i == i2;
    }

    public final /* synthetic */ int R7N8DF4OVS() {
        return this.value;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C1108Oooo) && this.value == ((C1108Oooo) obj).value;
    }

    public final int hashCode() {
        return Integer.hashCode(this.value);
    }

    public final String toString() {
        return BsUTWEAMAI(this.value);
    }
}
