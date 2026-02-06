package oOOO0O0O.o000O0o;

/* renamed from: oOOO0O0O.o000O0o.OooO0Oo  reason: case insensitive filesystem */
public abstract class C1406OooO0Oo {
    /* access modifiers changed from: private */
    public static final int Clip = 1;
    /* access modifiers changed from: private */
    public static final int Ellipsis = 2;
    private static final int Visible = 3;

    public static String DxDJysLV5r(int i) {
        return eyd3OXAZgV(i, Clip) ? "Clip" : eyd3OXAZgV(i, Ellipsis) ? "Ellipsis" : eyd3OXAZgV(i, Visible) ? "Visible" : "Invalid";
    }

    public static final boolean eyd3OXAZgV(int i, int i2) {
        return i == i2;
    }
}
