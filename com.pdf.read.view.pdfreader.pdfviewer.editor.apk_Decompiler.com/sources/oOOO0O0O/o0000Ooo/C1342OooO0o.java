package oOOO0O0O.o0000oOo;

import oOOO0O0O.oO0OooOO.C8024DxDJysLV5r;

/* renamed from: oOOO0O0O.o0000oOo.OooO0o  reason: case insensitive filesystem */
public final class C1342OooO0o {
    /* access modifiers changed from: private */
    public static final int Italic = 1;
    /* access modifiers changed from: private */
    public static final int Normal = 0;
    private final int value;

    public /* synthetic */ C1342OooO0o(int i) {
        this.value = i;
    }

    public static String DxDJysLV5r(int i) {
        return eyd3OXAZgV(i, Normal) ? C8024DxDJysLV5r.o000OO00 : eyd3OXAZgV(i, Italic) ? "Italic" : "Invalid";
    }

    public static final boolean eyd3OXAZgV(int i, int i2) {
        return i == i2;
    }

    public final /* synthetic */ int BsUTWEAMAI() {
        return this.value;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C1342OooO0o) && this.value == ((C1342OooO0o) obj).value;
    }

    public final int hashCode() {
        return Integer.hashCode(this.value);
    }

    public final String toString() {
        return DxDJysLV5r(this.value);
    }
}
