package oOOO0O0O.o0000oo0;

/* renamed from: oOOO0O0O.o0000oo0.OooO0Oo  reason: case insensitive filesystem */
public abstract class C1374OooO0Oo {
    /* access modifiers changed from: private */
    public static final int Characters = 1;
    /* access modifiers changed from: private */
    public static final int None = 0;
    /* access modifiers changed from: private */
    public static final int Sentences = 3;
    /* access modifiers changed from: private */
    public static final int Words = 2;

    public static final boolean BsUTWEAMAI(int i, int i2) {
        return i == i2;
    }

    public static String R7N8DF4OVS(int i) {
        return BsUTWEAMAI(i, None) ? "None" : BsUTWEAMAI(i, Characters) ? "Characters" : BsUTWEAMAI(i, Words) ? "Words" : BsUTWEAMAI(i, Sentences) ? "Sentences" : "Invalid";
    }
}
