package oOOO0O0O.o00000Oo;

import oOOO0O0O.oO0OooOO.C8023BsUTWEAMAI;

/* renamed from: oOOO0O0O.o00000Oo.Oooo0oo  reason: case insensitive filesystem */
public final class C1116Oooo0oo {
    /* access modifiers changed from: private */
    public static final int Butt = 0;
    /* access modifiers changed from: private */
    public static final int Round = 1;
    /* access modifiers changed from: private */
    public static final int Square = 2;
    private final int value;

    public /* synthetic */ C1116Oooo0oo(int i) {
        this.value = i;
    }

    public static String BsUTWEAMAI(int i) {
        return DxDJysLV5r(i, Butt) ? "Butt" : DxDJysLV5r(i, Round) ? "Round" : DxDJysLV5r(i, Square) ? C8023BsUTWEAMAI.o0000o0o : "Unknown";
    }

    public static final boolean DxDJysLV5r(int i, int i2) {
        return i == i2;
    }

    public final /* synthetic */ int R7N8DF4OVS() {
        return this.value;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C1116Oooo0oo) && this.value == ((C1116Oooo0oo) obj).value;
    }

    public final int hashCode() {
        return Integer.hashCode(this.value);
    }

    public final String toString() {
        return BsUTWEAMAI(this.value);
    }
}
