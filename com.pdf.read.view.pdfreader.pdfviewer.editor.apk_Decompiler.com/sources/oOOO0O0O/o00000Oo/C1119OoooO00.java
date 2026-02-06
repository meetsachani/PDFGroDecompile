package oOOO0O0O.o00000Oo;

/* renamed from: oOOO0O0O.o00000Oo.OoooO00  reason: case insensitive filesystem */
public abstract class C1119OoooO00 {
    /* access modifiers changed from: private */
    public static final int Clamp = 0;
    /* access modifiers changed from: private */
    public static final int Decal = 3;
    /* access modifiers changed from: private */
    public static final int Mirror = 2;
    /* access modifiers changed from: private */
    public static final int Repeated = 1;

    public static final boolean BsUTWEAMAI(int i, int i2) {
        return i == i2;
    }

    public static String R7N8DF4OVS(int i) {
        return BsUTWEAMAI(i, Clamp) ? "Clamp" : BsUTWEAMAI(i, Repeated) ? "Repeated" : BsUTWEAMAI(i, Mirror) ? "Mirror" : BsUTWEAMAI(i, Decal) ? "Decal" : "Unknown";
    }
}
